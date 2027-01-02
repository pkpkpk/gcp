;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstanceFlexibilityPolicy
  {:doc
     "A flexible specification of machine types for instances to create.\n\nProtobuf type `google.cloud.compute.v1.InstanceFlexibilityPolicy`"
   :file-git-sha "efb34974e8a6525d246ba6d83468498d57654404"
   :fqcn "com.google.cloud.compute.v1.InstanceFlexibilityPolicy"
   :gcp.dev/certification
     {:base-seed 1798842830860
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830860 :standard 1798842830861 :stress 1798842830862}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.909839397Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.compute.v1.InstanceFlexibilityPolicyInstanceSelection :as
             InstanceFlexibilityPolicyInstanceSelection]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstanceFlexibilityPolicy
            InstanceFlexibilityPolicy$Builder]))

(declare from-edn to-edn)

(defn ^InstanceFlexibilityPolicy from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstanceFlexibilityPolicy arg :from-edn)
  (let [builder (InstanceFlexibilityPolicy/newBuilder)]
    (when (seq (get arg :instanceSelections))
      (.putAllInstanceSelections
        builder
        (global/stringify-keys
          (get arg :instanceSelections)
          InstanceFlexibilityPolicyInstanceSelection/from-edn)))
    (.build builder)))

(defn to-edn
  [^InstanceFlexibilityPolicy arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getInstanceSelectionsMap arg))
                  (assoc :instanceSelections
                    (global/keywordize-keys
                      (.getInstanceSelectionsMap arg)
                      InstanceFlexibilityPolicyInstanceSelection/to-edn)))]
      (global/strict! :gcp.compute.v1/InstanceFlexibilityPolicy res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A flexible specification of machine types for instances to create.\n\nProtobuf type `google.cloud.compute.v1.InstanceFlexibilityPolicy`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstanceFlexibilityPolicy}
   [:instanceSelections
    {:optional true,
     :doc
       "Specifies named instance selections that define properties for instances\ncreated in bulk.\nKey is an arbitrary, unique RFC1035 string that identifies the instance\nselection.\n\n`map<string, .google.cloud.compute.v1.InstanceFlexibilityPolicyInstanceSelection> instance_selections = 22954577;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/InstanceFlexibilityPolicyInstanceSelection]]])

(global/include-registry! "gcp.compute.v1.InstanceFlexibilityPolicy"
                          {:gcp.compute.v1/InstanceFlexibilityPolicy schema})