;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.CreateAccessPolicyRequest
  {:doc
     "<pre>\nRequest message for CreateAccessPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.CreateAccessPolicyRequest}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.CreateAccessPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798637261707
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261707 :standard 1798637261708 :stress 1798637261709}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.746093554Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.AccessPolicy :as AccessPolicy])
  (:import [com.google.iam.v3 CreateAccessPolicyRequest
            CreateAccessPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateAccessPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/CreateAccessPolicyRequest arg :from-edn)
  (let [builder (CreateAccessPolicyRequest/newBuilder)]
    (when (some? (get arg :accessPolicy))
      (.setAccessPolicy builder
                        (AccessPolicy/from-edn (get arg :accessPolicy))))
    (when (some? (get arg :accessPolicyId))
      (.setAccessPolicyId builder (get arg :accessPolicyId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^CreateAccessPolicyRequest arg]
  (when arg
    (let [res (cond-> {:accessPolicy (AccessPolicy/to-edn (.getAccessPolicy
                                                            arg)),
                       :accessPolicyId (.getAccessPolicyId arg),
                       :parent (.getParent arg)}
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.iam-policy.v3/CreateAccessPolicyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for CreateAccessPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.CreateAccessPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/CreateAccessPolicyRequest}
   [:accessPolicy
    {:getter-doc
       "<pre>\nRequired. The access policy to create.\n</pre>\n\n<code>.google.iam.v3.AccessPolicy access_policy = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The accessPolicy.",
     :setter-doc
       "<pre>\nRequired. The access policy to create.\n</pre>\n\n<code>\n.google.iam.v3.AccessPolicy access_policy = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.iam-policy.v3/AccessPolicy]
   [:accessPolicyId
    {:getter-doc
       "<pre>\nRequired. The ID to use for the access policy, which\nwill become the final component of the access policy's\nresource name.\n\nThis value must start with a lowercase letter followed by up to 62\nlowercase letters, numbers, hyphens, or dots. Pattern,\n/[a-z][a-z0-9-&#92;.]{2,62}/.\n\nThis value must be unique among all access policies with the same parent.\n</pre>\n\n<code>string access_policy_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The accessPolicyId.",
     :setter-doc
       "<pre>\nRequired. The ID to use for the access policy, which\nwill become the final component of the access policy's\nresource name.\n\nThis value must start with a lowercase letter followed by up to 62\nlowercase letters, numbers, hyphens, or dots. Pattern,\n/[a-z][a-z0-9-&#92;.]{2,62}/.\n\nThis value must be unique among all access policies with the same parent.\n</pre>\n\n<code>string access_policy_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The accessPolicyId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The parent resource where this access policy will be created.\n\nFormat:\n`projects/{project_id}/locations/{location}`\n`projects/{project_number}/locations/{location}`\n`folders/{folder_id}/locations/{location}`\n`organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The parent resource where this access policy will be created.\n\nFormat:\n`projects/{project_id}/locations/{location}`\n`projects/{project_number}/locations/{location}`\n`folders/{folder_id}/locations/{location}`\n`organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, validate the request and preview the creation, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. If set, validate the request and preview the creation, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.iam-policy.v3.CreateAccessPolicyRequest"
                          {:gcp.iam-policy.v3/CreateAccessPolicyRequest schema})