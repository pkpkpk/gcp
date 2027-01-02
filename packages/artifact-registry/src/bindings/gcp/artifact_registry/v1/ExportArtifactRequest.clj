;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ExportArtifactRequest
  {:doc
     "The request for exporting an artifact to a destination.\n\nProtobuf type `google.devtools.artifactregistry.v1.ExportArtifactRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ExportArtifactRequest"
   :gcp.dev/certification
     {:base-seed 1798842802255
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802255 :standard 1798842802256 :stress 1798842802257}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.287593045Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ExportArtifactRequest
            ExportArtifactRequest$Builder ExportArtifactRequest$DestinationCase
            ExportArtifactRequest$SourceArtifactCase]))

(declare from-edn
         to-edn
         SourceArtifactCase-from-edn
         SourceArtifactCase-to-edn
         DestinationCase-from-edn
         DestinationCase-to-edn)

(def SourceArtifactCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/ExportArtifactRequest.SourceArtifactCase}
   "SOURCE_VERSION" "SOURCE_TAG" "SOURCEARTIFACT_NOT_SET"])

(def DestinationCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/ExportArtifactRequest.DestinationCase}
   "GCS_PATH" "DESTINATION_NOT_SET"])

(defn ^ExportArtifactRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ExportArtifactRequest arg :from-edn)
  (let [builder (ExportArtifactRequest/newBuilder)]
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (cond (contains? arg :gcsPath) (.setGcsPath builder (get arg :gcsPath)))
    (cond (contains? arg :sourceTag) (.setSourceTag builder
                                                    (get arg :sourceTag))
          (contains? arg :sourceVersion)
            (.setSourceVersion builder (get arg :sourceVersion)))
    (.build builder)))

(defn to-edn
  [^ExportArtifactRequest arg]
  (when arg
    (let [res (let [res (cond-> {:repository (.getRepository arg)})
                    res (case (.name (.getDestinationCase arg))
                          "GCS_PATH" (assoc res :gcsPath (.getGcsPath arg))
                          res)
                    res (case (.name (.getSourceArtifactCase arg))
                          "SOURCE_TAG" (assoc res
                                         :sourceTag (.getSourceTag arg))
                          "SOURCE_VERSION"
                            (assoc res :sourceVersion (.getSourceVersion arg))
                          res)]
                res)]
      (global/strict! :gcp.artifact-registry.v1/ExportArtifactRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "The request for exporting an artifact to a destination.\n\nProtobuf type `google.devtools.artifactregistry.v1.ExportArtifactRequest`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/ExportArtifactRequest}
   [:map {:closed true}
    [:gcsPath
     {:optional true,
      :doc
        "The Cloud Storage path to export the artifact to. Should start with the\nbucket name, and optionally have a directory path. Examples:\n`dst_bucket`, `dst_bucket/sub_dir`.\nExisting objects with the same path will be overwritten.\n\n`string gcs_path = 3;`"}
     [:string {:min 1, :gen/max 1}]]
    [:repository
     {:doc
        "Required. The repository of the artifact to export.\nFormat: projects/{project}/locations/{location}/repositories/{repository}\n\n`string repository = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:sourceTag
     {:optional true,
      :doc
        "The artifact tag to export.\nFormat:projects/{project}/locations/{location}/repositories/{repository}/packages/{package}/tags/{tag}\n\n`string source_tag = 4 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:sourceVersion
     {:optional true,
      :doc
        "The artifact version to export.\nFormat:\nprojects/{project}/locations/{location}/repositories/{repository}/packages/{package}/versions/{version}\n\n`string source_version = 2 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]]
   [:fn {:error/message "Only one of these keys may be present: #{:gcsPath}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:gcsPath})) 1)))]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:sourceTag :sourceVersion}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:sourceTag :sourceVersion}))
                 1)))]])

(global/include-registry!
  "gcp.artifact-registry.v1.ExportArtifactRequest"
  {:gcp.artifact-registry.v1/ExportArtifactRequest schema,
   :gcp.artifact-registry.v1/ExportArtifactRequest.DestinationCase
     DestinationCase-schema,
   :gcp.artifact-registry.v1/ExportArtifactRequest.SourceArtifactCase
     SourceArtifactCase-schema})