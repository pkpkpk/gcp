;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetRapidCacheRequest
  {:doc
     "<pre>\nRequest message for GetRapidCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetRapidCacheRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.GetRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1797179991279
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179991279 :standard 1797179991280 :stress 1797179991281}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:39:52.446730203Z"}}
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
  {:post
     [(global/strict! :gcp.storage.control.v2/GetRapidCacheRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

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