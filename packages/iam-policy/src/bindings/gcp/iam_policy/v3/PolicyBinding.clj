;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PolicyBinding
  {:doc
     "<pre>\nIAM policy binding resource.\n</pre>\n\nProtobuf type {@code google.iam.v3.PolicyBinding}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.PolicyBinding"
   :gcp.dev/certification
     {:base-seed 1798637260660
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637260660 :standard 1798637260661 :stress 1798637260662}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:40.697215292Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   seq simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.type :as type]
            [gcp.global :as global])
  (:import [com.google.iam.v3 PolicyBinding PolicyBinding$Builder
            PolicyBinding$PolicyKind PolicyBinding$Target
            PolicyBinding$Target$Builder PolicyBinding$Target$TargetCase]
           [com.google.protobuf Timestamp]
           [com.google.type Expr]))

(declare from-edn
         to-edn
         PolicyKind-from-edn
         PolicyKind-to-edn
         Target$TargetCase-from-edn
         Target$TargetCase-to-edn
         Target-from-edn
         Target-to-edn)

(def PolicyKind-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe different policy kinds supported in this binding.\n</pre>\n\nProtobuf enum {@code google.iam.v3.PolicyBinding.PolicyKind}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-policy.v3/PolicyBinding.PolicyKind}
   "POLICY_KIND_UNSPECIFIED" "PRINCIPAL_ACCESS_BOUNDARY" "ACCESS"])

(def Target$TargetCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-policy.v3/PolicyBinding.Target.TargetCase} "PRINCIPAL_SET"
   "RESOURCE" "TARGET_NOT_SET"])

(defn ^PolicyBinding$Target Target-from-edn
  [arg]
  (let [builder (PolicyBinding$Target/newBuilder)]
    (cond (contains? arg :principalSet)
            (.setPrincipalSet builder (get arg :principalSet))
          (contains? arg :resource) (.setResource builder (get arg :resource)))
    (.build builder)))

(defn Target-to-edn
  [^PolicyBinding$Target arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getTargetCase arg))
                "PRINCIPAL_SET" (assoc res :principalSet (.getPrincipalSet arg))
                "RESOURCE" (assoc res :resource (.getResource arg))
                res)]
      res)))

