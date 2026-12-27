;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ExportArtifactResponse
  {:doc
     "<pre>\nThe response for exporting an artifact to a destination.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ExportArtifactResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ExportArtifactResponse"
   :gcp.dev/certification
     {:base-seed 1798404327590
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404327590 :standard 1798404327591 :stress 1798404327592}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:28.992652285Z"}}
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
  {:post [(global/strict! :gcp.artifact-registry.v1/ExportArtifactResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.hasExportedVersion arg) (assoc :exportedVersion
                                  (Version/to-edn (.getExportedVersion arg))))))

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