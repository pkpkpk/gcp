;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Rule
  {:doc
     "A rule defines the deny or allow action of the operation it applies to and\nthe conditions required for the rule to apply. You can set one rule for an\nentire repository and one rule for each package within.\n\nProtobuf type `google.devtools.artifactregistry.v1.Rule`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Rule"
   :gcp.dev/certification
     {:base-seed 1798842799867
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799867 :standard 1798842799868 :stress 1798842799869}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.877441487Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.type :as type]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 Rule Rule$Action
            Rule$Builder Rule$Operation]
           [com.google.type Expr]))

(declare from-edn
         to-edn
         Action-from-edn
         Action-to-edn
         Operation-from-edn
         Operation-to-edn)

(def Action-schema
  [:enum
   {:closed true,
    :doc
      "Defines the action of the rule.\n\nProtobuf enum `google.devtools.artifactregistry.v1.Rule.Action`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/Rule.Action} "ACTION_UNSPECIFIED" "ALLOW"
   "DENY"])

(def Operation-schema
  [:enum
   {:closed true,
    :doc
      "The operation the rule applies to.\n\nProtobuf enum `google.devtools.artifactregistry.v1.Rule.Operation`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/Rule.Operation} "OPERATION_UNSPECIFIED"
   "DOWNLOAD"])

(defn ^Rule from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/Rule arg :from-edn)
  (let [builder (Rule/newBuilder)]
    (when (some? (get arg :action))
      (.setAction builder (Rule$Action/valueOf (get arg :action))))
    (when (some? (get arg :condition))
      (.setCondition builder (type/Expr-from-edn (get arg :condition))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :operation))
      (.setOperation builder (Rule$Operation/valueOf (get arg :operation))))
    (when (some? (get arg :packageId))
      (.setPackageId builder (get arg :packageId)))
    (.build builder)))

(defn to-edn
  [^Rule arg]
  (when arg
    (let [res (cond-> {}
                (.getAction arg) (assoc :action (.name (.getAction arg)))
                (.hasCondition arg) (assoc :condition
                                      (type/Expr-to-edn (.getCondition arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getOperation arg) (assoc :operation
                                      (.name (.getOperation arg)))
                (some->> (.getPackageId arg)
                         (not= ""))
                  (assoc :packageId (.getPackageId arg)))]
      (global/strict! :gcp.artifact-registry.v1/Rule res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A rule defines the deny or allow action of the operation it applies to and\nthe conditions required for the rule to apply. You can set one rule for an\nentire repository and one rule for each package within.\n\nProtobuf type `google.devtools.artifactregistry.v1.Rule`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Rule}
   [:action
    {:optional true,
     :doc
       "The action this rule takes.\n\n`.google.devtools.artifactregistry.v1.Rule.Action action = 2;`"}
    [:enum {:closed true} "ACTION_UNSPECIFIED" "ALLOW" "DENY"]]
   [:condition
    {:optional true,
     :doc
       "Optional. A CEL expression for conditions that must be met in order for the\nrule to apply. If not provided, the rule matches all objects.\n\n`.google.type.Expr condition = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.type/Expr]
   [:name
    {:optional true,
     :doc
       "The name of the rule, for example:\n`projects/p1/locations/us-central1/repositories/repo1/rules/rule1`.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:operation
    {:optional true,
     :doc
       "`.google.devtools.artifactregistry.v1.Rule.Operation operation = 3;`"}
    [:enum {:closed true} "OPERATION_UNSPECIFIED" "DOWNLOAD"]]
   [:packageId
    {:optional true,
     :doc
       "The package ID the rule applies to.\nIf empty, this rule applies to all packages inside the repository.\n\n`string package_id = 5;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.Rule"
                          {:gcp.artifact-registry.v1/Rule schema,
                           :gcp.artifact-registry.v1/Rule.Action Action-schema,
                           :gcp.artifact-registry.v1/Rule.Operation
                             Operation-schema})