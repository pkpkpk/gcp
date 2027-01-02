;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyRule
  {:doc
     "Principal access boundary policy rule that defines the resource boundary.\n\nProtobuf type `google.iam.v3.PrincipalAccessBoundaryPolicyRule`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.PrincipalAccessBoundaryPolicyRule"
   :gcp.dev/certification
     {:base-seed 1798842873192
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842873192 :standard 1798842873193 :stress 1798842873194}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:33.206672461Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.iam.v3 PrincipalAccessBoundaryPolicyRule
            PrincipalAccessBoundaryPolicyRule$Builder
            PrincipalAccessBoundaryPolicyRule$Effect]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn Effect-from-edn Effect-to-edn)

(def Effect-schema
  [:enum
   {:closed true,
    :doc
      "An effect to describe the access relationship.\n\nProtobuf enum `google.iam.v3.PrincipalAccessBoundaryPolicyRule.Effect`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyRule.Effect}
   "EFFECT_UNSPECIFIED" "ALLOW"])

(defn ^PrincipalAccessBoundaryPolicyRule from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyRule
                  arg
                  :from-edn)
  (let [builder (PrincipalAccessBoundaryPolicyRule/newBuilder)]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :effect))
      (.setEffect builder
                  (PrincipalAccessBoundaryPolicyRule$Effect/valueOf
                    (get arg :effect))))
    (when (seq (get arg :resources))
      (.addAllResources builder (seq (get arg :resources))))
    (.build builder)))

(defn to-edn
  [^PrincipalAccessBoundaryPolicyRule arg]
  (when arg
    (let [res (cond-> {:effect (.name (.getEffect arg)),
                       :resources (protobuf/ProtocolStringList-to-edn
                                    (.getResourcesList arg))}
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg)))]
      (global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyRule
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Principal access boundary policy rule that defines the resource boundary.\n\nProtobuf type `google.iam.v3.PrincipalAccessBoundaryPolicyRule`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyRule}
   [:description
    {:optional true,
     :doc
       "Optional. The description of the principal access boundary policy rule.\nMust be less than or equal to 256 characters.\n\n`string description = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:effect
    {:doc
       "Required. The access relationship of principals to the resources in this\nrule.\n\n`.google.iam.v3.PrincipalAccessBoundaryPolicyRule.Effect effect = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    [:enum {:closed true} "EFFECT_UNSPECIFIED" "ALLOW"]]
   [:resources
    {:doc
       "Required. A list of Resource Manager resources. If a resource is listed in\nthe rule, then the rule applies for that resource and its descendants. The\nnumber of resources in a policy is limited to 500 across all rules in the\npolicy.\n\nThe following resource types are supported:\n\n* Organizations, such as\n`//cloudresourcemanager.googleapis.com/organizations/123`.\n* Folders, such as `//cloudresourcemanager.googleapis.com/folders/123`.\n* Projects, such as `//cloudresourcemanager.googleapis.com/projects/123`\nor `//cloudresourcemanager.googleapis.com/projects/my-project-id`.\n\n`repeated string resources = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry!
  "gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyRule"
  {:gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyRule schema,
   :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyRule.Effect Effect-schema})