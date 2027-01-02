;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ManagedFolder
  {:doc
     "A managed folder.\n\nProtobuf type `google.storage.control.v2.ManagedFolder`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.ManagedFolder"
   :gcp.dev/certification
     {:base-seed 1798842899707
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842899707 :standard 1798842899708 :stress 1798842899709}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:59.723722753Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Timestamp]
           [com.google.storage.control.v2 ManagedFolder ManagedFolder$Builder
            ManagedFolder$RapidCacheConfig
            ManagedFolder$RapidCacheConfig$Builder
            ManagedFolder$RapidCacheConfig$RapidCachePolicy
            ManagedFolder$RapidCacheConfig$RapidCachePolicy$Builder
            ManagedFolder$RapidCacheConfig$RapidCachePolicy$IngestOnWrite]))

(declare from-edn
         to-edn
         RapidCacheConfig$RapidCachePolicy$IngestOnWrite-from-edn
         RapidCacheConfig$RapidCachePolicy$IngestOnWrite-to-edn
         RapidCacheConfig$RapidCachePolicy-from-edn
         RapidCacheConfig$RapidCachePolicy-to-edn
         RapidCacheConfig-from-edn
         RapidCacheConfig-to-edn)

(def RapidCacheConfig$RapidCachePolicy$IngestOnWrite-schema
  [:enum
   {:closed true,
    :doc
      "The behavior of the rapid cache when an object is written.\n\nProtobuf enum `google.storage.control.v2.ManagedFolder.RapidCacheConfig.RapidCachePolicy.IngestOnWrite`",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/ManagedFolder.RapidCacheConfig.RapidCachePolicy.IngestOnWrite}
   "INGEST_ON_WRITE_UNSPECIFIED" "INGEST_ON_WRITE_ENABLED"])

(defn
  ^ManagedFolder$RapidCacheConfig$RapidCachePolicy RapidCacheConfig$RapidCachePolicy-from-edn
  [arg]
  (let [builder (ManagedFolder$RapidCacheConfig$RapidCachePolicy/newBuilder)]
    (when (some? (get arg :ingestOnWrite))
      (.setIngestOnWrite
        builder
        (ManagedFolder$RapidCacheConfig$RapidCachePolicy$IngestOnWrite/valueOf
          (get arg :ingestOnWrite))))
    (when (some? (get arg :rapidCacheId))
      (.setRapidCacheId builder (get arg :rapidCacheId)))
    (.build builder)))

(defn
  RapidCacheConfig$RapidCachePolicy-to-edn
  [^ManagedFolder$RapidCacheConfig$RapidCachePolicy arg]
  (when arg
    (cond-> {:ingestOnWrite (.name (.getIngestOnWrite arg)),
             :rapidCacheId (.getRapidCacheId arg)})))

