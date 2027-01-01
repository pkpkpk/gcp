;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.LintPolicyResponse
  {:doc
     "<pre>\nThe response of a lint operation. An empty response indicates\nthe operation was able to fully execute and no lint issue was found.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.LintPolicyResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.LintPolicyResponse"
   :gcp.dev/certification
     {:base-seed 1798637256336
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256336 :standard 1798637256337 :stress 1798637256338}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.343741433Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.LintResult :as LintResult])
  (:import [com.google.iam.admin.v1 LintPolicyResponse
            LintPolicyResponse$Builder]))

(declare from-edn to-edn)

(defn ^LintPolicyResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/LintPolicyResponse arg :from-edn)
  (let [builder (LintPolicyResponse/newBuilder)]
    (when (seq (get arg :lintResults))
      (.addAllLintResults builder
                          (mapv LintResult/from-edn (get arg :lintResults))))
    (.build builder)))

(defn to-edn
  [^LintPolicyResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getLintResultsList arg))
                  (assoc :lintResults
                    (mapv LintResult/to-edn (.getLintResultsList arg))))]
      (global/strict! :gcp.iam-admin.v1/LintPolicyResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response of a lint operation. An empty response indicates\nthe operation was able to fully execute and no lint issue was found.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.LintPolicyResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/LintPolicyResponse}
   [:lintResults
    {:optional true,
     :getter-doc
       "<pre>\nList of lint results sorted by `severity` in descending order.\n</pre>\n\n<code>repeated .google.iam.admin.v1.LintResult lint_results = 1;</code>",
     :setter-doc
       "<pre>\nList of lint results sorted by `severity` in descending order.\n</pre>\n\n<code>repeated .google.iam.admin.v1.LintResult lint_results = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-admin.v1/LintResult]]])

(global/include-registry! "gcp.iam-admin.v1.LintPolicyResponse"
                          {:gcp.iam-admin.v1/LintPolicyResponse schema})