;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.RunBuildTriggerRequest
  {:doc
     "Specifies a build trigger to run and the source to use.\n\nProtobuf type `google.devtools.cloudbuild.v1.RunBuildTriggerRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.RunBuildTriggerRequest"
   :gcp.dev/certification
     {:base-seed 1798854193109
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854193109 :standard 1798854193110 :stress 1798854193111}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:13.148640343Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.RepoSource :as RepoSource]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 RunBuildTriggerRequest
            RunBuildTriggerRequest$Builder]))

(declare from-edn to-edn)

(defn ^RunBuildTriggerRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/RunBuildTriggerRequest arg :from-edn)
  (let [builder (RunBuildTriggerRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (when (some? (get arg :source))
      (.setSource builder (RepoSource/from-edn (get arg :source))))
    (when (some? (get arg :triggerId))
      (.setTriggerId builder (get arg :triggerId)))
    (.build builder)))

(defn to-edn
  [^RunBuildTriggerRequest arg]
  (when arg
    (let [res (cond-> {:projectId (.getProjectId arg),
                       :triggerId (.getTriggerId arg)}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasSource arg) (assoc :source
                                   (RepoSource/to-edn (.getSource arg))))]
      (global/strict! :gcp.cloudbuild.v1/RunBuildTriggerRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Specifies a build trigger to run and the source to use.\n\nProtobuf type `google.devtools.cloudbuild.v1.RunBuildTriggerRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/RunBuildTriggerRequest}
   [:name
    {:optional true,
     :doc
       "The name of the `Trigger` to run.\nFormat: `projects/{project}/locations/{location}/triggers/{trigger}`\n\n`string name = 4 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:doc
       "Required. ID of the project.\n\n`string project_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:source
    {:optional true,
     :doc
       "Source to build against this trigger.\nBranch and tag names cannot consist of regular expressions.\n\n`.google.devtools.cloudbuild.v1.RepoSource source = 3;`"}
    :gcp.cloudbuild.v1/RepoSource]
   [:triggerId
    {:doc
       "Required. ID of the trigger.\n\n`string trigger_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.RunBuildTriggerRequest"
                          {:gcp.cloudbuild.v1/RunBuildTriggerRequest schema})