;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.QuotaExceededInfo
  {:doc
     "Additional details for quota exceeded error for resource quota.\n\nProtobuf type `google.cloud.compute.v1.QuotaExceededInfo`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.QuotaExceededInfo"
   :gcp.dev/certification
     {:base-seed 1798842827841
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842827841 :standard 1798842827842 :stress 1798842827843}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:47.849452736Z"}}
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
      "Rollout status of the future quota limit.\n\nProtobuf enum `google.cloud.compute.v1.QuotaExceededInfo.RolloutStatus`",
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
      "Additional details for quota exceeded error for resource quota.\n\nProtobuf type `google.cloud.compute.v1.QuotaExceededInfo`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/QuotaExceededInfo}
   [:dimensions
    {:optional true,
     :doc
       "The map holding related quota dimensions.\n\n`map<string, string> dimensions = 414334925;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:futureLimit
    {:optional true,
     :doc
       "Future quota limit being rolled out. The limit's unit depends on the quota\ntype or metric.\n\n`optional double future_limit = 456564287;`"}
    :f64]
   [:limit
    {:optional true,
     :doc
       "Current effective quota limit. The limit's unit depends on the quota type\nor metric.\n\n`optional double limit = 102976443;`"}
    :f64]
   [:limitName
    {:optional true,
     :doc
       "The name of the quota limit.\n\n`optional string limit_name = 398197903;`"}
    [:string {:gen/max 1}]]
   [:metricName
    {:optional true,
     :doc
       "The Compute Engine quota metric name.\n\n`optional string metric_name = 409881530;`"}
    [:string {:gen/max 1}]]
   [:rolloutStatus
    {:optional true,
     :doc
       "Rollout status of the future quota limit.\nCheck the RolloutStatus enum for the list of possible values.\n\n`optional string rollout_status = 476426816;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.QuotaExceededInfo"
                          {:gcp.compute.v1/QuotaExceededInfo schema,
                           :gcp.compute.v1/QuotaExceededInfo.RolloutStatus
                             RolloutStatus-schema})