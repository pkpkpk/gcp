;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.Artifacts
  {:doc
     "Artifacts produced by a build that should be uploaded upon\nsuccessful completion of all build steps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.Artifacts"
   :gcp.dev/certification
     {:base-seed 1798854183885
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183885 :standard 1798854183886 :stress 1798854183887}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.931103310Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.cloudbuild.v1.TimeSpan :as TimeSpan]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 Artifacts Artifacts$ArtifactObjects
            Artifacts$ArtifactObjects$Builder Artifacts$Builder
            Artifacts$GenericArtifact Artifacts$GenericArtifact$Builder
            Artifacts$GoModule Artifacts$GoModule$Builder
            Artifacts$MavenArtifact Artifacts$MavenArtifact$Builder
            Artifacts$NpmPackage Artifacts$NpmPackage$Builder Artifacts$Oci
            Artifacts$Oci$Builder Artifacts$PythonPackage
            Artifacts$PythonPackage$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         ArtifactObjects-from-edn
         ArtifactObjects-to-edn
         MavenArtifact-from-edn
         MavenArtifact-to-edn
         GoModule-from-edn
         GoModule-to-edn
         PythonPackage-from-edn
         PythonPackage-to-edn
         NpmPackage-from-edn
         NpmPackage-to-edn
         Oci-from-edn
         Oci-to-edn
         GenericArtifact-from-edn
         GenericArtifact-to-edn)

