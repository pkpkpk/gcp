;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CreateAnywhereCacheRequest
  {:doc
     "Request message for CreateAnywhereCache.\n\nProtobuf type `google.storage.control.v2.CreateAnywhereCacheRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.CreateAnywhereCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798842901318
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901318 :standard 1798842901319 :stress 1798842901320}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.330533236Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.AnywhereCache :as AnywhereCache])
  (:import [com.google.storage.control.v2 CreateAnywhereCacheRequest
            CreateAnywhereCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateAnywhereCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/CreateAnywhereCacheRequest
                  arg
                  :from-edn)
  (let [builder (CreateAnywhereCacheRequest/newBuilder)]
    (when (some? (get arg :anywhereCache))
      (.setAnywhereCache builder
                         (AnywhereCache/from-edn (get arg :anywhereCache))))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^CreateAnywhereCacheRequest arg]
  (when arg
    (let [res (cond-> {:anywhereCache (AnywhereCache/to-edn (.getAnywhereCache
                                                              arg)),
                       :parent (.getParent arg)}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/CreateAnywhereCacheRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for CreateAnywhereCache.\n\nProtobuf type `google.storage.control.v2.CreateAnywhereCacheRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/CreateAnywhereCacheRequest}
   [:anywhereCache
    {:doc
       "Required. Properties of the Anywhere Cache instance being created.\nThe parent bucket name is specified in the `parent` field. Server uses the\ndefault value of `ttl` or `admission_policy` if not specified in\nrequest.\n\n`.google.storage.control.v2.AnywhereCache anywhere_cache = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.storage.control.v2/AnywhereCache]
   [:parent
    {:doc
       "Required. The bucket to which this cache belongs.\nFormat: `projects/{project}/buckets/{bucket}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n\n`string request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.CreateAnywhereCacheRequest"
                          {:gcp.storage.control.v2/CreateAnywhereCacheRequest
                             schema})