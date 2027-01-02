;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateAnywhereCacheRequest
  {:doc
     "Request message for UpdateAnywhereCache.\n\nProtobuf type `google.storage.control.v2.UpdateAnywhereCacheRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.UpdateAnywhereCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798842902335
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902335 :standard 1798842902336 :stress 1798842902337}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.346775068Z"}}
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
      "Request message for UpdateAnywhereCache.\n\nProtobuf type `google.storage.control.v2.UpdateAnywhereCacheRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateAnywhereCacheRequest}
   [:anywhereCache
    {:doc
       "Required. The Anywhere Cache instance to be updated.\n\n`.google.storage.control.v2.AnywhereCache anywhere_cache = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.storage.control.v2/AnywhereCache]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n\n`string request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:doc
       "Required. List of fields to be updated. Mutable fields of AnywhereCache\ninclude `ttl` and `admission_policy`.\n\nTo specify ALL fields, specify a single field with the value `*`. Note: We\nrecommend against doing this. If a new field is introduced at a later time,\nan older client updating with the `*` may accidentally reset the new\nfield's value.\n\nNot specifying any fields is an error.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.storage.control.v2.UpdateAnywhereCacheRequest"
                          {:gcp.storage.control.v2/UpdateAnywhereCacheRequest
                             schema})