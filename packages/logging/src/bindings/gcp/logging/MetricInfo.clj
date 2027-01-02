;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.MetricInfo
  {:doc
     "Cloud Logging metrics describe logs-based metric. The value of the metric is the number of log\nentries that match a logs filter (see `#getFilter()`)."
   :file-git-sha "3b352c7a088e27d6f0df1976f663bce0185c40f8"
   :fqcn "com.google.cloud.logging.MetricInfo"
   :gcp.dev/certification
     {:base-seed 1798842876106
      :manifest "1197a708-75f2-5541-8ac3-4fcaae3ae67f"
      :passed-stages
        {:smoke 1798842876106 :standard 1798842876107 :stress 1798842876108}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:36.110484002Z"}
   :gcp/see ["https://cloud.google.com/logging/docs/view/logs_based_metrics"]}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.logging MetricInfo MetricInfo$Builder]))

(declare from-edn to-edn)

(defn ^MetricInfo from-edn
  [arg]
  (global/strict! :gcp.logging/MetricInfo arg :from-edn)
  (let [builder (MetricInfo/newBuilder (get arg :name) (get arg :filter))]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (.build builder)))

(defn to-edn
  [^MetricInfo arg]
  (when arg
    (let [res (cond-> {:filter (.getFilter arg), :name (.getName arg)}
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg)))]
      (global/strict! :gcp.logging/MetricInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Cloud Logging metrics describe logs-based metric. The value of the metric is the number of log\nentries that match a logs filter (see `#getFilter()`).",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.logging/MetricInfo,
    :gcp/see ["https://cloud.google.com/logging/docs/view/logs_based_metrics"]}
   [:description
    {:optional true,
     :doc
       "Returns an optional description for this metric. Used for documentation purpose."}
    [:string {:min 1, :gen/max 1}]]
   [:filter
    {:doc
       "Returns an advanced logs filter. The value of the metric is the number of log entries that\nmatch this filter. Example: `logName=projects/my-projectid/logs/syslog AND severity>=ERROR`.",
     :gcp/see ["https://cloud.google.com/logging/docs/view/advanced_filters"]}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Returns the name of the metric. Example: `severe-errors`. Metric identifiers are limited\nto 1000 characters and can include only the following characters: `A-Z`, `a-z`,\n`0-9`, and the special characters `_-.,+!*',()%/\\`. The forward-slash character\n(`/`) denotes a hierarchy of name pieces, and it cannot be the first character of the\nname."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.logging.MetricInfo"
                          {:gcp.logging/MetricInfo schema})