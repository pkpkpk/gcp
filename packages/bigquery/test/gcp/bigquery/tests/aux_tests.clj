(ns gcp.bigquery.tests.aux-tests
  (:require
    [clojure.java.io :as io]
    [clojure.string :as string]
    [clojure.test :refer [deftest is testing]]
    [gcp.bigquery :as bq]
    [gcp.bigquery.aux :as aux])
  (:import
    (java.io ByteArrayOutputStream File)
    (java.nio ByteBuffer)
    (java.nio.channels WritableByteChannel)))

(defn- fake-bq-client
  []
  {:projectId "test-project"})

(deftest export-query-test
  (let [calls (atom [])]
    (with-redefs [bq/query (fn [& args] (swap! calls conj args) [])]
      (testing "inserts wildcard before extension and omits stray 'ok' token"
        (aux/export-query "SELECT 1" "gs://bucket/path/out.json" "JSON")
        (let [[sql params] (first @calls)]
          (is (= "EXPORT DATA OPTIONS(uri= ?, format= ?, overwrite=true) AS SELECT 1" sql))
          (is (not (string/includes? sql "OPTIONS(ok")))
          (is (= ["gs://bucket/path/out-*.json" "JSON"] params))))
      (testing "inserts wildcard when no extension present"
        (reset! calls [])
        (aux/export-query "SELECT 1" "gs://bucket/path/out" "CSV")
        (is (= ["gs://bucket/path/out-*.json"] (let [[_ p] (first @calls)] [(str (first p) ".json")])))
        (is (= ["gs://bucket/path/out-*" "CSV"] (second (first @calls)))))
      (testing "preserves existing wildcard and forwards explicit client"
        (reset! calls [])
        (let [c (fake-bq-client)]
          (aux/export-query c "SELECT 2" "gs://bucket/out-*.parquet" "PARQUET")
          (let [[got-c sql params] (first @calls)]
            (is (= c got-c))
            (is (= "EXPORT DATA OPTIONS(uri= ?, format= ?, overwrite=true) AS SELECT 2" sql))
            (is (= ["gs://bucket/out-*.parquet" "PARQUET"] params))))))))

(deftest get-schema-test
  (let [calls (atom [])]
    (with-redefs [bq/get-table (fn [& args]
                                 (swap! calls conj args)
                                 (when (not= "missing" (last (remove nil? args)))
                                   {:definition {:schema {:fields [{:name "id" :type "STRING"}]}}}))]
      (is (= {:fields [{:name "id" :type "STRING"}]}
             (aux/get-schema "ds" "tbl")))
      (is (nil? (aux/get-schema "ds" "missing")))
      (reset! calls [])
      (let [c (fake-bq-client)]
        (is (= {:fields [{:name "id" :type "STRING"}]}
               (aux/get-schema c "ds" "tbl")))
        (is (= c (ffirst @calls)))))))

(deftest extract-table-test
  (let [calls (atom [])]
    (with-redefs [bq/create-job (fn [& args] (swap! calls conj args) {:jobId {:job "j1"}})]
      (testing "default client with TableId and string dst"
        (aux/extract-table {:dataset "ds" :table "tbl"} "PARQUET" "GZIP" "gs://b/t.parquet")
        (let [[job-info] (first @calls)]
          (is (= "EXTRACT" (get-in job-info [:configuration :type])))
          (is (= ["gs://b/t.parquet"] (get-in job-info [:configuration :destinationUris])))
          (is (= "GZIP" (get-in job-info [:configuration :compression])))))
      (testing "explicit client, TableInfo, sequential dst, and opts"
        (reset! calls [])
        (let [c (fake-bq-client)
              opts {:fields ["ID"]}]
          (aux/extract-table c
                             {:tableId {:dataset "ds" :table "tbl"}
                              :definition {:type "TABLE"}}
                             "NEWLINE_DELIMITED_JSON"
                             nil
                             ["gs://b/a.jsonl" "gs://b/b.jsonl"]
                             opts)
          (let [[got-c job-info got-opts] (first @calls)]
            (is (= c got-c))
            (is (= opts got-opts))
            (is (nil? (get-in job-info [:configuration :compression])))
            (is (= ["gs://b/a.jsonl" "gs://b/b.jsonl"]
                   (get-in job-info [:configuration :destinationUris]))))))
      (testing "invalid table and destination throw"
        (is (thrown? clojure.lang.ExceptionInfo
                     (aux/extract-table {:bad true} "CSV" nil "gs://b/t.csv")))
        (is (thrown? clojure.lang.ExceptionInfo
                     (aux/extract-table {:dataset "ds" :table "tbl"} "CSV" nil 123)))))))

