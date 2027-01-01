;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstanceFlexibilityPolicy
  {:doc
     "<pre>\nA flexible specification of machine types for instances to create.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstanceFlexibilityPolicy}"
   :file-git-sha "efb34974e8a6525d246ba6d83468498d57654404"
   :fqcn "com.google.cloud.compute.v1.InstanceFlexibilityPolicy"
   :gcp.dev/certification
     {:base-seed 1798810104155
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810104155 :standard 1798810104156 :stress 1798810104157}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:24.195172941Z"}}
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
      "<pre>\nA flexible specification of machine types for instances to create.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstanceFlexibilityPolicy}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstanceFlexibilityPolicy}
   [:instanceSelections
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies named instance selections that define properties for instances\ncreated in bulk.\nKey is an arbitrary, unique RFC1035 string that identifies the instance\nselection.\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.InstanceFlexibilityPolicyInstanceSelection&gt; instance_selections = 22954577;\n</code>",
     :setter-doc
       "<pre>\nSpecifies named instance selections that define properties for instances\ncreated in bulk.\nKey is an arbitrary, unique RFC1035 string that identifies the instance\nselection.\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.InstanceFlexibilityPolicyInstanceSelection&gt; instance_selections = 22954577;\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/InstanceFlexibilityPolicyInstanceSelection]]])

(global/include-registry! "gcp.compute.v1.InstanceFlexibilityPolicy"
                          {:gcp.compute.v1/InstanceFlexibilityPolicy schema})