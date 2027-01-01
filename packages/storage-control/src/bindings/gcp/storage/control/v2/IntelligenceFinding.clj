;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceFinding
  {:doc
     "<pre>\nThe `IntelligenceFinding` resource that represents a security, performance,\nor cost-related finding about a project or bucket.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.IntelligenceFinding}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.IntelligenceFinding"
   :gcp.dev/certification
     {:base-seed 1798637269663
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637269663 :standard 1798637269664 :stress 1798637269665}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:49.740609176Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn double get let
                   long mapv not= seq some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.rpc :as rpc]
            [gcp.foreign.com.google.type :as type]
            [gcp.global :as global])
  (:import
    [com.google.protobuf ProtocolStringList Timestamp]
    [com.google.rpc Status]
    [com.google.storage.control.v2 FindingCategory FindingSeverity FindingType
     IntelligenceFinding IntelligenceFinding$Builder
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Builder
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$Builder
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution$Builder
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$DetailsCase
     IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$Builder
     IntelligenceFinding$CrossRegionEgressSpike
     IntelligenceFinding$CrossRegionEgressSpike$BucketContribution
     IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Builder
     IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution
     IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution$Builder
     IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution
     IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution$Builder
     IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$DetailsCase
     IntelligenceFinding$CrossRegionEgressSpike$Builder
     IntelligenceFinding$IntelligenceFindingDetailsCase
     IntelligenceFinding$StorageGrowthAboveTrend
     IntelligenceFinding$StorageGrowthAboveTrend$BucketContribution
     IntelligenceFinding$StorageGrowthAboveTrend$BucketContribution$Builder
     IntelligenceFinding$StorageGrowthAboveTrend$BucketContribution$DetailsCase
     IntelligenceFinding$StorageGrowthAboveTrend$Builder
     IntelligenceFinding$ThrottledRequestSpike
     IntelligenceFinding$ThrottledRequestSpike$BucketContribution
     IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Builder
     IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution
     IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution$Builder
     IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution
     IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution$Builder
     IntelligenceFinding$ThrottledRequestSpike$BucketContribution$DetailsCase
     IntelligenceFinding$ThrottledRequestSpike$Builder]))

(declare
  from-edn
  to-edn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution-from-edn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution-to-edn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution-from-edn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution-to-edn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$DetailsCase-from-edn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$DetailsCase-to-edn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution-from-edn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution-to-edn
  ColdlineAndArchivalStorageOperationsSpike-from-edn
  ColdlineAndArchivalStorageOperationsSpike-to-edn
  CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution-from-edn
  CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution-to-edn
  CrossRegionEgressSpike$BucketContribution$Contribution-from-edn
  CrossRegionEgressSpike$BucketContribution$Contribution-to-edn
  CrossRegionEgressSpike$BucketContribution$DetailsCase-from-edn
  CrossRegionEgressSpike$BucketContribution$DetailsCase-to-edn
  CrossRegionEgressSpike$BucketContribution-from-edn
  CrossRegionEgressSpike$BucketContribution-to-edn
  CrossRegionEgressSpike-from-edn
  CrossRegionEgressSpike-to-edn
  ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution-from-edn
  ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution-to-edn
  ThrottledRequestSpike$BucketContribution$Contribution-from-edn
  ThrottledRequestSpike$BucketContribution$Contribution-to-edn
  ThrottledRequestSpike$BucketContribution$DetailsCase-from-edn
  ThrottledRequestSpike$BucketContribution$DetailsCase-to-edn
  ThrottledRequestSpike$BucketContribution-from-edn
  ThrottledRequestSpike$BucketContribution-to-edn
  ThrottledRequestSpike-from-edn
  ThrottledRequestSpike-to-edn
  StorageGrowthAboveTrend$BucketContribution$DetailsCase-from-edn
  StorageGrowthAboveTrend$BucketContribution$DetailsCase-to-edn
  StorageGrowthAboveTrend$BucketContribution-from-edn
  StorageGrowthAboveTrend$BucketContribution-to-edn
  StorageGrowthAboveTrend-from-edn
  StorageGrowthAboveTrend-to-edn
  IntelligenceFindingDetailsCase-from-edn
  IntelligenceFindingDetailsCase-to-edn)

(defn
  ^IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution/newBuilder)]
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (some? (get arg :prefix)) (.setPrefix builder (get arg :prefix)))
    (when (some? (get arg :totalOperationsCount))
      (.setTotalOperationsCount builder (long (get arg :totalOperationsCount))))
    (.build builder)))

(defn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution-to-edn
  [^IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution arg]
  (when arg
    (cond-> {}
      (.getPercentageIncrease arg) (assoc :percentageIncrease
                                     (.getPercentageIncrease arg))
      (some->> (.getPrefix arg)
               (not= ""))
        (assoc :prefix (.getPrefix arg))
      (.getTotalOperationsCount arg) (assoc :totalOperationsCount
                                       (.getTotalOperationsCount arg)))))

