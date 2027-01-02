;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ApprovalConfig
  {:doc
     "ApprovalConfig describes configuration for manual approval of a build.\n\nProtobuf type `google.devtools.cloudbuild.v1.ApprovalConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.ApprovalConfig"
   :gcp.dev/certification
     {:base-seed 1798854183961
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183961 :standard 1798854183962 :stress 1798854183963}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.964420795Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ApprovalConfig ApprovalConfig$Builder]))

(declare from-edn to-edn)

(defn ^ApprovalConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ApprovalConfig arg :from-edn)
  (let [builder (ApprovalConfig/newBuilder)]
    (when (some? (get arg :approvalRequired))
      (.setApprovalRequired builder (get arg :approvalRequired)))
    (.build builder)))

(defn to-edn
  [^ApprovalConfig arg]
  (when arg
    (let [res (cond-> {}
                (.getApprovalRequired arg) (assoc :approvalRequired
                                             (.getApprovalRequired arg)))]
      (global/strict! :gcp.cloudbuild.v1/ApprovalConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ApprovalConfig describes configuration for manual approval of a build.\n\nProtobuf type `google.devtools.cloudbuild.v1.ApprovalConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ApprovalConfig}
   [:approvalRequired
    {:optional true,
     :doc
       "Whether or not approval is needed. If this is set on a build, it will\nbecome pending when created, and will need to be explicitly approved\nto start.\n\n`bool approval_required = 1;`"}
    :boolean]])

(global/include-registry! "gcp.cloudbuild.v1.ApprovalConfig"
                          {:gcp.cloudbuild.v1/ApprovalConfig schema})