;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateRapidCacheMetadata
  {:doc
     "Message returned in the metadata field of the Operation resource for\nUpdateRapidCache operation.\n\nProtobuf type `google.storage.control.v2.UpdateRapidCacheMetadata`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.UpdateRapidCacheMetadata"
   :gcp.dev/certification
     {:base-seed 1798842902120
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902120 :standard 1798842902121 :stress 1798842902122}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.129595375Z"}}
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
      "Message returned in the metadata field of the Operation resource for\nUpdateRapidCache operation.\n\nProtobuf type `google.storage.control.v2.UpdateRapidCacheMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateRapidCacheMetadata}
   [:admissionPolicy
    {:optional true,
     :doc
       "Optional. Rapid Cache entry Admission Policy in kebab-case (e.g.,\n\"admit-on-first-miss\"). If `admission_policy` is pending\nupdate, this field equals to the new value specified in the Update request.\n\n`optional string admission_policy = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:gen/max 1}]]
   [:cacheType
    {:optional true,
     :doc
       "Optional. The type of cache. Either rapid cache or rapid cache ultra.\n\n`optional string cache_type = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:gen/max 1}]]
   [:commonMetadata
    {:optional true,
     :doc
       "Generic metadata for the long running operation.\n\n`.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;`"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:ingestOnWrite
    {:optional true,
     :doc
       "Specifies whether objects are ingested into the cache upon write. If not\nset, it defaults to false.\n\n`optional bool ingest_on_write = 6;`"}
    :boolean]
   [:rapidCacheId
    {:optional true,
     :doc "Rapid Cache ID.\n\n`optional string rapid_cache_id = 2;`"}
    [:string {:gen/max 1}]]
   [:ttl
    {:optional true,
     :doc
       "Rapid Cache entry's TTL between 1h and 7days. A cache-level config that\nis applied to all new cache entries on admission. If `ttl` is pending\nupdate, this field equals to the new value specified in the Update request.\n\n`optional .google.protobuf.Duration ttl = 4;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:zone
    {:optional true,
     :doc
       "The zone in which the cache instance is running. For example,\nus-central1-a.\n\n`optional string zone = 3;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.UpdateRapidCacheMetadata"
                          {:gcp.storage.control.v2/UpdateRapidCacheMetadata
                             schema})