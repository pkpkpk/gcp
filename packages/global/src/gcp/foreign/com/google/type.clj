(ns ^:no-doc gcp.foreign.com.google.type
  (:require
   [gcp.foreign.com.google.protobuf :as protobuf]
   [gcp.global :as g])
  (:import
   (com.google.type Expr Interval)))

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

(def Expr-schema
  [:map
   {:closed true
    :gcp/category :protobuf-message
    :gcp.foreign/fqcn "com.google.type.Expr"}
   [:expression {:optional true} [:string {:min 1}]]
   [:title {:optional true} [:string {:min 1}]]
   [:description {:optional true} [:string {:min 1}]]
   [:location {:optional true} [:string {:min 1}]]])

(defn Expr-to-edn
  [^Expr x]
  (when x
    (cond-> {}
      (seq (.getExpression x))  (assoc :expression (.getExpression x))
      (seq (.getTitle x))       (assoc :title (.getTitle x))
      (seq (.getDescription x)) (assoc :description (.getDescription x))
      (seq (.getLocation x))    (assoc :location (.getLocation x)))))

(defn Expr-from-edn
  [arg]
  (if (instance? Expr arg)
    arg
    (let [b (Expr/newBuilder)]
      (when-some [v (:expression arg)]
        (.setExpression b v))
      (when-some [v (:title arg)]
        (.setTitle b v))
      (when-some [v (:description arg)]
        (.setDescription b v))
      (when-some [v (:location arg)]
        (.setLocation b v))
      (.build b))))

(g/include-registry!
  "gcp.foreign.com.google.type"
  {::Expr Expr-schema
   ::Interval Interval-schema})