(def RapidCacheConfig$RapidCachePolicy-schema
  [:map
   {:closed true,
    :doc
      "Rapid Cache policy for a managed folder.\n\nProtobuf type `google.storage.control.v2.ManagedFolder.RapidCacheConfig.RapidCachePolicy`",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/ManagedFolder.RapidCacheConfig.RapidCachePolicy}
   [:ingestOnWrite
    {:doc
       "Required. If enabled, objects in the Managed Folder will be ingested\ninto the cache when they are written.\n\n`.google.storage.control.v2.ManagedFolder.RapidCacheConfig.RapidCachePolicy.IngestOnWrite ingest_on_write = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:enum {:closed true} "INGEST_ON_WRITE_UNSPECIFIED"
     "INGEST_ON_WRITE_ENABLED"]]
   [:rapidCacheId
    {:doc
       "Required. The identifier for the rapid cache.\n\n`string rapid_cache_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^ManagedFolder$RapidCacheConfig RapidCacheConfig-from-edn
  [arg]
  (let [builder (ManagedFolder$RapidCacheConfig/newBuilder)]
    (when (seq (get arg :policies))
      (.putAllPolicies builder
                       (global/stringify-keys
                         (get arg :policies)
                         RapidCacheConfig$RapidCachePolicy-from-edn)))
    (.build builder)))

(defn RapidCacheConfig-to-edn
  [^ManagedFolder$RapidCacheConfig arg]
  (when arg
    (cond-> {}
      (seq (.getPoliciesMap arg))
        (assoc :policies
          (global/keywordize-keys (.getPoliciesMap arg)
                                  RapidCacheConfig$RapidCachePolicy-to-edn)))))

(def RapidCacheConfig-schema
  [:map
   {:closed true,
    :doc
      "Rapid Cache configuration for a managed prefix. This configuration is used\nto determine how the rapid cache behaves for objects under the managed\nfolder.\n\nProtobuf type `google.storage.control.v2.ManagedFolder.RapidCacheConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.storage.control.v2/ManagedFolder.RapidCacheConfig}
   [:policies
    {:optional true,
     :doc
       "Optional. A map of rapid_cache_id to RapidCachePolicy for this prefix.\nCurrently, the key rapid_cache_id is the zone. However, the\nfield is generalized as rapid_cache_id to align the policy lifetime\nwith the cache instance lifetime. This allows for a future transition\nfrom zone to a cache id if required.\n\n`map<string, .google.storage.control.v2.ManagedFolder.RapidCacheConfig.RapidCachePolicy> policies = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.storage.control.v2/ManagedFolder.RapidCacheConfig.RapidCachePolicy]]])

(defn ^ManagedFolder from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ManagedFolder arg :from-edn)
  (let [builder (ManagedFolder/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :metageneration))
      (.setMetageneration builder (long (get arg :metageneration))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :rapidCacheConfig))
      (.setRapidCacheConfig builder
                            (RapidCacheConfig-from-edn
                              (get arg :rapidCacheConfig))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^ManagedFolder arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.getMetageneration arg) (assoc :metageneration
                                           (.getMetageneration arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasRapidCacheConfig arg) (assoc :rapidCacheConfig
                                             (RapidCacheConfig-to-edn
                                               (.getRapidCacheConfig arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.storage.control.v2/ManagedFolder res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A managed folder.\n\nProtobuf type `google.storage.control.v2.ManagedFolder`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ManagedFolder}
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The creation time of the managed folder.\n\n`.google.protobuf.Timestamp create_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:metageneration
    {:optional true,
     :read-only true,
     :doc
       "Output only. The metadata version of this managed folder. It increases\nwhenever the metadata is updated. Used for preconditions and for detecting\nchanges in metadata. Managed folders don't have a generation number.\n\n`int64 metageneration = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i64]
   [:name
    {:optional true,
     :doc
       "Identifier. The name of this managed folder.\nFormat:\n`projects/{project}/buckets/{bucket}/managedFolders/{managedFolder}`\n\n`string name = 1 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:rapidCacheConfig
    {:optional true,
     :doc
       "Rapid Cache configuration for a managed prefix.\n\n`optional .google.storage.control.v2.ManagedFolder.RapidCacheConfig rapid_cache_config = 6;`"}
    [:ref :gcp.storage.control.v2/ManagedFolder.RapidCacheConfig]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The modification time of the managed folder.\n\n`.google.protobuf.Timestamp update_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry!
  "gcp.storage.control.v2.ManagedFolder"
  {:gcp.storage.control.v2/ManagedFolder schema,
   :gcp.storage.control.v2/ManagedFolder.RapidCacheConfig
     RapidCacheConfig-schema,
   :gcp.storage.control.v2/ManagedFolder.RapidCacheConfig.RapidCachePolicy
     RapidCacheConfig$RapidCachePolicy-schema,
   :gcp.storage.control.v2/ManagedFolder.RapidCacheConfig.RapidCachePolicy.IngestOnWrite
     RapidCacheConfig$RapidCachePolicy$IngestOnWrite-schema})