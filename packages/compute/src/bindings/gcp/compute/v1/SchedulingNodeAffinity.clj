;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SchedulingNodeAffinity
  {:doc
     "<pre>\nNode Affinity: the configuration of desired nodes onto which this Instance\ncould be scheduled.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SchedulingNodeAffinity}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SchedulingNodeAffinity"
   :gcp.dev/certification
     {:base-seed 1798810096942
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096942 :standard 1798810096943 :stress 1798810096944}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.952016615Z"}}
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
      "<pre>\nDefines the operation of node selection. Valid operators areIN for affinity and NOT_IN for anti-affinity.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.SchedulingNodeAffinity.Operator}",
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
      "<pre>\nNode Affinity: the configuration of desired nodes onto which this Instance\ncould be scheduled.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SchedulingNodeAffinity}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SchedulingNodeAffinity}
   [:key
    {:optional true,
     :getter-doc
       "<pre>\nCorresponds to the label key of Node resource.\n</pre>\n\n<code>optional string key = 106079;</code>\n\n@return The key.",
     :setter-doc
       "<pre>\nCorresponds to the label key of Node resource.\n</pre>\n\n<code>optional string key = 106079;</code>\n\n@param value The key to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:operator
    {:optional true,
     :getter-doc
       "<pre>\nDefines the operation of node selection. Valid operators areIN for affinity and NOT_IN for anti-affinity.\nCheck the Operator enum for the list of possible values.\n</pre>\n\n<code>optional string operator = 36317348;</code>\n\n@return The operator.",
     :setter-doc
       "<pre>\nDefines the operation of node selection. Valid operators areIN for affinity and NOT_IN for anti-affinity.\nCheck the Operator enum for the list of possible values.\n</pre>\n\n<code>optional string operator = 36317348;</code>\n\n@param value The operator to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:values
    {:optional true,
     :getter-doc
       "<pre>\nCorresponds to the label values of Node resource.\n</pre>\n\n<code>repeated string values = 249928994;</code>\n\n@return A list containing the values.",
     :setter-doc
       "<pre>\nCorresponds to the label values of Node resource.\n</pre>\n\n<code>repeated string values = 249928994;</code>\n\n@param values The values to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.SchedulingNodeAffinity"
                          {:gcp.compute.v1/SchedulingNodeAffinity schema,
                           :gcp.compute.v1/SchedulingNodeAffinity.Operator
                             Operator-schema})