;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.Policy
  {:doc
     "<pre>\nData for an IAM policy.\n</pre>\n\nProtobuf type {@code google.iam.v2.Policy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.Policy"
   :gcp.dev/certification
     {:base-seed 1798637261543
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261543 :standard 1798637261544 :stress 1798637261545}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.591302234Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.iam-policy.v2.PolicyRule :as PolicyRule])
  (:import [com.google.iam.v2 Policy Policy$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^Policy from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/Policy arg :from-edn)
  (let [builder (Policy/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :deleteTime))
      (.setDeleteTime builder
                      (protobuf/Timestamp-from-edn (get arg :deleteTime))))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :managingAuthority))
      (.setManagingAuthority builder (get arg :managingAuthority)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :rules))
      (.addAllRules builder (mapv PolicyRule/from-edn (get arg :rules))))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^Policy arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasDeleteTime arg) (assoc :deleteTime
                                       (protobuf/Timestamp-to-edn
                                         (.getDeleteTime arg)))
                (some->> (.getDisplayName arg)
                         (not= ""))
                  (assoc :displayName (.getDisplayName arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (some->> (.getKind arg)
                         (not= ""))
                  (assoc :kind (.getKind arg))
                (some->> (.getManagingAuthority arg)
                         (not= ""))
                  (assoc :managingAuthority (.getManagingAuthority arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (seq (.getRulesList arg))
                  (assoc :rules (mapv PolicyRule/to-edn (.getRulesList arg)))
                (some->> (.getUid arg)
                         (not= ""))
                  (assoc :uid (.getUid arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.iam-policy.v2/Policy res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nData for an IAM policy.\n</pre>\n\nProtobuf type {@code google.iam.v2.Policy}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/Policy}
   [:annotations
    {:optional true,
     :getter-doc
       "<pre>\nA key-value map to store arbitrary metadata for the `Policy`. Keys\ncan be up to 63 characters. Values can be up to 255 characters.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5;</code>",
     :setter-doc
       "<pre>\nA key-value map to store arbitrary metadata for the `Policy`. Keys\ncan be up to 63 characters. Values can be up to 255 characters.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the `Policy` was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:deleteTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the `Policy` was deleted. Empty if the policy is not deleted.\n</pre>\n\n<code>.google.protobuf.Timestamp delete_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The deleteTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:displayName
    {:optional true,
     :getter-doc
       "<pre>\nA user-specified description of the `Policy`. This value can be up to 63\ncharacters.\n</pre>\n\n<code>string display_name = 4;</code>\n\n@return The displayName.",
     :setter-doc
       "<pre>\nA user-specified description of the `Policy`. This value can be up to 63\ncharacters.\n</pre>\n\n<code>string display_name = 4;</code>\n\n@param value The displayName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nAn opaque tag that identifies the current version of the `Policy`. IAM uses\nthis value to help manage concurrent updates, so they do not cause one\nupdate to be overwritten by another.\n\nIf this field is present in a [CreatePolicy][] request, the value is\nignored.\n</pre>\n\n<code>string etag = 6;</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nAn opaque tag that identifies the current version of the `Policy`. IAM uses\nthis value to help manage concurrent updates, so they do not cause one\nupdate to be overwritten by another.\n\nIf this field is present in a [CreatePolicy][] request, the value is\nignored.\n</pre>\n\n<code>string etag = 6;</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The kind of the `Policy`. Always contains the value `DenyPolicy`.\n</pre>\n\n<code>string kind = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The kind."}
    [:string {:min 1, :gen/max 1}]]
   [:managingAuthority
    {:optional true,
     :getter-doc
       "<pre>\nImmutable. Specifies that this policy is managed by an authority and can only be\nmodified by that authority. Usage is restricted.\n</pre>\n\n<code>string managing_authority = 11 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@return The managingAuthority.",
     :setter-doc
       "<pre>\nImmutable. Specifies that this policy is managed by an authority and can only be\nmodified by that authority. Usage is restricted.\n</pre>\n\n<code>string managing_authority = 11 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@param value The managingAuthority to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nImmutable. The resource name of the `Policy`, which must be unique. Format:\n`policies/{attachment_point}/denypolicies/{policy_id}`\n\n\nThe attachment point is identified by its URL-encoded full resource name,\nwhich means that the forward-slash character, `/`, must be written as\n`%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-deny-policy`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, requests can use the alphanumeric or the numeric ID.\nResponses always contain the numeric ID.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nImmutable. The resource name of the `Policy`, which must be unique. Format:\n`policies/{attachment_point}/denypolicies/{policy_id}`\n\n\nThe attachment point is identified by its URL-encoded full resource name,\nwhich means that the forward-slash character, `/`, must be written as\n`%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-deny-policy`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, requests can use the alphanumeric or the numeric ID.\nResponses always contain the numeric ID.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:rules
    {:optional true,
     :getter-doc
       "<pre>\nA list of rules that specify the behavior of the `Policy`. All of the rules\nshould be of the `kind` specified in the `Policy`.\n</pre>\n\n<code>repeated .google.iam.v2.PolicyRule rules = 10;</code>",
     :setter-doc
       "<pre>\nA list of rules that specify the behavior of the `Policy`. All of the rules\nshould be of the `kind` specified in the `Policy`.\n</pre>\n\n<code>repeated .google.iam.v2.PolicyRule rules = 10;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v2/PolicyRule]]
   [:uid
    {:optional true,
     :getter-doc
       "<pre>\nImmutable. The globally unique ID of the `Policy`. Assigned automatically when the\n`Policy` is created.\n</pre>\n\n<code>string uid = 2 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@return The uid.",
     :setter-doc
       "<pre>\nImmutable. The globally unique ID of the `Policy`. Assigned automatically when the\n`Policy` is created.\n</pre>\n\n<code>string uid = 2 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@param value The uid to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the `Policy` was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.iam-policy.v2.Policy"
                          {:gcp.iam-policy.v2/Policy schema})