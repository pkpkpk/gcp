;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateRapidCacheRequest
  {:doc
     "Request message for UpdateRapidCache.\n\nProtobuf type `google.storage.control.v2.UpdateRapidCacheRequest`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.UpdateRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798842901462
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901462 :standard 1798842901463 :stress 1798842901464}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.477808856Z"}}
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
      "Request message for UpdateRapidCache.\n\nProtobuf type `google.storage.control.v2.UpdateRapidCacheRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateRapidCacheRequest}
   [:rapidCache
    {:doc
       "Required. The RapidCache to update.\n\n`.google.storage.control.v2.RapidCache rapid_cache = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.storage.control.v2/RapidCache]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n\n`string request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:doc
       "Required. List of fields to be updated. Mutable fields of RapidCache\ninclude `ttl`, `admission_policy` and `ingest_on_write`.\n\nTo specify ALL fields, specify a single field with the value `*`. Note: We\nrecommend against doing this. If a new field is introduced at a later time,\nan older client updating with the `*` may accidentally reset the new\nfield's value.\n\nNot specifying any fields is an error.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.storage.control.v2.UpdateRapidCacheRequest"
                          {:gcp.storage.control.v2/UpdateRapidCacheRequest
                             schema})