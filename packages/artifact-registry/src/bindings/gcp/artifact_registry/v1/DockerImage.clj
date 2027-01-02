;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.DockerImage
  {:doc
     "DockerImage represents a docker artifact.\nThe following fields are returned as untyped metadata in the Version\nresource, using camelcase keys (i.e. metadata.imageSizeBytes):\n* imageSizeBytes\n* mediaType\n* buildTime\n\nProtobuf type `google.devtools.artifactregistry.v1.DockerImage`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.DockerImage"
   :gcp.dev/certification
     {:base-seed 1798842797986
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842797986 :standard 1798842797987 :stress 1798842797988}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.010698686Z"}}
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
      "DockerImage represents a docker artifact.\nThe following fields are returned as untyped metadata in the Version\nresource, using camelcase keys (i.e. metadata.imageSizeBytes):\n* imageSizeBytes\n* mediaType\n* buildTime\n\nProtobuf type `google.devtools.artifactregistry.v1.DockerImage`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/DockerImage}
   [:artifactType
    {:optional true,
     :doc
       "ArtifactType of this image, e.g. \"application/vnd.example+type\".\nIf the `subject_digest` is set and no `artifact_type` is given, the\n`media_type` will be considered as the `artifact_type`. This field is\nreturned as the `metadata.artifactType` field in the Version resource.\n\n`string artifact_type = 9;`"}
    [:string {:min 1, :gen/max 1}]]
   [:buildTime
    {:optional true,
     :doc
       "The time this image was built.\nThis field is returned as the 'metadata.buildTime' field in the\nVersion resource.\nThe build time is returned to the client as an RFC 3339 string, which can\nbe easily used with the JavaScript Date constructor.\n\n`.google.protobuf.Timestamp build_time = 7;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:imageManifests
    {:optional true,
     :doc
       "Optional. For multi-arch images (manifest lists), this field contains the\nlist of image manifests.\n\n`repeated .google.devtools.artifactregistry.v1.ImageManifest image_manifests = 11 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/ImageManifest]]
   [:imageSizeBytes
    {:optional true,
     :doc
       "Calculated size of the image.\nThis field is returned as the 'metadata.imageSizeBytes' field in the\nVersion resource.\n\n`int64 image_size_bytes = 4;`"}
    :i64]
   [:mediaType
    {:optional true,
     :doc
       "Media type of this image, e.g.\n\"application/vnd.docker.distribution.manifest.v2+json\".\nThis field is returned as the 'metadata.mediaType' field in the\nVersion resource.\n\n`string media_type = 6;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. registry_location, project_id, repository_name and image id forms\na unique image\nname:`projects/<project_id>/locations/<location>/repositories/<repository_name>/dockerImages/<docker_image>`.\nFor example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/dockerImages/\nnginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\n\"nginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\"\nis the image's digest.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:tags
    {:optional true,
     :doc "Tags attached to this image.\n\n`repeated string tags = 3;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the docker image was last updated.\n\n`.google.protobuf.Timestamp update_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uploadTime
    {:optional true,
     :doc
       "Time the image was uploaded.\n\n`.google.protobuf.Timestamp upload_time = 5;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uri
    {:doc
       "Required. URL to access the image.\nExample:\nus-west4-docker.pkg.dev/test-project/test-repo/nginx&#64;sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf\n\n`string uri = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.DockerImage"
                          {:gcp.artifact-registry.v1/DockerImage schema})