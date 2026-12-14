;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetStorageLayoutRequest
  {:doc
     "<pre>\nRequest message for GetStorageLayout.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetStorageLayoutRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.GetStorageLayoutRequest"
   :gcp.dev/certification
     {:base-seed 1797179992823
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179992823 :standard 1797179992824 :stress 1797179992825}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:39:54.000120480Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetStorageLayoutRequest
            GetStorageLayoutRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetStorageLayoutRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetStorageLayoutRequest arg :from-edn)
  (let [builder (GetStorageLayoutRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :prefix)) (.setPrefix builder (get arg :prefix)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^GetStorageLayoutRequest arg]
  {:post [(global/strict! :gcp.storage.control.v2/GetStorageLayoutRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getPrefix arg)
               (not= ""))
        (assoc :prefix (.getPrefix arg))
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for GetStorageLayout.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetStorageLayoutRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetStorageLayoutRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the StorageLayout resource.\nFormat: `projects/{project}/buckets/{bucket}/storageLayout`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the StorageLayout resource.\nFormat: `projects/{project}/buckets/{bucket}/storageLayout`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:prefix
    {:optional true,
     :getter-doc
       "<pre>\nAn optional prefix used for permission check. It is useful when the caller\nonly has limited permissions under a specific prefix.\n</pre>\n\n<code>string prefix = 2;</code>\n\n@return The prefix.",
     :setter-doc
       "<pre>\nAn optional prefix used for permission check. It is useful when the caller\nonly has limited permissions under a specific prefix.\n</pre>\n\n<code>string prefix = 2;</code>\n\n@param value The prefix to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.GetStorageLayoutRequest"
                          {:gcp.storage.control.v2/GetStorageLayoutRequest
                             schema})