(def
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the operation spike details for an object prefix.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution.PrefixContribution}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution.PrefixContribution}
   [:percentageIncrease
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The percentage increase in operations for the object\nprefix.\n</pre>\n\n<code>double percentage_increase = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The percentageIncrease."}
    :f64]
   [:prefix
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The object prefix.\nFormat: `a/b/c`, 'a/b/d', etc.\n</pre>\n\n<code>string prefix = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The prefix."}
    [:string {:min 1, :gen/max 1}]]
   [:totalOperationsCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The total count of operations for the object prefix.\n</pre>\n\n<code>int64 total_operations_count = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The totalOperationsCount."}
    :i64]])

(defn
  ^IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution/newBuilder)]
    (when (seq (get arg :topPrefixes))
      (.addAllTopPrefixes
        builder
        (mapv
          ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution-from-edn
          (get arg :topPrefixes))))
    (.build builder)))

(defn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution-to-edn
  [^IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution arg]
  (when arg
    (cond-> {}
      (seq (.getTopPrefixesList arg))
        (assoc :topPrefixes
          (mapv
            ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution-to-edn
            (.getTopPrefixesList arg))))))

(def
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the contribution of the bucket towards the\n`IntelligenceFinding`.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution}
   [:topPrefixes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A list of the top object prefixes driving the increase\nin operations.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution.PrefixContribution top_prefixes = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution.PrefixContribution]]]])

(def
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution$DetailsCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.DetailsCase}
   "CONTRIBUTION" "ERROR" "DETAILS_NOT_SET"])

(defn
  ^IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution ColdlineAndArchivalStorageOperationsSpike$BucketContribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (some? (get arg :totalOperationsCount))
      (.setTotalOperationsCount builder (long (get arg :totalOperationsCount))))
    (cond
      (contains? arg :contribution)
        (.setContribution
          builder
          (ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution-from-edn
            (get arg :contribution)))
      (contains? arg :error) (.setError builder
                                        (rpc/Status-from-edn (get arg :error))))
    (.build builder)))

(defn
  ColdlineAndArchivalStorageOperationsSpike$BucketContribution-to-edn
  [^IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike$BucketContribution arg]
  (when arg
    (let
      [res (cond-> {}
             (some->> (.getBucket arg)
                      (not= ""))
               (assoc :bucket (.getBucket arg))
             (.getPercentageIncrease arg) (assoc :percentageIncrease
                                            (.getPercentageIncrease arg))
             (.getTotalOperationsCount arg) (assoc :totalOperationsCount
                                              (.getTotalOperationsCount arg)))
       res
         (case (.name (.getDetailsCase arg))
           "CONTRIBUTION"
             (assoc res
               :contribution
                 (ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution-to-edn
                   (.getContribution arg)))
           "ERROR" (assoc res :error (rpc/Status-to-edn (.getError arg)))
           res)]
      res)))

(def ColdlineAndArchivalStorageOperationsSpike$BucketContribution-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRepresents the operation spike details for a bucket.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution}
   [:map {:closed true}
    [:bucket
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The name of the bucket.\n</pre>\n\n<code>\nstring bucket = 1 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The bucket."}
     [:string {:min 1, :gen/max 1}]]
    [:contribution
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The details about the contribution of the bucket.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution contribution = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The contribution."}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution]]
    [:error
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The error related to accessing the details about the\ncontribution of the bucket.\n</pre>\n\n<code>.google.rpc.Status error = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The error."}
     :gcp.foreign.com.google.rpc/Status]
    [:percentageIncrease
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The percentage increase in operations for the bucket.\n</pre>\n\n<code>double percentage_increase = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The percentageIncrease."}
     :f64]
    [:totalOperationsCount
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The total count of operations for the bucket.\n</pre>\n\n<code>int64 total_operations_count = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The totalOperationsCount."}
     :i64]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:contribution :error}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:contribution :error})) 1)))]])

(defn
  ^IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike ColdlineAndArchivalStorageOperationsSpike-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike/newBuilder)]
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (seq (get arg :topBuckets))
      (.addAllTopBuckets
        builder
        (mapv
          ColdlineAndArchivalStorageOperationsSpike$BucketContribution-from-edn
          (get arg :topBuckets))))
    (when (some? (get arg :totalOperationsCount))
      (.setTotalOperationsCount builder (long (get arg :totalOperationsCount))))
    (.build builder)))

(defn
  ColdlineAndArchivalStorageOperationsSpike-to-edn
  [^IntelligenceFinding$ColdlineAndArchivalStorageOperationsSpike arg]
  (when arg
    (cond-> {}
      (.getPercentageIncrease arg) (assoc :percentageIncrease
                                     (.getPercentageIncrease arg))
      (seq (.getTopBucketsList arg))
        (assoc :topBuckets
          (mapv
            ColdlineAndArchivalStorageOperationsSpike$BucketContribution-to-edn
            (.getTopBucketsList arg)))
      (.getTotalOperationsCount arg) (assoc :totalOperationsCount
                                       (.getTotalOperationsCount arg)))))

(def ColdlineAndArchivalStorageOperationsSpike-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a finding about a spike in Class A/B operations on Coldline\nor Archive Cloud Storage objects.\nThis corresponds to the `COLD_AND_ARCHIVAL_STORAGE_OPERATIONS_SPIKE`\nfinding type.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike}
   [:percentageIncrease
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The percentage increase in operations across the project.\n</pre>\n\n<code>double percentage_increase = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The percentageIncrease."}
    :f64]
   [:topBuckets
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A list of the top buckets driving the increase in\noperations.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution top_buckets = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution]]]
   [:totalOperationsCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The total count of operations across the project.\n</pre>\n\n<code>int64 total_operations_count = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The totalOperationsCount."}
    :i64]])

