;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CreateRapidCacheRequest
  {:doc
     "Request message for CreateRapidCache.\n\nProtobuf type `google.storage.control.v2.CreateRapidCacheRequest`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.CreateRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798842901711
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901711 :standard 1798842901712 :stress 1798842901713}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.720790635Z"}}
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
      "Request message for CreateRapidCache.\n\nProtobuf type `google.storage.control.v2.CreateRapidCacheRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/CreateRapidCacheRequest}
   [:parent
    {:doc
       "Required. The bucket to which this cache belongs.\nFormat: `projects/{project}/buckets/{bucket}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:rapidCache
    {:doc
       "Required. The RapidCache to create. Default values for ingest_on_write, ttl\nand admission_policy will be applied if not specified in the request.\n\n`.google.storage.control.v2.RapidCache rapid_cache = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.storage.control.v2/RapidCache]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n\n`string request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.CreateRapidCacheRequest"
                          {:gcp.storage.control.v2/CreateRapidCacheRequest
                             schema})