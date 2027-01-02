;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CreateRuleRequest
  {:doc
     "The request to create a new rule.\n\nProtobuf type `google.devtools.artifactregistry.v1.CreateRuleRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CreateRuleRequest"
   :gcp.dev/certification
     {:base-seed 1798842802056
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802056 :standard 1798842802057 :stress 1798842802058}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.064749690Z"}}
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
      "The request to create a new rule.\n\nProtobuf type `google.devtools.artifactregistry.v1.CreateRuleRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CreateRuleRequest}
   [:parent
    {:doc
       "Required. The name of the parent resource where the rule will be created.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:rule
    {:optional true,
     :doc
       "The rule to be created.\n\n`.google.devtools.artifactregistry.v1.Rule rule = 3;`"}
    :gcp.artifact-registry.v1/Rule]
   [:ruleId
    {:optional true,
     :doc "The rule id to use for this repository.\n\n`string rule_id = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.CreateRuleRequest"
                          {:gcp.artifact-registry.v1/CreateRuleRequest schema})