(defn
  ^IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution/newBuilder)]
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (some? (get arg :prefix)) (.setPrefix builder (get arg :prefix)))
    (when (some? (get arg :totalEgressBytes))
      (.setTotalEgressBytes builder (long (get arg :totalEgressBytes))))
    (.build builder)))

(defn
  CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution-to-edn
  [^IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution arg]
  (when arg
    (cond-> {}
      (.getPercentageIncrease arg) (assoc :percentageIncrease
                                     (.getPercentageIncrease arg))
      (some->> (.getPrefix arg)
               (not= ""))
        (assoc :prefix (.getPrefix arg))
      (.getTotalEgressBytes arg) (assoc :totalEgressBytes
                                   (.getTotalEgressBytes arg)))))

(def
  CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the cross-region egress spike details for an object\nprefix.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution.PrefixContribution}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution.PrefixContribution}
   [:percentageIncrease
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The percentage increase in cross-region egress for the\nobject prefix.\n</pre>\n\n<code>double percentage_increase = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The percentageIncrease."}
    :f64]
   [:prefix
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The object prefix.\nFormat: `a/b/c`, 'a/b/d', etc.\n</pre>\n\n<code>string prefix = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The prefix."}
    [:string {:min 1, :gen/max 1}]]
   [:totalEgressBytes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The total cross-region egress volume in bytes from the\nobject prefix.\n</pre>\n\n<code>int64 total_egress_bytes = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The totalEgressBytes."}
    :i64]])

(defn
  ^IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution CrossRegionEgressSpike$BucketContribution$Contribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution/newBuilder)]
    (when (seq (get arg :topPrefixes))
      (.addAllTopPrefixes
        builder
        (mapv
          CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution-from-edn
          (get arg :topPrefixes))))
    (.build builder)))

(defn
  CrossRegionEgressSpike$BucketContribution$Contribution-to-edn
  [^IntelligenceFinding$CrossRegionEgressSpike$BucketContribution$Contribution arg]
  (when arg
    (cond-> {}
      (seq (.getTopPrefixesList arg))
        (assoc :topPrefixes
          (mapv
            CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution-to-edn
            (.getTopPrefixesList arg))))))

(def CrossRegionEgressSpike$BucketContribution$Contribution-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the contribution of the bucket towards the\n`IntelligenceFinding`.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution}
   [:topPrefixes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A list of the top object prefixes driving the increase\nin cross-region egress.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution.PrefixContribution top_prefixes = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution.PrefixContribution]]]])

(def CrossRegionEgressSpike$BucketContribution$DetailsCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.DetailsCase}
   "CONTRIBUTION" "ERROR" "DETAILS_NOT_SET"])

(defn
  ^IntelligenceFinding$CrossRegionEgressSpike$BucketContribution CrossRegionEgressSpike$BucketContribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$CrossRegionEgressSpike$BucketContribution/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (some? (get arg :totalEgressBytes))
      (.setTotalEgressBytes builder (long (get arg :totalEgressBytes))))
    (cond (contains? arg :contribution)
            (.setContribution
              builder
              (CrossRegionEgressSpike$BucketContribution$Contribution-from-edn
                (get arg :contribution)))
          (contains? arg :error)
            (.setError builder (rpc/Status-from-edn (get arg :error))))
    (.build builder)))

(defn
  CrossRegionEgressSpike$BucketContribution-to-edn
  [^IntelligenceFinding$CrossRegionEgressSpike$BucketContribution arg]
  (when arg
    (let
      [res (cond-> {}
             (some->> (.getBucket arg)
                      (not= ""))
               (assoc :bucket (.getBucket arg))
             (.getPercentageIncrease arg) (assoc :percentageIncrease
                                            (.getPercentageIncrease arg))
             (.getTotalEgressBytes arg) (assoc :totalEgressBytes
                                          (.getTotalEgressBytes arg)))
       res
         (case (.name (.getDetailsCase arg))
           "CONTRIBUTION"
             (assoc res
               :contribution
                 (CrossRegionEgressSpike$BucketContribution$Contribution-to-edn
                   (.getContribution arg)))
           "ERROR" (assoc res :error (rpc/Status-to-edn (.getError arg)))
           res)]
      res)))

(def CrossRegionEgressSpike$BucketContribution-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRepresents the cross-region egress spike details for a bucket.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.CrossRegionEgressSpike.BucketContribution}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution}
   [:map {:closed true}
    [:bucket
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The name of the bucket.\n</pre>\n\n<code>\nstring bucket = 1 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The bucket."}
     [:string {:min 1, :gen/max 1}]]
    [:contribution
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The details about the contribution of the bucket.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution contribution = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The contribution."}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution]]
    [:error
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The error related to accessing the details about the\ncontribution of the bucket.\n</pre>\n\n<code>.google.rpc.Status error = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The error."}
     :gcp.foreign.com.google.rpc/Status]
    [:percentageIncrease
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The percentage increase in cross-region egress for the\nbucket.\n</pre>\n\n<code>double percentage_increase = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The percentageIncrease."}
     :f64]
    [:totalEgressBytes
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The total cross-region egress volume in bytes for the\nbucket.\n</pre>\n\n<code>int64 total_egress_bytes = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The totalEgressBytes."}
     :i64]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:contribution :error}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:contribution :error})) 1)))]])

