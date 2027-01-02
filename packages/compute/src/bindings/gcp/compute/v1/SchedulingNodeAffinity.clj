;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SchedulingNodeAffinity
  {:doc
     "Node Affinity: the configuration of desired nodes onto which this Instance\ncould be scheduled.\n\nProtobuf type `google.cloud.compute.v1.SchedulingNodeAffinity`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SchedulingNodeAffinity"
   :gcp.dev/certification
     {:base-seed 1798842823112
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842823112 :standard 1798842823113 :stress 1798842823114}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:43.121516203Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SchedulingNodeAffinity
            SchedulingNodeAffinity$Builder SchedulingNodeAffinity$Operator]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn Operator-from-edn Operator-to-edn)

(def Operator-schema
  [:enum
   {:closed true,
    :doc
      "Defines the operation of node selection. Valid operators areIN for affinity and NOT_IN for anti-affinity.\n\nProtobuf enum `google.cloud.compute.v1.SchedulingNodeAffinity.Operator`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/SchedulingNodeAffinity.Operator}
   "UNDEFINED_OPERATOR" "IN" "NOT_IN" "OPERATOR_UNSPECIFIED"])

(defn ^SchedulingNodeAffinity from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SchedulingNodeAffinity arg :from-edn)
  (let [builder (SchedulingNodeAffinity/newBuilder)]
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (some? (get arg :operator))
      (.setOperator builder (get arg :operator)))
    (when (seq (get arg :values))
      (.addAllValues builder (seq (get arg :values))))
    (.build builder)))

(defn to-edn
  [^SchedulingNodeAffinity arg]
  (when arg
    (let [res (cond-> {}
                (.hasKey arg) (assoc :key (.getKey arg))
                (.hasOperator arg) (assoc :operator (.getOperator arg))
                (seq (.getValuesList arg)) (assoc :values
                                             (protobuf/ProtocolStringList-to-edn
                                               (.getValuesList arg))))]
      (global/strict! :gcp.compute.v1/SchedulingNodeAffinity res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Node Affinity: the configuration of desired nodes onto which this Instance\ncould be scheduled.\n\nProtobuf type `google.cloud.compute.v1.SchedulingNodeAffinity`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SchedulingNodeAffinity}
   [:key
    {:optional true,
     :doc
       "Corresponds to the label key of Node resource.\n\n`optional string key = 106079;`"}
    [:string {:gen/max 1}]]
   [:operator
    {:optional true,
     :doc
       "Defines the operation of node selection. Valid operators areIN for affinity and NOT_IN for anti-affinity.\nCheck the Operator enum for the list of possible values.\n\n`optional string operator = 36317348;`"}
    [:string {:gen/max 1}]]
   [:values
    {:optional true,
     :doc
       "Corresponds to the label values of Node resource.\n\n`repeated string values = 249928994;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.SchedulingNodeAffinity"
                          {:gcp.compute.v1/SchedulingNodeAffinity schema,
                           :gcp.compute.v1/SchedulingNodeAffinity.Operator
                             Operator-schema})