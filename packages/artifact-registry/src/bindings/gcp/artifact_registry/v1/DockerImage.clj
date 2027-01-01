;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.DockerImage
  {:doc
     "<pre>\nDockerImage represents a docker artifact.\nThe following fields are returned as untyped metadata in the Version\nresource, using camelcase keys (i.e. metadata.imageSizeBytes):\n* imageSizeBytes\n* mediaType\n* buildTime\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DockerImage}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.DockerImage"
   :gcp.dev/certification
     {:base-seed 1798637249830
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249830 :standard 1798637249831 :stress 1798637249832}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.850463805Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq some->>
                   some? when])
  (:require [gcp.artifact-registry.v1.ImageManifest :as ImageManifest]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 DockerImage
            DockerImage$Builder]
           [com.google.protobuf ProtocolStringList Timestamp]))

(declare from-edn to-edn)

(defn ^DockerImage from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/DockerImage arg :from-edn)
  (let [builder (DockerImage/newBuilder)]
    (when (some? (get arg :artifactType))
      (.setArtifactType builder (get arg :artifactType)))
    (when (some? (get arg :buildTime))
      (.setBuildTime builder
                     (protobuf/Timestamp-from-edn (get arg :buildTime))))
    (when (seq (get arg :imageManifests))
      (.addAllImageManifests builder
                             (mapv ImageManifest/from-edn
                               (get arg :imageManifests))))
    (when (some? (get arg :imageSizeBytes))
      (.setImageSizeBytes builder (long (get arg :imageSizeBytes))))
    (when (some? (get arg :mediaType))
      (.setMediaType builder (get arg :mediaType)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :tags)) (.addAllTags builder (seq (get arg :tags))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :uploadTime))
      (.setUploadTime builder
                      (protobuf/Timestamp-from-edn (get arg :uploadTime))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^DockerImage arg]
  (when arg
    (let [res (cond-> {:name (.getName arg), :uri (.getUri arg)}
                (some->> (.getArtifactType arg)
                         (not= ""))
                  (assoc :artifactType (.getArtifactType arg))
                (.hasBuildTime arg) (assoc :buildTime
                                      (protobuf/Timestamp-to-edn (.getBuildTime
                                                                   arg)))
                (seq (.getImageManifestsList arg))
                  (assoc :imageManifests
                    (mapv ImageManifest/to-edn (.getImageManifestsList arg)))
                (.getImageSizeBytes arg) (assoc :imageSizeBytes
                                           (.getImageSizeBytes arg))
                (some->> (.getMediaType arg)
                         (not= ""))
                  (assoc :mediaType (.getMediaType arg))
                (seq (.getTagsList arg)) (assoc :tags
                                           (protobuf/ProtocolStringList-to-edn
                                             (.getTagsList arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (.hasUploadTime arg) (assoc :uploadTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUploadTime arg))))]
      (global/strict! :gcp.artifact-registry.v1/DockerImage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDockerImage represents a docker artifact.\nThe following fields are returned as untyped metadata in the Version\nresource, using camelcase keys (i.e. metadata.imageSizeBytes):\n* imageSizeBytes\n* mediaType\n* buildTime\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DockerImage}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/DockerImage}
   [:artifactType
    {:optional true,
     :getter-doc
       "<pre>\nArtifactType of this image, e.g. \"application/vnd.example+type\".\nIf the `subject_digest` is set and no `artifact_type` is given, the\n`media_type` will be considered as the `artifact_type`. This field is\nreturned as the `metadata.artifactType` field in the Version resource.\n</pre>\n\n<code>string artifact_type = 9;</code>\n\n@return The artifactType.",
     :setter-doc
       "<pre>\nArtifactType of this image, e.g. \"application/vnd.example+type\".\nIf the `subject_digest` is set and no `artifact_type` is given, the\n`media_type` will be considered as the `artifact_type`. This field is\nreturned as the `metadata.artifactType` field in the Version resource.\n</pre>\n\n<code>string artifact_type = 9;</code>\n\n@param value The artifactType to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:buildTime
    {:optional true,
     :getter-doc
       "<pre>\nThe time this image was built.\nThis field is returned as the 'metadata.buildTime' field in the\nVersion resource.\nThe build time is returned to the client as an RFC 3339 string, which can\nbe easily used with the JavaScript Date constructor.\n</pre>\n\n<code>.google.protobuf.Timestamp build_time = 7;</code>\n\n@return The buildTime.",
     :setter-doc
       "<pre>\nThe time this image was built.\nThis field is returned as the 'metadata.buildTime' field in the\nVersion resource.\nThe build time is returned to the client as an RFC 3339 string, which can\nbe easily used with the JavaScript Date constructor.\n</pre>\n\n<code>.google.protobuf.Timestamp build_time = 7;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:imageManifests
    {:optional true,
     :getter-doc
       "<pre>\nOptional. For multi-arch images (manifest lists), this field contains the\nlist of image manifests.\n</pre>\n\n<code>\nrepeated .google.devtools.artifactregistry.v1.ImageManifest image_manifests = 11 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. For multi-arch images (manifest lists), this field contains the\nlist of image manifests.\n</pre>\n\n<code>\nrepeated .google.devtools.artifactregistry.v1.ImageManifest image_manifests = 11 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/ImageManifest]]
   [:imageSizeBytes
    {:optional true,
     :getter-doc
       "<pre>\nCalculated size of the image.\nThis field is returned as the 'metadata.imageSizeBytes' field in the\nVersion resource.\n</pre>\n\n<code>int64 image_size_bytes = 4;</code>\n\n@return The imageSizeBytes.",
     :setter-doc
       "<pre>\nCalculated size of the image.\nThis field is returned as the 'metadata.imageSizeBytes' field in the\nVersion resource.\n</pre>\n\n<code>int64 image_size_bytes = 4;</code>\n\n@param value The imageSizeBytes to set.\n@return This builder for chaining."}
    :i64]
   [:mediaType
    {:optional true,
     :getter-doc
       "<pre>\nMedia type of this image, e.g.\n\"application/vnd.docker.distribution.manifest.v2+json\".\nThis field is returned as the 'metadata.mediaType' field in the\nVersion resource.\n</pre>\n\n<code>string media_type = 6;</code>\n\n@return The mediaType.",
     :setter-doc
       "<pre>\nMedia type of this image, e.g.\n\"application/vnd.docker.distribution.manifest.v2+json\".\nThis field is returned as the 'metadata.mediaType' field in the\nVersion resource.\n</pre>\n\n<code>string media_type = 6;</code>\n\n@param value The mediaType to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. registry_location, project_id, repository_name and image id forms\na unique image\nname:`projects/&lt;project_id&gt;/locations/&lt;location&gt;/repositories/&lt;repository_name&gt;/dockerImages/&lt;docker_image&gt;`.\nFor example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/dockerImages/\nnginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\n\"nginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\"\nis the image's digest.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. registry_location, project_id, repository_name and image id forms\na unique image\nname:`projects/&lt;project_id&gt;/locations/&lt;location&gt;/repositories/&lt;repository_name&gt;/dockerImages/&lt;docker_image&gt;`.\nFor example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/dockerImages/\nnginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\n\"nginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\"\nis the image's digest.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tags
    {:optional true,
     :getter-doc
       "<pre>\nTags attached to this image.\n</pre>\n\n<code>repeated string tags = 3;</code>\n\n@return A list containing the tags.",
     :setter-doc
       "<pre>\nTags attached to this image.\n</pre>\n\n<code>repeated string tags = 3;</code>\n\n@param values The tags to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the docker image was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uploadTime
    {:optional true,
     :getter-doc
       "<pre>\nTime the image was uploaded.\n</pre>\n\n<code>.google.protobuf.Timestamp upload_time = 5;</code>\n\n@return The uploadTime.",
     :setter-doc
       "<pre>\nTime the image was uploaded.\n</pre>\n\n<code>.google.protobuf.Timestamp upload_time = 5;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uri
    {:getter-doc
       "<pre>\nRequired. URL to access the image.\nExample:\nus-west4-docker.pkg.dev/test-project/test-repo/nginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\n</pre>\n\n<code>string uri = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nRequired. URL to access the image.\nExample:\nus-west4-docker.pkg.dev/test-project/test-repo/nginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\n</pre>\n\n<code>string uri = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.DockerImage"
                          {:gcp.artifact-registry.v1/DockerImage schema})