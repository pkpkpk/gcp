;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.AccessPolicyRule
  {:doc
     "Access Policy Rule that determines the behavior of the policy.\n\nProtobuf type `google.iam.v3.AccessPolicyRule`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.AccessPolicyRule"
   :gcp.dev/certification
     {:base-seed 1798842873654
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842873654 :standard 1798842873655 :stress 1798842873656}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:33.698034341Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.type :as type]
            [gcp.global :as global])
  (:import [com.google.iam.v3 AccessPolicyRule AccessPolicyRule$Builder
            AccessPolicyRule$Effect AccessPolicyRule$Operation
            AccessPolicyRule$Operation$Builder]
           [com.google.protobuf ProtocolStringList]
           [com.google.type Expr]))

(declare from-edn
         to-edn
         Effect-from-edn
         Effect-to-edn
         Operation-from-edn
         Operation-to-edn)

(def Effect-schema
  [:enum
   {:closed true,
    :doc
      "An effect to describe the access relationship.\n\nProtobuf enum `google.iam.v3.AccessPolicyRule.Effect`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-policy.v3/AccessPolicyRule.Effect} "EFFECT_UNSPECIFIED"
   "DENY" "ALLOW"])

(defn ^AccessPolicyRule$Operation Operation-from-edn
  [arg]
  (let [builder (AccessPolicyRule$Operation/newBuilder)]
    (when (seq (get arg :excludedPermissions))
      (.addAllExcludedPermissions builder (seq (get arg :excludedPermissions))))
    (when (seq (get arg :permissions))
      (.addAllPermissions builder (seq (get arg :permissions))))
    (.build builder)))

(defn Operation-to-edn
  [^AccessPolicyRule$Operation arg]
  (when arg
    (cond-> {}
      (seq (.getExcludedPermissionsList arg))
        (assoc :excludedPermissions
          (protobuf/ProtocolStringList-to-edn (.getExcludedPermissionsList
                                                arg)))
      (seq (.getPermissionsList arg)) (assoc :permissions
                                        (protobuf/ProtocolStringList-to-edn
                                          (.getPermissionsList arg))))))

(def Operation-schema
  [:map
   {:closed true,
    :doc
      "Attributes that are used to determine whether this rule applies to a\nrequest.\n\nProtobuf type `google.iam.v3.AccessPolicyRule.Operation`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.iam-policy.v3/AccessPolicyRule.Operation}
   [:excludedPermissions
    {:optional true,
     :doc
       "Optional. Specifies the permissions that this rule excludes from the set\nof affected permissions given by `permissions`. If a permission appears\nin `permissions` _and_ in `excluded_permissions` then it will _not_ be\nsubject to the policy effect.\n\nThe excluded permissions can be specified using the same syntax as\n`permissions`.\n\n`repeated string excluded_permissions = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:permissions
    {:optional true,
     :doc
       "Optional. The permissions that are explicitly affected by this rule. Each\npermission uses the format `{service_fqdn}/{resource}.{verb}`, where\n`{service_fqdn}` is the fully qualified domain name for the service.\nCurrently supported permissions are as follows:\n\n* `eventarc.googleapis.com/messageBuses.publish`.\n\n`repeated string permissions = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(defn ^AccessPolicyRule from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/AccessPolicyRule arg :from-edn)
  (let [builder (AccessPolicyRule/newBuilder)]
    (when (seq (get arg :conditions))
      (.putAllConditions builder
                         (global/stringify-keys (get arg :conditions)
                                                type/Expr-from-edn)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :effect))
      (.setEffect builder (AccessPolicyRule$Effect/valueOf (get arg :effect))))
    (when (seq (get arg :excludedPrincipals))
      (.addAllExcludedPrincipals builder (seq (get arg :excludedPrincipals))))
    (when (some? (get arg :operation))
      (.setOperation builder (Operation-from-edn (get arg :operation))))
    (when (seq (get arg :principals))
      (.addAllPrincipals builder (seq (get arg :principals))))
    (.build builder)))

(defn to-edn
  [^AccessPolicyRule arg]
  (when arg
    (let [res (cond-> {:effect (.name (.getEffect arg)),
                       :operation (Operation-to-edn (.getOperation arg)),
                       :principals (protobuf/ProtocolStringList-to-edn
                                     (.getPrincipalsList arg))}
                (seq (.getConditionsMap arg)) (assoc :conditions
                                                (global/keywordize-keys
                                                  (.getConditionsMap arg)
                                                  type/Expr-to-edn))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (seq (.getExcludedPrincipalsList arg))
                  (assoc :excludedPrincipals
                    (protobuf/ProtocolStringList-to-edn
                      (.getExcludedPrincipalsList arg))))]
      (global/strict! :gcp.iam-policy.v3/AccessPolicyRule res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Access Policy Rule that determines the behavior of the policy.\n\nProtobuf type `google.iam.v3.AccessPolicyRule`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/AccessPolicyRule}
   [:conditions
    {:optional true,
     :doc
       "Optional. The conditions that determine whether this rule applies to a\nrequest. Conditions are identified by their key, which is the FQDN of the\nservice that they are relevant to. For example:\n\n```\n\"conditions\": {\n\"iam.googleapis.com\": {\n\"expression\": <cel expression>\n}\n}\n```\n\nEach rule is evaluated independently. If this rule does not apply\nto a request, other rules might still apply.\nCurrently supported keys are as follows:\n\n* `eventarc.googleapis.com`: Can use `CEL` functions that evaluate\nresource fields.\n\n* `iam.googleapis.com`: Can use `CEL` functions that evaluate\n[resource\ntags](https://cloud.google.com/iam/help/conditions/resource-tags) and\ncombine them using boolean and logical operators. Other functions and\noperators are not supported.\n\n`map<string, .google.type.Expr> conditions = 9 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.foreign.com.google.type/Expr]]
   [:description
    {:optional true,
     :doc
       "Optional. Customer specified description of the rule. Must be less than or\nequal to 256 characters.\n\n`optional string description = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:gen/max 1}]]
   [:effect
    {:doc
       "Required. The effect of the rule.\n\n`optional .google.iam.v3.AccessPolicyRule.Effect effect = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:enum {:closed true} "EFFECT_UNSPECIFIED" "DENY" "ALLOW"]]
   [:excludedPrincipals
    {:optional true,
     :doc
       "Optional. The identities that are excluded from the access policy rule,\neven if they are listed in the `principals`. For example, you could add a\nGoogle group to the `principals`, then exclude specific users who belong to\nthat group.\n\n`repeated string excluded_principals = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:operation
    {:doc
       "Required. Attributes that are used to determine whether this rule applies\nto a request.\n\n`.google.iam.v3.AccessPolicyRule.Operation operation = 10 [(.google.api.field_behavior) = REQUIRED];`"}
    [:ref :gcp.iam-policy.v3/AccessPolicyRule.Operation]]
   [:principals
    {:doc
       "Required. The identities for which this rule's effect governs using one or\nmore permissions on Google Cloud resources. This field can contain the\nfollowing values:\n\n* `principal://goog/subject/{email_id}`: A specific Google Account.\nIncludes Gmail, Cloud Identity, and Google Workspace user accounts. For\nexample, `principal://goog/subject/alice&#64;example.com`.\n\n* `principal://iam.googleapis.com/projects/-/serviceAccounts/{service_account_id}`:\nA Google Cloud service account. For example,\n`principal://iam.googleapis.com/projects/-/serviceAccounts/my-service-account&#64;iam.gserviceaccount.com`.\n\n* `principalSet://goog/group/{group_id}`: A Google group. For example,\n`principalSet://goog/group/admins&#64;example.com`.\n\n* `principalSet://goog/cloudIdentityCustomerId/{customer_id}`: All of the\nprincipals associated with the specified Google Workspace or Cloud\nIdentity customer ID. For example,\n`principalSet://goog/cloudIdentityCustomerId/C01Abc35`.\n\nIf an identifier that was previously set on a policy is soft deleted, then\ncalls to read that policy will return the identifier with a deleted\nprefix. Users cannot set identifiers with this syntax.\n\n* `deleted:principal://goog/subject/{email_id}?uid={uid}`: A specific\nGoogle Account that was deleted recently. For example,\n`deleted:principal://goog/subject/alice&#64;example.com?uid=1234567890`. If\nthe Google Account is recovered, this identifier reverts to the standard\nidentifier for a Google Account.\n\n* `deleted:principalSet://goog/group/{group_id}?uid={uid}`: A Google group\nthat was deleted recently. For example,\n`deleted:principalSet://goog/group/admins&#64;example.com?uid=1234567890`.\nIf the Google group is restored, this identifier reverts to the standard\nidentifier for a Google group.\n\n* `deleted:principal://iam.googleapis.com/projects/-/serviceAccounts/{service_account_id}?uid={uid}`:\nA Google Cloud service account that was deleted recently. For example,\n`deleted:principal://iam.googleapis.com/projects/-/serviceAccounts/my-service-account&#64;iam.gserviceaccount.com?uid=1234567890`.\nIf the service account is undeleted, this identifier reverts to the\nstandard identifier for a service account.\n\n`repeated string principals = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry!
  "gcp.iam-policy.v3.AccessPolicyRule"
  {:gcp.iam-policy.v3/AccessPolicyRule schema,
   :gcp.iam-policy.v3/AccessPolicyRule.Effect Effect-schema,
   :gcp.iam-policy.v3/AccessPolicyRule.Operation Operation-schema})