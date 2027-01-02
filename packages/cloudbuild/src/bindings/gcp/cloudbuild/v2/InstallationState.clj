;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.InstallationState
  {:doc
     "Describes stage and necessary actions to be taken by the\nuser to complete the installation. Used for GitHub and GitHub Enterprise\nbased connections.\n\nProtobuf type `google.devtools.cloudbuild.v2.InstallationState`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.InstallationState"
   :gcp.dev/certification
     {:base-seed 1798854183344
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183344 :standard 1798854183345 :stress 1798854183346}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.349268452Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 InstallationState InstallationState$Builder
            InstallationState$Stage]))

(declare from-edn to-edn Stage-from-edn Stage-to-edn)

(def Stage-schema
  [:enum
   {:closed true,
    :doc
      "Stage of the installation process.\n\nProtobuf enum `google.devtools.cloudbuild.v2.InstallationState.Stage`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v2/InstallationState.Stage} "STAGE_UNSPECIFIED"
   "PENDING_CREATE_APP" "PENDING_USER_OAUTH" "PENDING_INSTALL_APP" "COMPLETE"])

(defn ^InstallationState from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/InstallationState arg :from-edn)
  (let [builder (InstallationState/newBuilder)]
    (when (some? (get arg :actionUri))
      (.setActionUri builder (get arg :actionUri)))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (when (some? (get arg :stage))
      (.setStage builder (InstallationState$Stage/valueOf (get arg :stage))))
    (.build builder)))

(defn to-edn
  [^InstallationState arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getActionUri arg)
                         (not= ""))
                  (assoc :actionUri (.getActionUri arg))
                (some->> (.getMessage arg)
                         (not= ""))
                  (assoc :message (.getMessage arg))
                (.getStage arg) (assoc :stage (.name (.getStage arg))))]
      (global/strict! :gcp.cloudbuild.v2/InstallationState res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Describes stage and necessary actions to be taken by the\nuser to complete the installation. Used for GitHub and GitHub Enterprise\nbased connections.\n\nProtobuf type `google.devtools.cloudbuild.v2.InstallationState`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/InstallationState}
   [:actionUri
    {:optional true,
     :read-only true,
     :doc
       "Output only. Link to follow for next action. Empty string if the\ninstallation is already complete.\n\n`string action_uri = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:message
    {:optional true,
     :read-only true,
     :doc
       "Output only. Message of what the user should do next to continue the\ninstallation. Empty string if the installation is already complete.\n\n`string message = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:stage
    {:optional true,
     :read-only true,
     :doc
       "Output only. Current step of the installation process.\n\n`.google.devtools.cloudbuild.v2.InstallationState.Stage stage = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "STAGE_UNSPECIFIED" "PENDING_CREATE_APP"
     "PENDING_USER_OAUTH" "PENDING_INSTALL_APP" "COMPLETE"]]])

(global/include-registry! "gcp.cloudbuild.v2.InstallationState"
                          {:gcp.cloudbuild.v2/InstallationState schema,
                           :gcp.cloudbuild.v2/InstallationState.Stage
                             Stage-schema})