(defn ^Artifacts$ArtifactObjects ArtifactObjects-from-edn
  [arg]
  (let [builder (Artifacts$ArtifactObjects/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (seq (get arg :paths)) (.addAllPaths builder (seq (get arg :paths))))
    (when (some? (get arg :timing))
      (.setTiming builder (TimeSpan/from-edn (get arg :timing))))
    (.build builder)))

(defn ArtifactObjects-to-edn
  [^Artifacts$ArtifactObjects arg]
  (when arg
    (cond-> {}
      (some->> (.getLocation arg)
               (not= ""))
        (assoc :location (.getLocation arg))
      (seq (.getPathsList arg))
        (assoc :paths (protobuf/ProtocolStringList-to-edn (.getPathsList arg)))
      (.hasTiming arg) (assoc :timing (TimeSpan/to-edn (.getTiming arg))))))

(def ArtifactObjects-schema
  [:map
   {:closed true,
    :doc
      "Files in the workspace to upload to Cloud Storage upon successful\ncompletion of all build steps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts.ArtifactObjects`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Artifacts.ArtifactObjects}
   [:location
    {:optional true,
     :doc
       "Cloud Storage bucket and optional object path, in the form\n\"gs://bucket/path/to/somewhere/\". (see [Bucket Name\nRequirements](https://cloud.google.com/storage/docs/bucket-naming#requirements)).\n\nFiles in the workspace matching any path pattern will be uploaded to\nCloud Storage with this location as a prefix.\n\n`string location = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:paths
    {:optional true,
     :doc
       "Path globs used to match files in the build's workspace.\n\n`repeated string paths = 2;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:timing
    {:optional true,
     :read-only true,
     :doc
       "Output only. Stores timing information for pushing all artifact objects.\n\n`.google.devtools.cloudbuild.v1.TimeSpan timing = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/TimeSpan]])

(defn ^Artifacts$MavenArtifact MavenArtifact-from-edn
  [arg]
  (let [builder (Artifacts$MavenArtifact/newBuilder)]
    (when (some? (get arg :artifactId))
      (.setArtifactId builder (get arg :artifactId)))
    (when (some? (get arg :deployFolder))
      (.setDeployFolder builder (get arg :deployFolder)))
    (when (some? (get arg :groupId)) (.setGroupId builder (get arg :groupId)))
    (when (some? (get arg :path)) (.setPath builder (get arg :path)))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn MavenArtifact-to-edn
  [^Artifacts$MavenArtifact arg]
  (when arg
    (cond-> {}
      (some->> (.getArtifactId arg)
               (not= ""))
        (assoc :artifactId (.getArtifactId arg))
      (some->> (.getDeployFolder arg)
               (not= ""))
        (assoc :deployFolder (.getDeployFolder arg))
      (some->> (.getGroupId arg)
               (not= ""))
        (assoc :groupId (.getGroupId arg))
      (some->> (.getPath arg)
               (not= ""))
        (assoc :path (.getPath arg))
      (some->> (.getRepository arg)
               (not= ""))
        (assoc :repository (.getRepository arg))
      (some->> (.getVersion arg)
               (not= ""))
        (assoc :version (.getVersion arg)))))

(def MavenArtifact-schema
  [:map
   {:closed true,
    :doc
      "A Maven artifact to upload to Artifact Registry upon successful completion\nof all build steps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts.MavenArtifact`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Artifacts.MavenArtifact}
   [:artifactId
    {:optional true,
     :doc
       "Maven `artifactId` value used when uploading the artifact to Artifact\nRegistry.\n\n`string artifact_id = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:deployFolder
    {:optional true,
     :doc
       "Optional. Path to a folder containing the files to upload to Artifact\nRegistry. This can be either an absolute path, e.g.\n`/workspace/my-app/target/`, or a relative path from /workspace, e.g.\n`my-app/target/`. This field is mutually exclusive with the `path` field.\n\n`string deploy_folder = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:groupId
    {:optional true,
     :doc
       "Maven `groupId` value used when uploading the artifact to Artifact\nRegistry.\n\n`string group_id = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:path
    {:optional true,
     :doc
       "Optional. Path to an artifact in the build's workspace to be uploaded to\nArtifact Registry.\nThis can be either an absolute path,\ne.g. /workspace/my-app/target/my-app-1.0.SNAPSHOT.jar\nor a relative path from /workspace,\ne.g. my-app/target/my-app-1.0.SNAPSHOT.jar.\n\n`string path = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:repository
    {:optional true,
     :doc
       "Artifact Registry repository, in the form\n\"https://$REGION-maven.pkg.dev/$PROJECT/$REPOSITORY\"\n\nArtifact in the workspace specified by path will be uploaded to\nArtifact Registry with this location as a prefix.\n\n`string repository = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :doc
       "Maven `version` value used when uploading the artifact to Artifact\nRegistry.\n\n`string version = 5;`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^Artifacts$GoModule GoModule-from-edn
  [arg]
  (let [builder (Artifacts$GoModule/newBuilder)]
    (when (some? (get arg :modulePath))
      (.setModulePath builder (get arg :modulePath)))
    (when (some? (get arg :moduleVersion))
      (.setModuleVersion builder (get arg :moduleVersion)))
    (when (some? (get arg :repositoryLocation))
      (.setRepositoryLocation builder (get arg :repositoryLocation)))
    (when (some? (get arg :repositoryName))
      (.setRepositoryName builder (get arg :repositoryName)))
    (when (some? (get arg :repositoryProjectId))
      (.setRepositoryProjectId builder (get arg :repositoryProjectId)))
    (when (some? (get arg :sourcePath))
      (.setSourcePath builder (get arg :sourcePath)))
    (.build builder)))

(defn GoModule-to-edn
  [^Artifacts$GoModule arg]
  (when arg
    (cond-> {}
      (some->> (.getModulePath arg)
               (not= ""))
        (assoc :modulePath (.getModulePath arg))
      (some->> (.getModuleVersion arg)
               (not= ""))
        (assoc :moduleVersion (.getModuleVersion arg))
      (some->> (.getRepositoryLocation arg)
               (not= ""))
        (assoc :repositoryLocation (.getRepositoryLocation arg))
      (some->> (.getRepositoryName arg)
               (not= ""))
        (assoc :repositoryName (.getRepositoryName arg))
      (some->> (.getRepositoryProjectId arg)
               (not= ""))
        (assoc :repositoryProjectId (.getRepositoryProjectId arg))
      (some->> (.getSourcePath arg)
               (not= ""))
        (assoc :sourcePath (.getSourcePath arg)))))

(def GoModule-schema
  [:map
   {:closed true,
    :doc
      "Go module to upload to Artifact Registry upon successful completion of all\nbuild steps. A module refers to all dependencies in a go.mod file.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts.GoModule`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Artifacts.GoModule}
   [:modulePath
    {:optional true,
     :doc
       "Optional. The Go module's \"module path\".\ne.g. example.com/foo/v2\n\n`string module_path = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:moduleVersion
    {:optional true,
     :doc
       "Optional. The Go module's semantic version in the form vX.Y.Z. e.g.\nv0.1.1 Pre-release identifiers can also be added by appending a dash and\ndot separated ASCII alphanumeric characters and hyphens.\ne.g. v0.2.3-alpha.x.12m.5\n\n`string module_version = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:repositoryLocation
    {:optional true,
     :doc
       "Optional. Location of the Artifact Registry repository. i.e. us-east1\nDefaults to the build’s location.\n\n`string repository_location = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:repositoryName
    {:optional true,
     :doc
       "Optional. Artifact Registry repository name.\n\nSpecified Go modules will be zipped and uploaded to Artifact Registry\nwith this location as a prefix.\ne.g. my-go-repo\n\n`string repository_name = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:repositoryProjectId
    {:optional true,
     :doc
       "Optional. Project ID of the Artifact Registry repository.\nDefaults to the build project.\n\n`string repository_project_id = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:sourcePath
    {:optional true,
     :doc
       "Optional. Source path of the go.mod file in the build's workspace. If not\nspecified, this will default to the current directory.\ne.g. ~/code/go/mypackage\n\n`string source_path = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^Artifacts$PythonPackage PythonPackage-from-edn
  [arg]
  (let [builder (Artifacts$PythonPackage/newBuilder)]
    (when (seq (get arg :paths)) (.addAllPaths builder (seq (get arg :paths))))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (.build builder)))

(defn PythonPackage-to-edn
  [^Artifacts$PythonPackage arg]
  (when arg
    (cond-> {}
      (seq (.getPathsList arg))
        (assoc :paths (protobuf/ProtocolStringList-to-edn (.getPathsList arg)))
      (some->> (.getRepository arg)
               (not= ""))
        (assoc :repository (.getRepository arg)))))

(def PythonPackage-schema
  [:map
   {:closed true,
    :doc
      "Python package to upload to Artifact Registry upon successful completion\nof all build steps. A package can encapsulate multiple objects to be\nuploaded to a single repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts.PythonPackage`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Artifacts.PythonPackage}
   [:paths
    {:optional true,
     :doc
       "Path globs used to match files in the build's workspace. For Python/\nTwine, this is usually `dist/*`, and sometimes additionally an `.asc`\nfile.\n\n`repeated string paths = 2;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:repository
    {:optional true,
     :doc
       "Artifact Registry repository, in the form\n\"https://$REGION-python.pkg.dev/$PROJECT/$REPOSITORY\"\n\nFiles in the workspace matching any path pattern will be uploaded to\nArtifact Registry with this location as a prefix.\n\n`string repository = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^Artifacts$NpmPackage NpmPackage-from-edn
  [arg]
  (let [builder (Artifacts$NpmPackage/newBuilder)]
    (when (some? (get arg :packagePath))
      (.setPackagePath builder (get arg :packagePath)))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (.build builder)))

(defn NpmPackage-to-edn
  [^Artifacts$NpmPackage arg]
  (when arg
    (cond-> {}
      (some->> (.getPackagePath arg)
               (not= ""))
        (assoc :packagePath (.getPackagePath arg))
      (some->> (.getRepository arg)
               (not= ""))
        (assoc :repository (.getRepository arg)))))

(def NpmPackage-schema
  [:map
   {:closed true,
    :doc
      "Npm package to upload to Artifact Registry upon successful completion\nof all build steps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts.NpmPackage`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Artifacts.NpmPackage}
   [:packagePath
    {:optional true,
     :doc
       "Optional. Path to the package.json.\ne.g. workspace/path/to/package\n\nOnly one of `archive` or `package_path` can be specified.\n\n`string package_path = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:repository
    {:optional true,
     :doc
       "Artifact Registry repository, in the form\n\"https://$REGION-npm.pkg.dev/$PROJECT/$REPOSITORY\"\n\nNpm package in the workspace specified by path will be zipped and\nuploaded to Artifact Registry with this location as a prefix.\n\n`string repository = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^Artifacts$Oci Oci-from-edn
  [arg]
  (let [builder (Artifacts$Oci/newBuilder)]
    (when (some? (get arg :file)) (.setFile builder (get arg :file)))
    (when (some? (get arg :registryPath))
      (.setRegistryPath builder (get arg :registryPath)))
    (when (seq (get arg :tags)) (.addAllTags builder (seq (get arg :tags))))
    (.build builder)))

(defn Oci-to-edn
  [^Artifacts$Oci arg]
  (when arg
    (cond-> {:file (.getFile arg), :registryPath (.getRegistryPath arg)}
      (seq (.getTagsList arg))
        (assoc :tags (protobuf/ProtocolStringList-to-edn (.getTagsList arg))))))

(def Oci-schema
  [:map
   {:closed true,
    :doc
      "OCI image to upload to Artifact Registry upon successful completion of all\nbuild steps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts.Oci`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Artifacts.Oci}
   [:file
    {:doc
       "Required. Path on the local file system where to find the container to\nupload. e.g. /workspace/my-image.tar\n\n`string file = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:registryPath
    {:doc
       "Required. Registry path to upload the container to.\ne.g. us-east1-docker.pkg.dev/my-project/my-repo/my-image\n\n`string registry_path = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:tags
    {:optional true,
     :doc
       "Optional. Tags to apply to the uploaded image.\ne.g. latest, 1.0.0\n\n`repeated string tags = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(defn ^Artifacts$GenericArtifact GenericArtifact-from-edn
  [arg]
  (let [builder (Artifacts$GenericArtifact/newBuilder)]
    (when (some? (get arg :folder)) (.setFolder builder (get arg :folder)))
    (when (some? (get arg :registryPath))
      (.setRegistryPath builder (get arg :registryPath)))
    (.build builder)))

(defn GenericArtifact-to-edn
  [^Artifacts$GenericArtifact arg]
  (when arg
    (cond-> {:folder (.getFolder arg), :registryPath (.getRegistryPath arg)})))

(def GenericArtifact-schema
  [:map
   {:closed true,
    :doc
      "Generic artifact to upload to Artifact Registry upon successful completion\nof all build steps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts.GenericArtifact`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Artifacts.GenericArtifact}
   [:folder
    {:doc
       "Required. Path to the generic artifact in the build's workspace to be\nuploaded to Artifact Registry.\n\n`string folder = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:registryPath
    {:doc
       "Required. Registry path to upload the generic artifact to, in the form\nprojects/$PROJECT/locations/$LOCATION/repositories/$REPO/packages/$PACKAGE/versions/$VERSION\n\n`string registry_path = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^Artifacts from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/Artifacts arg :from-edn)
  (let [builder (Artifacts/newBuilder)]
    (when (seq (get arg :genericArtifacts))
      (.addAllGenericArtifacts builder
                               (mapv GenericArtifact-from-edn
                                 (get arg :genericArtifacts))))
    (when (seq (get arg :goModules))
      (.addAllGoModules builder (mapv GoModule-from-edn (get arg :goModules))))
    (when (seq (get arg :images))
      (.addAllImages builder (seq (get arg :images))))
    (when (seq (get arg :mavenArtifacts))
      (.addAllMavenArtifacts builder
                             (mapv MavenArtifact-from-edn
                               (get arg :mavenArtifacts))))
    (when (seq (get arg :npmPackages))
      (.addAllNpmPackages builder
                          (mapv NpmPackage-from-edn (get arg :npmPackages))))
    (when (some? (get arg :objects))
      (.setObjects builder (ArtifactObjects-from-edn (get arg :objects))))
    (when (seq (get arg :oci))
      (.addAllOci builder (mapv Oci-from-edn (get arg :oci))))
    (when (seq (get arg :pythonPackages))
      (.addAllPythonPackages builder
                             (mapv PythonPackage-from-edn
                               (get arg :pythonPackages))))
    (.build builder)))

(defn to-edn
  [^Artifacts arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getGenericArtifactsList arg))
                  (assoc :genericArtifacts
                    (mapv GenericArtifact-to-edn
                      (.getGenericArtifactsList arg)))
                (seq (.getGoModulesList arg)) (assoc :goModules
                                                (mapv GoModule-to-edn
                                                  (.getGoModulesList arg)))
                (seq (.getImagesList arg)) (assoc :images
                                             (protobuf/ProtocolStringList-to-edn
                                               (.getImagesList arg)))
                (seq (.getMavenArtifactsList arg))
                  (assoc :mavenArtifacts
                    (mapv MavenArtifact-to-edn (.getMavenArtifactsList arg)))
                (seq (.getNpmPackagesList arg)) (assoc :npmPackages
                                                  (mapv NpmPackage-to-edn
                                                    (.getNpmPackagesList arg)))
                (.hasObjects arg) (assoc :objects
                                    (ArtifactObjects-to-edn (.getObjects arg)))
                (seq (.getOciList arg)) (assoc :oci
                                          (mapv Oci-to-edn (.getOciList arg)))
                (seq (.getPythonPackagesList arg))
                  (assoc :pythonPackages
                    (mapv PythonPackage-to-edn (.getPythonPackagesList arg))))]
      (global/strict! :gcp.cloudbuild.v1/Artifacts res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Artifacts produced by a build that should be uploaded upon\nsuccessful completion of all build steps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Artifacts`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Artifacts}
   [:genericArtifacts
    {:optional true,
     :doc
       "Optional. A list of generic artifacts to be uploaded to Artifact Registry\nupon successful completion of all build steps.\n\nIf any artifacts fail to be pushed, the build is marked FAILURE.\n\n`repeated .google.devtools.cloudbuild.v1.Artifacts.GenericArtifact generic_artifacts = 9 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.cloudbuild.v1/Artifacts.GenericArtifact]]]
   [:goModules
    {:optional true,
     :doc
       "Optional. A list of Go modules to be uploaded to Artifact Registry upon\nsuccessful completion of all build steps.\n\nIf any objects fail to be pushed, the build is marked FAILURE.\n\n`repeated .google.devtools.cloudbuild.v1.Artifacts.GoModule go_modules = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.cloudbuild.v1/Artifacts.GoModule]]]
   [:images
    {:optional true,
     :doc
       "A list of images to be pushed upon the successful completion of all build\nsteps.\n\nThe images will be pushed using the builder service account's credentials.\n\nThe digests of the pushed images will be stored in the Build resource's\nresults field.\n\nIf any of the images fail to be pushed, the build is marked FAILURE.\n\n`repeated string images = 1;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:mavenArtifacts
    {:optional true,
     :doc
       "A list of Maven artifacts to be uploaded to Artifact Registry upon\nsuccessful completion of all build steps.\n\nArtifacts in the workspace matching specified paths globs will be uploaded\nto the specified Artifact Registry repository using the builder service\naccount's credentials.\n\nIf any artifacts fail to be pushed, the build is marked FAILURE.\n\n`repeated .google.devtools.cloudbuild.v1.Artifacts.MavenArtifact maven_artifacts = 3;`"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.cloudbuild.v1/Artifacts.MavenArtifact]]]
   [:npmPackages
    {:optional true,
     :doc
       "A list of npm packages to be uploaded to Artifact Registry upon\nsuccessful completion of all build steps.\n\nNpm packages in the specified paths will be uploaded\nto the specified Artifact Registry repository using the builder service\naccount's credentials.\n\nIf any packages fail to be pushed, the build is marked FAILURE.\n\n`repeated .google.devtools.cloudbuild.v1.Artifacts.NpmPackage npm_packages = 6;`"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.cloudbuild.v1/Artifacts.NpmPackage]]]
   [:objects
    {:optional true,
     :doc
       "A list of objects to be uploaded to Cloud Storage upon successful\ncompletion of all build steps.\n\nFiles in the workspace matching specified paths globs will be uploaded to\nthe specified Cloud Storage location using the builder service account's\ncredentials.\n\nThe location and generation of the uploaded objects will be stored in the\nBuild resource's results field.\n\nIf any objects fail to be pushed, the build is marked FAILURE.\n\n`.google.devtools.cloudbuild.v1.Artifacts.ArtifactObjects objects = 2;`"}
    [:ref :gcp.cloudbuild.v1/Artifacts.ArtifactObjects]]
   [:oci
    {:optional true,
     :doc
       "Optional. A list of OCI images to be uploaded to Artifact Registry upon\nsuccessful completion of all build steps.\n\nOCI images in the specified paths will be uploaded\nto the specified Artifact Registry repository using the builder service\naccount's credentials.\n\nIf any images fail to be pushed, the build is marked FAILURE.\n\n`repeated .google.devtools.cloudbuild.v1.Artifacts.Oci oci = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2} [:ref :gcp.cloudbuild.v1/Artifacts.Oci]]]
   [:pythonPackages
    {:optional true,
     :doc
       "A list of Python packages to be uploaded to Artifact Registry upon\nsuccessful completion of all build steps.\n\nThe build service account credentials will be used to perform the upload.\n\nIf any objects fail to be pushed, the build is marked FAILURE.\n\n`repeated .google.devtools.cloudbuild.v1.Artifacts.PythonPackage python_packages = 5;`"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.cloudbuild.v1/Artifacts.PythonPackage]]]])

(global/include-registry!
  "gcp.cloudbuild.v1.Artifacts"
  {:gcp.cloudbuild.v1/Artifacts schema,
   :gcp.cloudbuild.v1/Artifacts.ArtifactObjects ArtifactObjects-schema,
   :gcp.cloudbuild.v1/Artifacts.GenericArtifact GenericArtifact-schema,
   :gcp.cloudbuild.v1/Artifacts.GoModule GoModule-schema,
   :gcp.cloudbuild.v1/Artifacts.MavenArtifact MavenArtifact-schema,
   :gcp.cloudbuild.v1/Artifacts.NpmPackage NpmPackage-schema,
   :gcp.cloudbuild.v1/Artifacts.Oci Oci-schema,
   :gcp.cloudbuild.v1/Artifacts.PythonPackage PythonPackage-schema})