(defn
  ^IntelligenceFinding$CrossRegionEgressSpike CrossRegionEgressSpike-from-edn
  [arg]
  (let [builder (IntelligenceFinding$CrossRegionEgressSpike/newBuilder)]
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (seq (get arg :topBuckets))
      (.addAllTopBuckets builder
                         (mapv
                           CrossRegionEgressSpike$BucketContribution-from-edn
                           (get arg :topBuckets))))
    (when (some? (get arg :totalEgressBytes))
      (.setTotalEgressBytes builder (long (get arg :totalEgressBytes))))
    (.build builder)))

(defn
  CrossRegionEgressSpike-to-edn
  [^IntelligenceFinding$CrossRegionEgressSpike arg]
  (when arg
    (cond-> {}
      (.getPercentageIncrease arg) (assoc :percentageIncrease
                                     (.getPercentageIncrease arg))
      (seq (.getTopBucketsList arg))
        (assoc :topBuckets
          (mapv CrossRegionEgressSpike$BucketContribution-to-edn
            (.getTopBucketsList arg)))
      (.getTotalEgressBytes arg) (assoc :totalEgressBytes
                                   (.getTotalEgressBytes arg)))))

(def CrossRegionEgressSpike-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a finding about a spike in cross-region egress from Cloud\nStorage.\nThis corresponds to the `CROSS_REGION_EGRESS_SPIKE` finding type.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.IntelligenceFinding.CrossRegionEgressSpike}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike}
   [:percentageIncrease
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The percentage increase in cross-region egress across the\nproject.\n</pre>\n\n<code>double percentage_increase = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The percentageIncrease."}
    :f64]
   [:topBuckets
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A list of top buckets driving the increase in cross-region\negress.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFinding.CrossRegionEgressSpike.BucketContribution top_buckets = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution]]]
   [:totalEgressBytes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The total cross-region egress volume in bytes across the\nproject.\n</pre>\n\n<code>int64 total_egress_bytes = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The totalEgressBytes."}
    :i64]])

(defn
  ^IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution/newBuilder)]
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (some? (get arg :prefix)) (.setPrefix builder (get arg :prefix)))
    (when (some? (get arg :throttledRequests))
      (.setThrottledRequests builder (long (get arg :throttledRequests))))
    (.build builder)))

(defn
  ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution-to-edn
  [^IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution arg]
  (when arg
    (cond-> {}
      (.getPercentageIncrease arg) (assoc :percentageIncrease
                                     (.getPercentageIncrease arg))
      (some->> (.getPrefix arg)
               (not= ""))
        (assoc :prefix (.getPrefix arg))
      (.getThrottledRequests arg) (assoc :throttledRequests
                                    (.getThrottledRequests arg)))))

(def
  ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents throttled requests details for an object prefix.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution.PrefixContribution}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution.PrefixContribution}
   [:percentageIncrease
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The percentage increase in throttled requests for the\nobject prefix.\n</pre>\n\n<code>double percentage_increase = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The percentageIncrease."}
    :f64]
   [:prefix
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The object prefix.\nFormat: `a/b/c`, 'a/b/d', etc.\n</pre>\n\n<code>string prefix = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The prefix."}
    [:string {:min 1, :gen/max 1}]]
   [:throttledRequests
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The count of throttled requests for the object prefix.\n</pre>\n\n<code>int64 throttled_requests = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The throttledRequests."}
    :i64]])

(defn
  ^IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution ThrottledRequestSpike$BucketContribution$Contribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution/newBuilder)]
    (when (seq (get arg :topPrefixes))
      (.addAllTopPrefixes
        builder
        (mapv
          ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution-from-edn
          (get arg :topPrefixes))))
    (.build builder)))

(defn
  ThrottledRequestSpike$BucketContribution$Contribution-to-edn
  [^IntelligenceFinding$ThrottledRequestSpike$BucketContribution$Contribution arg]
  (when arg
    (cond-> {}
      (seq (.getTopPrefixesList arg))
        (assoc :topPrefixes
          (mapv
            ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution-to-edn
            (.getTopPrefixesList arg))))))

(def ThrottledRequestSpike$BucketContribution$Contribution-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the contribution of the bucket towards the\n`IntelligenceFinding`.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution}
   [:topPrefixes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A list of top object prefixes driving the increase in\nthrottled requests.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution.PrefixContribution top_prefixes = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution.PrefixContribution]]]])

(def ThrottledRequestSpike$BucketContribution$DetailsCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution.DetailsCase}
   "CONTRIBUTION" "ERROR" "DETAILS_NOT_SET"])

