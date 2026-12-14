;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.MetricInfo
  {:doc
     "Cloud Logging metrics describe logs-based metric. The value of the metric is the number of log\nentries that match a logs filter (see {@link #getFilter()}).\n\n@see <a href=\"https://cloud.google.com/logging/docs/view/logs_based_metrics\">Logs-based Metrics\n    </a>"
   :file-git-sha "3b352c7a088e27d6f0df1976f663bce0185c40f8"
   :fqcn "com.google.cloud.logging.MetricInfo"
   :gcp.dev/certification
     {:base-seed 1797183029605
      :manifest "3e352ed5-b3b9-5482-9bad-029de901ecdd"
      :passed-stages
        {:smoke 1797183029605 :standard 1797183029606 :stress 1797183029607}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T17:30:30.358806217Z"}}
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
  {:post [(global/strict! :gcp.logging/MetricInfo % :to-edn)]}
  (when arg
    (cond-> {:filter (.getFilter arg), :name (.getName arg)}
      (some->> (.getDescription arg)
               (not= ""))
        (assoc :description (.getDescription arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "Cloud Logging metrics describe logs-based metric. The value of the metric is the number of log\nentries that match a logs filter (see {@link #getFilter()}).\n\n@see <a href=\"https://cloud.google.com/logging/docs/view/logs_based_metrics\">Logs-based Metrics\n    </a>",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.logging/MetricInfo}
   [:description
    {:optional true,
     :getter-doc
       "Returns an optional description for this metric. Used for documentation purpose.",
     :setter-doc
       "Sets an optional description for this metric. Used for documentation purpose."}
    [:string {:min 1, :gen/max 1}]]
   [:filter
    {:getter-doc
       "Returns an advanced logs filter. The value of the metric is the number of log entries that\nmatch this filter. Example: {@code logName=projects/my-projectid/logs/syslog AND\nseverity>=ERROR}.\n\n@see <a href=\"https://cloud.google.com/logging/docs/view/advanced_filters\">Advanced Log\n    Filters</a>"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "Returns the name of the metric. Example: {@code severe-errors}. Metric identifiers are limited\nto 1000 characters and can include only the following characters: {@code A-Z}, {@code a-z},\n{@code 0-9}, and the special characters {@code _-.,+!*',()%/\\}. The forward-slash character\n({@code /}) denotes a hierarchy of name pieces, and it cannot be the first character of the\nname."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.logging.MetricInfo"
                          {:gcp.logging/MetricInfo schema})