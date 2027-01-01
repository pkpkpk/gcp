;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GetProjectSettingsRequest
  {:doc
     "<pre>\nGets the redirection status for a project.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GetProjectSettingsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GetProjectSettingsRequest"
   :gcp.dev/certification
     {:base-seed 1798637253189
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637253189 :standard 1798637253190 :stress 1798637253191}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:33.192247888Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 GetProjectSettingsRequest
            GetProjectSettingsRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetProjectSettingsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/GetProjectSettingsRequest
                  arg
                  :from-edn)
  (let [builder (GetProjectSettingsRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetProjectSettingsRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.artifact-registry.v1/GetProjectSettingsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nGets the redirection status for a project.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GetProjectSettingsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GetProjectSettingsRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the projectSettings resource.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the projectSettings resource.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.GetProjectSettingsRequest"
                          {:gcp.artifact-registry.v1/GetProjectSettingsRequest
                             schema})