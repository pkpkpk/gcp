;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.StorageLayout
  {:doc
     "The storage layout configuration of a bucket.\n\nProtobuf type `google.storage.control.v2.StorageLayout`"
   :file-git-sha "6bf696fa2b83da2d7e006876286632b9079920d7"
   :fqcn "com.google.storage.control.v2.StorageLayout"
   :gcp.dev/certification
     {:base-seed 1798842901151
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901151 :standard 1798842901152 :stress 1798842901153}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.166728880Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf ProtocolStringList]
           [com.google.storage.control.v2 StorageLayout StorageLayout$Builder
            StorageLayout$CustomPlacementConfig
            StorageLayout$CustomPlacementConfig$Builder
            StorageLayout$HierarchicalNamespace
            StorageLayout$HierarchicalNamespace$Builder
            StorageLayout$RapidCacheInfo StorageLayout$RapidCacheInfo$Builder]))

(declare from-edn
         to-edn
         CustomPlacementConfig-from-edn
         CustomPlacementConfig-to-edn
         HierarchicalNamespace-from-edn
         HierarchicalNamespace-to-edn
         RapidCacheInfo-from-edn
         RapidCacheInfo-to-edn)

(defn ^StorageLayout$CustomPlacementConfig CustomPlacementConfig-from-edn
  [arg]
  (let [builder (StorageLayout$CustomPlacementConfig/newBuilder)]
    (when (seq (get arg :dataLocations))
      (.addAllDataLocations builder (seq (get arg :dataLocations))))
    (.build builder)))

(defn CustomPlacementConfig-to-edn
  [^StorageLayout$CustomPlacementConfig arg]
  (when arg
    (cond-> {}
      (seq (.getDataLocationsList arg)) (assoc :dataLocations
                                          (protobuf/ProtocolStringList-to-edn
                                            (.getDataLocationsList arg))))))

