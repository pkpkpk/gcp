;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateAnywhereCacheRequest
  {:doc
     "<pre>\nRequest message for UpdateAnywhereCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateAnywhereCacheRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.UpdateAnywhereCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798637270935
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270935 :standard 1798637270936 :stress 1798637270937}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.946963215Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.AnywhereCache :as AnywhereCache])
  (:import [com.google.protobuf FieldMask]
           [com.google.storage.control.v2 UpdateAnywhereCacheRequest
            UpdateAnywhereCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateAnywhereCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/UpdateAnywhereCacheRequest
                  arg
                  :from-edn)
  (let [builder (UpdateAnywhereCacheRequest/newBuilder)]
    (when (some? (get arg :anywhereCache))
      (.setAnywhereCache builder
                         (AnywhereCache/from-edn (get arg :anywhereCache))))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateAnywhereCacheRequest arg]
  (when arg
    (let [res (cond-> {:anywhereCache (AnywhereCache/to-edn (.getAnywhereCache
                                                              arg)),
                       :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask
                                                                arg))}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/UpdateAnywhereCacheRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for UpdateAnywhereCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateAnywhereCacheRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateAnywhereCacheRequest}
   [:anywhereCache
    {:getter-doc
       "<pre>\nRequired. The Anywhere Cache instance to be updated.\n</pre>\n\n<code>\n.google.storage.control.v2.AnywhereCache anywhere_cache = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The anywhereCache.",
     :setter-doc
       "<pre>\nRequired. The Anywhere Cache instance to be updated.\n</pre>\n\n<code>\n.google.storage.control.v2.AnywhereCache anywhere_cache = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.storage.control.v2/AnywhereCache]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:getter-doc
       "<pre>\nRequired. List of fields to be updated. Mutable fields of AnywhereCache\ninclude `ttl` and `admission_policy`.\n\nTo specify ALL fields, specify a single field with the value `*`. Note: We\nrecommend against doing this. If a new field is introduced at a later time,\nan older client updating with the `*` may accidentally reset the new\nfield's value.\n\nNot specifying any fields is an error.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nRequired. List of fields to be updated. Mutable fields of AnywhereCache\ninclude `ttl` and `admission_policy`.\n\nTo specify ALL fields, specify a single field with the value `*`. Note: We\nrecommend against doing this. If a new field is introduced at a later time,\nan older client updating with the `*` may accidentally reset the new\nfield's value.\n\nNot specifying any fields is an error.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.storage.control.v2.UpdateAnywhereCacheRequest"
                          {:gcp.storage.control.v2/UpdateAnywhereCacheRequest
                             schema})