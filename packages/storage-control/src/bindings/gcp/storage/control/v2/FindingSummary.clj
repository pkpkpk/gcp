;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.FindingSummary
  {:doc
     "<pre>\nA summary of findings generated for an organization, a folder, or a project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.FindingSummary}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.FindingSummary"
   :gcp.dev/certification
     {:base-seed 1798637269310
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637269310 :standard 1798637269311 :stress 1798637269312}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:49.339439890Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn float get let
                   long mapv not= seq some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Timestamp]
           [com.google.storage.control.v2 FindingCategory FindingSeverity
            FindingSummary FindingSummary$Builder FindingSummary$SummaryDetails
            FindingSummary$SummaryDetails$Builder
            FindingSummary$SummaryDetails$MagnitudeCase
            FindingSummary$SummaryDetails$ResourceType FindingType]))

(declare from-edn
         to-edn
         SummaryDetails$ResourceType-from-edn
         SummaryDetails$ResourceType-to-edn
         SummaryDetails$MagnitudeCase-from-edn
         SummaryDetails$MagnitudeCase-to-edn
         SummaryDetails-from-edn
         SummaryDetails-to-edn)

(def SummaryDetails$ResourceType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe list of resource types.\n</pre>\n\nProtobuf enum {@code google.storage.control.v2.FindingSummary.SummaryDetails.ResourceType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.storage.control.v2/FindingSummary.SummaryDetails.ResourceType}
   "RESOURCE_TYPE_UNSPECIFIED" "PROJECT" "BUCKET"])

(def SummaryDetails$MagnitudeCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/FindingSummary.SummaryDetails.MagnitudeCase}
   "COUNT" "PERCENTAGE" "MAGNITUDE_NOT_SET"])

(defn ^FindingSummary$SummaryDetails SummaryDetails-from-edn
  [arg]
  (let [builder (FindingSummary$SummaryDetails/newBuilder)]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :resourceType))
      (.setResourceType builder
                        (FindingSummary$SummaryDetails$ResourceType/valueOf
                          (get arg :resourceType))))
    (cond (contains? arg :count) (.setCount builder (long (get arg :count)))
          (contains? arg :percentage)
            (.setPercentage builder (float (get arg :percentage))))
    (.build builder)))

(defn SummaryDetails-to-edn
  [^FindingSummary$SummaryDetails arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (.getResourceType arg) (assoc :resourceType
                                         (.name (.getResourceType arg))))
          res (case (.name (.getMagnitudeCase arg))
                "COUNT" (assoc res :count (.getCount arg))
                "PERCENTAGE" (assoc res :percentage (.getPercentage arg))
                res)]
      res)))

(def SummaryDetails-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nDetails about the `FindingSummary` resource.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.FindingSummary.SummaryDetails}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.storage.control.v2/FindingSummary.SummaryDetails}
   [:map {:closed true}
    [:count
     {:optional true,
      :getter-doc
        "<pre>\nThe count of impacted resources.\n</pre>\n\n<code>int64 count = 1;</code>\n\n@return The count.",
      :setter-doc
        "<pre>\nThe count of impacted resources.\n</pre>\n\n<code>int64 count = 1;</code>\n\n@param value The count to set.\n@return This builder for chaining."}
     :i64]
    [:description
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. A short description about the FindingSummary\n</pre>\n\n<code>string description = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The description."}
     [:string {:min 1, :gen/max 1}]]
    [:percentage
     {:optional true,
      :getter-doc
        "<pre>\nThe percentage of impacted resources.\n</pre>\n\n<code>float percentage = 2;</code>\n\n@return The percentage.",
      :setter-doc
        "<pre>\nThe percentage of impacted resources.\n</pre>\n\n<code>float percentage = 2;</code>\n\n@param value The percentage to set.\n@return This builder for chaining."}
     :f32]
    [:resourceType
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The type of Cloud resource this summary detail applies to.\n</pre>\n\n<code>\n.google.storage.control.v2.FindingSummary.SummaryDetails.ResourceType resource_type = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The resourceType."}
     [:enum {:closed true} "RESOURCE_TYPE_UNSPECIFIED" "PROJECT" "BUCKET"]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:percentage :count}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:percentage :count})) 1)))]])

