(ns gcp.storage.aux.aux-unit-test
  (:require
    [clojure.data.fressian :as fressian]
    [clojure.test :refer [deftest is testing]]
    [gcp.storage :as storage]
    [gcp.storage.aux :as saux]
    [gcp.storage.aux.fressian :as sf])
  (:import
    (com.google.cloud ReadChannel WriteChannel)
    (com.google.cloud.storage Blob BlobId Storage)
    (com.google.common.hash Hashing)
    (java.io ByteArrayOutputStream)
    (java.nio ByteBuffer)
    (java.util.zip GZIPOutputStream)))

(defn- gzip-bytes
  ^byte/1 [^bytes raw]
  (let [baos (ByteArrayOutputStream.)]
    (with-open [gz (GZIPOutputStream. baos)]
      (.write gz raw))
    (.toByteArray baos)))

(defn- fake-read-channel
  [^bytes data closed-atom]
  (let [bb (ByteBuffer/wrap data)]
    (proxy [Object ReadChannel] []
      (isOpen [] (not @closed-atom))
      (close [] (reset! closed-atom true))
      (read [^ByteBuffer dst]
        (if-not (.hasRemaining bb)
          -1
          (let [n (min (.remaining bb) (.remaining dst))
                buf (byte-array n)]
            (.get bb buf)
            (.put dst buf)
            (int n)))))))

