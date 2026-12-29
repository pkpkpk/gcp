(ns gcp.storage.aux.fressian
  "Streaming and one-shot Fressian read/write helpers for Google Cloud Storage with CRC32C verification."
  (:require
   [clojure.data.fressian :as fressian]
   [gcp.global :as g]
   [gcp.storage :as storage])
  (:import
   (com.google.cloud WriteChannel)
   (com.google.cloud.storage Blob BlobId BlobInfo Storage Storage$BlobWriteOption)
   (com.google.common.hash Hasher Hashing)
   (java.io Closeable OutputStream)
   (java.nio ByteBuffer)
   (org.fressian FressianWriter)))

; https://cloud.google.com/java/docs/reference/google-cloud-storage/latest/com.google.cloud.storage.BlobWriteSession

; https://github.com/clojure/data.fressian/blob/master/src/main/clojure/clojure/data/fressian.clj

(def write-options-schema
  [:map {:closed true
         :gcp/key :gcp.storage.aux.fressian/write-options
         :doc "Options for gcp.storage.aux.fressian/create-write-channel."}
   [:doesNotExist {:optional true} :boolean]
   [:disableGzipContent {:optional true} :boolean]
   [:contentType {:optional true} :non-empty-string]])

(g/include-registry! "gcp.storage.aux.fressian"
                      {:gcp.storage.aux.fressian/write-options write-options-schema})

(defn- write-fully!
  [^WriteChannel ch ^ByteBuffer bb]
  (while (.hasRemaining bb)
    (.write ch bb)))

(defn- build-write-options
  [{:keys [doesNotExist disableGzipContent]
    :or   {doesNotExist true disableGzipContent true}}]
  (cond-> []
    doesNotExist       (conj (Storage$BlobWriteOption/doesNotExist))
    disableGzipContent (conj (Storage$BlobWriteOption/disableGzipContent))))

