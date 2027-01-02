;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FirewallPolicyRuleSecureTag
  {:doc "Protobuf type `google.cloud.compute.v1.FirewallPolicyRuleSecureTag`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FirewallPolicyRuleSecureTag"
   :gcp.dev/certification
     {:base-seed 1798842823633
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842823633 :standard 1798842823634 :stress 1798842823635}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:43.636941779Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FirewallPolicyRuleSecureTag
            FirewallPolicyRuleSecureTag$Builder
            FirewallPolicyRuleSecureTag$State]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "Output only. [Output Only] State of the secure tag, either `EFFECTIVE` or\n`INEFFECTIVE`. A secure tag is `INEFFECTIVE` when it is deleted\nor its network is deleted.\n\nProtobuf enum `google.cloud.compute.v1.FirewallPolicyRuleSecureTag.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleSecureTag.State}
   "UNDEFINED_STATE" "EFFECTIVE" "INEFFECTIVE"])

(defn ^FirewallPolicyRuleSecureTag from-edn
  [arg]
  (global/strict! :gcp.compute.v1/FirewallPolicyRuleSecureTag arg :from-edn)
  (let [builder (FirewallPolicyRuleSecureTag/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :state)) (.setState builder (get arg :state)))
    (.build builder)))

(defn to-edn
  [^FirewallPolicyRuleSecureTag arg]
  (when arg
    (let [res (cond-> {}
                (.hasName arg) (assoc :name (.getName arg))
                (.hasState arg) (assoc :state (.getState arg)))]
      (global/strict! :gcp.compute.v1/FirewallPolicyRuleSecureTag res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.FirewallPolicyRuleSecureTag`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleSecureTag}
   [:name
    {:optional true,
     :doc
       "Name of the secure tag, created with TagManager's TagValue API.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:state
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] State of the secure tag, either `EFFECTIVE` or\n`INEFFECTIVE`. A secure tag is `INEFFECTIVE` when it is deleted\nor its network is deleted.\nCheck the State enum for the list of possible values.\n\n`optional string state = 109757585;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.FirewallPolicyRuleSecureTag"
                          {:gcp.compute.v1/FirewallPolicyRuleSecureTag schema,
                           :gcp.compute.v1/FirewallPolicyRuleSecureTag.State
                             State-schema})