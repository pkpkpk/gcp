(ns gcp.storage.tests.arity-fuzz
  (:require
   [clojure.test :refer [deftest is testing]]
   [clojure.test.check :as tc]
   [clojure.test.check.generators :as gen]
   [clojure.test.check.properties :as prop]
   [clojure.walk :as walk]
   [gcp.dev.toolchain.fuzz.generators :as fg]
   [gcp.dwim :as dwim]
   [gcp.gen]
   [gcp.global :as g]
   [gcp.storage.core :as gsc]
   [malli.core :as m])
  (:import
   (com.google.cloud.storage StorageOptions)
   (java.io ByteArrayInputStream ByteArrayOutputStream)
   (java.net URL)
   (java.nio.file Paths)
   (java.util.concurrent TimeUnit)))

(defonce storage-instance (delay (.getService (StorageOptions/getUnauthenticatedInstance))))

(def registry
  {:gcp.storage/client
   (fg/with-gen
     (get gsc/registry :gcp.storage/client)
     (gen/elements [@storage-instance
                    nil
                    {:projectId "foo"}]))

   :gcp.storage/bucket-name
   (fg/with-gen
     (get gsc/registry :gcp.storage/bucket-name)
     (gen/fmap #(str "bucket-" %) gen/string-alphanumeric))

   :gcp.storage/blob-content
   (fg/with-gen
     (get gsc/registry :gcp.storage/blob-content)
     (gen/one-of [(gen/return (.getBytes "hello"))
                  (gen/fmap #(ByteArrayInputStream. (.getBytes ^String %)) gen/string-ascii)
                  (gen/return (Paths/get "/tmp/fuzz-blob" (into-array String [])))]))

   :gcp.storage/blob-stream-source
   (fg/with-gen
     (get gsc/registry :gcp.storage/blob-stream-source)
     (gen/one-of [(gen/fmap #(ByteArrayInputStream. (.getBytes ^String %)) gen/string-ascii)
                  (gen/return (Paths/get "/tmp/fuzz-blob" (into-array String [])))]))

   :gcp.storage/blob-destination
   (fg/with-gen
     (get gsc/registry :gcp.storage/blob-destination)
     (gen/one-of [(gen/return (Paths/get "/tmp/fuzz-out" (into-array String [])))
                  (gen/fmap (fn [_] (ByteArrayOutputStream.)) (gen/return nil))]))

   :gcp.storage/signed-url
   (fg/with-gen
     (get gsc/registry :gcp.storage/signed-url)
     (gen/elements [(URL. "https://example.com/signed")
                    "https://example.com/signed"]))

   :gcp.storage/time-unit
   (fg/with-gen
     (get gsc/registry :gcp.storage/time-unit)
     (gen/elements (vec (TimeUnit/values))))

   :gcp.storage/appendable-upload-config
   (fg/with-gen
     (get gsc/registry :gcp.storage/appendable-upload-config)
     (gen/return {}))

   :gcp.storage/compose-request
   (fg/with-gen
     (get gsc/registry :gcp.storage/compose-request)
     (gen/return {:sourceBlobs ["a" {:name "b" :generation 42}]
                  :target      {:blobId {:bucket "b" :name "out"}}}))

   :gcp.storage/copy-request
   (fg/with-gen
     (get gsc/registry :gcp.storage/copy-request)
     (gen/return {:source {:bucket "b" :name "src"}
                  :target {:bucket "b" :name "dst"}}))

   :gcp.storage/Storage.BlobGetOption
   (fg/with-gen
     (g/get-schema :gcp.storage/Storage.BlobGetOption)
     (gen/elements [{:userProject "p"} {:fields ["NAME"]} {}]))

   :gcp.storage/Storage.BlobSourceOption
   (fg/with-gen
     (g/get-schema :gcp.storage/Storage.BlobSourceOption)
     (gen/elements [{:userProject "p"} {:generationMatch true} {}]))

   :gcp.storage/Storage.BlobTargetOption
   (fg/with-gen
     (g/get-schema :gcp.storage/Storage.BlobTargetOption)
     (gen/elements [{:doesNotExist true} {:predefinedAcl "PRIVATE"} {}]))

   :gcp.storage/Storage.BlobWriteOption
   (fg/with-gen
     (g/get-schema :gcp.storage/Storage.BlobWriteOption)
     (gen/elements [{:doesNotExist true} {:predefinedAcl "PRIVATE"} {}]))

   :gcp.storage/Storage.MoveBlobRequest
   (fg/with-gen
     (g/get-schema :gcp.storage/Storage.MoveBlobRequest)
     (gen/return {:source {:bucket "b" :name "src"}
                  :target {:bucket "b" :name "dst"}}))

   :gcp.storage/PostPolicyV4.PostFieldsV4
   (fg/with-gen
     (g/get-schema :gcp.storage/PostPolicyV4.PostFieldsV4)
     (gen/elements [{:acl "public-read"} {:fieldsMap {:key "uploads/"}}]))

   :gcp.storage/PostPolicyV4.PostConditionsV4
   (fg/with-gen
     (g/get-schema :gcp.storage/PostPolicyV4.PostConditionsV4)
     (gen/elements [{:conditions [{:type "MATCHES" :field "acl" :value "public-read"}]}]))

   :gcp.storage/Storage.SignUrlOption
   (fg/with-gen
     (g/get-schema :gcp.storage/Storage.SignUrlOption)
     (gen/elements [{:httpMethod "GET"} {}]))

   :gcp.storage/BlobSignUrl
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.storage/BlobSignUrl]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobInfo :gcp.storage/BlobInfo]
    [:duration :int]
    [:unit :gcp.storage/time-unit]
    [:opts {:optional true} :gcp.storage/Storage.SignUrlOption]]})

(defn- patch-time-unit
  [raw-schema]
  (walk/postwalk (fn [x]
                   (if (and (vector? x)
                            (= :unit (first x))
                            (not= :gcp.storage/time-unit (second x)))
                     [:unit :gcp.storage/time-unit]
                     x))
                 raw-schema))

(defn generator
  [schema]
  (binding [g/*registry* (fg/test-registry registry)]
    (let [schema (g/schema (patch-time-unit schema))]
      (gcp.gen/generator schema {:gen/elements 3}))))

(defn- normalize-property
  [op f raw-schema]
  (binding [g/*registry* (fg/test-registry registry)]
    (let [arity-schema (g/schema (patch-time-unit raw-schema))]
      (prop/for-all [argv (gcp.gen/generator arity-schema {:gen/elements 3})]
        (let [normalized (try
                           (f (vec argv))
                           (catch Exception e
                             (throw (ex-info "error normalizing generated argv"
                                             {:arity                 (count argv)
                                              :argv                  (vec argv)
                                              :raw-arity-schema      raw-schema
                                              :compiled-arity-schema arity-schema}
                                             e))))]
          (and
            (= op (:op normalized))
            (g/valid? op normalized)))))))

(def ^:dynamic *trials*
  "Number of test.check trials per arity (lightweight default for unit runs)."
  20)

(def ^:dynamic *seed*
  "Optional deterministic seed for test.check runs."
  nil)

(defn do-proptest
  [{:keys [op arities f]}]
  (testing op
    (loop [ks (sort (keys arities))]
      (if-let [k (first ks)]
        (when (testing (str op " arity " k)
                (let [raw-schema (get arities k)
                      prop       (normalize-property op f raw-schema)
                      result     (if *seed*
                                   (tc/quick-check *trials* prop :seed *seed*)
                                   (tc/quick-check *trials* prop))]
                  (is (:pass? result) (pr-str result))))
          (recur (rest ks)))
        true))))

(deftest proptest
  (let [commands (dwim/discover-commands 'gcp.storage.core)]
    (loop [fixtures (map (fn [[_ {:keys [cmd impl arities]}]]
                           {:op      cmd
                            :f       (resolve impl)
                            :arities arities})
                         commands)]
      (when-let [fixture (first fixtures)]
        (when (do-proptest fixture)
          (recur (rest fixtures)))))))

(defn run-arity-fuzz!
  "Runs configurable arity-fuzz certification over gcp.storage.core commands.
   Defaults to deep certification (100 trials, deterministic seed 1337)."
  [& [{:keys [trials seed] :or {trials 100 seed 1337}}]]
  (binding [*trials* trials
            *seed*   seed]
    (let [res (atom {:test 0 :pass 0 :fail 0 :error 0 :type :summary})]
      (binding [clojure.test/*report-counters* (ref clojure.test/*initial-report-counters*)]
        (clojure.test/test-vars [#'proptest])
        (reset! res (assoc @clojure.test/*report-counters*
                           :type :summary
                           :trials trials
                           :seed seed)))
      @res)))
