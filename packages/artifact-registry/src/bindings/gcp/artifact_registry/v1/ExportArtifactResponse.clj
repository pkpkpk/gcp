;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ExportArtifactResponse
  {:doc
     "<pre>\nThe response for exporting an artifact to a destination.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ExportArtifactResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ExportArtifactResponse"
   :gcp.dev/certification
     {:base-seed 1798637252973
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252973 :standard 1798637252974 :stress 1798637252975}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:33.006348623Z"}}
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
      "<pre>\nThe response for exporting an artifact to a destination.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ExportArtifactResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ExportArtifactResponse}
   [:exportedVersion
    {:optional true,
     :getter-doc
       "<pre>\nThe exported version. Should be the same as the request version with\nfingerprint resource name.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Version exported_version = 1;</code>\n\n@return The exportedVersion.",
     :setter-doc
       "<pre>\nThe exported version. Should be the same as the request version with\nfingerprint resource name.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Version exported_version = 1;</code>"}
    :gcp.artifact-registry.v1/Version]])

(global/include-registry! "gcp.artifact-registry.v1.ExportArtifactResponse"
                          {:gcp.artifact-registry.v1/ExportArtifactResponse
                             schema})