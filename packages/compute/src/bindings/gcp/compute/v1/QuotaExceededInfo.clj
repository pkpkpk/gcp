;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.QuotaExceededInfo
  {:doc
     "<pre>\nAdditional details for quota exceeded error for resource quota.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.QuotaExceededInfo}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.QuotaExceededInfo"
   :gcp.dev/certification
     {:base-seed 1798810101381
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101381 :standard 1798810101382 :stress 1798810101383}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.389283776Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let seq simple-keyword?
                   some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 QuotaExceededInfo
            QuotaExceededInfo$Builder QuotaExceededInfo$RolloutStatus]))

(declare from-edn to-edn RolloutStatus-from-edn RolloutStatus-to-edn)

(def RolloutStatus-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nRollout status of the future quota limit.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.QuotaExceededInfo.RolloutStatus}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/QuotaExceededInfo.RolloutStatus}
   "UNDEFINED_ROLLOUT_STATUS" "IN_PROGRESS" "ROLLOUT_STATUS_UNSPECIFIED"])

(defn ^QuotaExceededInfo from-edn
  [arg]
  (global/strict! :gcp.compute.v1/QuotaExceededInfo arg :from-edn)
  (let [builder (QuotaExceededInfo/newBuilder)]
    (when (seq (get arg :dimensions))
      (.putAllDimensions builder (global/stringify-keys (get arg :dimensions))))
    (when (some? (get arg :futureLimit))
      (.setFutureLimit builder (double (get arg :futureLimit))))
    (when (some? (get arg :limit))
      (.setLimit builder (double (get arg :limit))))
    (when (some? (get arg :limitName))
      (.setLimitName builder (get arg :limitName)))
    (when (some? (get arg :metricName))
      (.setMetricName builder (get arg :metricName)))
    (when (some? (get arg :rolloutStatus))
      (.setRolloutStatus builder (get arg :rolloutStatus)))
    (.build builder)))

(defn to-edn
  [^QuotaExceededInfo arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getDimensionsMap arg)) (assoc :dimensions
                                                (global/keywordize-keys
                                                  (.getDimensionsMap arg)))
                (.hasFutureLimit arg) (assoc :futureLimit (.getFutureLimit arg))
                (.hasLimit arg) (assoc :limit (.getLimit arg))
                (.hasLimitName arg) (assoc :limitName (.getLimitName arg))
                (.hasMetricName arg) (assoc :metricName (.getMetricName arg))
                (.hasRolloutStatus arg) (assoc :rolloutStatus
                                          (.getRolloutStatus arg)))]
      (global/strict! :gcp.compute.v1/QuotaExceededInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAdditional details for quota exceeded error for resource quota.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.QuotaExceededInfo}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/QuotaExceededInfo}
   [:dimensions
    {:optional true,
     :getter-doc
       "<pre>\nThe map holding related quota dimensions.\n</pre>\n\n<code>map&lt;string, string&gt; dimensions = 414334925;</code>",
     :setter-doc
       "<pre>\nThe map holding related quota dimensions.\n</pre>\n\n<code>map&lt;string, string&gt; dimensions = 414334925;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:futureLimit
    {:optional true,
     :getter-doc
       "<pre>\nFuture quota limit being rolled out. The limit's unit depends on the quota\ntype or metric.\n</pre>\n\n<code>optional double future_limit = 456564287;</code>\n\n@return The futureLimit.",
     :setter-doc
       "<pre>\nFuture quota limit being rolled out. The limit's unit depends on the quota\ntype or metric.\n</pre>\n\n<code>optional double future_limit = 456564287;</code>\n\n@param value The futureLimit to set.\n@return This builder for chaining."}
    :f64]
   [:limit
    {:optional true,
     :getter-doc
       "<pre>\nCurrent effective quota limit. The limit's unit depends on the quota type\nor metric.\n</pre>\n\n<code>optional double limit = 102976443;</code>\n\n@return The limit.",
     :setter-doc
       "<pre>\nCurrent effective quota limit. The limit's unit depends on the quota type\nor metric.\n</pre>\n\n<code>optional double limit = 102976443;</code>\n\n@param value The limit to set.\n@return This builder for chaining."}
    :f64]
   [:limitName
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the quota limit.\n</pre>\n\n<code>optional string limit_name = 398197903;</code>\n\n@return The limitName.",
     :setter-doc
       "<pre>\nThe name of the quota limit.\n</pre>\n\n<code>optional string limit_name = 398197903;</code>\n\n@param value The limitName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:metricName
    {:optional true,
     :getter-doc
       "<pre>\nThe Compute Engine quota metric name.\n</pre>\n\n<code>optional string metric_name = 409881530;</code>\n\n@return The metricName.",
     :setter-doc
       "<pre>\nThe Compute Engine quota metric name.\n</pre>\n\n<code>optional string metric_name = 409881530;</code>\n\n@param value The metricName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:rolloutStatus
    {:optional true,
     :getter-doc
       "<pre>\nRollout status of the future quota limit.\nCheck the RolloutStatus enum for the list of possible values.\n</pre>\n\n<code>optional string rollout_status = 476426816;</code>\n\n@return The rolloutStatus.",
     :setter-doc
       "<pre>\nRollout status of the future quota limit.\nCheck the RolloutStatus enum for the list of possible values.\n</pre>\n\n<code>optional string rollout_status = 476426816;</code>\n\n@param value The rolloutStatus to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.QuotaExceededInfo"
                          {:gcp.compute.v1/QuotaExceededInfo schema,
                           :gcp.compute.v1/QuotaExceededInfo.RolloutStatus
                             RolloutStatus-schema})