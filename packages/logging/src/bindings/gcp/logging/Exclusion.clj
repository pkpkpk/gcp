;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.Exclusion
  {:doc
     "Specifies a set of log entries that are not to be stored in Logging. If your GCP resource\nreceives a large volume of logs, you can use exclusions to reduce your chargeable logs.\nExclusions are processed after log sinks, so you can export log entries before they are excluded.\nNote that organization-level and folder-level exclusions don't apply to child resources, and that\nyou can't exclude audit log entries."
   :file-git-sha "3b352c7a088e27d6f0df1976f663bce0185c40f8"
   :fqcn "com.google.cloud.logging.Exclusion"
   :gcp.dev/certification
     {:base-seed 1797183032849
      :manifest "3e352ed5-b3b9-5482-9bad-029de901ecdd"
      :passed-stages
        {:smoke 1797183032849 :standard 1797183032850 :stress 1797183032851}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T17:30:33.630152079Z"}}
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
  {:post [(global/strict! :gcp.logging/Exclusion % :to-edn)]}
  (when arg
    (cond-> {:filter (.getFilter arg), :name (.getName arg)}
      (.getCreateTime arg) (assoc :createTime
                             (protobuf/Timestamp-to-edn (.getCreateTime arg)))
      (some->> (.getDescription arg)
               (not= ""))
        (assoc :description (.getDescription arg))
      (.isDisabled arg) (assoc :disabled (.isDisabled arg))
      (.getUpdateTime arg)
        (assoc :updateTime (protobuf/Timestamp-to-edn (.getUpdateTime arg))))))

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