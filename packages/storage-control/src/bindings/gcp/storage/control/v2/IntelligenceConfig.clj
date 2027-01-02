;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceConfig
  {:doc
     "The `IntelligenceConfig` resource associated with your organization, folder,\nor project.\n\nProtobuf type `google.storage.control.v2.IntelligenceConfig`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.IntelligenceConfig"
   :gcp.dev/certification
     {:base-seed 1798842899909
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842899909 :standard 1798842899910 :stress 1798842899911}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:59.947371629Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   seq some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf ProtocolStringList Timestamp]
           [com.google.storage.control.v2 IntelligenceConfig
            IntelligenceConfig$Builder IntelligenceConfig$EditionConfig
            IntelligenceConfig$EffectiveIntelligenceConfig
            IntelligenceConfig$EffectiveIntelligenceConfig$Builder
            IntelligenceConfig$EffectiveIntelligenceConfig$EffectiveEdition
            IntelligenceConfig$Filter IntelligenceConfig$Filter$Builder
            IntelligenceConfig$Filter$CloudStorageBuckets
            IntelligenceConfig$Filter$CloudStorageBuckets$Builder
            IntelligenceConfig$Filter$CloudStorageBucketsCase
            IntelligenceConfig$Filter$CloudStorageLocations
            IntelligenceConfig$Filter$CloudStorageLocations$Builder
            IntelligenceConfig$Filter$CloudStorageLocationsCase
            IntelligenceConfig$TrialConfig
            IntelligenceConfig$TrialConfig$Builder]))

(declare from-edn
         to-edn
         EditionConfig-from-edn
         EditionConfig-to-edn
         Filter$CloudStorageLocations-from-edn
         Filter$CloudStorageLocations-to-edn
         Filter$CloudStorageBuckets-from-edn
         Filter$CloudStorageBuckets-to-edn
         Filter$CloudStorageLocationsCase-from-edn
         Filter$CloudStorageLocationsCase-to-edn
         Filter$CloudStorageBucketsCase-from-edn
         Filter$CloudStorageBucketsCase-to-edn
         Filter-from-edn
         Filter-to-edn
         EffectiveIntelligenceConfig$EffectiveEdition-from-edn
         EffectiveIntelligenceConfig$EffectiveEdition-to-edn
         EffectiveIntelligenceConfig-from-edn
         EffectiveIntelligenceConfig-to-edn
         TrialConfig-from-edn
         TrialConfig-to-edn)

