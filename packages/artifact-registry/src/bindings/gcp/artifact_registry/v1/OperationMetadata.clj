;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.OperationMetadata
  {:doc
     "<pre>\nMetadata type for longrunning-operations, currently empty.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.OperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.OperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798404336853
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404336853 :standard 1798404336854 :stress 1798404336855}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:38.227051985Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 OperationMetadata
            OperationMetadata$Builder]))

(declare from-edn to-edn)

(defn ^OperationMetadata from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/OperationMetadata arg :from-edn)
  (let [builder (OperationMetadata/newBuilder)] (.build builder)))

(defn to-edn
  [^OperationMetadata arg]
  {:post
     [(global/strict! :gcp.artifact-registry.v1/OperationMetadata % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMetadata type for longrunning-operations, currently empty.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.OperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/OperationMetadata}])

(global/include-registry! "gcp.artifact-registry.v1.OperationMetadata"
                          {:gcp.artifact-registry.v1/OperationMetadata schema})