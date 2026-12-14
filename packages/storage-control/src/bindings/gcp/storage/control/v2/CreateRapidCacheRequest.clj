;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CreateRapidCacheRequest
  {:doc
     "<pre>\nRequest message for CreateRapidCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CreateRapidCacheRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.CreateRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1797179970955
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179970955 :standard 1797179970956 :stress 1797179970957}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:39:32.122689222Z"}}
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.RapidCache :as RapidCache])
  (:import [com.google.storage.control.v2 CreateRapidCacheRequest
            CreateRapidCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateRapidCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/CreateRapidCacheRequest arg :from-edn)
  (let [builder (CreateRapidCacheRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :rapidCache))
      (.setRapidCache builder (RapidCache/from-edn (get arg :rapidCache))))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^CreateRapidCacheRequest arg]
  {:post [(global/strict! :gcp.storage.control.v2/CreateRapidCacheRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg),
             :rapidCache (RapidCache/to-edn (.getRapidCache arg))}
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for CreateRapidCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CreateRapidCacheRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/CreateRapidCacheRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The bucket to which this cache belongs.\nFormat: `projects/{project}/buckets/{bucket}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The bucket to which this cache belongs.\nFormat: `projects/{project}/buckets/{bucket}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:rapidCache
    {:getter-doc
       "<pre>\nRequired. The RapidCache to create. Default values for ingest_on_write, ttl\nand admission_policy will be applied if not specified in the request.\n</pre>\n\n<code>\n.google.storage.control.v2.RapidCache rapid_cache = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The rapidCache.",
     :setter-doc
       "<pre>\nRequired. The RapidCache to create. Default values for ingest_on_write, ttl\nand admission_policy will be applied if not specified in the request.\n</pre>\n\n<code>\n.google.storage.control.v2.RapidCache rapid_cache = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.storage.control.v2/RapidCache]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.CreateRapidCacheRequest"
                          {:gcp.storage.control.v2/CreateRapidCacheRequest
                             schema})