(def EditionConfig-schema
  [:enum
   {:closed true,
    :doc
      "The edition configuration of the `IntelligenceConfig` resource. This\nsignifies the edition used for configuring the `IntelligenceConfig`\nresource and can only take the following values:\n`EDITION_CONFIG_UNSPECIFIED`, `INHERIT`, `DISABLED`, `STANDARD` and\n`EVALUATE`.\n\nProtobuf enum `google.storage.control.v2.IntelligenceConfig.EditionConfig`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.storage.control.v2/IntelligenceConfig.EditionConfig}
   "EDITION_CONFIG_UNSPECIFIED" "INHERIT" "DISABLED" "STANDARD" "TRIAL"
   "ESSENTIALS"])

(defn
  ^IntelligenceConfig$Filter$CloudStorageLocations Filter$CloudStorageLocations-from-edn
  [arg]
  (let [builder (IntelligenceConfig$Filter$CloudStorageLocations/newBuilder)]
    (when (seq (get arg :locations))
      (.addAllLocations builder (seq (get arg :locations))))
    (.build builder)))

(defn
  Filter$CloudStorageLocations-to-edn
  [^IntelligenceConfig$Filter$CloudStorageLocations arg]
  (when arg
    (cond-> {}
      (seq (.getLocationsList arg)) (assoc :locations
                                      (protobuf/ProtocolStringList-to-edn
                                        (.getLocationsList arg))))))

(def Filter$CloudStorageLocations-schema
  [:map
   {:closed true,
    :doc
      "Collection of bucket locations.\n\nProtobuf type `google.storage.control.v2.IntelligenceConfig.Filter.CloudStorageLocations`",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageLocations}
   [:locations
    {:optional true,
     :doc
       "Optional. Bucket locations. Location can be any of the Cloud Storage\nregions specified in lower case format. For example, `us-east1`,\n`us-west1`.\n\n`repeated string locations = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(defn
  ^IntelligenceConfig$Filter$CloudStorageBuckets Filter$CloudStorageBuckets-from-edn
  [arg]
  (let [builder (IntelligenceConfig$Filter$CloudStorageBuckets/newBuilder)]
    (when (seq (get arg :bucketIdRegexes))
      (.addAllBucketIdRegexes builder (seq (get arg :bucketIdRegexes))))
    (.build builder)))

(defn
  Filter$CloudStorageBuckets-to-edn
  [^IntelligenceConfig$Filter$CloudStorageBuckets arg]
  (when arg
    (cond-> {}
      (seq (.getBucketIdRegexesList arg)) (assoc :bucketIdRegexes
                                            (protobuf/ProtocolStringList-to-edn
                                              (.getBucketIdRegexesList arg))))))

(def Filter$CloudStorageBuckets-schema
  [:map
   {:closed true,
    :doc
      "Collection of buckets.\n\nProtobuf type `google.storage.control.v2.IntelligenceConfig.Filter.CloudStorageBuckets`",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageBuckets}
   [:bucketIdRegexes
    {:optional true,
     :doc
       "Optional. A regex pattern for matching bucket names. Regex should\nfollow the syntax specified in\n[google/re2](https://github.com/google/re2). For example,\n`^sample_.*` matches all buckets of the form\n`gs://sample_bucket-1`, `gs://sample_bucket-2`,\n`gs://sample_bucket-n` but not `gs://test_sample_bucket`.\nIf you want to match a single bucket, say `gs://sample_bucket`,\nuse `sample_bucket`.\n\n`repeated string bucket_id_regexes = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(def Filter$CloudStorageLocationsCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageLocationsCase}
   "INCLUDED_CLOUD_STORAGE_LOCATIONS" "EXCLUDED_CLOUD_STORAGE_LOCATIONS"
   "CLOUDSTORAGELOCATIONS_NOT_SET"])

(def Filter$CloudStorageBucketsCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageBucketsCase}
   "INCLUDED_CLOUD_STORAGE_BUCKETS" "EXCLUDED_CLOUD_STORAGE_BUCKETS"
   "CLOUDSTORAGEBUCKETS_NOT_SET"])

(defn ^IntelligenceConfig$Filter Filter-from-edn
  [arg]
  (let [builder (IntelligenceConfig$Filter/newBuilder)]
    (cond (contains? arg :excludedCloudStorageBuckets)
            (.setExcludedCloudStorageBuckets
              builder
              (Filter$CloudStorageBuckets-from-edn
                (get arg :excludedCloudStorageBuckets)))
          (contains? arg :includedCloudStorageBuckets)
            (.setIncludedCloudStorageBuckets
              builder
              (Filter$CloudStorageBuckets-from-edn
                (get arg :includedCloudStorageBuckets))))
    (cond (contains? arg :excludedCloudStorageLocations)
            (.setExcludedCloudStorageLocations
              builder
              (Filter$CloudStorageLocations-from-edn
                (get arg :excludedCloudStorageLocations)))
          (contains? arg :includedCloudStorageLocations)
            (.setIncludedCloudStorageLocations
              builder
              (Filter$CloudStorageLocations-from-edn
                (get arg :includedCloudStorageLocations))))
    (.build builder)))

(defn Filter-to-edn
  [^IntelligenceConfig$Filter arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getCloudStorageBucketsCase arg))
                "EXCLUDED_CLOUD_STORAGE_BUCKETS"
                  (assoc res
                    :excludedCloudStorageBuckets
                      (Filter$CloudStorageBuckets-to-edn
                        (.getExcludedCloudStorageBuckets arg)))
                "INCLUDED_CLOUD_STORAGE_BUCKETS"
                  (assoc res
                    :includedCloudStorageBuckets
                      (Filter$CloudStorageBuckets-to-edn
                        (.getIncludedCloudStorageBuckets arg)))
                res)
          res (case (.name (.getCloudStorageLocationsCase arg))
                "EXCLUDED_CLOUD_STORAGE_LOCATIONS"
                  (assoc res
                    :excludedCloudStorageLocations
                      (Filter$CloudStorageLocations-to-edn
                        (.getExcludedCloudStorageLocations arg)))
                "INCLUDED_CLOUD_STORAGE_LOCATIONS"
                  (assoc res
                    :includedCloudStorageLocations
                      (Filter$CloudStorageLocations-to-edn
                        (.getIncludedCloudStorageLocations arg)))
                res)]
      res)))

