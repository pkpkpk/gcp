;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.CreateBuildRequest
  {:doc
     "Request to create a new build.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateBuildRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.CreateBuildRequest"
   :gcp.dev/certification
     {:base-seed 1798854188125
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188125 :standard 1798854188126 :stress 1798854188127}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.574290177Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.Build :as Build]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 CreateBuildRequest
            CreateBuildRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateBuildRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/CreateBuildRequest arg :from-edn)
  (let [builder (CreateBuildRequest/newBuilder)]
    (when (some? (get arg :build))
      (.setBuild builder (Build/from-edn (get arg :build))))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (.build builder)))

(defn to-edn
  [^CreateBuildRequest arg]
  (when arg
    (let [res (cond-> {:build (Build/to-edn (.getBuild arg)),
                       :projectId (.getProjectId arg)}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg)))]
      (global/strict! :gcp.cloudbuild.v1/CreateBuildRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to create a new build.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateBuildRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/CreateBuildRequest}
   [:build
    {:doc
       "Required. Build resource to create.\n\n`.google.devtools.cloudbuild.v1.Build build = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/Build]
   [:parent
    {:optional true,
     :doc
       "The parent resource where this build will be created.\nFormat: `projects/{project}/locations/{location}`\n\n`string parent = 4 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:doc
       "Required. ID of the project.\n\n`string project_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.CreateBuildRequest"
                          {:gcp.cloudbuild.v1/CreateBuildRequest schema})