;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.SecretPayload
  {:doc
     "<pre>\nA secret payload resource in the Secret Manager API. This contains the\nsensitive secret payload that is associated with a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.SecretPayload}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.SecretPayload"
   :gcp.dev/certification
     {:base-seed 1798637266275
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266275 :standard 1798637266276 :stress 1798637266277}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.290891014Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 SecretPayload
            SecretPayload$Builder]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^SecretPayload from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/SecretPayload arg :from-edn)
  (let [builder (SecretPayload/newBuilder)]
    (when (some? (get arg :data))
      (.setData builder (protobuf/ByteString-from-edn (get arg :data))))
    (when (some? (get arg :dataCrc32C))
      (.setDataCrc32C builder (long (get arg :dataCrc32C))))
    (.build builder)))

(defn to-edn
  [^SecretPayload arg]
  (when arg
    (let [res (cond-> {}
                (.getData arg) (assoc :data
                                 (protobuf/ByteString-to-edn (.getData arg)))
                (.hasDataCrc32C arg) (assoc :dataCrc32C (.getDataCrc32C arg)))]
      (global/strict! :gcp.secretmanager.v1/SecretPayload res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA secret payload resource in the Secret Manager API. This contains the\nsensitive secret payload that is associated with a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.SecretPayload}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/SecretPayload}
   [:data
    {:optional true,
     :getter-doc
       "<pre>\nThe secret data. Must be no larger than 64KiB.\n</pre>\n\n<code>bytes data = 1;</code>\n\n@return The data.",
     :setter-doc
       "<pre>\nThe secret data. Must be no larger than 64KiB.\n</pre>\n\n<code>bytes data = 1;</code>\n\n@param value The data to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:dataCrc32C
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If specified,\n[SecretManagerService][google.cloud.secretmanager.v1.SecretManagerService]\nwill verify the integrity of the received\n[data][google.cloud.secretmanager.v1.SecretPayload.data] on\n[SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion]\ncalls using the crc32c checksum and store it to include in future\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion]\nresponses. If a checksum is not provided in the\n[SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion]\nrequest, the\n[SecretManagerService][google.cloud.secretmanager.v1.SecretManagerService]\nwill generate and store one for you.\n\nThe CRC32C value is encoded as a Int64 for compatibility, and can be\nsafely downconverted to uint32 in languages that support this type.\nhttps://cloud.google.com/apis/design/design_patterns#integer_types\n</pre>\n\n<code>optional int64 data_crc32c = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The dataCrc32c.",
     :setter-doc
       "<pre>\nOptional. If specified,\n[SecretManagerService][google.cloud.secretmanager.v1.SecretManagerService]\nwill verify the integrity of the received\n[data][google.cloud.secretmanager.v1.SecretPayload.data] on\n[SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion]\ncalls using the crc32c checksum and store it to include in future\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion]\nresponses. If a checksum is not provided in the\n[SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion]\nrequest, the\n[SecretManagerService][google.cloud.secretmanager.v1.SecretManagerService]\nwill generate and store one for you.\n\nThe CRC32C value is encoded as a Int64 for compatibility, and can be\nsafely downconverted to uint32 in languages that support this type.\nhttps://cloud.google.com/apis/design/design_patterns#integer_types\n</pre>\n\n<code>optional int64 data_crc32c = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The dataCrc32c to set.\n@return This builder for chaining."}
    :i64]])

(global/include-registry! "gcp.secretmanager.v1.SecretPayload"
                          {:gcp.secretmanager.v1/SecretPayload schema})