(def Filter-schema
  [:and
   {:closed true,
    :doc
      "Filter over location and bucket using include or exclude semantics.\nResources that match the include or exclude filter are exclusively included\nor excluded from the Storage Intelligence plan.\n\nProtobuf type `google.storage.control.v2.IntelligenceConfig.Filter`",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.storage.control.v2/IntelligenceConfig.Filter}
   [:map {:closed true}
    [:excludedCloudStorageBuckets
     {:optional true,
      :doc
        "Buckets to exclude.\n\n`.google.storage.control.v2.IntelligenceConfig.Filter.CloudStorageBuckets excluded_cloud_storage_buckets = 4;`"}
     [:ref
      :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageBuckets]]
    [:excludedCloudStorageLocations
     {:optional true,
      :doc
        "Bucket locations to exclude.\n\n`.google.storage.control.v2.IntelligenceConfig.Filter.CloudStorageLocations excluded_cloud_storage_locations = 2;`"}
     [:ref
      :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageLocations]]
    [:includedCloudStorageBuckets
     {:optional true,
      :doc
        "Buckets to include.\n\n`.google.storage.control.v2.IntelligenceConfig.Filter.CloudStorageBuckets included_cloud_storage_buckets = 3;`"}
     [:ref
      :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageBuckets]]
    [:includedCloudStorageLocations
     {:optional true,
      :doc
        "Bucket locations to include.\n\n`.google.storage.control.v2.IntelligenceConfig.Filter.CloudStorageLocations included_cloud_storage_locations = 1;`"}
     [:ref
      :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageLocations]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:includedCloudStorageBuckets :excludedCloudStorageBuckets}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:includedCloudStorageBuckets
                            :excludedCloudStorageBuckets}))
                 1)))]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:excludedCloudStorageLocations :includedCloudStorageLocations}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:excludedCloudStorageLocations
                            :includedCloudStorageLocations}))
                 1)))]])

(def EffectiveIntelligenceConfig$EffectiveEdition-schema
  [:enum
   {:closed true,
    :doc
      "The effective edition of the `IntelligenceConfig` resource.\n\nProtobuf enum `google.storage.control.v2.IntelligenceConfig.EffectiveIntelligenceConfig.EffectiveEdition`",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceConfig.EffectiveIntelligenceConfig.EffectiveEdition}
   "EFFECTIVE_EDITION_UNSPECIFIED" "NONE" "STANDARD"])

(defn
  ^IntelligenceConfig$EffectiveIntelligenceConfig EffectiveIntelligenceConfig-from-edn
  [arg]
  (let [builder (IntelligenceConfig$EffectiveIntelligenceConfig/newBuilder)]
    (when (some? (get arg :effectiveEdition))
      (.setEffectiveEdition
        builder
        (IntelligenceConfig$EffectiveIntelligenceConfig$EffectiveEdition/valueOf
          (get arg :effectiveEdition))))
    (when (some? (get arg :intelligenceConfig))
      (.setIntelligenceConfig builder (get arg :intelligenceConfig)))
    (.build builder)))

(defn
  EffectiveIntelligenceConfig-to-edn
  [^IntelligenceConfig$EffectiveIntelligenceConfig arg]
  (when arg
    (cond-> {}
      (.getEffectiveEdition arg) (assoc :effectiveEdition
                                   (.name (.getEffectiveEdition arg)))
      (some->> (.getIntelligenceConfig arg)
               (not= ""))
        (assoc :intelligenceConfig (.getIntelligenceConfig arg)))))

