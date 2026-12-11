;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.Compression
  {:doc
     "<pre>\nConfiguration for compressing/decompressing message data using a\nuser-specified compression algorithm.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.Compression}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.pubsub.v1.Compression"
   :gcp.dev/certification
     {:base-seed 1797003896549
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003896549 :standard 1797003896550 :stress 1797003896551}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:44:57.498142439Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 Compression Compression$Builder
            Compression$CompressionAlgorithm Compression$CompressionMode]))

(declare from-edn
         to-edn
         CompressionAlgorithm-from-edn
         CompressionAlgorithm-to-edn
         CompressionMode-from-edn
         CompressionMode-to-edn)

(def CompressionAlgorithm-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe compression algorithm to use.\n</pre>\n\nProtobuf enum {@code google.pubsub.v1.Compression.CompressionAlgorithm}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/Compression.CompressionAlgorithm}
   "COMPRESSION_ALGORITHM_UNSPECIFIED" "ZLIB" "ZSTD"])

(def CompressionMode-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe mode of the compression SMT.\n</pre>\n\nProtobuf enum {@code google.pubsub.v1.Compression.CompressionMode}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/Compression.CompressionMode}
   "COMPRESSION_MODE_UNSPECIFIED" "COMPRESS" "DECOMPRESS"])

(defn ^Compression from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/Compression arg :from-edn)
  (let [builder (Compression/newBuilder)]
    (when (some? (get arg :compressionAlgorithm))
      (.setCompressionAlgorithm builder
                                (Compression$CompressionAlgorithm/valueOf
                                  (get arg :compressionAlgorithm))))
    (when (some? (get arg :compressionMode))
      (.setCompressionMode builder
                           (Compression$CompressionMode/valueOf
                             (get arg :compressionMode))))
    (.build builder)))

(defn to-edn
  [^Compression arg]
  {:post [(global/strict! :gcp.pubsub.v1/Compression % :to-edn)]}
  (when arg
    (cond-> {:compressionAlgorithm (.name (.getCompressionAlgorithm arg)),
             :compressionMode (.name (.getCompressionMode arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nConfiguration for compressing/decompressing message data using a\nuser-specified compression algorithm.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.Compression}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/Compression}
   [:compressionAlgorithm
    {:getter-doc
       "<pre>\nRequired. Specifies the compression algorithm to use.\n</pre>\n\n<code>\n.google.pubsub.v1.Compression.CompressionAlgorithm compression_algorithm = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The compressionAlgorithm.",
     :setter-doc
       "<pre>\nRequired. Specifies the compression algorithm to use.\n</pre>\n\n<code>\n.google.pubsub.v1.Compression.CompressionAlgorithm compression_algorithm = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@param value The compressionAlgorithm to set.\n@return This builder for chaining."}
    [:enum {:closed true} "COMPRESSION_ALGORITHM_UNSPECIFIED" "ZLIB" "ZSTD"]]
   [:compressionMode
    {:getter-doc
       "<pre>\nRequired. Specifies whether to compress or decompress the message.\n</pre>\n\n<code>\n.google.pubsub.v1.Compression.CompressionMode compression_mode = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The compressionMode.",
     :setter-doc
       "<pre>\nRequired. Specifies whether to compress or decompress the message.\n</pre>\n\n<code>\n.google.pubsub.v1.Compression.CompressionMode compression_mode = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@param value The compressionMode to set.\n@return This builder for chaining."}
    [:enum {:closed true} "COMPRESSION_MODE_UNSPECIFIED" "COMPRESS"
     "DECOMPRESS"]]])

(global/include-registry!
  "gcp.pubsub.v1.Compression"
  {:gcp.pubsub.v1/Compression schema,
   :gcp.pubsub.v1/Compression.CompressionAlgorithm CompressionAlgorithm-schema,
   :gcp.pubsub.v1/Compression.CompressionMode CompressionMode-schema})