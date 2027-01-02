;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.BatchDeleteVersionsMetadata
  {:doc
     "The metadata of an LRO from deleting multiple versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.BatchDeleteVersionsMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.BatchDeleteVersionsMetadata"
   :gcp.dev/certification
     {:base-seed 1798842799486
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799486 :standard 1798842799487 :stress 1798842799488}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.495452576Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 BatchDeleteVersionsMetadata
            BatchDeleteVersionsMetadata$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^BatchDeleteVersionsMetadata from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/BatchDeleteVersionsMetadata
                  arg
                  :from-edn)
  (let [builder (BatchDeleteVersionsMetadata/newBuilder)]
    (when (seq (get arg :failedVersions))
      (.addAllFailedVersions builder (seq (get arg :failedVersions))))
    (.build builder)))

(defn to-edn
  [^BatchDeleteVersionsMetadata arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getFailedVersionsList arg))
                  (assoc :failedVersions
                    (protobuf/ProtocolStringList-to-edn (.getFailedVersionsList
                                                          arg))))]
      (global/strict! :gcp.artifact-registry.v1/BatchDeleteVersionsMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The metadata of an LRO from deleting multiple versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.BatchDeleteVersionsMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/BatchDeleteVersionsMetadata}
   [:failedVersions
    {:optional true,
     :doc
       "The versions the operation failed to delete.\n\n`repeated string failed_versions = 2;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.artifact-registry.v1.BatchDeleteVersionsMetadata"
                          {:gcp.artifact-registry.v1/BatchDeleteVersionsMetadata
                             schema})