(def CustomPlacementConfig-schema
  [:map
   {:closed true,
    :doc
      "Configuration for Custom Dual Regions.  It should specify precisely two\neligible regions within the same Multiregion. More information on regions\nmay be found [here](https://cloud.google.com/storage/docs/locations).\n\nProtobuf type `google.storage.control.v2.StorageLayout.CustomPlacementConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.storage.control.v2/StorageLayout.CustomPlacementConfig}
   [:dataLocations
    {:optional true,
     :doc
       "List of locations to use for data placement.\n\n`repeated string data_locations = 1;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(defn ^StorageLayout$HierarchicalNamespace HierarchicalNamespace-from-edn
  [arg]
  (let [builder (StorageLayout$HierarchicalNamespace/newBuilder)]
    (when (some? (get arg :enabled)) (.setEnabled builder (get arg :enabled)))
    (.build builder)))

(defn HierarchicalNamespace-to-edn
  [^StorageLayout$HierarchicalNamespace arg]
  (when arg (cond-> {} (.getEnabled arg) (assoc :enabled (.getEnabled arg)))))

(def HierarchicalNamespace-schema
  [:map
   {:closed true,
    :doc
      "Configuration for a bucket's hierarchical namespace feature.\n\nProtobuf type `google.storage.control.v2.StorageLayout.HierarchicalNamespace`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.storage.control.v2/StorageLayout.HierarchicalNamespace}
   [:enabled
    {:optional true,
     :doc "Enables the hierarchical namespace feature.\n\n`bool enabled = 1;`"}
    :boolean]])

(defn ^StorageLayout$RapidCacheInfo RapidCacheInfo-from-edn
  [arg]
  (let [builder (StorageLayout$RapidCacheInfo/newBuilder)]
    (when (some? (get arg :cacheType))
      (.setCacheType builder (get arg :cacheType)))
    (.build builder)))

(defn RapidCacheInfo-to-edn
  [^StorageLayout$RapidCacheInfo arg]
  (when arg
    (cond-> {}
      (some->> (.getCacheType arg)
               (not= ""))
        (assoc :cacheType (.getCacheType arg)))))

(def RapidCacheInfo-schema
  [:map
   {:closed true,
    :doc
      "The Rapid Cache configuration for the bucket.\n\nProtobuf type `google.storage.control.v2.StorageLayout.RapidCacheInfo`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.storage.control.v2/StorageLayout.RapidCacheInfo}
   [:cacheType
    {:optional true,
     :read-only true,
     :doc
       "Output only. The type of cache in the bucket. Set to `rapid-cache` or\n`rapid-cache-ultra`, only if there is a cache present.\n\n`string cache_type = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^StorageLayout from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/StorageLayout arg :from-edn)
  (let [builder (StorageLayout/newBuilder)]
    (when (some? (get arg :customPlacementConfig))
      (.setCustomPlacementConfig builder
                                 (CustomPlacementConfig-from-edn
                                   (get arg :customPlacementConfig))))
    (when (some? (get arg :hierarchicalNamespace))
      (.setHierarchicalNamespace builder
                                 (HierarchicalNamespace-from-edn
                                   (get arg :hierarchicalNamespace))))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :locationType))
      (.setLocationType builder (get arg :locationType)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :rapidCacheInfo))
      (.setRapidCacheInfo builder
                          (RapidCacheInfo-from-edn (get arg :rapidCacheInfo))))
    (.build builder)))

(defn to-edn
  [^StorageLayout arg]
  (when arg
    (let [res (cond-> {}
                (.hasCustomPlacementConfig arg) (assoc :customPlacementConfig
                                                  (CustomPlacementConfig-to-edn
                                                    (.getCustomPlacementConfig
                                                      arg)))
                (.hasHierarchicalNamespace arg) (assoc :hierarchicalNamespace
                                                  (HierarchicalNamespace-to-edn
                                                    (.getHierarchicalNamespace
                                                      arg)))
                (some->> (.getLocation arg)
                         (not= ""))
                  (assoc :location (.getLocation arg))
                (some->> (.getLocationType arg)
                         (not= ""))
                  (assoc :locationType (.getLocationType arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasRapidCacheInfo arg) (assoc :rapidCacheInfo
                                           (RapidCacheInfo-to-edn
                                             (.getRapidCacheInfo arg))))]
      (global/strict! :gcp.storage.control.v2/StorageLayout res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The storage layout configuration of a bucket.\n\nProtobuf type `google.storage.control.v2.StorageLayout`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/StorageLayout}
   [:customPlacementConfig
    {:optional true,
     :read-only true,
     :doc
       "Output only. The data placement configuration for custom dual region. If\nthere is no configuration, this is not a custom dual region bucket.\n\n`.google.storage.control.v2.StorageLayout.CustomPlacementConfig custom_placement_config = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:ref :gcp.storage.control.v2/StorageLayout.CustomPlacementConfig]]
   [:hierarchicalNamespace
    {:optional true,
     :read-only true,
     :doc
       "Output only. The bucket's hierarchical namespace configuration. If there is\nno configuration, the hierarchical namespace is disabled.\n\n`.google.storage.control.v2.StorageLayout.HierarchicalNamespace hierarchical_namespace = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:ref :gcp.storage.control.v2/StorageLayout.HierarchicalNamespace]]
   [:location
    {:optional true,
     :read-only true,
     :doc
       "Output only. The location of the bucket.\n\n`string location = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:locationType
    {:optional true,
     :read-only true,
     :doc
       "Output only. The location type of the bucket (region, dual-region,\nmulti-region, etc).\n\n`string location_type = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :doc
       "Output only. The name of the StorageLayout resource.\nFormat: `projects/{project}/buckets/{bucket}/storageLayout`\n\n`string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:rapidCacheInfo
    {:optional true,
     :read-only true,
     :doc
       "Output only. The Rapid Cache configuration for the bucket.\n\n`.google.storage.control.v2.StorageLayout.RapidCacheInfo rapid_cache_info = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:ref :gcp.storage.control.v2/StorageLayout.RapidCacheInfo]]])

(global/include-registry!
  "gcp.storage.control.v2.StorageLayout"
  {:gcp.storage.control.v2/StorageLayout schema,
   :gcp.storage.control.v2/StorageLayout.CustomPlacementConfig
     CustomPlacementConfig-schema,
   :gcp.storage.control.v2/StorageLayout.HierarchicalNamespace
     HierarchicalNamespace-schema,
   :gcp.storage.control.v2/StorageLayout.RapidCacheInfo RapidCacheInfo-schema})