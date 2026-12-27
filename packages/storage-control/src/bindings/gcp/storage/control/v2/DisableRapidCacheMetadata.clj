;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.DisableRapidCacheMetadata
  {:doc
     "<pre>\nMessage returned in the metadata field of the Operation resource for\nDeleteRapidCache operation.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.DisableRapidCacheMetadata}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.storage.control.v2.DisableRapidCacheMetadata"
   :gcp.dev/certification
     {:base-seed 1798410758667
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410758667 :standard 1798410758668 :stress 1798410758669}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:32:42.575720961Z"}}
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
  {:post [(global/strict! :gcp.storage.control.v2/DisableRapidCacheMetadata
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.hasCacheType arg) (assoc :cacheType (.getCacheType arg))
      (.hasCommonMetadata arg) (assoc :commonMetadata
                                 (CommonLongRunningOperationMetadata/to-edn
                                   (.getCommonMetadata arg)))
      (.hasRapidCacheId arg) (assoc :rapidCacheId (.getRapidCacheId arg))
      (.hasZone arg) (assoc :zone (.getZone arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMessage returned in the metadata field of the Operation resource for\nDeleteRapidCache operation.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.DisableRapidCacheMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/DisableRapidCacheMetadata}
   [:cacheType
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The type of cache. Either rapid cache or rapid cache ultra.\n</pre>\n\n<code>optional string cache_type = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The cacheType.",
     :setter-doc
       "<pre>\nOptional. The type of cache. Either rapid cache or rapid cache ultra.\n</pre>\n\n<code>optional string cache_type = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The cacheType to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:commonMetadata
    {:optional true,
     :getter-doc
       "<pre>\nGeneric metadata for the long running operation.\n</pre>\n\n<code>.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;</code>\n\n@return The commonMetadata.",
     :setter-doc
       "<pre>\nGeneric metadata for the long running operation.\n</pre>\n\n<code>.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;\n</code>"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:rapidCacheId
    {:optional true,
     :getter-doc
       "<pre>\nRapid Cache ID.\n</pre>\n\n<code>optional string rapid_cache_id = 2;</code>\n\n@return The rapidCacheId.",
     :setter-doc
       "<pre>\nRapid Cache ID.\n</pre>\n\n<code>optional string rapid_cache_id = 2;</code>\n\n@param value The rapidCacheId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:zone
    {:optional true,
     :getter-doc
       "<pre>\nThe zone in which the cache instance is running. For example,\nus-central1-a.\n</pre>\n\n<code>optional string zone = 3;</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe zone in which the cache instance is running. For example,\nus-central1-a.\n</pre>\n\n<code>optional string zone = 3;</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.DisableRapidCacheMetadata"
                          {:gcp.storage.control.v2/DisableRapidCacheMetadata
                             schema})