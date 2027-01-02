;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuildApproval
  {:doc
     "BuildApproval describes a build's approval configuration, state, and\nresult.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildApproval`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.BuildApproval"
   :gcp.dev/certification
     {:base-seed 1798854184040
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184040 :standard 1798854184041 :stress 1798854184042}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.048904876Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.ApprovalConfig :as ApprovalConfig]
            [gcp.cloudbuild.v1.ApprovalResult :as ApprovalResult]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BuildApproval BuildApproval$Builder
            BuildApproval$State]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the current state of a build's approval.\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuildApproval.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildApproval.State} "STATE_UNSPECIFIED"
   "PENDING" "APPROVED" "REJECTED" "CANCELLED"])

(defn ^BuildApproval from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuildApproval arg :from-edn)
  (let [builder (BuildApproval/newBuilder)]
    (when (some? (get arg :config))
      (.setConfig builder (ApprovalConfig/from-edn (get arg :config))))
    (when (some? (get arg :result))
      (.setResult builder (ApprovalResult/from-edn (get arg :result))))
    (when (some? (get arg :state))
      (.setState builder (BuildApproval$State/valueOf (get arg :state))))
    (.build builder)))

(defn to-edn
  [^BuildApproval arg]
  (when arg
    (let [res (cond-> {}
                (.hasConfig arg) (assoc :config
                                   (ApprovalConfig/to-edn (.getConfig arg)))
                (.hasResult arg) (assoc :result
                                   (ApprovalResult/to-edn (.getResult arg)))
                (.getState arg) (assoc :state (.name (.getState arg))))]
      (global/strict! :gcp.cloudbuild.v1/BuildApproval res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "BuildApproval describes a build's approval configuration, state, and\nresult.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildApproval`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BuildApproval}
   [:config
    {:optional true,
     :read-only true,
     :doc
       "Output only. Configuration for manual approval of this build.\n\n`.google.devtools.cloudbuild.v1.ApprovalConfig config = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/ApprovalConfig]
   [:result
    {:optional true,
     :read-only true,
     :doc
       "Output only. Result of manual approval for this Build.\n\n`.google.devtools.cloudbuild.v1.ApprovalResult result = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/ApprovalResult]
   [:state
    {:optional true,
     :read-only true,
     :doc
       "Output only. The state of this build's approval.\n\n`.google.devtools.cloudbuild.v1.BuildApproval.State state = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "STATE_UNSPECIFIED" "PENDING" "APPROVED" "REJECTED"
     "CANCELLED"]]])

(global/include-registry! "gcp.cloudbuild.v1.BuildApproval"
                          {:gcp.cloudbuild.v1/BuildApproval schema,
                           :gcp.cloudbuild.v1/BuildApproval.State State-schema})