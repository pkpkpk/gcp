;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.DeleteAccessPolicyRequest
  {:doc
     "<pre>\nRequest message for DeleteAccessPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.DeleteAccessPolicyRequest}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.DeleteAccessPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798637261990
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261990 :standard 1798637261991 :stress 1798637261992}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.994977893Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 DeleteAccessPolicyRequest
            DeleteAccessPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteAccessPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/DeleteAccessPolicyRequest arg :from-edn)
  (let [builder (DeleteAccessPolicyRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :force)) (.setForce builder (get arg :force)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^DeleteAccessPolicyRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getForce arg) (assoc :force (.getForce arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.iam-policy.v3/DeleteAccessPolicyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for DeleteAccessPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.DeleteAccessPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/DeleteAccessPolicyRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The etag of the access policy. If this is provided, it must match\nthe server's etag.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. The etag of the access policy. If this is provided, it must match\nthe server's etag.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:force
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set to true, the request will force the deletion of the Policy\neven if the Policy references PolicyBindings.\n</pre>\n\n<code>bool force = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The force.",
     :setter-doc
       "<pre>\nOptional. If set to true, the request will force the deletion of the Policy\neven if the Policy references PolicyBindings.\n</pre>\n\n<code>bool force = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The force to set.\n@return This builder for chaining."}
    :boolean]
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the access policy to delete.\n\nFormat:\n`projects/{project_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_number}/locations/{location}/accessPolicies/{access_policy_id}`\n`folders/{folder_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`organizations/{organization_id}/locations/{location}/accessPolicies/{access_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the access policy to delete.\n\nFormat:\n`projects/{project_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_number}/locations/{location}/accessPolicies/{access_policy_id}`\n`folders/{folder_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`organizations/{organization_id}/locations/{location}/accessPolicies/{access_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, validate the request and preview the deletion, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. If set, validate the request and preview the deletion, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.iam-policy.v3.DeleteAccessPolicyRequest"
                          {:gcp.iam-policy.v3/DeleteAccessPolicyRequest schema})