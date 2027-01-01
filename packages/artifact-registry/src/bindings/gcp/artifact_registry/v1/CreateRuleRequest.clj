;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CreateRuleRequest
  {:doc
     "<pre>\nThe request to create a new rule.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CreateRuleRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CreateRuleRequest"
   :gcp.dev/certification
     {:base-seed 1798637252874
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252874 :standard 1798637252875 :stress 1798637252876}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.881568929Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.artifact-registry.v1.Rule :as Rule]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 CreateRuleRequest
            CreateRuleRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateRuleRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/CreateRuleRequest arg :from-edn)
  (let [builder (CreateRuleRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :rule))
      (.setRule builder (Rule/from-edn (get arg :rule))))
    (when (some? (get arg :ruleId)) (.setRuleId builder (get arg :ruleId)))
    (.build builder)))

(defn to-edn
  [^CreateRuleRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.hasRule arg) (assoc :rule (Rule/to-edn (.getRule arg)))
                (some->> (.getRuleId arg)
                         (not= ""))
                  (assoc :ruleId (.getRuleId arg)))]
      (global/strict! :gcp.artifact-registry.v1/CreateRuleRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to create a new rule.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CreateRuleRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CreateRuleRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The name of the parent resource where the rule will be created.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the parent resource where the rule will be created.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:rule
    {:optional true,
     :getter-doc
       "<pre>\nThe rule to be created.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Rule rule = 3;</code>\n\n@return The rule.",
     :setter-doc
       "<pre>\nThe rule to be created.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Rule rule = 3;</code>"}
    :gcp.artifact-registry.v1/Rule]
   [:ruleId
    {:optional true,
     :getter-doc
       "<pre>\nThe rule id to use for this repository.\n</pre>\n\n<code>string rule_id = 2;</code>\n\n@return The ruleId.",
     :setter-doc
       "<pre>\nThe rule id to use for this repository.\n</pre>\n\n<code>string rule_id = 2;</code>\n\n@param value The ruleId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.CreateRuleRequest"
                          {:gcp.artifact-registry.v1/CreateRuleRequest schema})