(deftest storage-aux-test
  (let [jsonl-bytes (.getBytes "{\"a\":1}\n{\"b\":2}\n" "UTF-8")
        gz-bytes    (gzip-bytes jsonl-bytes)
        fake-client ::fake-storage]
    (testing "read-gzip-bytes, read-jsonl, and read-gzipped-jsonl forward explicit client"
      (let [calls (atom [])]
        (with-redefs [storage/read-blob (fn [& args]
                                          (swap! calls conj args)
                                          gz-bytes)]
          (is (= "{\"a\":1}\n{\"b\":2}\n"
                 (String. (saux/read-gzip-bytes fake-client "b" "f.gz") "UTF-8")))
          (is (= [{:a 1} {:b 2}] (vec (saux/read-jsonl fake-client "b" "f.jsonl.gz"))))
          (is (= [{:a 1} {:b 2}] (vec (saux/read-gzipped-jsonl fake-client "b" "f.jsonl.gz"))))
          (is (every? #(= fake-client (first %)) @calls))))
      (with-redefs [storage/read-blob (fn [& _] jsonl-bytes)]
        (is (= [{:a 1} {:b 2}] (vec (saux/read-jsonl "b" "f.jsonl"))))))

    (testing "with-jsonl-stream auto-detects plain and gzipped content and closes stream"
      (let [closed-plain (atom false)
            closed-gz    (atom false)]
        (with-redefs [storage/reader (fn [c b f]
                                       (is (= fake-client c))
                                       (if (= f "plain.jsonl")
                                         (fake-read-channel jsonl-bytes closed-plain)
                                         (fake-read-channel gz-bytes closed-gz)))]
          (is (= [{:a 1} {:b 2}]
                 (saux/with-jsonl-stream fake-client "b" "plain.jsonl" vec)))
          (is @closed-plain)
          (is (= [{:a 1} {:b 2}]
                 (saux/with-jsonl-stream fake-client "b" "comp.jsonl.gz" vec)))
          (is @closed-gz))))))

(defn- fake-write-channel
  [^ByteArrayOutputStream out closed-atom max-chunk]
  (proxy [Object WriteChannel] []
    (isOpen [] (not @closed-atom))
    (close [] (reset! closed-atom true))
    (write [^ByteBuffer bb]
      (let [avail (.remaining bb)
            n (if max-chunk (min avail (int max-chunk)) avail)
            buf (byte-array n)]
        (.get bb buf)
        (.write out buf)
        (int n)))
    (setChunkSize [_])
    (capture [] nil)
    (restore [_])))

(deftest fressian-byte-buffer-slicing-and-roundtrip-test
  (testing "write-fressian-blob slices exact remaining bytes with no trailing capacity garbage"
    (let [payload  {:hello "world" :nums [1 2 3]}
          expected (sf/byte-buffer->bytes (fressian/write payload))
          ^ByteBuffer raw-bb (fressian/write payload)
          _        (is (<= (alength expected) (alength (.array raw-bb))))
          written  (atom nil)
          calls    (atom [])
          fake-c   ::fake-client]
      (with-redefs [storage/create-blob (fn [& args]
                                          (swap! calls conj args)
                                          (reset! written (last args))
                                          {:blobId {:bucket "b" :name "obj.fressian"}})
                    storage/read-blob   (fn [& args]
                                          (swap! calls conj args)
                                          @written)]
        (sf/write-fressian-blob fake-c "b" "obj.fressian" payload)
        (is (= (alength expected) (count @written)))
        (is (= payload (sf/read-fressian-blob fake-c "b" "obj.fressian")))
        (is (every? #(= fake-c (first %)) @calls))))))

(deftest fressian-crc32c-zero-padding-test
  (testing "format-crc32c-hex always emits 8-char zero-padded lowercase hex"
    (is (= "00000000" (sf/format-crc32c-hex 0)))
    (is (= "0000abcd" (sf/format-crc32c-hex 0x0000abcd)))
    (is (= "0a1b2c3d" (sf/format-crc32c-hex 0x0a1b2c3d)))
    (is (= "ffffffff" (sf/format-crc32c-hex -1))))

  (testing "write-channel-hashing-proxy handles partial writes and zero-pads leading-zero CRC32C"
    ;; Find a short input whose CRC32C has leading 0 nibble
    (let [target-bytes (first (for [i (range 1000)
                                    :let [bs (.getBytes (str "k-" i) "UTF-8")
                                          h  (.asInt (.hashBytes (Hashing/crc32c) bs))]
                                    :when (zero? (unsigned-bit-shift-right h 28))]
                                bs))
          expected-hex (sf/format-crc32c-hex (.asInt (.hashBytes (Hashing/crc32c) target-bytes)))
          out          (ByteArrayOutputStream.)
          closed?      (atom false)
          ch           (fake-write-channel out closed? 2)
          hasher       (.newHasher (Hashing/crc32c))
          os           (sf/write-channel-hashing-proxy ch hasher)]
      (is (= 8 (count expected-hex)))
      (is (.startsWith expected-hex "0"))
      (.write os target-bytes 0 (alength target-bytes))
      (.close os)
      (is @closed?)
      (is (= (seq target-bytes) (seq (.toByteArray out))))
      (is (= expected-hex (sf/format-crc32c-hex (.asInt (.hash hasher))))))))

(deftest fressian-blob-stream-verify-hash-test
  (let [make-storage (fn []
                       (let [out (ByteArrayOutputStream.)
                             closed? (atom false)
                             ch (fake-write-channel out closed? 3)
                             fake-storage (reify Storage
                                            (writer [_ _ _] ch))]
                         [fake-storage out closed?]))]
    (testing "finish-stream succeeds when padded local CRC32C matches remote"
      (let [expected-bytes (sf/byte-buffer->bytes (fressian/write {:ok true}))
            expected-hex   (sf/format-crc32c-hex (.asInt (.hashBytes (Hashing/crc32c) expected-bytes)))
            [fake-storage _ closed?] (make-storage)
            s (sf/create-fressian-blob-stream fake-storage "b" "o" {:doesNotExist false :disableGzipContent true})]
        (with-redefs-fn {#'sf/get-remote-crc32c (constantly expected-hex)}
          #(do
             (sf/write-object s {:ok true})
             (sf/finish-stream s)))
        (is @closed?)
        (is (= expected-hex (sf/get-hash s)))))

    (testing "finish-stream throws ex-info on CRC32C mismatch"
      (let [[fake-storage _ _] (make-storage)
            s (sf/create-fressian-blob-stream fake-storage "b" "o")]
        (with-redefs-fn {#'sf/get-remote-crc32c (constantly "deadbeef")}
          #(do
             (sf/write-object s {:ok true})
             (is (thrown-with-msg? clojure.lang.ExceptionInfo #"Remote hash does not match"
                                   (sf/finish-stream s)))))))))
