;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.LintPolicyRequest
  {:doc
     "<pre>\nThe request to lint a Cloud IAM policy object.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.LintPolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.LintPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798113648494
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798113648494 :standard 1798113648495 :stress 1798113648496}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:00:49.397666035Z"}}
  (:require [gcp.foreign.com.google.type :as type]
            [gcp.global :as global])
  (:import [com.google.iam.admin.v1 LintPolicyRequest LintPolicyRequest$Builder
            LintPolicyRequest$LintObjectCase]
           [com.google.type Expr]))

(declare from-edn to-edn LintObjectCase-from-edn LintObjectCase-to-edn)

(def LintObjectCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-admin.v1/LintPolicyRequest.LintObjectCase} "CONDITION"
   "LINTOBJECT_NOT_SET"])

(defn ^LintPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/LintPolicyRequest arg :from-edn)
  (let [builder (LintPolicyRequest/newBuilder)]
    (when (some? (get arg :fullResourceName))
      (.setFullResourceName builder (get arg :fullResourceName)))
    (cond (contains? arg :condition)
            (.setCondition builder (type/Expr-from-edn (get arg :condition))))
    (.build builder)))

(defn to-edn
  [^LintPolicyRequest arg]
  {:post [(global/strict! :gcp.iam-admin.v1/LintPolicyRequest % :to-edn)]}
  (when arg
    (let [res (cond-> {}
                (some->> (.getFullResourceName arg)
                         (not= ""))
                  (assoc :fullResourceName (.getFullResourceName arg)))
          res (case (.name (.getLintObjectCase arg))
                "CONDITION" (assoc res
                              :condition (type/Expr-to-edn (.getCondition arg)))
                res)]
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe request to lint a Cloud IAM policy object.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.LintPolicyRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.iam-admin.v1/LintPolicyRequest}
   [:map {:closed true}
    [:condition
     {:optional true,
      :getter-doc
        "<pre>\n[google.iam.v1.Binding.condition] [google.iam.v1.Binding.condition] object to be linted.\n</pre>\n\n<code>.google.type.Expr condition = 5;</code>\n\n@return The condition.",
      :setter-doc
        "<pre>\n[google.iam.v1.Binding.condition] [google.iam.v1.Binding.condition] object to be linted.\n</pre>\n\n<code>.google.type.Expr condition = 5;</code>"}
     :gcp.foreign.com.google.type/Expr]
    [:fullResourceName
     {:optional true,
      :getter-doc
        "<pre>\nThe full resource name of the policy this lint request is about.\n\nThe name follows the Google Cloud Platform (GCP) resource format.\nFor example, a GCP project with ID `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n\nThe resource name is not used to read the policy instance from the Cloud\nIAM database. The candidate policy for lint has to be provided in the same\nrequest object.\n</pre>\n\n<code>string full_resource_name = 1;</code>\n\n@return The fullResourceName.",
      :setter-doc
        "<pre>\nThe full resource name of the policy this lint request is about.\n\nThe name follows the Google Cloud Platform (GCP) resource format.\nFor example, a GCP project with ID `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n\nThe resource name is not used to read the policy instance from the Cloud\nIAM database. The candidate policy for lint has to be provided in the same\nrequest object.\n</pre>\n\n<code>string full_resource_name = 1;</code>\n\n@param value The fullResourceName to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn {:error/message "Only one of these keys may be present: #{:condition}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:condition})) 1)))]])

(global/include-registry! "gcp.iam-admin.v1.LintPolicyRequest"
                          {:gcp.iam-admin.v1/LintPolicyRequest schema,
                           :gcp.iam-admin.v1/LintPolicyRequest.LintObjectCase
                             LintObjectCase-schema})