(defn ^WriteChannel create-write-channel
  "Creates a blob and returns a channel for writing its content.
   By default any MD5 and CRC32C values in the given blobInfo are ignored unless requested via the
   BlobWriteOption.md5Match and BlobWriteOption.crc32cMatch options.
   Defaults `opts` to {:doesNotExist true :disableGzipContent true}."
  ;; https://cloud.google.com/java/docs/reference/google-cloud-core/latest/com.google.cloud.WriteChannel
  ;; https://cloud.google.com/java/docs/reference/google-cloud-storage/latest/com.google.cloud.storage.Storage.BlobWriteOption
  {:gcp/contract {:arities {2 [:catn [:bucket-name :gcp.storage/bucket-name] [:object-name :non-empty-string]]
                            3 [:catn [:client :gcp.storage/client] [:bucket-name :gcp.storage/bucket-name] [:object-name :non-empty-string]]
                            4 [:catn [:client :gcp.storage/client] [:bucket-name :gcp.storage/bucket-name] [:object-name :non-empty-string] [:opts [:maybe :gcp.storage.aux.fressian/write-options]]]}
                  :returns {:handle true :class 'com.google.cloud.WriteChannel :doc "Writable channel for streaming blob bytes"}}}
  ([bucket-name object-name]
   (create-write-channel nil bucket-name object-name nil))
  ([client bucket-name object-name]
   (create-write-channel client bucket-name object-name nil))
  ([client bucket-name object-name opts]
   (when (some? opts)
     (g/strict! :gcp.storage.aux.fressian/write-options opts))
   (let [^Storage storage-client (or client (storage/client))
         blob-id        (BlobId/of bucket-name object-name)
         blob-info      (cond-> (BlobInfo/newBuilder blob-id)
                          (:contentType opts) (.setContentType ^String (:contentType opts))
                          true                (.build))
         write-opts     (build-write-options opts)]
     (.writer storage-client blob-info (into-array Storage$BlobWriteOption write-opts)))))

(defn write-channel-hashing-proxy
  "Wraps a WriteChannel in an OutputStream that updates `crc32c-hasher` and loops
   until all bytes in each ByteBuffer are written."
  [^WriteChannel write-channel
   ^Hasher crc32c-hasher]
  (proxy [OutputStream] []
    (write
      ([b]
       (if (number? b)
         (let [byte (byte (if (< b 128) b (- b 256)))]
           (.putByte crc32c-hasher byte)
           (write-fully! write-channel (ByteBuffer/wrap (byte-array [byte]))))
         (do
           #_(assert (instance? (Class/forName "[B") b))
           (.putBytes crc32c-hasher ^bytes b)
           (write-fully! write-channel (ByteBuffer/wrap ^bytes b)))))
      ([b off len]
       (let [bb (ByteBuffer/wrap ^bytes b (int off) (int len))]
         (.putBytes crc32c-hasher ^bytes b (int off) (int len))
         (write-fully! write-channel bb))))
    (close []
      (.close write-channel))))

(defn- get-remote-crc32c
  [^Storage client bucket-name object-name]
  (let [^Blob blob (.get client (BlobId/of bucket-name object-name))]
    (when blob
      (.getCrc32cToHexString blob))))

(defprotocol IFressianBlobStream
  (write-object [this object])
  (begin-open-list [this])
  (begin-closed-list [this])
  (end-list [this])
  (get-hash [this])
  (write-footer [this])
  (finish-stream [this]))

(defn format-crc32c-hex
  "Formats an int CRC32C digest as an 8-character zero-padded lowercase hex string,
   matching GCS BlobInfo.getCrc32cToHexString()."
  [^long digest]
  (format "%08x" (unchecked-int digest)))

(defrecord FressianBlobStream
  [client
   bucket-name
   blob-name
   ^WriteChannel blob-write-channel
   ^FressianWriter fressian-writer
   ^Hasher crc32c-hasher]
  IFressianBlobStream
  (get-hash [_]
    (format-crc32c-hex (.asInt (.hash crc32c-hasher))))
  (write-object [_ object]
    (fressian/write-object fressian-writer object))
  (begin-open-list [_]
    (fressian/begin-open-list fressian-writer))
  (begin-closed-list [_]
    (fressian/begin-closed-list fressian-writer))
  (end-list [_]
    (fressian/end-list fressian-writer))
  (write-footer [_]
    (fressian/write-footer fressian-writer))
  (finish-stream [this]
    (.close this)
    (let [local-hash (get-hash this)]
      (if-let [remote-hash (get-remote-crc32c client bucket-name blob-name)]
        (when (not= local-hash remote-hash)
          (let [msg (str "Remote hash does not match for " bucket-name "/" blob-name
                         " (local=" local-hash ", remote=" remote-hash ") try again!")]
            (throw (ex-info msg {:bucket bucket-name
                                 :blob   blob-name
                                 :local  local-hash
                                 :remote remote-hash}))))
        (let [msg (str "Could not find blob to retrieve remote hash from: " bucket-name "/" blob-name)]
          (throw (ex-info msg {:bucket bucket-name
                               :blob   blob-name}))))))
  Closeable
  (close [_]
    (.close fressian-writer)
    (.close blob-write-channel)))

(defn create-fressian-blob-stream
  "Given (bucket, blob) and optional client/opts, returns a gcp.storage.aux.fressian/IFressianBlobStream."
  {:gcp/contract {:arities {2 [:catn [:bucket-name :gcp.storage/bucket-name] [:blob-name :non-empty-string]]
                            3 [:catn [:client :gcp.storage/client] [:bucket-name :gcp.storage/bucket-name] [:blob-name :non-empty-string]]
                            4 [:catn [:client :gcp.storage/client] [:bucket-name :gcp.storage/bucket-name] [:blob-name :non-empty-string] [:opts [:maybe :gcp.storage.aux.fressian/write-options]]]}
                  :returns {:handle true :class 'gcp.storage.aux.fressian.FressianBlobStream :doc "IFressianBlobStream with CRC32C verification"}}}
  ([bucket-name blob-name]
   (create-fressian-blob-stream nil bucket-name blob-name nil))
  ([client bucket-name blob-name]
   (create-fressian-blob-stream client bucket-name blob-name nil))
  ([client bucket-name blob-name opts]
   (let [storage-client  (or client (storage/client))
         write-channel   (create-write-channel storage-client bucket-name blob-name opts)
         hasher          (.newHasher (Hashing/crc32c))
         hashing-proxy   (write-channel-hashing-proxy write-channel hasher)
         fressian-writer (fressian/create-writer hashing-proxy)]
     (->FressianBlobStream storage-client
                           bucket-name
                           blob-name
                           write-channel
                           fressian-writer
                           hasher))))

(defn ^byte/1 byte-buffer->bytes
  "Copies the remaining bytes from `bb` into a tightly sized byte array (no trailing buffer capacity)."
  [^ByteBuffer bb]
  (let [dup   (.duplicate bb)
        bytes (byte-array (.remaining dup))]
    (.get dup bytes)
    bytes))

(defn write-fressian-blob
  "Serializes `object` to Fressian (sliced to exact remaining bytes) and uploads it as a GCS blob."
  {:gcp/contract {:arities {3 [:catn [:bucket-name :gcp.storage/bucket-name] [:blob-name :non-empty-string] [:object :any]]
                            4 [:catn [:client :gcp.storage/client] [:bucket-name :gcp.storage/bucket-name] [:blob-name :non-empty-string] [:object :any]]}
                  :returns {:schema :gcp.storage/BlobInfo}}}
  ([bucket-name blob-name object]
   (write-fressian-blob nil bucket-name blob-name object))
  ([client bucket-name blob-name object]
   (let [bytes  (byte-buffer->bytes (fressian/write object))
         blobId {:bucket bucket-name :name blob-name}]
     (if (some? client)
       (storage/create-blob client {:blobId blobId} bytes)
       (storage/create-blob {:blobId blobId} bytes)))))

(defn read-fressian-blob
  "Reads a GCS blob and deserializes its Fressian payload."
  {:gcp/contract {:arities {2 [:catn [:bucket-name :gcp.storage/bucket-name] [:blob-name :non-empty-string]]
                            3 [:catn [:client :gcp.storage/client] [:bucket-name :gcp.storage/bucket-name] [:blob-name :non-empty-string]]}
                  :returns {:schema :any}}}
  ([bucket-name blob-name]
   (read-fressian-blob nil bucket-name blob-name))
  ([client bucket-name blob-name]
   (let [bytes (if (some? client)
                 (storage/read-blob client bucket-name blob-name)
                 (storage/read-blob bucket-name blob-name))]
     (fressian/read bytes))))
