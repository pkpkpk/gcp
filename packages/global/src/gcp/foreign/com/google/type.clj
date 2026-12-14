(ns gcp.foreign.com.google.type
  (:require
   [gcp.foreign.com.google.protobuf :as protobuf]
   [gcp.global :as g])
  (:import
   (com.google.type Interval)))

(def Interval-schema
  [:map
   {:closed true
    :gcp/category :protobuf-message
    :gcp.foreign/fqcn "com.google.type.Interval"}
   [:startTime {:optional true} :gcp.foreign.com.google.protobuf/Timestamp]
   [:endTime {:optional true} :gcp.foreign.com.google.protobuf/Timestamp]])

(defn Interval-to-edn
  [^Interval x]
  (when x
    (cond-> {}
      (.hasStartTime x) (assoc :startTime (protobuf/Timestamp-to-edn (.getStartTime x)))
      (.hasEndTime x)   (assoc :endTime (protobuf/Timestamp-to-edn (.getEndTime x))))))

(defn Interval-from-edn
  [arg]
  (if (instance? Interval arg)
    arg
    (let [b (Interval/newBuilder)]
      (when-some [v (:startTime arg)]
        (.setStartTime b (protobuf/Timestamp-from-edn v)))
      (when-some [v (:endTime arg)]
        (.setEndTime b (protobuf/Timestamp-from-edn v)))
      (.build b))))

(g/include-registry!
  "gcp.foreign.com.google.type"
  {::Interval Interval-schema})
