;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ApproveBuildRequest
  {:doc
     "Request to approve or reject a pending build.\n\nProtobuf type `google.devtools.cloudbuild.v1.ApproveBuildRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.ApproveBuildRequest"
   :gcp.dev/certification
     {:base-seed 1798854186940
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186940 :standard 1798854186941 :stress 1798854186942}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:06.946411218Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.ApprovalResult :as ApprovalResult]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ApproveBuildRequest
            ApproveBuildRequest$Builder]))

(declare from-edn to-edn)

(defn ^ApproveBuildRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ApproveBuildRequest arg :from-edn)
  (let [builder (ApproveBuildRequest/newBuilder)]
    (when (some? (get arg :approvalResult))
      (.setApprovalResult builder
                          (ApprovalResult/from-edn (get arg :approvalResult))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ApproveBuildRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.hasApprovalResult arg) (assoc :approvalResult
                                           (ApprovalResult/to-edn
                                             (.getApprovalResult arg))))]
      (global/strict! :gcp.cloudbuild.v1/ApproveBuildRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to approve or reject a pending build.\n\nProtobuf type `google.devtools.cloudbuild.v1.ApproveBuildRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ApproveBuildRequest}
   [:approvalResult
    {:optional true,
     :doc
       "Approval decision and metadata.\n\n`.google.devtools.cloudbuild.v1.ApprovalResult approval_result = 2;`"}
    :gcp.cloudbuild.v1/ApprovalResult]
   [:name
    {:doc
       "Required. Name of the target build.\nFor example: \"projects/{$project_id}/builds/{$build_id}\"\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.ApproveBuildRequest"
                          {:gcp.cloudbuild.v1/ApproveBuildRequest schema})