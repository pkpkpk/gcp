;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuiltImage
  {:doc
     "An image built by the pipeline.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuiltImage`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BuiltImage"
   :gcp.dev/certification
     {:base-seed 1798854184628
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184628 :standard 1798854184629 :stress 1798854184630}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.635702053Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.TimeSpan :as TimeSpan]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BuiltImage BuiltImage$Builder
            BuiltImage$OCIMediaType]))

(declare from-edn to-edn OCIMediaType-from-edn OCIMediaType-to-edn)

(def OCIMediaType-schema
  [:enum
   {:closed true,
    :doc
      "Possible values for the OCI media type of the artifact.\nSee https://specs.opencontainers.org/image-spec/media-types/ for more\ndetails.\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuiltImage.OCIMediaType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuiltImage.OCIMediaType}
   "OCI_MEDIA_TYPE_UNSPECIFIED" "IMAGE_MANIFEST" "IMAGE_INDEX"])

(defn ^BuiltImage from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuiltImage arg :from-edn)
  (let [builder (BuiltImage/newBuilder)]
    (when (some? (get arg :artifactRegistryPackage))
      (.setArtifactRegistryPackage builder (get arg :artifactRegistryPackage)))
    (when (some? (get arg :digest)) (.setDigest builder (get arg :digest)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :ociMediaType))
      (.setOciMediaType builder
                        (BuiltImage$OCIMediaType/valueOf (get arg
                                                              :ociMediaType))))
    (when (some? (get arg :pushTiming))
      (.setPushTiming builder (TimeSpan/from-edn (get arg :pushTiming))))
    (.build builder)))

(defn to-edn
  [^BuiltImage arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getArtifactRegistryPackage arg)
                         (not= ""))
                  (assoc :artifactRegistryPackage
                    (.getArtifactRegistryPackage arg))
                (some->> (.getDigest arg)
                         (not= ""))
                  (assoc :digest (.getDigest arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getOciMediaType arg) (assoc :ociMediaType
                                         (.name (.getOciMediaType arg)))
                (.hasPushTiming arg) (assoc :pushTiming
                                       (TimeSpan/to-edn (.getPushTiming arg))))]
      (global/strict! :gcp.cloudbuild.v1/BuiltImage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "An image built by the pipeline.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuiltImage`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BuiltImage}
   [:artifactRegistryPackage
    {:optional true,
     :read-only true,
     :doc
       "Output only. Path to the artifact in Artifact Registry.\n\n`string artifact_registry_package = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:digest
    {:optional true, :doc "Docker Registry 2.0 digest.\n\n`string digest = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Name used to push the container image to Google Container Registry, as\npresented to `docker push`.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:ociMediaType
    {:optional true,
     :read-only true,
     :doc
       "Output only. The OCI media type of the artifact. Non-OCI images, such as\nDocker images, will have an unspecified value.\n\n`.google.devtools.cloudbuild.v1.BuiltImage.OCIMediaType oci_media_type = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "OCI_MEDIA_TYPE_UNSPECIFIED" "IMAGE_MANIFEST"
     "IMAGE_INDEX"]]
   [:pushTiming
    {:optional true,
     :read-only true,
     :doc
       "Output only. Stores timing information for pushing the specified image.\n\n`.google.devtools.cloudbuild.v1.TimeSpan push_timing = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/TimeSpan]])

(global/include-registry! "gcp.cloudbuild.v1.BuiltImage"
                          {:gcp.cloudbuild.v1/BuiltImage schema,
                           :gcp.cloudbuild.v1/BuiltImage.OCIMediaType
                             OCIMediaType-schema})