(defn
  ^IntelligenceFinding$ThrottledRequestSpike$BucketContribution ThrottledRequestSpike$BucketContribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$ThrottledRequestSpike$BucketContribution/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (some? (get arg :throttledRequests))
      (.setThrottledRequests builder (long (get arg :throttledRequests))))
    (cond (contains? arg :contribution)
            (.setContribution
              builder
              (ThrottledRequestSpike$BucketContribution$Contribution-from-edn
                (get arg :contribution)))
          (contains? arg :error)
            (.setError builder (rpc/Status-from-edn (get arg :error))))
    (.build builder)))

(defn
  ThrottledRequestSpike$BucketContribution-to-edn
  [^IntelligenceFinding$ThrottledRequestSpike$BucketContribution arg]
  (when arg
    (let
      [res (cond-> {}
             (some->> (.getBucket arg)
                      (not= ""))
               (assoc :bucket (.getBucket arg))
             (.getPercentageIncrease arg) (assoc :percentageIncrease
                                            (.getPercentageIncrease arg))
             (.getThrottledRequests arg) (assoc :throttledRequests
                                           (.getThrottledRequests arg)))
       res (case (.name (.getDetailsCase arg))
             "CONTRIBUTION"
               (assoc res
                 :contribution
                   (ThrottledRequestSpike$BucketContribution$Contribution-to-edn
                     (.getContribution arg)))
             "ERROR" (assoc res :error (rpc/Status-to-edn (.getError arg)))
             res)]
      res)))

(def ThrottledRequestSpike$BucketContribution-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRepresents the throttled requests details for a bucket.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.ThrottledRequestSpike.BucketContribution}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution}
   [:map {:closed true}
    [:bucket
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The name of the bucket.\n</pre>\n\n<code>\nstring bucket = 1 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The bucket."}
     [:string {:min 1, :gen/max 1}]]
    [:contribution
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The details about the contribution of the bucket.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution contribution = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The contribution."}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution]]
    [:error
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The error related to accessing the details about the\ncontribution of the bucket.\n</pre>\n\n<code>.google.rpc.Status error = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The error."}
     :gcp.foreign.com.google.rpc/Status]
    [:percentageIncrease
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The percentage increase in throttled requests for the\nbucket.\n</pre>\n\n<code>double percentage_increase = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The percentageIncrease."}
     :f64]
    [:throttledRequests
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The count of throttled requests for the bucket.\n</pre>\n\n<code>int64 throttled_requests = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The throttledRequests."}
     :i64]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:contribution :error}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:contribution :error})) 1)))]])

(defn
  ^IntelligenceFinding$ThrottledRequestSpike ThrottledRequestSpike-from-edn
  [arg]
  (let [builder (IntelligenceFinding$ThrottledRequestSpike/newBuilder)]
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (some? (get arg :throttledRequests))
      (.setThrottledRequests builder (long (get arg :throttledRequests))))
    (when (seq (get arg :topBuckets))
      (.addAllTopBuckets builder
                         (mapv ThrottledRequestSpike$BucketContribution-from-edn
                           (get arg :topBuckets))))
    (.build builder)))

(defn
  ThrottledRequestSpike-to-edn
  [^IntelligenceFinding$ThrottledRequestSpike arg]
  (when arg
    (cond-> {}
      (.getPercentageIncrease arg) (assoc :percentageIncrease
                                     (.getPercentageIncrease arg))
      (.getThrottledRequests arg) (assoc :throttledRequests
                                    (.getThrottledRequests arg))
      (seq (.getTopBucketsList arg))
        (assoc :topBuckets
          (mapv ThrottledRequestSpike$BucketContribution-to-edn
            (.getTopBucketsList arg))))))

(def ThrottledRequestSpike-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a finding about a spike in throttled requests (429 errors)\nwithin a project.\nThis corresponds to the `THROTTLED_REQUEST_SPIKE` finding type.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.IntelligenceFinding.ThrottledRequestSpike}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike}
   [:percentageIncrease
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The percentage increase in throttled requests across the\nproject.\n</pre>\n\n<code>double percentage_increase = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The percentageIncrease."}
    :f64]
   [:throttledRequests
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The count of throttled requests across the project.\n</pre>\n\n<code>int64 throttled_requests = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The throttledRequests."}
    :i64]
   [:topBuckets
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A list of top buckets driving the increase in throttled\nrequests.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFinding.ThrottledRequestSpike.BucketContribution top_buckets = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution]]]])

(def StorageGrowthAboveTrend$BucketContribution$DetailsCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.StorageGrowthAboveTrend.BucketContribution.DetailsCase}
   "ERROR" "DETAILS_NOT_SET"])

(defn
  ^IntelligenceFinding$StorageGrowthAboveTrend$BucketContribution StorageGrowthAboveTrend$BucketContribution-from-edn
  [arg]
  (let
    [builder
       (IntelligenceFinding$StorageGrowthAboveTrend$BucketContribution/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (some? (get arg :totalStorageGrowthBytes))
      (.setTotalStorageGrowthBytes builder
                                   (long (get arg :totalStorageGrowthBytes))))
    (cond (contains? arg :error)
            (.setError builder (rpc/Status-from-edn (get arg :error))))
    (.build builder)))

(defn
  StorageGrowthAboveTrend$BucketContribution-to-edn
  [^IntelligenceFinding$StorageGrowthAboveTrend$BucketContribution arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getBucket arg)
                         (not= ""))
                  (assoc :bucket (.getBucket arg))
                (.getPercentageIncrease arg) (assoc :percentageIncrease
                                               (.getPercentageIncrease arg))
                (.getTotalStorageGrowthBytes arg)
                  (assoc :totalStorageGrowthBytes
                    (.getTotalStorageGrowthBytes arg)))
          res (case (.name (.getDetailsCase arg))
                "ERROR" (assoc res :error (rpc/Status-to-edn (.getError arg)))
                res)]
      res)))