(def EffectiveIntelligenceConfig-schema
  [:map
   {:closed true,
    :doc
      "The effective `IntelligenceConfig` for the resource.\n\nProtobuf type `google.storage.control.v2.IntelligenceConfig.EffectiveIntelligenceConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceConfig.EffectiveIntelligenceConfig}
   [:effectiveEdition
    {:optional true,
     :read-only true,
     :doc
       "Output only. The `IntelligenceConfig` edition that is applicable for the\nresource.\n\n`.google.storage.control.v2.IntelligenceConfig.EffectiveIntelligenceConfig.EffectiveEdition effective_edition = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "EFFECTIVE_EDITION_UNSPECIFIED" "NONE" "STANDARD"]]
   [:intelligenceConfig
    {:optional true,
     :read-only true,
     :doc
       "Output only. The `IntelligenceConfig` resource that is applied for the\ntarget resource. Format:\n`{organizations|folders|projects}/{id}/locations/{location}/intelligenceConfig`\n\n`string intelligence_config = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^IntelligenceConfig$TrialConfig TrialConfig-from-edn
  [arg]
  (let [builder (IntelligenceConfig$TrialConfig/newBuilder)]
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (.build builder)))

(defn TrialConfig-to-edn
  [^IntelligenceConfig$TrialConfig arg]
  (when arg
    (cond-> {}
      (.hasExpireTime arg)
        (assoc :expireTime (protobuf/Timestamp-to-edn (.getExpireTime arg))))))

(def TrialConfig-schema
  [:map
   {:closed true,
    :doc
      "The trial configuration of the `IntelligenceConfig` resource.\n\nProtobuf type `google.storage.control.v2.IntelligenceConfig.TrialConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.storage.control.v2/IntelligenceConfig.TrialConfig}
   [:expireTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time at which the trial expires.\n\n`.google.protobuf.Timestamp expire_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(defn ^IntelligenceConfig from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/IntelligenceConfig arg :from-edn)
  (let [builder (IntelligenceConfig/newBuilder)]
    (when (some? (get arg :editionConfig))
      (.setEditionConfig builder
                         (IntelligenceConfig$EditionConfig/valueOf
                           (get arg :editionConfig))))
    (when (some? (get arg :effectiveIntelligenceConfig))
      (.setEffectiveIntelligenceConfig builder
                                       (EffectiveIntelligenceConfig-from-edn
                                         (get arg
                                              :effectiveIntelligenceConfig))))
    (when (some? (get arg :filter))
      (.setFilter builder (Filter-from-edn (get arg :filter))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :trialConfig))
      (.setTrialConfig builder (TrialConfig-from-edn (get arg :trialConfig))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^IntelligenceConfig arg]
  (when arg
    (let [res
            (cond-> {}
              (.getEditionConfig arg) (assoc :editionConfig
                                        (.name (.getEditionConfig arg)))
              (.hasEffectiveIntelligenceConfig arg)
                (assoc :effectiveIntelligenceConfig
                  (EffectiveIntelligenceConfig-to-edn
                    (.getEffectiveIntelligenceConfig arg)))
              (.hasFilter arg) (assoc :filter (Filter-to-edn (.getFilter arg)))
              (some->> (.getName arg)
                       (not= ""))
                (assoc :name (.getName arg))
              (.hasTrialConfig arg)
                (assoc :trialConfig (TrialConfig-to-edn (.getTrialConfig arg)))
              (.hasUpdateTime arg) (assoc :updateTime
                                     (protobuf/Timestamp-to-edn (.getUpdateTime
                                                                  arg))))]
      (global/strict! :gcp.storage.control.v2/IntelligenceConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The `IntelligenceConfig` resource associated with your organization, folder,\nor project.\n\nProtobuf type `google.storage.control.v2.IntelligenceConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/IntelligenceConfig}
   [:editionConfig
    {:optional true,
     :doc
       "Optional. The edition configuration of the `IntelligenceConfig` resource.\n\n`.google.storage.control.v2.IntelligenceConfig.EditionConfig edition_config = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "EDITION_CONFIG_UNSPECIFIED" "INHERIT" "DISABLED"
     "STANDARD" "TRIAL" "ESSENTIALS"]]
   [:effectiveIntelligenceConfig
    {:optional true,
     :read-only true,
     :doc
       "Output only. The `IntelligenceConfig` resource that is applicable for the\nresource.\n\n`.google.storage.control.v2.IntelligenceConfig.EffectiveIntelligenceConfig effective_intelligence_config = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:ref
     :gcp.storage.control.v2/IntelligenceConfig.EffectiveIntelligenceConfig]]
   [:filter
    {:optional true,
     :doc
       "Optional. Filter over location and bucket.\n\n`.google.storage.control.v2.IntelligenceConfig.Filter filter = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:ref :gcp.storage.control.v2/IntelligenceConfig.Filter]]
   [:name
    {:optional true,
     :doc
       "Identifier. The name of the `IntelligenceConfig` resource associated with\nyour organization, folder, or project.\n\nThe name format varies based on the GCP resource hierarchy as follows:\n\n* For project:\n`projects/{project_number}/locations/global/intelligenceConfig`\n* For organization:\n`organizations/{org_id}/locations/global/intelligenceConfig`\n* For folder: `folders/{folder_id}/locations/global/intelligenceConfig`\n\n`string name = 1 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:trialConfig
    {:optional true,
     :doc
       "The trial configuration of the `IntelligenceConfig` resource.\n\n`.google.storage.control.v2.IntelligenceConfig.TrialConfig trial_config = 7;`"}
    [:ref :gcp.storage.control.v2/IntelligenceConfig.TrialConfig]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time at which the `IntelligenceConfig` resource is last\nupdated.\n\n`.google.protobuf.Timestamp update_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry!
  "gcp.storage.control.v2.IntelligenceConfig"
  {:gcp.storage.control.v2/IntelligenceConfig schema,
   :gcp.storage.control.v2/IntelligenceConfig.EditionConfig
     EditionConfig-schema,
   :gcp.storage.control.v2/IntelligenceConfig.EffectiveIntelligenceConfig
     EffectiveIntelligenceConfig-schema,
   :gcp.storage.control.v2/IntelligenceConfig.EffectiveIntelligenceConfig.EffectiveEdition
     EffectiveIntelligenceConfig$EffectiveEdition-schema,
   :gcp.storage.control.v2/IntelligenceConfig.Filter Filter-schema,
   :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageBuckets
     Filter$CloudStorageBuckets-schema,
   :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageBucketsCase
     Filter$CloudStorageBucketsCase-schema,
   :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageLocations
     Filter$CloudStorageLocations-schema,
   :gcp.storage.control.v2/IntelligenceConfig.Filter.CloudStorageLocationsCase
     Filter$CloudStorageLocationsCase-schema,
   :gcp.storage.control.v2/IntelligenceConfig.TrialConfig TrialConfig-schema})