(defn ^FindingSummary from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/FindingSummary arg :from-edn)
  (let [builder (FindingSummary/newBuilder)]
    (when (some? (get arg :category))
      (.setCategory builder (FindingCategory/valueOf (get arg :category))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :severity))
      (.setSeverity builder (FindingSeverity/valueOf (get arg :severity))))
    (when (seq (get arg :summaryDetails))
      (.addAllSummaryDetails builder
                             (mapv SummaryDetails-from-edn
                               (get arg :summaryDetails))))
    (when (some? (get arg :targetResource))
      (.setTargetResource builder (get arg :targetResource)))
    (when (some? (get arg :type))
      (.setType builder (FindingType/valueOf (get arg :type))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^FindingSummary arg]
  (when arg
    (let [res (cond-> {}
                (.getCategory arg) (assoc :category (.name (.getCategory arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.getSeverity arg) (assoc :severity (.name (.getSeverity arg)))
                (seq (.getSummaryDetailsList arg))
                  (assoc :summaryDetails
                    (mapv SummaryDetails-to-edn (.getSummaryDetailsList arg)))
                (some->> (.getTargetResource arg)
                         (not= ""))
                  (assoc :targetResource (.getTargetResource arg))
                (.getType arg) (assoc :type (.name (.getType arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.storage.control.v2/FindingSummary res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA summary of findings generated for an organization, a folder, or a project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.FindingSummary}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/FindingSummary}
   [:category
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The category of finding.\n</pre>\n\n<code>\n.google.storage.control.v2.FindingCategory category = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The category."}
    [:enum {:closed true} "FINDING_CATEGORY_UNSPECIFIED"
     "FINDING_CATEGORY_DATA_MANAGEMENT" "FINDING_CATEGORY_PERFORMANCE"]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The creation time of the earliest finding that this summary is\nbased on.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:severity
    {:optional true,
     :getter-doc
       "<pre>\nSeverity of the finding.\n</pre>\n\n<code>.google.storage.control.v2.FindingSeverity severity = 7;</code>\n\n@return The severity.",
     :setter-doc
       "<pre>\nSeverity of the finding.\n</pre>\n\n<code>.google.storage.control.v2.FindingSeverity severity = 7;</code>\n\n@param value The severity to set.\n@return This builder for chaining."}
    [:enum {:closed true} "FINDING_SEVERITY_UNSPECIFIED"
     "FINDING_SEVERITY_CRITICAL"]]
   [:summaryDetails
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. List of `SummaryDetails`.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.FindingSummary.SummaryDetails summary_details = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.storage.control.v2/FindingSummary.SummaryDetails]]]
   [:targetResource
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The fully qualified Cloud resource name for which this\nsummary was generated.\neg: `//cloudresourcemanager.googleapis.com/projects/p1`\n</pre>\n\n<code>string target_resource = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The targetResource."}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The type of the finding.\n</pre>\n\n<code>\n.google.storage.control.v2.FindingType type = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The type."}
    [:enum {:closed true} "FINDING_TYPE_UNSPECIFIED"
     "FINDING_TYPE_COLDLINE_AND_ARCHIVAL_STORAGE_OPERATIONS_SPIKE"
     "FINDING_TYPE_THROTTLED_REQUEST_SPIKE"
     "FINDING_TYPE_CROSS_REGION_EGRESS_SPIKE"
     "FINDING_TYPE_STORAGE_GROWTH_ABOVE_TREND"]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time of the most recent update among all the findings that\nthis summary is based on.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry!
  "gcp.storage.control.v2.FindingSummary"
  {:gcp.storage.control.v2/FindingSummary schema,
   :gcp.storage.control.v2/FindingSummary.SummaryDetails SummaryDetails-schema,
   :gcp.storage.control.v2/FindingSummary.SummaryDetails.MagnitudeCase
     SummaryDetails$MagnitudeCase-schema,
   :gcp.storage.control.v2/FindingSummary.SummaryDetails.ResourceType
     SummaryDetails$ResourceType-schema})