(ns gcp.storage.aux
  "Convenience helpers for reading gzipped and JSONL objects from Google Cloud Storage."
  (:require
   [clojure.java.io :as io]
   [clojure.string :as string]
   [gcp.storage :as storage]
   [jsonista.core :as j])
  (:import
   (java.io BufferedReader ByteArrayInputStream ByteArrayOutputStream InputStream InputStreamReader PushbackInputStream)
   (java.nio.channels Channels ReadableByteChannel)
   (java.nio.charset StandardCharsets)
   (java.util.zip GZIPInputStream ZipException)))

(defn- read-blob*
  [client bucket file]
  (if (some? client)
    (storage/read-blob client bucket file)
    (storage/read-blob bucket file)))

(defn- reader*
  [client bucket file]
  (if (some? client)
    (storage/reader client bucket file)
    (storage/reader bucket file)))

(defn ^InputStream open-blob-input-stream
  "Returns a streaming java.io.InputStream over a GCS blob via gcp.storage/reader.
   Caller must close the returned stream (e.g. with `with-open`)."
  {:gcp/contract {:arities {2 [:catn [:bucket :gcp.storage/bucket-name] [:file :non-empty-string]]
                            3 [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:file :non-empty-string]]}
                  :returns {:handle true :class 'java.io.InputStream :doc "Streaming InputStream backed by GCS ReadChannel"}}}
  ([bucket file]
   (open-blob-input-stream nil bucket file))
  ([client bucket file]
   (Channels/newInputStream ^ReadableByteChannel (reader* client bucket file))))

(defn- maybe-gzip-stream
  "Peeks the first 2 bytes of `in` for the GZIP magic header (0x1f 0x8b) and wraps
   in GZIPInputStream if compressed, avoiding buffering the entire payload in memory."
  ^InputStream [^InputStream in]
  (let [pb (PushbackInputStream. in 2)
        b1 (.read pb)]
    (if (neg? b1)
      pb
      (let [b2 (.read pb)]
        (when-not (neg? b2) (.unread pb b2))
        (.unread pb b1)
        (if (and (= b1 0x1f) (= b2 0x8b))
          (GZIPInputStream. pb)
          pb)))))

(defn with-jsonl-stream
  "Streams a plain or GZIP-compressed JSONL blob from GCS, passing a lazy sequence
   of parsed EDN values (keyword keys) to `(f records)`. Automatically detects GZIP
   via magic bytes and closes the underlying stream on return."
  {:gcp/contract {:arities {3 [:catn [:bucket :gcp.storage/bucket-name] [:file :non-empty-string] [:f 'ifn?]]
                            4 [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:file :non-empty-string] [:f 'ifn?]]}
                  :returns {:schema :any :doc "Return value of (f records)"}}}
  ([bucket file f]
   (with-jsonl-stream nil bucket file f))
  ([client bucket file f]
   (with-open [raw (open-blob-input-stream client bucket file)
               in  (maybe-gzip-stream raw)
               rdr (BufferedReader. (InputStreamReader. in StandardCharsets/UTF_8))]
     (let [records (->> (line-seq rdr)
                        (remove string/blank?)
                        (map #(j/read-value ^String % j/keyword-keys-object-mapper)))]
       (f records)))))

(defn read-gzip-bytes
  "Reads a GZIP-compressed blob fully into memory and returns the decompressed byte array."
  {:gcp/contract {:arities {2 [:catn [:bucket :gcp.storage/bucket-name] [:file :non-empty-string]]
                            3 [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:file :non-empty-string]]}
                  :returns {:schema :bytes}}}
  ([bucket file]
   (read-gzip-bytes nil bucket file))
  ([client bucket file]
   (let [bytes (read-blob* client bucket file)]
     (with-open [in  (GZIPInputStream. (ByteArrayInputStream. bytes))
                 out (ByteArrayOutputStream.)]
       (io/copy in out)
       (.toByteArray out)))))

(defn read-jsonl
  "Reads a plain or GZIP-compressed JSONL blob into memory and returns a sequence of EDN values.
   For large objects, prefer `with-jsonl-stream`."
  {:gcp/contract {:arities {2 [:catn [:bucket :gcp.storage/bucket-name] [:file :non-empty-string]]
                            3 [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:file :non-empty-string]]}
                  :returns {:collection :sequential :schema :any}}}
  ([bucket file]
   (read-jsonl nil bucket file))
  ([client bucket file]
   (let [blob (read-blob* client bucket file)]
     (try
       (with-open [in  (GZIPInputStream. (ByteArrayInputStream. blob))
                   out (ByteArrayOutputStream.)]
         (io/copy in out)
         (j/read-values (.toByteArray out) j/keyword-keys-object-mapper))
       (catch ZipException _
         (j/read-values blob j/keyword-keys-object-mapper))))))

(defn read-gzipped-jsonl
  "Reads a GZIP-compressed JSONL blob into memory and returns a sequence of EDN values.
   For large objects, prefer `with-jsonl-stream`."
  {:gcp/contract {:arities {2 [:catn [:bucket :gcp.storage/bucket-name] [:file :non-empty-string]]
                            3 [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:file :non-empty-string]]}
                  :returns {:collection :sequential :schema :any}}}
  ([bucket file]
   (read-gzipped-jsonl nil bucket file))
  ([client bucket file]
   (j/read-values (read-gzip-bytes client bucket file) j/keyword-keys-object-mapper)))
