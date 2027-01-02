;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GetBuildRequest
  {:doc
     "Request to get a build.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetBuildRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.GetBuildRequest"
   :gcp.dev/certification
     {:base-seed 1798854189250
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189250 :standard 1798854189251 :stress 1798854189252}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.256779497Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GetBuildRequest GetBuildRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetBuildRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GetBuildRequest arg :from-edn)
  (let [builder (GetBuildRequest/newBuilder)]
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (.build builder)))

(defn to-edn
  [^GetBuildRequest arg]
  (when arg
    (let [res (cond-> {:id (.getId arg), :projectId (.getProjectId arg)}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.cloudbuild.v1/GetBuildRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to get a build.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetBuildRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GetBuildRequest}
   [:id
    {:doc
       "Required. ID of the build.\n\n`string id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "The name of the `Build` to retrieve.\nFormat: `projects/{project}/locations/{location}/builds/{build}`\n\n`string name = 4 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:doc
       "Required. ID of the project.\n\n`string project_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.GetBuildRequest"
                          {:gcp.cloudbuild.v1/GetBuildRequest schema})