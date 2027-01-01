;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateProjectSettingsRequest
  {:doc
     "<pre>\nSets the settings of the project.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateProjectSettingsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateProjectSettingsRequest"
   :gcp.dev/certification
     {:base-seed 1798637250170
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250170 :standard 1798637250171 :stress 1798637250172}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.175684476Z"}}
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
      "<pre>\nSets the settings of the project.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateProjectSettingsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateProjectSettingsRequest}
   [:projectSettings
    {:optional true,
     :getter-doc
       "<pre>\nThe project settings.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.ProjectSettings project_settings = 2;</code>\n\n@return The projectSettings.",
     :setter-doc
       "<pre>\nThe project settings.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.ProjectSettings project_settings = 2;</code>"}
    :gcp.artifact-registry.v1/ProjectSettings]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nField mask to support partial updates.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 3;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nField mask to support partial updates.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 3;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry!
  "gcp.artifact-registry.v1.UpdateProjectSettingsRequest"
  {:gcp.artifact-registry.v1/UpdateProjectSettingsRequest schema})