(deftest export-from-temp-test
  (let [events (atom [])
        c (fake-bq-client)]
    (with-redefs [bq/create-job (fn [& args]
                                  (swap! events conj [:create-job args])
                                  {:jobId {:job "j-tmp"}})
                  bq/wait-for   (fn [& args]
                                  (swap! events conj [:wait-for args])
                                  {:jobId {:job "j-tmp"}})
                  bq/query      (fn [& args]
                                  (swap! events conj [:query args])
                                  [])]
      (aux/export-from-temp c "ds" "gs://b/out.jsonl" "NEWLINE_DELIMITED_JSON" "SELECT 1" ["p1"])
      (is (= 2 (count (filter #(= :create-job (first %)) @events))))
      (is (= 2 (count (filter #(= :wait-for (first %)) @events))))
      (let [[_ [q-client q-sql]] (first (filter #(= :query (first %)) @events))]
        (is (= c q-client))
        (is (string/starts-with? q-sql "DROP TABLE IF EXISTS `ds.tmp_export_"))))

    (testing "drops temp table even when extract throws"
      (reset! events [])
      (with-redefs [bq/create-job (fn [& args]
                                    (if (= "EXTRACT" (get-in (if (= 1 (count args)) (first args) (second args))
                                                             [:configuration :type]))
                                      (throw (ex-info "boom" {}))
                                      {:jobId {:job "j-q"}}))
                    bq/wait-for   (fn [& _] {:jobId {:job "j-q"}})
                    bq/query      (fn [& args] (swap! events conj [:drop args]) [])]
        (is (thrown? clojure.lang.ExceptionInfo
                     (aux/export-from-temp c "ds" "gs://b/out.jsonl" "NEWLINE_DELIMITED_JSON" "SELECT 1" nil)))
        (is (= 1 (count @events)))
        (is (= c (first (second (first @events)))))))

    (testing "missing dataset throws"
      (is (thrown? clojure.lang.ExceptionInfo
                   (aux/export-from-temp nil "gs://b/out.jsonl" "CSV" "SELECT 1"))))))

(deftest extract-shortcuts-and-clone-test
  (let [calls (atom [])
        c (fake-bq-client)]
    (with-redefs [bq/create-job (fn [& args] (swap! calls conj args) {:jobId {:job "j1"}})]
      (aux/extract-parquet c "ds" "tbl" "my-bucket")
      (let [[got-c job-info] (first @calls)]
        (is (= c got-c))
        (is (= "PARQUET" (get-in job-info [:configuration :format])))
        (is (= ["gs://my-bucket/tbl.parquet"] (get-in job-info [:configuration :destinationUris]))))

      (reset! calls [])
      (aux/extract-jsonl "ds" "tbl" "my-bucket")
      (aux/extract-jsonl "ds" "tbl" "my-bucket" "custom")
      (aux/extract-jsonl c "ds" "tbl" "my-bucket" "custom2")
      (is (= 3 (count @calls)))
      (is (= ["gs://my-bucket/tbl.jsonl"] (get-in (first (first @calls)) [:configuration :destinationUris])))
      (is (= ["gs://my-bucket/custom.jsonl"] (get-in (first (second @calls)) [:configuration :destinationUris])))
      (is (= c (first (nth @calls 2))))
      (is (= ["gs://my-bucket/custom2.jsonl"] (get-in (second (nth @calls 2)) [:configuration :destinationUris])))

      (reset! calls [])
      (aux/clone-table {:dataset "src_ds" :table "t1"} "dst_ds")
      (aux/clone-table c {:dataset "src_ds" :table "t1"} {:dataset "dst_ds" :table "t2"})
      (aux/clone-table "src_ds" "t1" "dst_ds")
      (aux/clone-table "src_ds" "t1" "dst_ds" "t2")
      (aux/clone-table c "src_ds" "t1" "dst_ds" "t3")
      (is (= 5 (count @calls)))
      (is (= c (first (nth @calls 1))))
      (is (= "t2" (get-in (second (nth @calls 1)) [:configuration :destinationTable :table])))
      (is (= "t1" (get-in (first (nth @calls 2)) [:configuration :destinationTable :table])))
      (is (= "t2" (get-in (first (nth @calls 3)) [:configuration :destinationTable :table])))
      (is (= c (first (nth @calls 4))))
      (is (= "t3" (get-in (second (nth @calls 4)) [:configuration :destinationTable :table]))))))

(defn- memory-channel
  [^ByteArrayOutputStream out closed-atom]
  (proxy [Object WritableByteChannel] []
    (isOpen [] (not @closed-atom))
    (close [] (reset! closed-atom true))
    (write [^ByteBuffer bb]
      (let [n (.remaining bb)
            buf (byte-array n)]
        (.get bb buf)
        (.write out buf)
        (int n)))))

(deftest open-csv-writer-and-load-local-file-test
  (testing "open-csv-writer forwards optional client and writes UTF-8 CSV"
    (let [out (ByteArrayOutputStream.)
          closed (atom false)
          calls (atom [])
          c (fake-bq-client)]
      (with-redefs [bq/writer (fn [& args]
                                (swap! calls conj args)
                                (memory-channel out closed))]
        (with-open [w (aux/open-csv-writer c {:dataset "ds" :table "t"} {:job "j1"} {:autodetect true})]
          (.write w "a,b\n1,2\n"))
        (is @closed)
        (is (= c (ffirst @calls)))
        (is (= "a,b\n1,2\n" (.toString out "UTF-8"))))))

  (testing "load-local-file streams binary bytes, closes channel, and forwards client"
    (let [tmp (File/createTempFile "bq-aux-load" ".bin")
          payload (byte-array [1 2 3 4 5])
          out (ByteArrayOutputStream.)
          closed (atom false)
          calls (atom [])
          c (fake-bq-client)]
      (try
        (with-open [os (io/output-stream tmp)]
          (.write os payload))
        (with-redefs [bq/writer  (fn [& args]
                                   (swap! calls conj [:writer args])
                                   (memory-channel out closed))
                      bq/get-job (fn [& args]
                                   (swap! calls conj [:get-job args])
                                   {:jobId {:job "done"}})]
          (is (= {:jobId {:job "done"}}
                 (aux/load-local-file c "ds" "t" tmp {:type "CSV"})))
          (is @closed)
          (is (= (seq payload) (seq (.toByteArray out))))
          (is (= c (first (second (first @calls)))))
          (is (= c (first (second (second @calls))))))
        (finally
          (.delete tmp))))))
