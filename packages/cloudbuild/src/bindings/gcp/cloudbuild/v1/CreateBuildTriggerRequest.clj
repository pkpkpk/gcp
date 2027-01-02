;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.CreateBuildTriggerRequest
  {:doc
     "Request to create a new `BuildTrigger`.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateBuildTriggerRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.CreateBuildTriggerRequest"
   :gcp.dev/certification
     {:base-seed 1798854193627
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854193627 :standard 1798854193628 :stress 1798854193629}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:14.435744696Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.BuildTrigger :as BuildTrigger]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 CreateBuildTriggerRequest
            CreateBuildTriggerRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateBuildTriggerRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/CreateBuildTriggerRequest arg :from-edn)
  (let [builder (CreateBuildTriggerRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (when (some? (get arg :trigger))
      (.setTrigger builder (BuildTrigger/from-edn (get arg :trigger))))
    (.build builder)))

(defn to-edn
  [^CreateBuildTriggerRequest arg]
  (when arg
    (let [res (cond-> {:projectId (.getProjectId arg),
                       :trigger (BuildTrigger/to-edn (.getTrigger arg))}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg)))]
      (global/strict! :gcp.cloudbuild.v1/CreateBuildTriggerRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to create a new `BuildTrigger`.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateBuildTriggerRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/CreateBuildTriggerRequest}
   [:parent
    {:optional true,
     :doc
       "The parent resource where this trigger will be created.\nFormat: `projects/{project}/locations/{location}`\n\n`string parent = 3 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:doc
       "Required. ID of the project for which to configure automatic builds.\n\n`string project_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:trigger
    {:doc
       "Required. `BuildTrigger` to create.\n\n`.google.devtools.cloudbuild.v1.BuildTrigger trigger = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/BuildTrigger]])

(global/include-registry! "gcp.cloudbuild.v1.CreateBuildTriggerRequest"
                          {:gcp.cloudbuild.v1/CreateBuildTriggerRequest schema})