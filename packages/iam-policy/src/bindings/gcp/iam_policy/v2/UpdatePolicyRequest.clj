;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.UpdatePolicyRequest
  {:doc
     "<pre>\nRequest message for `UpdatePolicy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.UpdatePolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.UpdatePolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798407384378
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798407384378 :standard 1798407384379 :stress 1798407384380}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:36:26.943007572Z"}}
  (:require [gcp.global :as global]
            [gcp.iam-policy.v2.Policy :as Policy])
  (:import [com.google.iam.v2 UpdatePolicyRequest UpdatePolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdatePolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/UpdatePolicyRequest arg :from-edn)
  (let [builder (UpdatePolicyRequest/newBuilder)]
    (when (some? (get arg :policy))
      (.setPolicy builder (Policy/from-edn (get arg :policy))))
    (.build builder)))

(defn to-edn
  [^UpdatePolicyRequest arg]
  {:post [(global/strict! :gcp.iam-policy.v2/UpdatePolicyRequest % :to-edn)]}
  (when arg (cond-> {:policy (Policy/to-edn (.getPolicy arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for `UpdatePolicy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.UpdatePolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/UpdatePolicyRequest}
   [:policy
    {:getter-doc
       "<pre>\nRequired. The policy to update.\n\nTo prevent conflicting updates, the `etag` value must match the value that\nis stored in IAM. If the `etag` values do not match, the request fails with\na `409` error code and `ABORTED` status.\n</pre>\n\n<code>.google.iam.v2.Policy policy = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The policy.",
     :setter-doc
       "<pre>\nRequired. The policy to update.\n\nTo prevent conflicting updates, the `etag` value must match the value that\nis stored in IAM. If the `etag` values do not match, the request fails with\na `409` error code and `ABORTED` status.\n</pre>\n\n<code>.google.iam.v2.Policy policy = 1 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.iam-policy.v2/Policy]])

(global/include-registry! "gcp.iam-policy.v2.UpdatePolicyRequest"
                          {:gcp.iam-policy.v2/UpdatePolicyRequest schema})