;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.OperationMetadata
  {:doc
     "Metadata type for longrunning-operations, currently empty.\n\nProtobuf type `google.devtools.artifactregistry.v1.OperationMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.OperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798842802453
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802453 :standard 1798842802454 :stress 1798842802455}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.456693358Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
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
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.artifact-registry.v1/OperationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata type for longrunning-operations, currently empty.\n\nProtobuf type `google.devtools.artifactregistry.v1.OperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/OperationMetadata}])

(global/include-registry! "gcp.artifact-registry.v1.OperationMetadata"
                          {:gcp.artifact-registry.v1/OperationMetadata schema})