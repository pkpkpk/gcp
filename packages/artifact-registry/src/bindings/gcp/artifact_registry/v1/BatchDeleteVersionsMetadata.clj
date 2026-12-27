;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.BatchDeleteVersionsMetadata
  {:doc
     "<pre>\nThe metadata of an LRO from deleting multiple versions.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.BatchDeleteVersionsMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.BatchDeleteVersionsMetadata"
   :gcp.dev/certification
     {:base-seed 1798404231348
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404231348 :standard 1798404231349 :stress 1798404231350}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:43:52.717373029Z"}}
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
  {:post [(global/strict! :gcp.artifact-registry.v1/BatchDeleteVersionsMetadata
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getFailedVersionsList arg)) (assoc :failedVersions
                                           (protobuf/ProtocolStringList-to-edn
                                             (.getFailedVersionsList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe metadata of an LRO from deleting multiple versions.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.BatchDeleteVersionsMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/BatchDeleteVersionsMetadata}
   [:failedVersions
    {:optional true,
     :getter-doc
       "<pre>\nThe versions the operation failed to delete.\n</pre>\n\n<code>repeated string failed_versions = 2;</code>\n\n@return A list containing the failedVersions.",
     :setter-doc
       "<pre>\nThe versions the operation failed to delete.\n</pre>\n\n<code>repeated string failed_versions = 2;</code>\n\n@param values The failedVersions to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.artifact-registry.v1.BatchDeleteVersionsMetadata"
                          {:gcp.artifact-registry.v1/BatchDeleteVersionsMetadata
                             schema})