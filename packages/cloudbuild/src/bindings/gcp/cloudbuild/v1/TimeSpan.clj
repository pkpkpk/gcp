;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.TimeSpan
  {:doc
     "Start and end times for a build execution phase.\n\nProtobuf type `google.devtools.cloudbuild.v1.TimeSpan`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.TimeSpan"
   :gcp.dev/certification
     {:base-seed 1798854183772
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183772 :standard 1798854183773 :stress 1798854183774}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.776827686Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 TimeSpan TimeSpan$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^TimeSpan from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/TimeSpan arg :from-edn)
  (let [builder (TimeSpan/newBuilder)]
    (when (some? (get arg :endTime))
      (.setEndTime builder (protobuf/Timestamp-from-edn (get arg :endTime))))
    (when (some? (get arg :startTime))
      (.setStartTime builder
                     (protobuf/Timestamp-from-edn (get arg :startTime))))
    (.build builder)))

(defn to-edn
  [^TimeSpan arg]
  (when arg
    (let [res (cond-> {}
                (.hasEndTime arg)
                  (assoc :endTime (protobuf/Timestamp-to-edn (.getEndTime arg)))
                (.hasStartTime arg) (assoc :startTime
                                      (protobuf/Timestamp-to-edn (.getStartTime
                                                                   arg))))]
      (global/strict! :gcp.cloudbuild.v1/TimeSpan res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Start and end times for a build execution phase.\n\nProtobuf type `google.devtools.cloudbuild.v1.TimeSpan`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/TimeSpan}
   [:endTime
    {:optional true,
     :doc "End of time span.\n\n`.google.protobuf.Timestamp end_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:startTime
    {:optional true,
     :doc "Start of time span.\n\n`.google.protobuf.Timestamp start_time = 1;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.cloudbuild.v1.TimeSpan"
                          {:gcp.cloudbuild.v1/TimeSpan schema})