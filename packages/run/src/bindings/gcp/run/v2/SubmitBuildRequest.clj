;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SubmitBuildRequest
  {:doc
     "<pre>\nRequest message for submitting a Build.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SubmitBuildRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.SubmitBuildRequest"
   :gcp.dev/certification
     {:base-seed 1798637212817
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637212817 :standard 1798637212818 :stress 1798637212819}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:52.870521332Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   seq simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.StorageSource :as StorageSource])
  (:import
    [com.google.api LaunchStage]
    [com.google.cloud.run.v2 SubmitBuildRequest SubmitBuildRequest$BuildTypeCase
     SubmitBuildRequest$Builder SubmitBuildRequest$BuildpacksBuild
     SubmitBuildRequest$BuildpacksBuild$Builder SubmitBuildRequest$DockerBuild
     SubmitBuildRequest$DockerBuild$Builder SubmitBuildRequest$SourceCase]
    [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         DockerBuild-from-edn
         DockerBuild-to-edn
         BuildpacksBuild-from-edn
         BuildpacksBuild-to-edn
         SourceCase-from-edn
         SourceCase-to-edn
         BuildTypeCase-from-edn
         BuildTypeCase-to-edn)

(defn ^SubmitBuildRequest$DockerBuild DockerBuild-from-edn
  [arg]
  (let [builder (SubmitBuildRequest$DockerBuild/newBuilder)] (.build builder)))

(defn DockerBuild-to-edn
  [^SubmitBuildRequest$DockerBuild arg]
  (when arg (cond-> {})))

(def DockerBuild-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nBuild the source using Docker. This means the source has a Dockerfile.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SubmitBuildRequest.DockerBuild}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/SubmitBuildRequest.DockerBuild}])

(defn ^SubmitBuildRequest$BuildpacksBuild BuildpacksBuild-from-edn
  [arg]
  (let [builder (SubmitBuildRequest$BuildpacksBuild/newBuilder)]
    (when (some? (get arg :baseImage))
      (.setBaseImage builder (get arg :baseImage)))
    (when (some? (get arg :cacheImageUri))
      (.setCacheImageUri builder (get arg :cacheImageUri)))
    (when (some? (get arg :enableAutomaticUpdates))
      (.setEnableAutomaticUpdates builder (get arg :enableAutomaticUpdates)))
    (when (seq (get arg :environmentVariables))
      (.putAllEnvironmentVariables builder
                                   (global/stringify-keys
                                     (get arg :environmentVariables))))
    (when (some? (get arg :functionTarget))
      (.setFunctionTarget builder (get arg :functionTarget)))
    (when (some? (get arg :projectDescriptor))
      (.setProjectDescriptor builder (get arg :projectDescriptor)))
    (.build builder)))

(defn BuildpacksBuild-to-edn
  [^SubmitBuildRequest$BuildpacksBuild arg]
  (when arg
    (cond-> {}
      (some->> (.getBaseImage arg)
               (not= ""))
        (assoc :baseImage (.getBaseImage arg))
      (some->> (.getCacheImageUri arg)
               (not= ""))
        (assoc :cacheImageUri (.getCacheImageUri arg))
      (.getEnableAutomaticUpdates arg) (assoc :enableAutomaticUpdates
                                         (.getEnableAutomaticUpdates arg))
      (seq (.getEnvironmentVariablesMap arg))
        (assoc :environmentVariables
          (global/keywordize-keys (.getEnvironmentVariablesMap arg)))
      (some->> (.getFunctionTarget arg)
               (not= ""))
        (assoc :functionTarget (.getFunctionTarget arg))
      (some->> (.getProjectDescriptor arg)
               (not= ""))
        (assoc :projectDescriptor (.getProjectDescriptor arg)))))