(def StorageGrowthAboveTrend$BucketContribution-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRepresents the storage growth details for a bucket.\n</pre>\n\nProtobuf type {@code\ngoogle.storage.control.v2.IntelligenceFinding.StorageGrowthAboveTrend.BucketContribution}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.StorageGrowthAboveTrend.BucketContribution}
   [:map {:closed true}
    [:bucket
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The name of the bucket.\n</pre>\n\n<code>\nstring bucket = 1 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The bucket."}
     [:string {:min 1, :gen/max 1}]]
    [:error
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The error related to accessing the details about the\ncontribution of the bucket.\n</pre>\n\n<code>.google.rpc.Status error = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The error."}
     :gcp.foreign.com.google.rpc/Status]
    [:percentageIncrease
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The percentage increase in storage growth for the bucket.\n</pre>\n\n<code>double percentage_increase = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The percentageIncrease."}
     :f64]
    [:totalStorageGrowthBytes
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The total storage growth in bytes for the bucket.\n</pre>\n\n<code>int64 total_storage_growth_bytes = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The totalStorageGrowthBytes."}
     :i64]]
   [:fn {:error/message "Only one of these keys may be present: #{:error}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:error})) 1)))]])

(defn
  ^IntelligenceFinding$StorageGrowthAboveTrend StorageGrowthAboveTrend-from-edn
  [arg]
  (let [builder (IntelligenceFinding$StorageGrowthAboveTrend/newBuilder)]
    (when (some? (get arg :percentageIncrease))
      (.setPercentageIncrease builder (double (get arg :percentageIncrease))))
    (when (seq (get arg :topBuckets))
      (.addAllTopBuckets builder
                         (mapv
                           StorageGrowthAboveTrend$BucketContribution-from-edn
                           (get arg :topBuckets))))
    (when (some? (get arg :totalStorageGrowthBytes))
      (.setTotalStorageGrowthBytes builder
                                   (long (get arg :totalStorageGrowthBytes))))
    (.build builder)))

(defn
  StorageGrowthAboveTrend-to-edn
  [^IntelligenceFinding$StorageGrowthAboveTrend arg]
  (when arg
    (cond-> {}
      (.getPercentageIncrease arg) (assoc :percentageIncrease
                                     (.getPercentageIncrease arg))
      (seq (.getTopBucketsList arg))
        (assoc :topBuckets
          (mapv StorageGrowthAboveTrend$BucketContribution-to-edn
            (.getTopBucketsList arg)))
      (.getTotalStorageGrowthBytes arg) (assoc :totalStorageGrowthBytes
                                          (.getTotalStorageGrowthBytes arg)))))

(def StorageGrowthAboveTrend-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a finding about a storage growth above the expected trend.\nThis corresponds to the `STORAGE_GROWTH_ABOVE_TREND` finding type.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.IntelligenceFinding.StorageGrowthAboveTrend}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.StorageGrowthAboveTrend}
   [:percentageIncrease
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The percentage increase in storage growth.\n</pre>\n\n<code>double percentage_increase = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The percentageIncrease."}
    :f64]
   [:topBuckets
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A list of top buckets driving the increase in storage\ngrowth.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFinding.StorageGrowthAboveTrend.BucketContribution top_buckets = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.StorageGrowthAboveTrend.BucketContribution]]]
   [:totalStorageGrowthBytes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The total storage growth in bytes.\n</pre>\n\n<code>int64 total_storage_growth_bytes = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The totalStorageGrowthBytes."}
    :i64]])

(def IntelligenceFindingDetailsCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/IntelligenceFinding.IntelligenceFindingDetailsCase}
   "COLDLINE_AND_ARCHIVAL_STORAGE_OPERATIONS_SPIKE" "THROTTLED_REQUESTS_SPIKE"
   "CROSS_REGION_EGRESS_SPIKE" "STORAGE_GROWTH_ABOVE_TREND"
   "INTELLIGENCEFINDINGDETAILS_NOT_SET"])