(def Target-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe full resource name of the resource to which the policy will\nbe bound. Immutable once set.\n</pre>\n\nProtobuf type {@code google.iam.v3.PolicyBinding.Target}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.iam-policy.v3/PolicyBinding.Target}
   [:map {:closed true}
    [:principalSet
     {:optional true,
      :getter-doc
        "<pre>\nImmutable. The full resource name that's used for principal access\nboundary policy bindings. The principal set must be directly parented\nby the policy binding's parent or same as the parent if the target is a\nproject, folder, or organization.\n\nExamples:\n\n* For bindings parented by an organization:\n* Organization:\n`//cloudresourcemanager.googleapis.com/organizations/ORGANIZATION_ID`\n* Workforce Identity:\n`//iam.googleapis.com/locations/global/workforcePools/WORKFORCE_POOL_ID`\n* Workspace Identity:\n`//iam.googleapis.com/locations/global/workspace/WORKSPACE_ID`\n* For bindings parented by a folder:\n* Folder:\n`//cloudresourcemanager.googleapis.com/folders/FOLDER_ID`\n* For bindings parented by a project:\n* Project:\n* `//cloudresourcemanager.googleapis.com/projects/PROJECT_NUMBER`\n* `//cloudresourcemanager.googleapis.com/projects/PROJECT_ID`\n* Workload Identity Pool:\n`//iam.googleapis.com/projects/PROJECT_NUMBER/locations/LOCATION/workloadIdentityPools/WORKLOAD_POOL_ID`\n</pre>\n\n<code>string principal_set = 1 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@return The principalSet.",
      :setter-doc
        "<pre>\nImmutable. The full resource name that's used for principal access\nboundary policy bindings. The principal set must be directly parented\nby the policy binding's parent or same as the parent if the target is a\nproject, folder, or organization.\n\nExamples:\n\n* For bindings parented by an organization:\n* Organization:\n`//cloudresourcemanager.googleapis.com/organizations/ORGANIZATION_ID`\n* Workforce Identity:\n`//iam.googleapis.com/locations/global/workforcePools/WORKFORCE_POOL_ID`\n* Workspace Identity:\n`//iam.googleapis.com/locations/global/workspace/WORKSPACE_ID`\n* For bindings parented by a folder:\n* Folder:\n`//cloudresourcemanager.googleapis.com/folders/FOLDER_ID`\n* For bindings parented by a project:\n* Project:\n* `//cloudresourcemanager.googleapis.com/projects/PROJECT_NUMBER`\n* `//cloudresourcemanager.googleapis.com/projects/PROJECT_ID`\n* Workload Identity Pool:\n`//iam.googleapis.com/projects/PROJECT_NUMBER/locations/LOCATION/workloadIdentityPools/WORKLOAD_POOL_ID`\n</pre>\n\n<code>string principal_set = 1 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@param value The principalSet to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:resource
     {:optional true,
      :getter-doc
        "<pre>\nImmutable. The full resource name that's used for access policy\nbindings.\n\nExamples:\n\n* Organization:\n`//cloudresourcemanager.googleapis.com/organizations/ORGANIZATION_ID`\n* Folder: `//cloudresourcemanager.googleapis.com/folders/FOLDER_ID`\n* Project:\n* `//cloudresourcemanager.googleapis.com/projects/PROJECT_NUMBER`\n* `//cloudresourcemanager.googleapis.com/projects/PROJECT_ID`\n</pre>\n\n<code>string resource = 2 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@return The resource.",
      :setter-doc
        "<pre>\nImmutable. The full resource name that's used for access policy\nbindings.\n\nExamples:\n\n* Organization:\n`//cloudresourcemanager.googleapis.com/organizations/ORGANIZATION_ID`\n* Folder: `//cloudresourcemanager.googleapis.com/folders/FOLDER_ID`\n* Project:\n* `//cloudresourcemanager.googleapis.com/projects/PROJECT_NUMBER`\n* `//cloudresourcemanager.googleapis.com/projects/PROJECT_ID`\n</pre>\n\n<code>string resource = 2 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@param value The resource to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:principalSet :resource}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:principalSet :resource}))
                 1)))]])

