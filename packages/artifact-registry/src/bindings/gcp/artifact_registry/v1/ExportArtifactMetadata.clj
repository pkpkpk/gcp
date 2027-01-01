;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ExportArtifactMetadata
  {:doc
     "<pre>\nThe LRO metadata for exporting an artifact.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ExportArtifactMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ExportArtifactMetadata"
   :gcp.dev/certification
     {:base-seed 1798637252391
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252391 :standard 1798637252392 :stress 1798637252393}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.413548612Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let mapv
                   not= seq some->> some? when])
  (:require [gcp.artifact-registry.v1.Hash :as Hash]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ExportArtifactMetadata
            ExportArtifactMetadata$Builder ExportArtifactMetadata$ExportedFile
            ExportArtifactMetadata$ExportedFile$Builder
            ExportArtifactMetadata$ExportedFile$DestinationCase]))

(declare from-edn
         to-edn
         ExportedFile$DestinationCase-from-edn
         ExportedFile$DestinationCase-to-edn
         ExportedFile-from-edn
         ExportedFile-to-edn)

(def ExportedFile$DestinationCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/ExportArtifactMetadata.ExportedFile.DestinationCase}
   "GCS_OBJECT_PATH" "DESTINATION_NOT_SET"])

(defn ^ExportArtifactMetadata$ExportedFile ExportedFile-from-edn
  [arg]
  (let [builder (ExportArtifactMetadata$ExportedFile/newBuilder)]
    (when (seq (get arg :hashes))
      (.addAllHashes builder (mapv Hash/from-edn (get arg :hashes))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (cond (contains? arg :gcsObjectPath)
            (.setGcsObjectPath builder (get arg :gcsObjectPath)))
    (.build builder)))

(defn ExportedFile-to-edn
  [^ExportArtifactMetadata$ExportedFile arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getHashesList arg))
                  (assoc :hashes (mapv Hash/to-edn (.getHashesList arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))
          res (case (.name (.getDestinationCase arg))
                "GCS_OBJECT_PATH" (assoc res
                                    :gcsObjectPath (.getGcsObjectPath arg))
                res)]
      res)))

(def ExportedFile-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe exported artifact file.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ExportArtifactMetadata.ExportedFile}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/ExportArtifactMetadata.ExportedFile}
   [:map {:closed true}
    [:gcsObjectPath
     {:optional true,
      :getter-doc
        "<pre>\nCloud Storage Object path of the exported file. Examples:\n`dst_bucket/file1`, `dst_bucket/sub_dir/file1`\n</pre>\n\n<code>string gcs_object_path = 2;</code>\n\n@return The gcsObjectPath.",
      :setter-doc
        "<pre>\nCloud Storage Object path of the exported file. Examples:\n`dst_bucket/file1`, `dst_bucket/sub_dir/file1`\n</pre>\n\n<code>string gcs_object_path = 2;</code>\n\n@param value The gcsObjectPath to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:hashes
     {:optional true,
      :getter-doc
        "<pre>\nThe hashes of the file content.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Hash hashes = 3;</code>",
      :setter-doc
        "<pre>\nThe hashes of the file content.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Hash hashes = 3;</code>"}
     [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Hash]]
    [:name
     {:optional true,
      :getter-doc
        "<pre>\nName of the exported artifact file.\nFormat: `projects/p1/locations/us/repositories/repo1/files/file1`\n</pre>\n\n<code>string name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nName of the exported artifact file.\nFormat: `projects/p1/locations/us/repositories/repo1/files/file1`\n</pre>\n\n<code>string name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message "Only one of these keys may be present: #{:gcsObjectPath}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:gcsObjectPath})) 1)))]])

(defn ^ExportArtifactMetadata from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ExportArtifactMetadata
                  arg
                  :from-edn)
  (let [builder (ExportArtifactMetadata/newBuilder)]
    (when (seq (get arg :exportedFiles))
      (.addAllExportedFiles builder
                            (mapv ExportedFile-from-edn
                              (get arg :exportedFiles))))
    (.build builder)))

(defn to-edn
  [^ExportArtifactMetadata arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getExportedFilesList arg))
                  (assoc :exportedFiles
                    (mapv ExportedFile-to-edn (.getExportedFilesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ExportArtifactMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe LRO metadata for exporting an artifact.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ExportArtifactMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ExportArtifactMetadata}
   [:exportedFiles
    {:optional true,
     :getter-doc
       "<pre>\nThe exported artifact files.\n</pre>\n\n<code>\nrepeated .google.devtools.artifactregistry.v1.ExportArtifactMetadata.ExportedFile exported_files = 1;\n</code>",
     :setter-doc
       "<pre>\nThe exported artifact files.\n</pre>\n\n<code>\nrepeated .google.devtools.artifactregistry.v1.ExportArtifactMetadata.ExportedFile exported_files = 1;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.artifact-registry.v1/ExportArtifactMetadata.ExportedFile]]]])

(global/include-registry!
  "gcp.artifact-registry.v1.ExportArtifactMetadata"
  {:gcp.artifact-registry.v1/ExportArtifactMetadata schema,
   :gcp.artifact-registry.v1/ExportArtifactMetadata.ExportedFile
     ExportedFile-schema,
   :gcp.artifact-registry.v1/ExportArtifactMetadata.ExportedFile.DestinationCase
     ExportedFile$DestinationCase-schema})