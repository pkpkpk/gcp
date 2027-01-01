;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.AccessPolicy
  {:doc
     "<pre>\nAn IAM access policy resource.\n</pre>\n\nProtobuf type {@code google.iam.v3.AccessPolicy}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.AccessPolicy"
   :gcp.dev/certification
     {:base-seed 1798637261328
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261328 :standard 1798637261329 :stress 1798637261330}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.366070824Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.iam-policy.v3.AccessPolicyDetails :as AccessPolicyDetails])
  (:import [com.google.iam.v3 AccessPolicy AccessPolicy$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^AccessPolicy from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/AccessPolicy arg :from-edn)
  (let [builder (AccessPolicy/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :details))
      (.setDetails builder (AccessPolicyDetails/from-edn (get arg :details))))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^AccessPolicy arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasDetails arg) (assoc :details
                                    (AccessPolicyDetails/to-edn (.getDetails
                                                                  arg)))
                (some->> (.getDisplayName arg)
                         (not= ""))
                  (assoc :displayName (.getDisplayName arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getUid arg)
                         (not= ""))
                  (assoc :uid (.getUid arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.iam-policy.v3/AccessPolicy res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAn IAM access policy resource.\n</pre>\n\nProtobuf type {@code google.iam.v3.AccessPolicy}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/AccessPolicy}
   [:annotations
    {:optional true,
     :getter-doc
       "<pre>\nOptional. User defined annotations. See\nhttps://google.aip.dev/148#annotations for more details such as format and\nsize limitations\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. User defined annotations. See\nhttps://google.aip.dev/148#annotations for more details such as format and\nsize limitations\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the access policy was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:details
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The details for the access policy.\n</pre>\n\n<code>.google.iam.v3.AccessPolicyDetails details = 8 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The details.",
     :setter-doc
       "<pre>\nOptional. The details for the access policy.\n</pre>\n\n<code>\n.google.iam.v3.AccessPolicyDetails details = 8 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.iam-policy.v3/AccessPolicyDetails]
   [:displayName
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The description of the access policy. Must be less than\nor equal to 63 characters.\n</pre>\n\n<code>string display_name = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The displayName.",
     :setter-doc
       "<pre>\nOptional. The description of the access policy. Must be less than\nor equal to 63 characters.\n</pre>\n\n<code>string display_name = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The displayName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The etag for the access policy.\nIf this is provided on update, it must match the server's etag.\n</pre>\n\n<code>string etag = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. The etag for the access policy.\nIf this is provided on update, it must match the server's etag.\n</pre>\n\n<code>string etag = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nIdentifier. The resource name of the access policy.\n\nThe following formats are supported:\n\n* `projects/{project_id}/locations/{location}/accessPolicies/{policy_id}`\n* `projects/{project_number}/locations/{location}/accessPolicies/{policy_id}`\n* `folders/{folder_id}/locations/{location}/accessPolicies/{policy_id}`\n* `organizations/{organization_id}/locations/{location}/accessPolicies/{policy_id}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nIdentifier. The resource name of the access policy.\n\nThe following formats are supported:\n\n* `projects/{project_id}/locations/{location}/accessPolicies/{policy_id}`\n* `projects/{project_number}/locations/{location}/accessPolicies/{policy_id}`\n* `folders/{folder_id}/locations/{location}/accessPolicies/{policy_id}`\n* `organizations/{organization_id}/locations/{location}/accessPolicies/{policy_id}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:uid
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The globally unique ID of the access policy.\n</pre>\n\n<code>\nstring uid = 2 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.field_info) = { ... }\n</code>\n\n@return The uid."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the access policy was most recently\nupdated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.iam-policy.v3.AccessPolicy"
                          {:gcp.iam-policy.v3/AccessPolicy schema})