(defn ^PolicyBinding from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/PolicyBinding arg :from-edn)
  (let [builder (PolicyBinding/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :condition))
      (.setCondition builder (type/Expr-from-edn (get arg :condition))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :policy)) (.setPolicy builder (get arg :policy)))
    (when (some? (get arg :policyKind))
      (.setPolicyKind builder
                      (PolicyBinding$PolicyKind/valueOf (get arg :policyKind))))
    (when (some? (get arg :policyUid))
      (.setPolicyUid builder (get arg :policyUid)))
    (when (some? (get arg :target))
      (.setTarget builder (Target-from-edn (get arg :target))))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^PolicyBinding arg]
  (when arg
    (let [res (cond-> {:policy (.getPolicy arg),
                       :target (Target-to-edn (.getTarget arg))}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCondition arg) (assoc :condition
                                      (type/Expr-to-edn (.getCondition arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getDisplayName arg)
                         (not= ""))
                  (assoc :displayName (.getDisplayName arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getPolicyKind arg) (assoc :policyKind
                                       (.name (.getPolicyKind arg)))
                (some->> (.getPolicyUid arg)
                         (not= ""))
                  (assoc :policyUid (.getPolicyUid arg))
                (some->> (.getUid arg)
                         (not= ""))
                  (assoc :uid (.getUid arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.iam-policy.v3/PolicyBinding res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nIAM policy binding resource.\n</pre>\n\nProtobuf type {@code google.iam.v3.PolicyBinding}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/PolicyBinding}
   [:annotations
    {:optional true,
     :getter-doc
       "<pre>\nOptional. User-defined annotations. See\nhttps://google.aip.dev/148#annotations for more details such as format and\nsize limitations\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. User-defined annotations. See\nhttps://google.aip.dev/148#annotations for more details such as format and\nsize limitations\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:condition
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The condition to apply to the policy binding. When set, the\n`expression` field in the `Expr` must include from 1 to 10 subexpressions,\njoined by the\n\"||\"(Logical OR), \"&amp;&amp;\"(Logical AND) or \"!\"(Logical NOT) operators and\ncannot contain more than 250 characters.\n\nThe condition is currently only supported when bound to policies of kind\nprincipal access boundary.\n\nWhen the bound policy is a principal access boundary policy, the only\nsupported attributes in any subexpression are `principal.type` and\n`principal.subject`. An example expression is: \"principal.type ==\n'iam.googleapis.com/ServiceAccount'\" or \"principal.subject ==\n'bob&#64;example.com'\".\n\nAllowed operations for `principal.subject`:\n\n- `principal.subject == &lt;principal subject string&gt;`\n- `principal.subject != &lt;principal subject string&gt;`\n- `principal.subject in [&lt;list of principal subjects&gt;]`\n- `principal.subject.startsWith(&lt;string&gt;)`\n- `principal.subject.endsWith(&lt;string&gt;)`\n\nAllowed operations for `principal.type`:\n\n- `principal.type == &lt;principal type string&gt;`\n- `principal.type != &lt;principal type string&gt;`\n- `principal.type in [&lt;list of principal types&gt;]`\n\nSupported principal types are workspace, workforce pool, workload pool,\nservice account, and agent identity. Allowed string must be one of:\n\n- `iam.googleapis.com/WorkspaceIdentity`\n- `iam.googleapis.com/WorkforcePoolIdentity`\n- `iam.googleapis.com/WorkloadPoolIdentity`\n- `iam.googleapis.com/ServiceAccount`\n- `iam.googleapis.com/AgentPoolIdentity` (available in Preview)\n</pre>\n\n<code>.google.type.Expr condition = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The condition.",
     :setter-doc
       "<pre>\nOptional. The condition to apply to the policy binding. When set, the\n`expression` field in the `Expr` must include from 1 to 10 subexpressions,\njoined by the\n\"||\"(Logical OR), \"&amp;&amp;\"(Logical AND) or \"!\"(Logical NOT) operators and\ncannot contain more than 250 characters.\n\nThe condition is currently only supported when bound to policies of kind\nprincipal access boundary.\n\nWhen the bound policy is a principal access boundary policy, the only\nsupported attributes in any subexpression are `principal.type` and\n`principal.subject`. An example expression is: \"principal.type ==\n'iam.googleapis.com/ServiceAccount'\" or \"principal.subject ==\n'bob&#64;example.com'\".\n\nAllowed operations for `principal.subject`:\n\n- `principal.subject == &lt;principal subject string&gt;`\n- `principal.subject != &lt;principal subject string&gt;`\n- `principal.subject in [&lt;list of principal subjects&gt;]`\n- `principal.subject.startsWith(&lt;string&gt;)`\n- `principal.subject.endsWith(&lt;string&gt;)`\n\nAllowed operations for `principal.type`:\n\n- `principal.type == &lt;principal type string&gt;`\n- `principal.type != &lt;principal type string&gt;`\n- `principal.type in [&lt;list of principal types&gt;]`\n\nSupported principal types are workspace, workforce pool, workload pool,\nservice account, and agent identity. Allowed string must be one of:\n\n- `iam.googleapis.com/WorkspaceIdentity`\n- `iam.googleapis.com/WorkforcePoolIdentity`\n- `iam.googleapis.com/WorkloadPoolIdentity`\n- `iam.googleapis.com/ServiceAccount`\n- `iam.googleapis.com/AgentPoolIdentity` (available in Preview)\n</pre>\n\n<code>.google.type.Expr condition = 8 [(.google.api.field_behavior) = OPTIONAL];</code>"}
    :gcp.foreign.com.google.type/Expr]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the policy binding was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:displayName
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The description of the policy binding. Must be less than or equal\nto 63 characters.\n</pre>\n\n<code>string display_name = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The displayName.",
     :setter-doc
       "<pre>\nOptional. The description of the policy binding. Must be less than or equal\nto 63 characters.\n</pre>\n\n<code>string display_name = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The displayName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The etag for the policy binding.\nIf this is provided on update, it must match the server's etag.\n</pre>\n\n<code>string etag = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. The etag for the policy binding.\nIf this is provided on update, it must match the server's etag.\n</pre>\n\n<code>string etag = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nIdentifier. The name of the policy binding, in the format\n`{binding_parent/locations/{location}/policyBindings/{policy_binding_id}`.\nThe binding parent is the closest Resource Manager resource (project,\nfolder, or organization) to the binding target.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `projects/{project_number}/locations/{location}/policyBindings/{policy_binding_id}`\n* `folders/{folder_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `organizations/{organization_id}/locations/{location}/policyBindings/{policy_binding_id}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nIdentifier. The name of the policy binding, in the format\n`{binding_parent/locations/{location}/policyBindings/{policy_binding_id}`.\nThe binding parent is the closest Resource Manager resource (project,\nfolder, or organization) to the binding target.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `projects/{project_number}/locations/{location}/policyBindings/{policy_binding_id}`\n* `folders/{folder_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `organizations/{organization_id}/locations/{location}/policyBindings/{policy_binding_id}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:policy
    {:getter-doc
       "<pre>\nRequired. Immutable. The resource name of the policy to be bound. The\nbinding parent and policy must belong to the same organization.\n</pre>\n\n<code>\nstring policy = 7 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The policy.",
     :setter-doc
       "<pre>\nRequired. Immutable. The resource name of the policy to be bound. The\nbinding parent and policy must belong to the same organization.\n</pre>\n\n<code>\nstring policy = 7 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = REQUIRED];\n</code>\n\n@param value The policy to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:policyKind
    {:optional true,
     :getter-doc
       "<pre>\nImmutable. The kind of the policy to attach in this binding. This field\nmust be one of the following:\n\n- Left empty (will be automatically set to the policy kind)\n- The input policy kind\n</pre>\n\n<code>\n.google.iam.v3.PolicyBinding.PolicyKind policy_kind = 11 [(.google.api.field_behavior) = IMMUTABLE];\n</code>\n\n@return The policyKind.",
     :setter-doc
       "<pre>\nImmutable. The kind of the policy to attach in this binding. This field\nmust be one of the following:\n\n- Left empty (will be automatically set to the policy kind)\n- The input policy kind\n</pre>\n\n<code>\n.google.iam.v3.PolicyBinding.PolicyKind policy_kind = 11 [(.google.api.field_behavior) = IMMUTABLE];\n</code>\n\n@param value The policyKind to set.\n@return This builder for chaining."}
    [:enum {:closed true} "POLICY_KIND_UNSPECIFIED" "PRINCIPAL_ACCESS_BOUNDARY"
     "ACCESS"]]
   [:policyUid
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The globally unique ID of the policy to be bound.\n</pre>\n\n<code>string policy_uid = 12 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The policyUid."}
    [:string {:min 1, :gen/max 1}]]
   [:target
    {:getter-doc
       "<pre>\nRequired. Immutable. The full resource name of the resource to which the\npolicy will be bound. Immutable once set.\n</pre>\n\n<code>\n.google.iam.v3.PolicyBinding.Target target = 6 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The target.",
     :setter-doc
       "<pre>\nRequired. Immutable. The full resource name of the resource to which the\npolicy will be bound. Immutable once set.\n</pre>\n\n<code>\n.google.iam.v3.PolicyBinding.Target target = 6 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = REQUIRED];\n</code>"}
    [:ref :gcp.iam-policy.v3/PolicyBinding.Target]]
   [:uid
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The globally unique ID of the policy binding. Assigned when\nthe policy binding is created.\n</pre>\n\n<code>\nstring uid = 2 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.field_info) = { ... }\n</code>\n\n@return The uid."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the policy binding was most recently updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry!
  "gcp.iam-policy.v3.PolicyBinding"
  {:gcp.iam-policy.v3/PolicyBinding schema,
   :gcp.iam-policy.v3/PolicyBinding.PolicyKind PolicyKind-schema,
   :gcp.iam-policy.v3/PolicyBinding.Target Target-schema,
   :gcp.iam-policy.v3/PolicyBinding.Target.TargetCase Target$TargetCase-schema})