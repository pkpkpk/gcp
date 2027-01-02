;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.DisableRapidCacheMetadata
  {:doc
     "Message returned in the metadata field of the Operation resource for\nDeleteRapidCache operation.\n\nProtobuf type `google.storage.control.v2.DisableRapidCacheMetadata`"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.storage.control.v2.DisableRapidCacheMetadata"
   :gcp.dev/certification
     {:base-seed 1798842901416
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901416 :standard 1798842901417 :stress 1798842901418}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.424836576Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.CommonLongRunningOperationMetadata :as
             CommonLongRunningOperationMetadata])
  (:import [com.google.storage.control.v2 DisableRapidCacheMetadata
            DisableRapidCacheMetadata$Builder]))

(declare from-edn to-edn)

(defn ^DisableRapidCacheMetadata from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/DisableRapidCacheMetadata
                  arg
                  :from-edn)
  (let [builder (DisableRapidCacheMetadata/newBuilder)]
    (when (some? (get arg :cacheType))
      (.setCacheType builder (get arg :cacheType)))
    (when (some? (get arg :commonMetadata))
      (.setCommonMetadata builder
                          (CommonLongRunningOperationMetadata/from-edn
                            (get arg :commonMetadata))))
    (when (some? (get arg :rapidCacheId))
      (.setRapidCacheId builder (get arg :rapidCacheId)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^DisableRapidCacheMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasCacheType arg) (assoc :cacheType (.getCacheType arg))
                (.hasCommonMetadata arg)
                  (assoc :commonMetadata
                    (CommonLongRunningOperationMetadata/to-edn
                      (.getCommonMetadata arg)))
                (.hasRapidCacheId arg) (assoc :rapidCacheId
                                         (.getRapidCacheId arg))
                (.hasZone arg) (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.storage.control.v2/DisableRapidCacheMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message returned in the metadata field of the Operation resource for\nDeleteRapidCache operation.\n\nProtobuf type `google.storage.control.v2.DisableRapidCacheMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/DisableRapidCacheMetadata}
   [:cacheType
    {:optional true,
     :doc
       "Optional. The type of cache. Either rapid cache or rapid cache ultra.\n\n`optional string cache_type = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:gen/max 1}]]
   [:commonMetadata
    {:optional true,
     :doc
       "Generic metadata for the long running operation.\n\n`.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;`"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:rapidCacheId
    {:optional true,
     :doc "Rapid Cache ID.\n\n`optional string rapid_cache_id = 2;`"}
    [:string {:gen/max 1}]]
   [:zone
    {:optional true,
     :doc
       "The zone in which the cache instance is running. For example,\nus-central1-a.\n\n`optional string zone = 3;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.DisableRapidCacheMetadata"
                          {:gcp.storage.control.v2/DisableRapidCacheMetadata
                             schema})