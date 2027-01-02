;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DeleteBuildTriggerRequest
  {:doc
     "Request to delete a `BuildTrigger`.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteBuildTriggerRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.DeleteBuildTriggerRequest"
   :gcp.dev/certification
     {:base-seed 1798854192384
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192384 :standard 1798854192385 :stress 1798854192386}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.390778724Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 DeleteBuildTriggerRequest
            DeleteBuildTriggerRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteBuildTriggerRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/DeleteBuildTriggerRequest arg :from-edn)
  (let [builder (DeleteBuildTriggerRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (when (some? (get arg :triggerId))
      (.setTriggerId builder (get arg :triggerId)))
    (.build builder)))

(defn to-edn
  [^DeleteBuildTriggerRequest arg]
  (when arg
    (let [res (cond-> {:projectId (.getProjectId arg),
                       :triggerId (.getTriggerId arg)}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.cloudbuild.v1/DeleteBuildTriggerRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to delete a `BuildTrigger`.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteBuildTriggerRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/DeleteBuildTriggerRequest}
   [:name
    {:optional true,
     :doc
       "The name of the `Trigger` to delete.\nFormat: `projects/{project}/locations/{location}/triggers/{trigger}`\n\n`string name = 3 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:doc
       "Required. ID of the project that owns the trigger.\n\n`string project_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:triggerId
    {:doc
       "Required. ID of the `BuildTrigger` to delete.\n\n`string trigger_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.DeleteBuildTriggerRequest"
                          {:gcp.cloudbuild.v1/DeleteBuildTriggerRequest schema})