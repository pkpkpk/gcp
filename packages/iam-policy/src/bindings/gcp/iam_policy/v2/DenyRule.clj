;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.DenyRule
  {:doc
     "A deny rule in an IAM deny policy.\n\nProtobuf type `google.iam.v2.DenyRule`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.DenyRule"
   :gcp.dev/certification
     {:base-seed 1798842874338
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874338 :standard 1798842874339 :stress 1798842874340}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.360464501Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.type :as type]
            [gcp.global :as global])
  (:import [com.google.iam.v2 DenyRule DenyRule$Builder]
           [com.google.protobuf ProtocolStringList]
           [com.google.type Expr]))

(declare from-edn to-edn)

(defn ^DenyRule from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/DenyRule arg :from-edn)
  (let [builder (DenyRule/newBuilder)]
    (when (some? (get arg :denialCondition))
      (.setDenialCondition builder
                           (type/Expr-from-edn (get arg :denialCondition))))
    (when (seq (get arg :deniedPermissions))
      (.addAllDeniedPermissions builder (seq (get arg :deniedPermissions))))
    (when (seq (get arg :deniedPrincipals))
      (.addAllDeniedPrincipals builder (seq (get arg :deniedPrincipals))))
    (when (seq (get arg :exceptionPermissions))
      (.addAllExceptionPermissions builder
                                   (seq (get arg :exceptionPermissions))))
    (when (seq (get arg :exceptionPrincipals))
      (.addAllExceptionPrincipals builder (seq (get arg :exceptionPrincipals))))
    (.build builder)))

(defn to-edn
  [^DenyRule arg]
  (when arg
    (let [res (cond-> {}
                (.hasDenialCondition arg) (assoc :denialCondition
                                            (type/Expr-to-edn
                                              (.getDenialCondition arg)))
                (seq (.getDeniedPermissionsList arg))
                  (assoc :deniedPermissions
                    (protobuf/ProtocolStringList-to-edn
                      (.getDeniedPermissionsList arg)))
                (seq (.getDeniedPrincipalsList arg))
                  (assoc :deniedPrincipals
                    (protobuf/ProtocolStringList-to-edn
                      (.getDeniedPrincipalsList arg)))
                (seq (.getExceptionPermissionsList arg))
                  (assoc :exceptionPermissions
                    (protobuf/ProtocolStringList-to-edn
                      (.getExceptionPermissionsList arg)))
                (seq (.getExceptionPrincipalsList arg))
                  (assoc :exceptionPrincipals
                    (protobuf/ProtocolStringList-to-edn
                      (.getExceptionPrincipalsList arg))))]
      (global/strict! :gcp.iam-policy.v2/DenyRule res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A deny rule in an IAM deny policy.\n\nProtobuf type `google.iam.v2.DenyRule`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/DenyRule}
   [:denialCondition
    {:optional true,
     :doc
       "The condition that determines whether this deny rule applies to a request.\nIf the condition expression evaluates to `true`, then the deny rule is\napplied; otherwise, the deny rule is not applied.\n\nEach deny rule is evaluated independently. If this deny rule does not apply\nto a request, other deny rules might still apply.\n\nThe condition can use CEL functions that evaluate\n[resource\ntags](https://cloud.google.com/iam/help/conditions/resource-tags). Other\nfunctions and operators are not supported.\n\n`.google.type.Expr denial_condition = 5;`"}
    :gcp.foreign.com.google.type/Expr]
   [:deniedPermissions
    {:optional true,
     :doc
       "The permissions that are explicitly denied by this rule. Each permission\nuses the format `{service_fqdn}/{resource}.{verb}`, where `{service_fqdn}`\nis the fully qualified domain name for the service. For example,\n`iam.googleapis.com/roles.list`.\n\n`repeated string denied_permissions = 3;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:deniedPrincipals
    {:optional true,
     :doc
       "The identities that are prevented from using one or more permissions on\nGoogle Cloud resources. This field can contain the following values:\n\n* `principalSet://goog/public:all`: A special identifier that represents\nany principal that is on the internet, even if they do not have a Google\nAccount or are not logged in.\n\n* `principal://goog/subject/{email_id}`: A specific Google Account.\nIncludes Gmail, Cloud Identity, and Google Workspace user accounts. For\nexample, `principal://goog/subject/alice&#64;example.com`.\n\n* `deleted:principal://goog/subject/{email_id}?uid={uid}`: A specific\nGoogle Account that was deleted recently. For example,\n`deleted:principal://goog/subject/alice&#64;example.com?uid=1234567890`. If\nthe Google Account is recovered, this identifier reverts to the standard\nidentifier for a Google Account.\n\n* `principalSet://goog/group/{group_id}`: A Google group. For example,\n`principalSet://goog/group/admins&#64;example.com`.\n\n* `deleted:principalSet://goog/group/{group_id}?uid={uid}`: A Google group\nthat was deleted recently. For example,\n`deleted:principalSet://goog/group/admins&#64;example.com?uid=1234567890`. If\nthe Google group is restored, this identifier reverts to the standard\nidentifier for a Google group.\n\n* `principal://iam.googleapis.com/projects/-/serviceAccounts/{service_account_id}`:\nA Google Cloud service account. For example,\n`principal://iam.googleapis.com/projects/-/serviceAccounts/my-service-account&#64;iam.gserviceaccount.com`.\n\n* `deleted:principal://iam.googleapis.com/projects/-/serviceAccounts/{service_account_id}?uid={uid}`:\nA Google Cloud service account that was deleted recently. For example,\n`deleted:principal://iam.googleapis.com/projects/-/serviceAccounts/my-service-account&#64;iam.gserviceaccount.com?uid=1234567890`.\nIf the service account is undeleted, this identifier reverts to the\nstandard identifier for a service account.\n\n* `principalSet://goog/cloudIdentityCustomerId/{customer_id}`: All of the\nprincipals associated with the specified Google Workspace or Cloud\nIdentity customer ID. For example,\n`principalSet://goog/cloudIdentityCustomerId/C01Abc35`.\n\n`repeated string denied_principals = 1;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:exceptionPermissions
    {:optional true,
     :doc
       "Specifies the permissions that this rule excludes from the set of denied\npermissions given by `denied_permissions`. If a permission appears in\n`denied_permissions` _and_ in `exception_permissions` then it will _not_ be\ndenied.\n\nThe excluded permissions can be specified using the same syntax as\n`denied_permissions`.\n\n`repeated string exception_permissions = 4;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:exceptionPrincipals
    {:optional true,
     :doc
       "The identities that are excluded from the deny rule, even if they are\nlisted in the `denied_principals`. For example, you could add a Google\ngroup to the `denied_principals`, then exclude specific users who belong to\nthat group.\n\nThis field can contain the same values as the `denied_principals` field,\nexcluding `principalSet://goog/public:all`, which represents all users on\nthe internet.\n\n`repeated string exception_principals = 2;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.iam-policy.v2.DenyRule"
                          {:gcp.iam-policy.v2/DenyRule schema})