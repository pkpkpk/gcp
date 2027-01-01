;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateRapidCacheRequest
  {:doc
     "<pre>\nRequest message for UpdateRapidCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateRapidCacheRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.UpdateRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798637270268
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270268 :standard 1798637270269 :stress 1798637270270}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.278969934Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.RapidCache :as RapidCache])
  (:import [com.google.protobuf FieldMask]
           [com.google.storage.control.v2 UpdateRapidCacheRequest
            UpdateRapidCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateRapidCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/UpdateRapidCacheRequest arg :from-edn)
  (let [builder (UpdateRapidCacheRequest/newBuilder)]
    (when (some? (get arg :rapidCache))
      (.setRapidCache builder (RapidCache/from-edn (get arg :rapidCache))))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateRapidCacheRequest arg]
  (when arg
    (let [res (cond-> {:rapidCache (RapidCache/to-edn (.getRapidCache arg)),
                       :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask
                                                                arg))}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/UpdateRapidCacheRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for UpdateRapidCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateRapidCacheRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateRapidCacheRequest}
   [:rapidCache
    {:getter-doc
       "<pre>\nRequired. The RapidCache to update.\n</pre>\n\n<code>\n.google.storage.control.v2.RapidCache rapid_cache = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The rapidCache.",
     :setter-doc
       "<pre>\nRequired. The RapidCache to update.\n</pre>\n\n<code>\n.google.storage.control.v2.RapidCache rapid_cache = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.storage.control.v2/RapidCache]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:getter-doc
       "<pre>\nRequired. List of fields to be updated. Mutable fields of RapidCache\ninclude `ttl`, `admission_policy` and `ingest_on_write`.\n\nTo specify ALL fields, specify a single field with the value `*`. Note: We\nrecommend against doing this. If a new field is introduced at a later time,\nan older client updating with the `*` may accidentally reset the new\nfield's value.\n\nNot specifying any fields is an error.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nRequired. List of fields to be updated. Mutable fields of RapidCache\ninclude `ttl`, `admission_policy` and `ingest_on_write`.\n\nTo specify ALL fields, specify a single field with the value `*`. Note: We\nrecommend against doing this. If a new field is introduced at a later time,\nan older client updating with the `*` may accidentally reset the new\nfield's value.\n\nNot specifying any fields is an error.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.storage.control.v2.UpdateRapidCacheRequest"
                          {:gcp.storage.control.v2/UpdateRapidCacheRequest
                             schema})