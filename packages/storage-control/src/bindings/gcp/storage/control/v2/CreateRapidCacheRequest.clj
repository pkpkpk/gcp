;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CreateRapidCacheRequest
  {:doc
     "<pre>\nRequest message for CreateRapidCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CreateRapidCacheRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.CreateRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798637270456
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270456 :standard 1798637270457 :stress 1798637270458}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.465940429Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :rapidCache (RapidCache/to-edn (.getRapidCache arg))}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/CreateRapidCacheRequest
                      res
                      :to-edn)
      res)))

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