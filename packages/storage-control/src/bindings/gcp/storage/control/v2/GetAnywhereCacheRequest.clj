;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetAnywhereCacheRequest
  {:doc
     "<pre>\nRequest message for GetAnywhereCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetAnywhereCacheRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.GetAnywhereCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798637270579
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270579 :standard 1798637270580 :stress 1798637270581}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.582941826Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetAnywhereCacheRequest
            GetAnywhereCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetAnywhereCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetAnywhereCacheRequest arg :from-edn)
  (let [builder (GetAnywhereCacheRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^GetAnywhereCacheRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/GetAnywhereCacheRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for GetAnywhereCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetAnywhereCacheRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetAnywhereCacheRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name field in the request should be:\n`projects/{project}/buckets/{bucket}/anywhereCaches/{anywhere_cache}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name field in the request should be:\n`projects/{project}/buckets/{bucket}/anywhereCaches/{anywhere_cache}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.GetAnywhereCacheRequest"
                          {:gcp.storage.control.v2/GetAnywhereCacheRequest
                             schema})