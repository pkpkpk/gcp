;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Binding
  {:doc
     "Associates `members`, or principals, with a `role`.\n\nProtobuf type `google.cloud.compute.v1.Binding`"
   :file-git-sha "e250d1a16e480b91630553dcc8bf9ac823db5b6a"
   :fqcn "com.google.cloud.compute.v1.Binding"
   :gcp.dev/certification
     {:base-seed 1798842828379
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828379 :standard 1798842828380 :stress 1798842828381}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.389404049Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.compute.v1.Expr :as Expr]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Binding Binding$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^Binding from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Binding arg :from-edn)
  (let [builder (Binding/newBuilder)]
    (when (some? (get arg :condition))
      (.setCondition builder (Expr/from-edn (get arg :condition))))
    (when (seq (get arg :members))
      (.addAllMembers builder (seq (get arg :members))))
    (when (some? (get arg :role)) (.setRole builder (get arg :role)))
    (.build builder)))

(defn to-edn
  [^Binding arg]
  (when arg
    (let [res (cond-> {}
                (.hasCondition arg) (assoc :condition
                                      (Expr/to-edn (.getCondition arg)))
                (seq (.getMembersList arg))
                  (assoc :members
                    (protobuf/ProtocolStringList-to-edn (.getMembersList arg)))
                (.hasRole arg) (assoc :role (.getRole arg)))]
      (global/strict! :gcp.compute.v1/Binding res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Associates `members`, or principals, with a `role`.\n\nProtobuf type `google.cloud.compute.v1.Binding`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Binding}
   [:condition
    {:optional true,
     :doc
       "The condition that is associated with this binding.\n\nIf the condition evaluates to `true`, then this binding applies to the\ncurrent request.\n\nIf the condition evaluates to `false`, then this binding does not apply to\nthe current request. However, a different role binding might grant the same\nrole to one or more of the principals in this binding.\n\nTo learn which resources support conditions in their IAM policies, see the\n[IAM\ndocumentation](https://cloud.google.com/iam/help/conditions/resource-policies).\n\n`optional .google.cloud.compute.v1.Expr condition = 212430107;`"}
    :gcp.compute.v1/Expr]
   [:members
    {:optional true,
     :doc
       "Specifies the principals requesting access for a Google Cloud resource.\n`members` can have the following values:\n\n* `allUsers`: A special identifier that represents anyone who is\non the internet; with or without a Google account.\n\n* `allAuthenticatedUsers`: A special identifier that represents anyone\nwho is authenticated with a Google account or a service account.\nDoes not include identities that come from external identity providers\n(IdPs) through identity federation.\n\n* `user:{emailid}`: An email address that represents a specific Google\naccount. For example, `alice&#64;example.com` .\n\n* `serviceAccount:{emailid}`: An email address that represents a Google\nservice account. For example,\n`my-other-app&#64;appspot.gserviceaccount.com`.\n\n* `serviceAccount:{projectid}.svc.id.goog[{namespace}/{kubernetes-sa}]`: An\nidentifier for a\n[Kubernetes service\naccount](https://cloud.google.com/kubernetes-engine/docs/how-to/kubernetes-service-accounts).\nFor example, `my-project.svc.id.goog[my-namespace/my-kubernetes-sa]`.\n\n* `group:{emailid}`: An email address that represents a Google group.\nFor example, `admins&#64;example.com`.\n\n* `domain:{domain}`: The G Suite domain (primary) that represents all the\nusers of that domain. For example, `google.com` or `example.com`.\n\n* `principal://iam.googleapis.com/locations/global/workforcePools/{pool_id}/subject/{subject_attribute_value}`:\nA single identity in a workforce identity pool.\n\n* `principalSet://iam.googleapis.com/locations/global/workforcePools/{pool_id}/group/{group_id}`:\nAll workforce identities in a group.\n\n* `principalSet://iam.googleapis.com/locations/global/workforcePools/{pool_id}/attribute.{attribute_name}/{attribute_value}`:\nAll workforce identities with a specific attribute value.\n\n* `principalSet://iam.googleapis.com/locations/global/workforcePools/{pool_id}/*`:\nAll identities in a workforce identity pool.\n\n* `principal://iam.googleapis.com/projects/{project_number}/locations/global/workloadIdentityPools/{pool_id}/subject/{subject_attribute_value}`:\nA single identity in a workload identity pool.\n\n* `principalSet://iam.googleapis.com/projects/{project_number}/locations/global/workloadIdentityPools/{pool_id}/group/{group_id}`:\nA workload identity pool group.\n\n* `principalSet://iam.googleapis.com/projects/{project_number}/locations/global/workloadIdentityPools/{pool_id}/attribute.{attribute_name}/{attribute_value}`:\nAll identities in a workload identity pool with a certain attribute.\n\n* `principalSet://iam.googleapis.com/projects/{project_number}/locations/global/workloadIdentityPools/{pool_id}/*`:\nAll identities in a workload identity pool.\n\n* `deleted:user:{emailid}?uid={uniqueid}`: An email address (plus unique\nidentifier) representing a user that has been recently deleted. For\nexample, `alice&#64;example.com?uid=123456789012345678901`. If the user is\nrecovered, this value reverts to `user:{emailid}` and the recovered user\nretains the role in the binding.\n\n* `deleted:serviceAccount:{emailid}?uid={uniqueid}`: An email address (plus\nunique identifier) representing a service account that has been recently\ndeleted. For example,\n`my-other-app&#64;appspot.gserviceaccount.com?uid=123456789012345678901`.\nIf the service account is undeleted, this value reverts to\n`serviceAccount:{emailid}` and the undeleted service account retains the\nrole in the binding.\n\n* `deleted:group:{emailid}?uid={uniqueid}`: An email address (plus unique\nidentifier) representing a Google group that has been recently\ndeleted. For example, `admins&#64;example.com?uid=123456789012345678901`. If\nthe group is recovered, this value reverts to `group:{emailid}` and the\nrecovered group retains the role in the binding.\n\n* `deleted:principal://iam.googleapis.com/locations/global/workforcePools/{pool_id}/subject/{subject_attribute_value}`:\nDeleted single identity in a workforce identity pool. For example,\n`deleted:principal://iam.googleapis.com/locations/global/workforcePools/my-pool-id/subject/my-subject-attribute-value`.\n\n`repeated string members = 412010777;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:role
    {:optional true,
     :doc
       "Role that is assigned to the list of `members`, or principals.\nFor example, `roles/viewer`, `roles/editor`, or `roles/owner`.\n\nFor an overview of the IAM roles and permissions, see the\n[IAM documentation](https://cloud.google.com/iam/docs/roles-overview). For\na list of the available pre-defined roles, see\n[here](https://cloud.google.com/iam/docs/understanding-roles).\n\n`optional string role = 3506294;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Binding"
                          {:gcp.compute.v1/Binding schema})