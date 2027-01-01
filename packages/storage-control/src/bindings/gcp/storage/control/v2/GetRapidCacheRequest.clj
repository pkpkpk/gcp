;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetRapidCacheRequest
  {:doc
     "<pre>\nRequest message for GetRapidCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetRapidCacheRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.GetRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798637270394
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270394 :standard 1798637270395 :stress 1798637270396}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.398437159Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetRapidCacheRequest
            GetRapidCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetRapidCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetRapidCacheRequest arg :from-edn)
  (let [builder (GetRapidCacheRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^GetRapidCacheRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/GetRapidCacheRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for GetRapidCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetRapidCacheRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetRapidCacheRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name field in the request should be:\n`projects/{project}/buckets/{bucket}/rapidCaches/{rapid_cache}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name field in the request should be:\n`projects/{project}/buckets/{bucket}/rapidCaches/{rapid_cache}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.GetRapidCacheRequest"
                          {:gcp.storage.control.v2/GetRapidCacheRequest schema})