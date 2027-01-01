;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FirewallPolicyRuleSecureTag
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallPolicyRuleSecureTag}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FirewallPolicyRuleSecureTag"
   :gcp.dev/certification
     {:base-seed 1798810097418
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097418 :standard 1798810097419 :stress 1798810097420}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.421512865Z"}}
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
      "<pre>\nOutput only. [Output Only] State of the secure tag, either `EFFECTIVE` or\n`INEFFECTIVE`. A secure tag is `INEFFECTIVE` when it is deleted\nor its network is deleted.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FirewallPolicyRuleSecureTag.State}",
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallPolicyRuleSecureTag}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleSecureTag}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nName of the secure tag, created with TagManager's TagValue API.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nName of the secure tag, created with TagManager's TagValue API.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:state
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] State of the secure tag, either `EFFECTIVE` or\n`INEFFECTIVE`. A secure tag is `INEFFECTIVE` when it is deleted\nor its network is deleted.\nCheck the State enum for the list of possible values.\n</pre>\n\n<code>optional string state = 109757585;</code>\n\n@return The state."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.FirewallPolicyRuleSecureTag"
                          {:gcp.compute.v1/FirewallPolicyRuleSecureTag schema,
                           :gcp.compute.v1/FirewallPolicyRuleSecureTag.State
                             State-schema})