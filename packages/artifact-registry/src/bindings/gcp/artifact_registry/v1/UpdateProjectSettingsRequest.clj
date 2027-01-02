;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateProjectSettingsRequest
  {:doc
     "Sets the settings of the project.\n\nProtobuf type `google.devtools.artifactregistry.v1.UpdateProjectSettingsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateProjectSettingsRequest"
   :gcp.dev/certification
     {:base-seed 1798842798453
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798453 :standard 1798842798454 :stress 1798842798455}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.461784678Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.artifact-registry.v1.ProjectSettings :as ProjectSettings]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpdateProjectSettingsRequest
            UpdateProjectSettingsRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateProjectSettingsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpdateProjectSettingsRequest
                  arg
                  :from-edn)
  (let [builder (UpdateProjectSettingsRequest/newBuilder)]
    (when (some? (get arg :projectSettings))
      (.setProjectSettings builder
                           (ProjectSettings/from-edn (get arg
                                                          :projectSettings))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateProjectSettingsRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasProjectSettings arg) (assoc :projectSettings
                                            (ProjectSettings/to-edn
                                              (.getProjectSettings arg)))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.artifact-registry.v1/UpdateProjectSettingsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Sets the settings of the project.\n\nProtobuf type `google.devtools.artifactregistry.v1.UpdateProjectSettingsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateProjectSettingsRequest}
   [:projectSettings
    {:optional true,
     :doc
       "The project settings.\n\n`.google.devtools.artifactregistry.v1.ProjectSettings project_settings = 2;`"}
    :gcp.artifact-registry.v1/ProjectSettings]
   [:updateMask
    {:optional true,
     :doc
       "Field mask to support partial updates.\n\n`.google.protobuf.FieldMask update_mask = 3;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry!
  "gcp.artifact-registry.v1.UpdateProjectSettingsRequest"
  {:gcp.artifact-registry.v1/UpdateProjectSettingsRequest schema})