(defn ^IntelligenceFinding from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/IntelligenceFinding arg :from-edn)
  (let [builder (IntelligenceFinding/newBuilder)]
    (when (seq (get arg :associatedResources))
      (.addAllAssociatedResources builder (seq (get arg :associatedResources))))
    (when (some? (get arg :category))
      (.setCategory builder (FindingCategory/valueOf (get arg :category))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :observationPeriod))
      (.setObservationPeriod builder
                             (type/Interval-from-edn (get arg
                                                          :observationPeriod))))
    (when (some? (get arg :severity))
      (.setSeverity builder (FindingSeverity/valueOf (get arg :severity))))
    (when (some? (get arg :targetResource))
      (.setTargetResource builder (get arg :targetResource)))
    (when (some? (get arg :type))
      (.setType builder (FindingType/valueOf (get arg :type))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (cond (contains? arg :coldlineAndArchivalStorageOperationsSpike)
            (.setColdlineAndArchivalStorageOperationsSpike
              builder
              (ColdlineAndArchivalStorageOperationsSpike-from-edn
                (get arg :coldlineAndArchivalStorageOperationsSpike)))
          (contains? arg :crossRegionEgressSpike)
            (.setCrossRegionEgressSpike builder
                                        (CrossRegionEgressSpike-from-edn
                                          (get arg :crossRegionEgressSpike)))
          (contains? arg :storageGrowthAboveTrend)
            (.setStorageGrowthAboveTrend builder
                                         (StorageGrowthAboveTrend-from-edn
                                           (get arg :storageGrowthAboveTrend)))
          (contains? arg :throttledRequestsSpike)
            (.setThrottledRequestsSpike builder
                                        (ThrottledRequestSpike-from-edn
                                          (get arg :throttledRequestsSpike))))
    (.build builder)))

(defn to-edn
  [^IntelligenceFinding arg]
  (when arg
    (let [res
            (let [res (cond-> {}
                        (seq (.getAssociatedResourcesList arg))
                          (assoc :associatedResources
                            (protobuf/ProtocolStringList-to-edn
                              (.getAssociatedResourcesList arg)))
                        (.getCategory arg) (assoc :category
                                             (.name (.getCategory arg)))
                        (.hasCreateTime arg) (assoc :createTime
                                               (protobuf/Timestamp-to-edn
                                                 (.getCreateTime arg)))
                        (some->> (.getDescription arg)
                                 (not= ""))
                          (assoc :description (.getDescription arg))
                        (some->> (.getName arg)
                                 (not= ""))
                          (assoc :name (.getName arg))
                        (.hasObservationPeriod arg)
                          (assoc :observationPeriod
                            (type/Interval-to-edn (.getObservationPeriod arg)))
                        (.getSeverity arg) (assoc :severity
                                             (.name (.getSeverity arg)))
                        (some->> (.getTargetResource arg)
                                 (not= ""))
                          (assoc :targetResource (.getTargetResource arg))
                        (.getType arg) (assoc :type (.name (.getType arg)))
                        (.hasUpdateTime arg) (assoc :updateTime
                                               (protobuf/Timestamp-to-edn
                                                 (.getUpdateTime arg))))
                  res (case (.name (.getIntelligenceFindingDetailsCase arg))
                        "COLDLINE_AND_ARCHIVAL_STORAGE_OPERATIONS_SPIKE"
                          (assoc res
                            :coldlineAndArchivalStorageOperationsSpike
                              (ColdlineAndArchivalStorageOperationsSpike-to-edn
                                (.getColdlineAndArchivalStorageOperationsSpike
                                  arg)))
                        "CROSS_REGION_EGRESS_SPIKE"
                          (assoc res
                            :crossRegionEgressSpike
                              (CrossRegionEgressSpike-to-edn
                                (.getCrossRegionEgressSpike arg)))
                        "STORAGE_GROWTH_ABOVE_TREND"
                          (assoc res
                            :storageGrowthAboveTrend
                              (StorageGrowthAboveTrend-to-edn
                                (.getStorageGrowthAboveTrend arg)))
                        "THROTTLED_REQUESTS_SPIKE"
                          (assoc res
                            :throttledRequestsSpike
                              (ThrottledRequestSpike-to-edn
                                (.getThrottledRequestsSpike arg)))
                        res)]
              res)]
      (global/strict! :gcp.storage.control.v2/IntelligenceFinding res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe `IntelligenceFinding` resource that represents a security, performance,\nor cost-related finding about a project or bucket.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.IntelligenceFinding}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.storage.control.v2/IntelligenceFinding}
   [:map {:closed true}
    [:associatedResources
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Contains GCP resource names that are\nrelevant to this `IntelligenceFinding`. The `target_resource` is also added\nas part of `associated_resources`. eg:\n- `storage.googleapis.com/projects/_/buckets/b1`\n- `cloudresourecemanager.googleapis.com/projects/p1`\n</pre>\n\n<code>repeated string associated_resources = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return A list containing the associatedResources."}
     :gcp.foreign.com.google.protobuf/ProtocolStringList]
    [:category
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Category of this finding.\n</pre>\n\n<code>\n.google.storage.control.v2.FindingCategory category = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The category."}
     [:enum {:closed true} "FINDING_CATEGORY_UNSPECIFIED"
      "FINDING_CATEGORY_DATA_MANAGEMENT" "FINDING_CATEGORY_PERFORMANCE"]]
    [:coldlineAndArchivalStorageOperationsSpike
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. `IntelligenceFinding` about a spike in Class A/B operations\non Coldline or Archive Cloud Storage objects.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike coldline_and_archival_storage_operations_spike = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The coldlineAndArchivalStorageOperationsSpike."}
     [:ref
      :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike]]
    [:createTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The time at which the finding was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:crossRegionEgressSpike
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. `IntelligenceFinding` about a spike in cross-region egress.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceFinding.CrossRegionEgressSpike cross_region_egress_spike = 13 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The crossRegionEgressSpike."}
     [:ref :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike]]
    [:description
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. A short description about the finding.\n</pre>\n\n<code>string description = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The description."}
     [:string {:min 1, :gen/max 1}]]
    [:name
     {:optional true,
      :getter-doc
        "<pre>\nIdentifier. The resource name of `IntelligenceFinding`.\nFormat:\n`projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nIdentifier. The resource name of `IntelligenceFinding`.\nFormat:\n`projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:observationPeriod
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The time interval during which the underlying data was used to\ngenerate this `IntelligenceFinding`.\n</pre>\n\n<code>\n.google.type.Interval observation_period = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The observationPeriod."}
     :gcp.foreign.com.google.type/Interval]
    [:severity
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Severity of the finding.\n</pre>\n\n<code>\n.google.storage.control.v2.FindingSeverity severity = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The severity."}
     [:enum {:closed true} "FINDING_SEVERITY_UNSPECIFIED"
      "FINDING_SEVERITY_CRITICAL"]]
    [:storageGrowthAboveTrend
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. `IntelligenceFinding` about growth in storage above the\nexpected trend.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceFinding.StorageGrowthAboveTrend storage_growth_above_trend = 14 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The storageGrowthAboveTrend."}
     [:ref :gcp.storage.control.v2/IntelligenceFinding.StorageGrowthAboveTrend]]
    [:targetResource
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The fully qualified resource name of the resource that this\n`IntelligenceFinding` applies to. eg:\n- `storage.googleapis.com/projects/_/buckets/b1`\n- `cloudresourecemanager.googleapis.com/projects/p1`\n</pre>\n\n<code>string target_resource = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The targetResource."}
     [:string {:min 1, :gen/max 1}]]
    [:throttledRequestsSpike
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. `IntelligenceFinding` about a spike in throttled requests\n(429 errors) within a project.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceFinding.ThrottledRequestSpike throttled_requests_spike = 12 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The throttledRequestsSpike."}
     [:ref :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike]]
    [:type
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Type of this finding.\n</pre>\n\n<code>\n.google.storage.control.v2.FindingType type = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The type."}
     [:enum {:closed true} "FINDING_TYPE_UNSPECIFIED"
      "FINDING_TYPE_COLDLINE_AND_ARCHIVAL_STORAGE_OPERATIONS_SPIKE"
      "FINDING_TYPE_THROTTLED_REQUEST_SPIKE"
      "FINDING_TYPE_CROSS_REGION_EGRESS_SPIKE"
      "FINDING_TYPE_STORAGE_GROWTH_ABOVE_TREND"]]
    [:updateTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The time at which the finding was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:crossRegionEgressSpike :throttledRequestsSpike :storageGrowthAboveTrend :coldlineAndArchivalStorageOperationsSpike}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:crossRegionEgressSpike :throttledRequestsSpike
                            :storageGrowthAboveTrend
                            :coldlineAndArchivalStorageOperationsSpike}))
                 1)))]])

