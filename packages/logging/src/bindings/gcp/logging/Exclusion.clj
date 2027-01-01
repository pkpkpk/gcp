;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.Exclusion
  {:doc
     "Specifies a set of log entries that are not to be stored in Logging. If your GCP resource\nreceives a large volume of logs, you can use exclusions to reduce your chargeable logs.\nExclusions are processed after log sinks, so you can export log entries before they are excluded.\nNote that organization-level and folder-level exclusions don't apply to child resources, and that\nyou can't exclude audit log entries."
   :file-git-sha "3b352c7a088e27d6f0df1976f663bce0185c40f8"
   :fqcn "com.google.cloud.logging.Exclusion"
   :gcp.dev/certification
     {:base-seed 1798636931003
      :manifest "1197a708-75f2-5541-8ac3-4fcaae3ae67f"
      :passed-stages
        {:smoke 1798636931003 :standard 1798636931004 :stress 1798636931005}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:22:11.011187905Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.logging Exclusion Exclusion$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^Exclusion from-edn
  [arg]
  (global/strict! :gcp.logging/Exclusion arg :from-edn)
  (let [builder (Exclusion/newBuilder (get arg :name) (get arg :filter))]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :disabled))
      (.setDisabled builder (get arg :disabled)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^Exclusion arg]
  (when arg
    (let [res (cond-> {:filter (.getFilter arg), :name (.getName arg)}
                (.getCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (.isDisabled arg) (assoc :disabled (.isDisabled arg))
                (.getUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.logging/Exclusion res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Specifies a set of log entries that are not to be stored in Logging. If your GCP resource\nreceives a large volume of logs, you can use exclusions to reduce your chargeable logs.\nExclusions are processed after log sinks, so you can export log entries before they are excluded.\nNote that organization-level and folder-level exclusions don't apply to child resources, and that\nyou can't exclude audit log entries.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.logging/Exclusion}
   [:createTime
    {:optional true,
     :getter-doc "Returns the creation timestamp of the exclusion.",
     :setter-doc "[Output only] The creation timestamp of the exclusion."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:description
    {:optional true,
     :getter-doc
       "Returns an optional description of an exclusion. Used for documentation purpose.",
     :setter-doc "[Optional] A description of this exclusion."}
    [:string {:min 1, :gen/max 1}]]
   [:disabled
    {:optional true,
     :getter-doc
       "If set to True, then this exclusion is disabled and it does not exclude any log entries.",
     :setter-doc
       "[Optional] If set to True, then this exclusion is disabled and it does not exclude any log\nentries."}
    :boolean]
   [:filter
    {:getter-doc
       "Returns an advanced logs filter. Example: {@code resource.type=gcs_bucket severity<ERROR\nsample(insertId, 0.99)}.\n\n@see <a href=\"https://cloud.google.com/logging/docs/view/advanced-queries\">Advanced Log\n    Filters</a>"}
    [:string {:min 1, :gen/max 1}]]
   [:name {:getter-doc "Returns the name of log exclusion."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :getter-doc "Returns the last update timestamp of the exclusion.",
     :setter-doc "[Output only] The last update timestamp of the exclusion."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.logging.Exclusion"
                          {:gcp.logging/Exclusion schema})