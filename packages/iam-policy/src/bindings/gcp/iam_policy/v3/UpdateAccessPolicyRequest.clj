;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.UpdateAccessPolicyRequest
  {:doc
     "<pre>\nRequest message for UpdateAccessPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.UpdateAccessPolicyRequest}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.UpdateAccessPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798145948905
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798145948905 :standard 1798145948906 :stress 1798145948907}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:59:10.062715982Z"}}
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.AccessPolicy :as AccessPolicy])
  (:import [com.google.iam.v3 UpdateAccessPolicyRequest
            UpdateAccessPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateAccessPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/UpdateAccessPolicyRequest arg :from-edn)
  (let [builder (UpdateAccessPolicyRequest/newBuilder)]
    (when (some? (get arg :accessPolicy))
      (.setAccessPolicy builder
                        (AccessPolicy/from-edn (get arg :accessPolicy))))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^UpdateAccessPolicyRequest arg]
  {:post
     [(global/strict! :gcp.iam-policy.v3/UpdateAccessPolicyRequest % :to-edn)]}
  (when arg
    (cond-> {:accessPolicy (AccessPolicy/to-edn (.getAccessPolicy arg))}
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for UpdateAccessPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.UpdateAccessPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/UpdateAccessPolicyRequest}
   [:accessPolicy
    {:getter-doc
       "<pre>\nRequired. The access policy to update.\n\nThe access policy's `name` field is used to identify the\npolicy to update.\n</pre>\n\n<code>.google.iam.v3.AccessPolicy access_policy = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The accessPolicy.",
     :setter-doc
       "<pre>\nRequired. The access policy to update.\n\nThe access policy's `name` field is used to identify the\npolicy to update.\n</pre>\n\n<code>\n.google.iam.v3.AccessPolicy access_policy = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.iam-policy.v3/AccessPolicy]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, validate the request and preview the update, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. If set, validate the request and preview the update, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.iam-policy.v3.UpdateAccessPolicyRequest"
                          {:gcp.iam-policy.v3/UpdateAccessPolicyRequest schema})