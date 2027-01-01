;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Policy
  {:doc
     "<pre>\nAn Identity and Access Management (IAM) policy, which specifies access\ncontrols for Google Cloud resources.\n\n\nA `Policy` is a collection of `bindings`. A `binding` binds one or more\n`members`, or principals, to a single `role`. Principals can be user\naccounts, service accounts, Google groups, and domains (such as G Suite). A\n`role` is a named list of permissions; each `role` can be an IAM predefined\nrole or a user-created custom role.\n\nFor some types of Google Cloud resources, a `binding` can also specify a\n`condition`, which is a logical expression that allows access to a resource\nonly if the expression evaluates to `true`. A condition can add constraints\nbased on attributes of the request, the resource, or both. To learn which\nresources support conditions in their IAM policies, see the\n[IAM documentation](https://cloud.google.com/iam/help/conditions/resource-policies).\n\n**JSON example:**\n\n```\n{\n\"bindings\": [\n{\n\"role\": \"roles/resourcemanager.organizationAdmin\",\n\"members\": [\n\"user:mike&#64;example.com\",\n\"group:admins&#64;example.com\",\n\"domain:google.com\",\n\"serviceAccount:my-project-id&#64;appspot.gserviceaccount.com\"\n]\n},\n{\n\"role\": \"roles/resourcemanager.organizationViewer\",\n\"members\": [\n\"user:eve&#64;example.com\"\n],\n\"condition\": {\n\"title\": \"expirable access\",\n\"description\": \"Does not grant access after Sep 2020\",\n\"expression\": \"request.time &lt; timestamp('2020-10-01T00:00:00.000Z')\",\n}\n}\n],\n\"etag\": \"BwWWja0YfJA=\",\n\"version\": 3\n}\n```\n\n**YAML example:**\n\n```\nbindings:\n- members:\n- user:mike&#64;example.com\n- group:admins&#64;example.com\n- domain:google.com\n- serviceAccount:my-project-id&#64;appspot.gserviceaccount.com\nrole: roles/resourcemanager.organizationAdmin\n- members:\n- user:eve&#64;example.com\nrole: roles/resourcemanager.organizationViewer\ncondition:\ntitle: expirable access\ndescription: Does not grant access after Sep 2020\nexpression: request.time &lt; timestamp('2020-10-01T00:00:00.000Z')\netag: BwWWja0YfJA=\nversion: 3\n```\n\nFor a description of IAM and its features, see the\n[IAM documentation](https://cloud.google.com/iam/docs/).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Policy}"
   :file-git-sha "e250d1a16e480b91630553dcc8bf9ac823db5b6a"
   :fqcn "com.google.cloud.compute.v1.Policy"
   :gcp.dev/certification
     {:base-seed 1798810102392
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102392 :standard 1798810102393 :stress 1798810102394}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.410615875Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.compute.v1.AuditConfig :as AuditConfig]
            [gcp.compute.v1.Binding :as Binding]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Policy Policy$Builder]))

(declare from-edn to-edn)

(defn ^Policy from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Policy arg :from-edn)
  (let [builder (Policy/newBuilder)]
    (when (seq (get arg :auditConfigs))
      (.addAllAuditConfigs builder
                           (mapv AuditConfig/from-edn (get arg :auditConfigs))))
    (when (seq (get arg :bindings))
      (.addAllBindings builder (mapv Binding/from-edn (get arg :bindings))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :version))
      (.setVersion builder (int (get arg :version))))
    (.build builder)))

