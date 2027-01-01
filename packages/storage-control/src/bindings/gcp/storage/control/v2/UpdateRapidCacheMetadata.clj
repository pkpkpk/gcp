;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateRapidCacheMetadata
  {:doc
     "<pre>\nMessage returned in the metadata field of the Operation resource for\nUpdateRapidCache operation.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateRapidCacheMetadata}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.UpdateRapidCacheMetadata"
   :gcp.dev/certification
     {:base-seed 1798637270771
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270771 :standard 1798637270772 :stress 1798637270773}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.779635601Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.CommonLongRunningOperationMetadata :as
             CommonLongRunningOperationMetadata])
  (:import [com.google.protobuf Duration]
           [com.google.storage.control.v2 UpdateRapidCacheMetadata
            UpdateRapidCacheMetadata$Builder]))

(declare from-edn to-edn)

(defn ^UpdateRapidCacheMetadata from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/UpdateRapidCacheMetadata
                  arg
                  :from-edn)
  (let [builder (UpdateRapidCacheMetadata/newBuilder)]
    (when (some? (get arg :admissionPolicy))
      (.setAdmissionPolicy builder (get arg :admissionPolicy)))
    (when (some? (get arg :cacheType))
      (.setCacheType builder (get arg :cacheType)))
    (when (some? (get arg :commonMetadata))
      (.setCommonMetadata builder
                          (CommonLongRunningOperationMetadata/from-edn
                            (get arg :commonMetadata))))
    (when (some? (get arg :ingestOnWrite))
      (.setIngestOnWrite builder (get arg :ingestOnWrite)))
    (when (some? (get arg :rapidCacheId))
      (.setRapidCacheId builder (get arg :rapidCacheId)))
    (when (some? (get arg :ttl))
      (.setTtl builder (protobuf/Duration-from-edn (get arg :ttl))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^UpdateRapidCacheMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasAdmissionPolicy arg) (assoc :admissionPolicy
                                            (.getAdmissionPolicy arg))
                (.hasCacheType arg) (assoc :cacheType (.getCacheType arg))
                (.hasCommonMetadata arg)
                  (assoc :commonMetadata
                    (CommonLongRunningOperationMetadata/to-edn
                      (.getCommonMetadata arg)))
                (.hasIngestOnWrite arg) (assoc :ingestOnWrite
                                          (.getIngestOnWrite arg))
                (.hasRapidCacheId arg) (assoc :rapidCacheId
                                         (.getRapidCacheId arg))
                (.hasTtl arg) (assoc :ttl
                                (protobuf/Duration-to-edn (.getTtl arg)))
                (.hasZone arg) (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.storage.control.v2/UpdateRapidCacheMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMessage returned in the metadata field of the Operation resource for\nUpdateRapidCache operation.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateRapidCacheMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateRapidCacheMetadata}
   [:admissionPolicy
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Rapid Cache entry Admission Policy in kebab-case (e.g.,\n\"admit-on-first-miss\"). If `admission_policy` is pending\nupdate, this field equals to the new value specified in the Update request.\n</pre>\n\n<code>optional string admission_policy = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The admissionPolicy.",
     :setter-doc
       "<pre>\nOptional. Rapid Cache entry Admission Policy in kebab-case (e.g.,\n\"admit-on-first-miss\"). If `admission_policy` is pending\nupdate, this field equals to the new value specified in the Update request.\n</pre>\n\n<code>optional string admission_policy = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The admissionPolicy to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:cacheType
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The type of cache. Either rapid cache or rapid cache ultra.\n</pre>\n\n<code>optional string cache_type = 7 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The cacheType.",
     :setter-doc
       "<pre>\nOptional. The type of cache. Either rapid cache or rapid cache ultra.\n</pre>\n\n<code>optional string cache_type = 7 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The cacheType to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:commonMetadata
    {:optional true,
     :getter-doc
       "<pre>\nGeneric metadata for the long running operation.\n</pre>\n\n<code>.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;</code>\n\n@return The commonMetadata.",
     :setter-doc
       "<pre>\nGeneric metadata for the long running operation.\n</pre>\n\n<code>.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;\n</code>"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:ingestOnWrite
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies whether objects are ingested into the cache upon write. If not\nset, it defaults to false.\n</pre>\n\n<code>optional bool ingest_on_write = 6;</code>\n\n@return The ingestOnWrite.",
     :setter-doc
       "<pre>\nSpecifies whether objects are ingested into the cache upon write. If not\nset, it defaults to false.\n</pre>\n\n<code>optional bool ingest_on_write = 6;</code>\n\n@param value The ingestOnWrite to set.\n@return This builder for chaining."}
    :boolean]
   [:rapidCacheId
    {:optional true,
     :getter-doc
       "<pre>\nRapid Cache ID.\n</pre>\n\n<code>optional string rapid_cache_id = 2;</code>\n\n@return The rapidCacheId.",
     :setter-doc
       "<pre>\nRapid Cache ID.\n</pre>\n\n<code>optional string rapid_cache_id = 2;</code>\n\n@param value The rapidCacheId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:ttl
    {:optional true,
     :getter-doc
       "<pre>\nRapid Cache entry's TTL between 1h and 7days. A cache-level config that\nis applied to all new cache entries on admission. If `ttl` is pending\nupdate, this field equals to the new value specified in the Update request.\n</pre>\n\n<code>optional .google.protobuf.Duration ttl = 4;</code>\n\n@return The ttl.",
     :setter-doc
       "<pre>\nRapid Cache entry's TTL between 1h and 7days. A cache-level config that\nis applied to all new cache entries on admission. If `ttl` is pending\nupdate, this field equals to the new value specified in the Update request.\n</pre>\n\n<code>optional .google.protobuf.Duration ttl = 4;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:zone
    {:optional true,
     :getter-doc
       "<pre>\nThe zone in which the cache instance is running. For example,\nus-central1-a.\n</pre>\n\n<code>optional string zone = 3;</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe zone in which the cache instance is running. For example,\nus-central1-a.\n</pre>\n\n<code>optional string zone = 3;</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.UpdateRapidCacheMetadata"
                          {:gcp.storage.control.v2/UpdateRapidCacheMetadata
                             schema})