;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ApprovalResult
  {:doc
     "ApprovalResult describes the decision and associated metadata of a manual\napproval of a build.\n\nProtobuf type `google.devtools.cloudbuild.v1.ApprovalResult`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.ApprovalResult"
   :gcp.dev/certification
     {:base-seed 1798854184002
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184002 :standard 1798854184003 :stress 1798854184004}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.008891687Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ApprovalResult ApprovalResult$Builder
            ApprovalResult$Decision]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn Decision-from-edn Decision-to-edn)

(def Decision-schema
  [:enum
   {:closed true,
    :doc
      "Specifies whether or not this manual approval result is to approve\nor reject a build.\n\nProtobuf enum `google.devtools.cloudbuild.v1.ApprovalResult.Decision`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/ApprovalResult.Decision} "DECISION_UNSPECIFIED"
   "APPROVED" "REJECTED"])

(defn ^ApprovalResult from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ApprovalResult arg :from-edn)
  (let [builder (ApprovalResult/newBuilder)]
    (when (some? (get arg :approvalTime))
      (.setApprovalTime builder
                        (protobuf/Timestamp-from-edn (get arg :approvalTime))))
    (when (some? (get arg :approverAccount))
      (.setApproverAccount builder (get arg :approverAccount)))
    (when (some? (get arg :comment)) (.setComment builder (get arg :comment)))
    (when (some? (get arg :decision))
      (.setDecision builder
                    (ApprovalResult$Decision/valueOf (get arg :decision))))
    (when (some? (get arg :url)) (.setUrl builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^ApprovalResult arg]
  (when arg
    (let [res (cond-> {:decision (.name (.getDecision arg))}
                (.hasApprovalTime arg) (assoc :approvalTime
                                         (protobuf/Timestamp-to-edn
                                           (.getApprovalTime arg)))
                (some->> (.getApproverAccount arg)
                         (not= ""))
                  (assoc :approverAccount (.getApproverAccount arg))
                (some->> (.getComment arg)
                         (not= ""))
                  (assoc :comment (.getComment arg))
                (some->> (.getUrl arg)
                         (not= ""))
                  (assoc :url (.getUrl arg)))]
      (global/strict! :gcp.cloudbuild.v1/ApprovalResult res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ApprovalResult describes the decision and associated metadata of a manual\napproval of a build.\n\nProtobuf type `google.devtools.cloudbuild.v1.ApprovalResult`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ApprovalResult}
   [:approvalTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the approval decision was made.\n\n`.google.protobuf.Timestamp approval_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:approverAccount
    {:optional true,
     :read-only true,
     :doc
       "Output only. Email of the user that called the ApproveBuild API to\napprove or reject a build at the time that the API was called.\n\n`string approver_account = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:comment
    {:optional true,
     :doc
       "Optional. An optional comment for this manual approval result.\n\n`string comment = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:decision
    {:doc
       "Required. The decision of this manual approval.\n\n`.google.devtools.cloudbuild.v1.ApprovalResult.Decision decision = 4 [(.google.api.field_behavior) = REQUIRED];`"}
    [:enum {:closed true} "DECISION_UNSPECIFIED" "APPROVED" "REJECTED"]]
   [:url
    {:optional true,
     :doc
       "Optional. An optional URL tied to this manual approval result. This field\nis essentially the same as comment, except that it will be rendered by the\nUI differently. An example use case is a link to an external job that\napproved this Build.\n\n`string url = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.ApprovalResult"
                          {:gcp.cloudbuild.v1/ApprovalResult schema,
                           :gcp.cloudbuild.v1/ApprovalResult.Decision
                             Decision-schema})