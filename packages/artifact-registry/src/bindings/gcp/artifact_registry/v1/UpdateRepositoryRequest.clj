;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateRepositoryRequest
  {:doc
     "<pre>\nThe request to update a repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateRepositoryRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateRepositoryRequest"
   :gcp.dev/certification
     {:base-seed 1798637250639
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250639 :standard 1798637250640 :stress 1798637250641}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.735785435Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.artifact-registry.v1.Repository :as Repository]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpdateRepositoryRequest
            UpdateRepositoryRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateRepositoryRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpdateRepositoryRequest
                  arg
                  :from-edn)
  (let [builder (UpdateRepositoryRequest/newBuilder)]
    (when (some? (get arg :repository))
      (.setRepository builder (Repository/from-edn (get arg :repository))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateRepositoryRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasRepository arg) (assoc :repository
                                       (Repository/to-edn (.getRepository arg)))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.artifact-registry.v1/UpdateRepositoryRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to update a repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateRepositoryRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateRepositoryRequest}
   [:repository
    {:optional true,
     :getter-doc
       "<pre>\nThe repository that replaces the resource on the server.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Repository repository = 1;</code>\n\n@return The repository.",
     :setter-doc
       "<pre>\nThe repository that replaces the resource on the server.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Repository repository = 1;</code>"}
    :gcp.artifact-registry.v1/Repository]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nThe update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nThe update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.artifact-registry.v1.UpdateRepositoryRequest"
                          {:gcp.artifact-registry.v1/UpdateRepositoryRequest
                             schema})