(def BuildpacksBuild-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nBuild the source using Buildpacks.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SubmitBuildRequest.BuildpacksBuild}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/SubmitBuildRequest.BuildpacksBuild}
   [:baseImage
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The base image to use for the build.\n</pre>\n\n<code>string base_image = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The baseImage.",
     :setter-doc
       "<pre>\nOptional. The base image to use for the build.\n</pre>\n\n<code>string base_image = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The baseImage to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:cacheImageUri
    {:optional true,
     :getter-doc
       "<pre>\nOptional. cache_image_uri is the GCR/AR URL where the cache image will be\nstored. cache_image_uri is optional and omitting it will disable caching.\nThis URL must be stable across builds. It is used to derive a\nbuild-specific temporary URL by substituting the tag with the build ID.\nThe build will clean up the temporary image on a best-effort basis.\n</pre>\n\n<code>string cache_image_uri = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The cacheImageUri.",
     :setter-doc
       "<pre>\nOptional. cache_image_uri is the GCR/AR URL where the cache image will be\nstored. cache_image_uri is optional and omitting it will disable caching.\nThis URL must be stable across builds. It is used to derive a\nbuild-specific temporary URL by substituting the tag with the build ID.\nThe build will clean up the temporary image on a best-effort basis.\n</pre>\n\n<code>string cache_image_uri = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The cacheImageUri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:enableAutomaticUpdates
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Whether or not the application container will be enrolled in\nautomatic base image updates. When true, the application will be built on\na scratch base image, so the base layers can be appended at run time.\n</pre>\n\n<code>bool enable_automatic_updates = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The enableAutomaticUpdates.",
     :setter-doc
       "<pre>\nOptional. Whether or not the application container will be enrolled in\nautomatic base image updates. When true, the application will be built on\na scratch base image, so the base layers can be appended at run time.\n</pre>\n\n<code>bool enable_automatic_updates = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The enableAutomaticUpdates to set.\n@return This builder for chaining."}
    :boolean]
   [:environmentVariables
    {:optional true,
     :getter-doc
       "<pre>\nOptional. User-provided build-time environment variables.\n</pre>\n\n<code>\nmap&lt;string, string&gt; environment_variables = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. User-provided build-time environment variables.\n</pre>\n\n<code>\nmap&lt;string, string&gt; environment_variables = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:functionTarget
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Name of the function target if the source is a function source.\nRequired for function builds.\n</pre>\n\n<code>string function_target = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The functionTarget.",
     :setter-doc
       "<pre>\nOptional. Name of the function target if the source is a function source.\nRequired for function builds.\n</pre>\n\n<code>string function_target = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The functionTarget to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:projectDescriptor
    {:optional true,
     :getter-doc
       "<pre>\nOptional. project_descriptor stores the path to the project descriptor\nfile. When empty, it means that there is no project descriptor file in\nthe source.\n</pre>\n\n<code>string project_descriptor = 7 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The projectDescriptor.",
     :setter-doc
       "<pre>\nOptional. project_descriptor stores the path to the project descriptor\nfile. When empty, it means that there is no project descriptor file in\nthe source.\n</pre>\n\n<code>string project_descriptor = 7 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The projectDescriptor to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def SourceCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/SubmitBuildRequest.SourceCase} "STORAGE_SOURCE"
   "SOURCE_NOT_SET"])

(def BuildTypeCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/SubmitBuildRequest.BuildTypeCase} "BUILDPACK_BUILD"
   "DOCKER_BUILD" "BUILDTYPE_NOT_SET"])

(defn ^SubmitBuildRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/SubmitBuildRequest arg :from-edn)
  (let [builder (SubmitBuildRequest/newBuilder)]
    (when (some? (get arg :client)) (.setClient builder (get arg :client)))
    (when (some? (get arg :imageUri))
      (.setImageUri builder (get arg :imageUri)))
    (when (some? (get arg :machineType))
      (.setMachineType builder (get arg :machineType)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :releaseTrack))
      (.setReleaseTrack builder (LaunchStage/valueOf (get arg :releaseTrack))))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (when (seq (get arg :tags)) (.addAllTags builder (seq (get arg :tags))))
    (when (some? (get arg :workerPool))
      (.setWorkerPool builder (get arg :workerPool)))
    (cond (contains? arg :buildpackBuild) (.setBuildpackBuild
                                            builder
                                            (BuildpacksBuild-from-edn
                                              (get arg :buildpackBuild)))
          (contains? arg :dockerBuild)
            (.setDockerBuild builder
                             (DockerBuild-from-edn (get arg :dockerBuild))))
    (cond (contains? arg :storageSource) (.setStorageSource
                                           builder
                                           (StorageSource/from-edn
                                             (get arg :storageSource))))
    (.build builder)))