(global/include-registry!
  "gcp.storage.control.v2.IntelligenceFinding"
  {:gcp.storage.control.v2/IntelligenceFinding schema,
   :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike
     ColdlineAndArchivalStorageOperationsSpike-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution
     ColdlineAndArchivalStorageOperationsSpike$BucketContribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution
     ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.Contribution.PrefixContribution
     ColdlineAndArchivalStorageOperationsSpike$BucketContribution$Contribution$PrefixContribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ColdlineAndArchivalStorageOperationsSpike.BucketContribution.DetailsCase
     ColdlineAndArchivalStorageOperationsSpike$BucketContribution$DetailsCase-schema,
   :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike
     CrossRegionEgressSpike-schema,
   :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution
     CrossRegionEgressSpike$BucketContribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution
     CrossRegionEgressSpike$BucketContribution$Contribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.Contribution.PrefixContribution
     CrossRegionEgressSpike$BucketContribution$Contribution$PrefixContribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.CrossRegionEgressSpike.BucketContribution.DetailsCase
     CrossRegionEgressSpike$BucketContribution$DetailsCase-schema,
   :gcp.storage.control.v2/IntelligenceFinding.IntelligenceFindingDetailsCase
     IntelligenceFindingDetailsCase-schema,
   :gcp.storage.control.v2/IntelligenceFinding.StorageGrowthAboveTrend
     StorageGrowthAboveTrend-schema,
   :gcp.storage.control.v2/IntelligenceFinding.StorageGrowthAboveTrend.BucketContribution
     StorageGrowthAboveTrend$BucketContribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.StorageGrowthAboveTrend.BucketContribution.DetailsCase
     StorageGrowthAboveTrend$BucketContribution$DetailsCase-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike
     ThrottledRequestSpike-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution
     ThrottledRequestSpike$BucketContribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution
     ThrottledRequestSpike$BucketContribution$Contribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution.Contribution.PrefixContribution
     ThrottledRequestSpike$BucketContribution$Contribution$PrefixContribution-schema,
   :gcp.storage.control.v2/IntelligenceFinding.ThrottledRequestSpike.BucketContribution.DetailsCase
     ThrottledRequestSpike$BucketContribution$DetailsCase-schema})