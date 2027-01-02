;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ExportArtifactResponse
  {:doc
     "The response for exporting an artifact to a destination.\n\nProtobuf type `google.devtools.artifactregistry.v1.ExportArtifactResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ExportArtifactResponse"
   :gcp.dev/certification
     {:base-seed 1798842802172
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802172 :standard 1798842802173 :stress 1798842802174}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.205969530Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.artifact-registry.v1.Version :as Version]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ExportArtifactResponse
            ExportArtifactResponse$Builder]))

(declare from-edn to-edn)

(defn ^ExportArtifactResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ExportArtifactResponse
                  arg
                  :from-edn)
  (let [builder (ExportArtifactResponse/newBuilder)]
    (when (some? (get arg :exportedVersion))
      (.setExportedVersion builder
                           (Version/from-edn (get arg :exportedVersion))))
    (.build builder)))

(defn to-edn
  [^ExportArtifactResponse arg]
  (when arg
    (let [res (cond-> {}
                (.hasExportedVersion arg) (assoc :exportedVersion
                                            (Version/to-edn (.getExportedVersion
                                                              arg))))]
      (global/strict! :gcp.artifact-registry.v1/ExportArtifactResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response for exporting an artifact to a destination.\n\nProtobuf type `google.devtools.artifactregistry.v1.ExportArtifactResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ExportArtifactResponse}
   [:exportedVersion
    {:optional true,
     :doc
       "The exported version. Should be the same as the request version with\nfingerprint resource name.\n\n`.google.devtools.artifactregistry.v1.Version exported_version = 1;`"}
    :gcp.artifact-registry.v1/Version]])

(global/include-registry! "gcp.artifact-registry.v1.ExportArtifactResponse"
                          {:gcp.artifact-registry.v1/ExportArtifactResponse
                             schema})