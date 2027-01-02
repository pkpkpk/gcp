;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.UpdateBuildTriggerRequest
  {:doc
     "Request to update an existing `BuildTrigger`.\n\nProtobuf type `google.devtools.cloudbuild.v1.UpdateBuildTriggerRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.UpdateBuildTriggerRequest"
   :gcp.dev/certification
     {:base-seed 1798854191054
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854191054 :standard 1798854191055 :stress 1798854191056}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:11.957556951Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.BuildTrigger :as BuildTrigger]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 UpdateBuildTriggerRequest
            UpdateBuildTriggerRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateBuildTriggerRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/UpdateBuildTriggerRequest arg :from-edn)
  (let [builder (UpdateBuildTriggerRequest/newBuilder)]
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (when (some? (get arg :trigger))
      (.setTrigger builder (BuildTrigger/from-edn (get arg :trigger))))
    (when (some? (get arg :triggerId))
      (.setTriggerId builder (get arg :triggerId)))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateBuildTriggerRequest arg]
  (when arg
    (let [res (cond-> {:projectId (.getProjectId arg),
                       :trigger (BuildTrigger/to-edn (.getTrigger arg)),
                       :triggerId (.getTriggerId arg)}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.cloudbuild.v1/UpdateBuildTriggerRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to update an existing `BuildTrigger`.\n\nProtobuf type `google.devtools.cloudbuild.v1.UpdateBuildTriggerRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/UpdateBuildTriggerRequest}
   [:projectId
    {:doc
       "Required. ID of the project that owns the trigger.\n\n`string project_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:trigger
    {:doc
       "Required. `BuildTrigger` to update.\n\n`.google.devtools.cloudbuild.v1.BuildTrigger trigger = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/BuildTrigger]
   [:triggerId
    {:doc
       "Required. ID of the `BuildTrigger` to update.\n\n`string trigger_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:optional true,
     :doc
       "Update mask for the resource. If this is set,\nthe server will only update the fields specified in the field mask.\nOtherwise, a full update of the mutable resource fields will be performed.\n\n`.google.protobuf.FieldMask update_mask = 5;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.cloudbuild.v1.UpdateBuildTriggerRequest"
                          {:gcp.cloudbuild.v1/UpdateBuildTriggerRequest schema})