;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.DeletePolicyRequest
  {:doc
     "<pre>\nRequest message for `DeletePolicy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.DeletePolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.DeletePolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798637262413
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637262413 :standard 1798637262414 :stress 1798637262415}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:42.417080807Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v2 DeletePolicyRequest DeletePolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeletePolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/DeletePolicyRequest arg :from-edn)
  (let [builder (DeletePolicyRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeletePolicyRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg)))]
      (global/strict! :gcp.iam-policy.v2/DeletePolicyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for `DeletePolicy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.DeletePolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/DeletePolicyRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The expected `etag` of the policy to delete. If the value does not match\nthe value that is stored in IAM, the request fails with a `409` error code\nand `ABORTED` status.\n\nIf you omit this field, the policy is deleted regardless of its current\n`etag`.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. The expected `etag` of the policy to delete. If the value does not match\nthe value that is stored in IAM, the request fails with a `409` error code\nand `ABORTED` status.\n\nIf you omit this field, the policy is deleted regardless of its current\n`etag`.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the policy to delete. Format:\n`policies/{attachment_point}/denypolicies/{policy_id}`\n\n\nUse the URL-encoded full resource name, which means that the forward-slash\ncharacter, `/`, must be written as `%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the policy to delete. Format:\n`policies/{attachment_point}/denypolicies/{policy_id}`\n\n\nUse the URL-encoded full resource name, which means that the forward-slash\ncharacter, `/`, must be written as `%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v2.DeletePolicyRequest"
                          {:gcp.iam-policy.v2/DeletePolicyRequest schema})