(defn to-edn
  [^Policy arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAuditConfigsList arg))
                  (assoc :auditConfigs
                    (mapv AuditConfig/to-edn (.getAuditConfigsList arg)))
                (seq (.getBindingsList arg))
                  (assoc :bindings (mapv Binding/to-edn (.getBindingsList arg)))
                (.hasEtag arg) (assoc :etag (.getEtag arg))
                (.hasVersion arg) (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.compute.v1/Policy res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAn Identity and Access Management (IAM) policy, which specifies access\ncontrols for Google Cloud resources.\n\n\nA `Policy` is a collection of `bindings`. A `binding` binds one or more\n`members`, or principals, to a single `role`. Principals can be user\naccounts, service accounts, Google groups, and domains (such as G Suite). A\n`role` is a named list of permissions; each `role` can be an IAM predefined\nrole or a user-created custom role.\n\nFor some types of Google Cloud resources, a `binding` can also specify a\n`condition`, which is a logical expression that allows access to a resource\nonly if the expression evaluates to `true`. A condition can add constraints\nbased on attributes of the request, the resource, or both. To learn which\nresources support conditions in their IAM policies, see the\n[IAM documentation](https://cloud.google.com/iam/help/conditions/resource-policies).\n\n**JSON example:**\n\n```\n{\n\"bindings\": [\n{\n\"role\": \"roles/resourcemanager.organizationAdmin\",\n\"members\": [\n\"user:mike&#64;example.com\",\n\"group:admins&#64;example.com\",\n\"domain:google.com\",\n\"serviceAccount:my-project-id&#64;appspot.gserviceaccount.com\"\n]\n},\n{\n\"role\": \"roles/resourcemanager.organizationViewer\",\n\"members\": [\n\"user:eve&#64;example.com\"\n],\n\"condition\": {\n\"title\": \"expirable access\",\n\"description\": \"Does not grant access after Sep 2020\",\n\"expression\": \"request.time &lt; timestamp('2020-10-01T00:00:00.000Z')\",\n}\n}\n],\n\"etag\": \"BwWWja0YfJA=\",\n\"version\": 3\n}\n```\n\n**YAML example:**\n\n```\nbindings:\n- members:\n- user:mike&#64;example.com\n- group:admins&#64;example.com\n- domain:google.com\n- serviceAccount:my-project-id&#64;appspot.gserviceaccount.com\nrole: roles/resourcemanager.organizationAdmin\n- members:\n- user:eve&#64;example.com\nrole: roles/resourcemanager.organizationViewer\ncondition:\ntitle: expirable access\ndescription: Does not grant access after Sep 2020\nexpression: request.time &lt; timestamp('2020-10-01T00:00:00.000Z')\netag: BwWWja0YfJA=\nversion: 3\n```\n\nFor a description of IAM and its features, see the\n[IAM documentation](https://cloud.google.com/iam/docs/).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Policy}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Policy}
   [:auditConfigs
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies cloud audit logging configuration for this policy.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AuditConfig audit_configs = 328080653;</code>",
     :setter-doc
       "<pre>\nSpecifies cloud audit logging configuration for this policy.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AuditConfig audit_configs = 328080653;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AuditConfig]]
   [:bindings
    {:optional true,
     :getter-doc
       "<pre>\nAssociates a list of `members`, or principals, with a `role`. Optionally,\nmay specify a `condition` that determines how and when the `bindings` are\napplied. Each of the `bindings` must contain at least one principal.\n\nThe `bindings` in a `Policy` can refer to up to 1,500 principals; up to 250\nof these principals can be Google groups. Each occurrence of a principal\ncounts towards these limits. For example, if the `bindings` grant 50\ndifferent roles to `user:alice&#64;example.com`, and not to any other\nprincipal, then you can add another 1,450 principals to the `bindings` in\nthe `Policy`.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Binding bindings = 403251854;</code>",
     :setter-doc
       "<pre>\nAssociates a list of `members`, or principals, with a `role`. Optionally,\nmay specify a `condition` that determines how and when the `bindings` are\napplied. Each of the `bindings` must contain at least one principal.\n\nThe `bindings` in a `Policy` can refer to up to 1,500 principals; up to 250\nof these principals can be Google groups. Each occurrence of a principal\ncounts towards these limits. For example, if the `bindings` grant 50\ndifferent roles to `user:alice&#64;example.com`, and not to any other\nprincipal, then you can add another 1,450 principals to the `bindings` in\nthe `Policy`.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Binding bindings = 403251854;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Binding]]
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\n`etag` is used for optimistic concurrency control as a way to help\nprevent simultaneous updates of a policy from overwriting each other.\nIt is strongly suggested that systems make use of the `etag` in the\nread-modify-write cycle to perform policy updates in order to avoid race\nconditions: An `etag` is returned in the response to `getIamPolicy`, and\nsystems are expected to put that etag in the request to `setIamPolicy` to\nensure that their change will be applied to the same version of the policy.\n\n**Important:** If you use IAM Conditions, you must include the `etag` field\nwhenever you call `setIamPolicy`. If you omit this field, then IAM allows\nyou to overwrite a version `3` policy with a version `1` policy, and all of\nthe conditions in the version `3` policy are lost.\n</pre>\n\n<code>optional string etag = 3123477;</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\n`etag` is used for optimistic concurrency control as a way to help\nprevent simultaneous updates of a policy from overwriting each other.\nIt is strongly suggested that systems make use of the `etag` in the\nread-modify-write cycle to perform policy updates in order to avoid race\nconditions: An `etag` is returned in the response to `getIamPolicy`, and\nsystems are expected to put that etag in the request to `setIamPolicy` to\nensure that their change will be applied to the same version of the policy.\n\n**Important:** If you use IAM Conditions, you must include the `etag` field\nwhenever you call `setIamPolicy`. If you omit this field, then IAM allows\nyou to overwrite a version `3` policy with a version `1` policy, and all of\nthe conditions in the version `3` policy are lost.\n</pre>\n\n<code>optional string etag = 3123477;</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the format of the policy.\n\nValid values are `0`, `1`, and `3`. Requests that specify an invalid value\nare rejected.\n\nAny operation that affects conditional role bindings must specify version\n`3`. This requirement applies to the following operations:\n\n* Getting a policy that includes a conditional role binding\n* Adding a conditional role binding to a policy\n* Changing a conditional role binding in a policy\n* Removing any role binding, with or without a condition, from a policy\nthat includes conditions\n\n**Important:** If you use IAM Conditions, you must include the `etag` field\nwhenever you call `setIamPolicy`. If you omit this field, then IAM allows\nyou to overwrite a version `3` policy with a version `1` policy, and all of\nthe conditions in the version `3` policy are lost.\n\nIf a policy does not include any conditions, operations on that policy may\nspecify any valid version or leave the field unset.\n\nTo learn which resources support conditions in their IAM policies, see the\n[IAM documentation](https://cloud.google.com/iam/help/conditions/resource-policies).\n</pre>\n\n<code>optional int32 version = 351608024;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nSpecifies the format of the policy.\n\nValid values are `0`, `1`, and `3`. Requests that specify an invalid value\nare rejected.\n\nAny operation that affects conditional role bindings must specify version\n`3`. This requirement applies to the following operations:\n\n* Getting a policy that includes a conditional role binding\n* Adding a conditional role binding to a policy\n* Changing a conditional role binding in a policy\n* Removing any role binding, with or without a condition, from a policy\nthat includes conditions\n\n**Important:** If you use IAM Conditions, you must include the `etag` field\nwhenever you call `setIamPolicy`. If you omit this field, then IAM allows\nyou to overwrite a version `3` policy with a version `1` policy, and all of\nthe conditions in the version `3` policy are lost.\n\nIf a policy does not include any conditions, operations on that policy may\nspecify any valid version or leave the field unset.\n\nTo learn which resources support conditions in their IAM policies, see the\n[IAM documentation](https://cloud.google.com/iam/help/conditions/resource-policies).\n</pre>\n\n<code>optional int32 version = 351608024;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.compute.v1.Policy"
                          {:gcp.compute.v1/Policy schema})