(defn to-edn
  [^SubmitBuildRequest arg]
  (when arg
    (let [res (let [res (cond-> {:imageUri (.getImageUri arg),
                                 :parent (.getParent arg)}
                          (some->> (.getClient arg)
                                   (not= ""))
                            (assoc :client (.getClient arg))
                          (some->> (.getMachineType arg)
                                   (not= ""))
                            (assoc :machineType (.getMachineType arg))
                          (.getReleaseTrack arg)
                            (assoc :releaseTrack (.name (.getReleaseTrack arg)))
                          (some->> (.getServiceAccount arg)
                                   (not= ""))
                            (assoc :serviceAccount (.getServiceAccount arg))
                          (seq (.getTagsList arg))
                            (assoc :tags
                              (protobuf/ProtocolStringList-to-edn (.getTagsList
                                                                    arg)))
                          (some->> (.getWorkerPool arg)
                                   (not= ""))
                            (assoc :workerPool (.getWorkerPool arg)))
                    res (case (.name (.getBuildTypeCase arg))
                          "BUILDPACK_BUILD" (assoc res
                                              :buildpackBuild
                                                (BuildpacksBuild-to-edn
                                                  (.getBuildpackBuild arg)))
                          "DOCKER_BUILD" (assoc res
                                           :dockerBuild (DockerBuild-to-edn
                                                          (.getDockerBuild
                                                            arg)))
                          res)
                    res (case (.name (.getSourceCase arg))
                          "STORAGE_SOURCE" (assoc res
                                             :storageSource
                                               (StorageSource/to-edn
                                                 (.getStorageSource arg)))
                          res)]
                res)]
      (global/strict! :gcp.run.v2/SubmitBuildRequest res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRequest message for submitting a Build.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SubmitBuildRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/SubmitBuildRequest}
   [:map {:closed true}
    [:buildpackBuild
     {:optional true,
      :getter-doc
        "<pre>\nBuild the source using Buildpacks.\n</pre>\n\n<code>.google.cloud.run.v2.SubmitBuildRequest.BuildpacksBuild buildpack_build = 4;</code>\n\n@return The buildpackBuild.",
      :setter-doc
        "<pre>\nBuild the source using Buildpacks.\n</pre>\n\n<code>.google.cloud.run.v2.SubmitBuildRequest.BuildpacksBuild buildpack_build = 4;</code>"}
     [:ref :gcp.run.v2/SubmitBuildRequest.BuildpacksBuild]]
    [:client
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The client that initiated the build request.\n</pre>\n\n<code>string client = 11 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The client.",
      :setter-doc
        "<pre>\nOptional. The client that initiated the build request.\n</pre>\n\n<code>string client = 11 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The client to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:dockerBuild
     {:optional true,
      :getter-doc
        "<pre>\nBuild the source using Docker. This means the source has a Dockerfile.\n</pre>\n\n<code>.google.cloud.run.v2.SubmitBuildRequest.DockerBuild docker_build = 5;</code>\n\n@return The dockerBuild.",
      :setter-doc
        "<pre>\nBuild the source using Docker. This means the source has a Dockerfile.\n</pre>\n\n<code>.google.cloud.run.v2.SubmitBuildRequest.DockerBuild docker_build = 5;</code>"}
     [:ref :gcp.run.v2/SubmitBuildRequest.DockerBuild]]
    [:imageUri
     {:getter-doc
        "<pre>\nRequired. Artifact Registry URI to store the built image.\n</pre>\n\n<code>string image_uri = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The imageUri.",
      :setter-doc
        "<pre>\nRequired. Artifact Registry URI to store the built image.\n</pre>\n\n<code>string image_uri = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The imageUri to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:machineType
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The machine type from default pool to use for the build. If left\nblank, cloudbuild will use a sensible default. Currently only E2_HIGHCPU_8\nis supported. If worker_pool is set, this field will be ignored.\n</pre>\n\n<code>string machine_type = 9 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The machineType.",
      :setter-doc
        "<pre>\nOptional. The machine type from default pool to use for the build. If left\nblank, cloudbuild will use a sensible default. Currently only E2_HIGHCPU_8\nis supported. If worker_pool is set, this field will be ignored.\n</pre>\n\n<code>string machine_type = 9 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The machineType to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:parent
     {:getter-doc
        "<pre>\nRequired. The project and location to build in. Location must be a region,\ne.g., 'us-central1' or 'global' if the global builder is to be used.\nFormat:\n`projects/{project}/locations/{location}`\n</pre>\n\n<code>string parent = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The parent.",
      :setter-doc
        "<pre>\nRequired. The project and location to build in. Location must be a region,\ne.g., 'us-central1' or 'global' if the global builder is to be used.\nFormat:\n`projects/{project}/locations/{location}`\n</pre>\n\n<code>string parent = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:releaseTrack
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The release track of the client that initiated the build request.\n</pre>\n\n<code>.google.api.LaunchStage release_track = 10 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The releaseTrack.",
      :setter-doc
        "<pre>\nOptional. The release track of the client that initiated the build request.\n</pre>\n\n<code>.google.api.LaunchStage release_track = 10 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The releaseTrack to set.\n@return This builder for chaining."}
     [:enum {:closed true} "LAUNCH_STAGE_UNSPECIFIED" "UNIMPLEMENTED"
      "PRELAUNCH" "EARLY_ACCESS" "ALPHA" "BETA" "GA" "DEPRECATED"]]
    [:serviceAccount
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The service account to use for the build. If not set, the default\nCloud Build service account for the project will be used.\n</pre>\n\n<code>string service_account = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The serviceAccount.",
      :setter-doc
        "<pre>\nOptional. The service account to use for the build. If not set, the default\nCloud Build service account for the project will be used.\n</pre>\n\n<code>string service_account = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The serviceAccount to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:storageSource
     {:getter-doc
        "<pre>\nRequired. Source for the build.\n</pre>\n\n<code>\n.google.cloud.run.v2.StorageSource storage_source = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The storageSource.",
      :setter-doc
        "<pre>\nRequired. Source for the build.\n</pre>\n\n<code>\n.google.cloud.run.v2.StorageSource storage_source = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
     :gcp.run.v2/StorageSource]
    [:tags
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Additional tags to annotate the build.\n</pre>\n\n<code>repeated string tags = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return A list containing the tags.",
      :setter-doc
        "<pre>\nOptional. Additional tags to annotate the build.\n</pre>\n\n<code>repeated string tags = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param values The tags to add.\n@return This builder for chaining."}
     :gcp.foreign.com.google.protobuf/ProtocolStringList]
    [:workerPool
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Name of the Cloud Build private pool that should be used to build\nthe function. The format of this field is\n`projects/{project}/locations/{region}/workerPools/{workerPool}` where\n`{project}` and `{region}` are the project id and region respectively where\nthe worker pool is defined and `{workerPool}` is the short name of the\nworker pool.\n</pre>\n\n<code>\nstring worker_pool = 7 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The workerPool.",
      :setter-doc
        "<pre>\nOptional. Name of the Cloud Build private pool that should be used to build\nthe function. The format of this field is\n`projects/{project}/locations/{region}/workerPools/{workerPool}` where\n`{project}` and `{region}` are the project id and region respectively where\nthe worker pool is defined and `{workerPool}` is the short name of the\nworker pool.\n</pre>\n\n<code>\nstring worker_pool = 7 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The workerPool to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:buildpackBuild :dockerBuild}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:buildpackBuild :dockerBuild}))
                 1)))]
   [:fn
    {:error/message "Only one of these keys may be present: #{:storageSource}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:storageSource})) 1)))]])

(global/include-registry!
  "gcp.run.v2.SubmitBuildRequest"
  {:gcp.run.v2/SubmitBuildRequest schema,
   :gcp.run.v2/SubmitBuildRequest.BuildTypeCase BuildTypeCase-schema,
   :gcp.run.v2/SubmitBuildRequest.BuildpacksBuild BuildpacksBuild-schema,
   :gcp.run.v2/SubmitBuildRequest.DockerBuild DockerBuild-schema,
   :gcp.run.v2/SubmitBuildRequest.SourceCase SourceCase-schema})