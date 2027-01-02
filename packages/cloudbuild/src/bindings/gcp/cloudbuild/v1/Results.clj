;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.Results
  {:doc
     "Artifacts created by the build pipeline.\n\nProtobuf type `google.devtools.cloudbuild.v1.Results`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.Results"
   :gcp.dev/certification
     {:base-seed 1798854185099
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185099 :standard 1798854185100 :stress 1798854185101}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.288718266Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.cloudbuild.v1.BuildResourceUsage :as BuildResourceUsage]
            [gcp.cloudbuild.v1.BuildStepResults :as BuildStepResults]
            [gcp.cloudbuild.v1.BuiltImage :as BuiltImage]
            [gcp.cloudbuild.v1.TimeSpan :as TimeSpan]
            [gcp.cloudbuild.v1.UploadedGenericArtifact :as
             UploadedGenericArtifact]
            [gcp.cloudbuild.v1.UploadedGoModule :as UploadedGoModule]
            [gcp.cloudbuild.v1.UploadedMavenArtifact :as UploadedMavenArtifact]
            [gcp.cloudbuild.v1.UploadedNpmPackage :as UploadedNpmPackage]
            [gcp.cloudbuild.v1.UploadedPythonPackage :as UploadedPythonPackage]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 Results Results$Builder]
           [com.google.protobuf ByteString ProtocolStringList]))

(declare from-edn to-edn)

(defn ^Results from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/Results arg :from-edn)
  (let [builder (Results/newBuilder)]
    (when (some? (get arg :artifactManifest))
      (.setArtifactManifest builder (get arg :artifactManifest)))
    (when (some? (get arg :artifactTiming))
      (.setArtifactTiming builder
                          (TimeSpan/from-edn (get arg :artifactTiming))))
    (when (seq (get arg :buildStepImages))
      (.addAllBuildStepImages builder (seq (get arg :buildStepImages))))
    (when (seq (get arg :buildStepOutputs))
      (.addAllBuildStepOutputs builder
                               (mapv protobuf/ByteString-from-edn
                                 (get arg :buildStepOutputs))))
    (when (seq (get arg :buildStepResults))
      (.putAllBuildStepResults builder
                               (global/stringify-keys
                                 (get arg :buildStepResults)
                                 BuildStepResults/from-edn)))
    (when (seq (get arg :genericArtifacts))
      (.addAllGenericArtifacts builder
                               (mapv UploadedGenericArtifact/from-edn
                                 (get arg :genericArtifacts))))
    (when (seq (get arg :goModules))
      (.addAllGoModules builder
                        (mapv UploadedGoModule/from-edn (get arg :goModules))))
    (when (seq (get arg :images))
      (.addAllImages builder (mapv BuiltImage/from-edn (get arg :images))))
    (when (seq (get arg :mavenArtifacts))
      (.addAllMavenArtifacts builder
                             (mapv UploadedMavenArtifact/from-edn
                               (get arg :mavenArtifacts))))
    (when (seq (get arg :npmPackages))
      (.addAllNpmPackages builder
                          (mapv UploadedNpmPackage/from-edn
                            (get arg :npmPackages))))
    (when (some? (get arg :numArtifacts))
      (.setNumArtifacts builder (long (get arg :numArtifacts))))
    (when (seq (get arg :pythonPackages))
      (.addAllPythonPackages builder
                             (mapv UploadedPythonPackage/from-edn
                               (get arg :pythonPackages))))
    (when (some? (get arg :resourceUsage))
      (.setResourceUsage builder
                         (BuildResourceUsage/from-edn (get arg
                                                           :resourceUsage))))
    (.build builder)))

(defn to-edn
  [^Results arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getArtifactManifest arg)
                         (not= ""))
                  (assoc :artifactManifest (.getArtifactManifest arg))
                (.hasArtifactTiming arg) (assoc :artifactTiming
                                           (TimeSpan/to-edn (.getArtifactTiming
                                                              arg)))
                (seq (.getBuildStepImagesList arg))
                  (assoc :buildStepImages
                    (protobuf/ProtocolStringList-to-edn (.getBuildStepImagesList
                                                          arg)))
                (seq (.getBuildStepOutputsList arg))
                  (assoc :buildStepOutputs
                    (mapv protobuf/ByteString-to-edn
                      (.getBuildStepOutputsList arg)))
                (seq (.getBuildStepResultsMap arg))
                  (assoc :buildStepResults
                    (global/keywordize-keys (.getBuildStepResultsMap arg)
                                            BuildStepResults/to-edn))
                (seq (.getGenericArtifactsList arg))
                  (assoc :genericArtifacts
                    (mapv UploadedGenericArtifact/to-edn
                      (.getGenericArtifactsList arg)))
                (seq (.getGoModulesList arg)) (assoc :goModules
                                                (mapv UploadedGoModule/to-edn
                                                  (.getGoModulesList arg)))
                (seq (.getImagesList arg))
                  (assoc :images (mapv BuiltImage/to-edn (.getImagesList arg)))
                (seq (.getMavenArtifactsList arg))
                  (assoc :mavenArtifacts
                    (mapv UploadedMavenArtifact/to-edn
                      (.getMavenArtifactsList arg)))
                (seq (.getNpmPackagesList arg))
                  (assoc :npmPackages
                    (mapv UploadedNpmPackage/to-edn (.getNpmPackagesList arg)))
                (.getNumArtifacts arg) (assoc :numArtifacts
                                         (.getNumArtifacts arg))
                (seq (.getPythonPackagesList arg))
                  (assoc :pythonPackages
                    (mapv UploadedPythonPackage/to-edn
                      (.getPythonPackagesList arg)))
                (.hasResourceUsage arg) (assoc :resourceUsage
                                          (BuildResourceUsage/to-edn
                                            (.getResourceUsage arg))))]
      (global/strict! :gcp.cloudbuild.v1/Results res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Artifacts created by the build pipeline.\n\nProtobuf type `google.devtools.cloudbuild.v1.Results`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Results}
   [:artifactManifest
    {:optional true,
     :doc
       "Path to the artifact manifest for non-container artifacts uploaded to Cloud\nStorage. Only populated when artifacts are uploaded to Cloud Storage.\n\n`string artifact_manifest = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:artifactTiming
    {:optional true,
     :doc
       "Time to push all non-container artifacts to Cloud Storage.\n\n`.google.devtools.cloudbuild.v1.TimeSpan artifact_timing = 7;`"}
    :gcp.cloudbuild.v1/TimeSpan]
   [:buildStepImages
    {:optional true,
     :doc
       "List of build step digests, in the order corresponding to build step\nindices.\n\n`repeated string build_step_images = 3;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:buildStepOutputs
    {:optional true,
     :doc
       "List of build step outputs, produced by builder images, in the order\ncorresponding to build step indices.\n\n[Cloud Builders](https://cloud.google.com/cloud-build/docs/cloud-builders)\ncan produce this output by writing to `$BUILDER_OUTPUT/output`. Only the\nfirst 50KB of data is stored. Note that the `$BUILDER_OUTPUT` variable is\nread-only and can't be substituted.\n\n`repeated bytes build_step_outputs = 6;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.foreign.com.google.protobuf/ByteString]]
   [:buildStepResults
    {:optional true,
     :doc
       "Results for build steps.\nstep_id -> <key, value>\n\n`map<string, .google.devtools.cloudbuild.v1.BuildStepResults> build_step_results = 15;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.cloudbuild.v1/BuildStepResults]]
   [:genericArtifacts
    {:optional true,
     :read-only true,
     :doc
       "Output only. Generic artifacts uploaded to Artifact Registry at the end of\nthe build.\n\n`repeated .google.devtools.cloudbuild.v1.UploadedGenericArtifact generic_artifacts = 17 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.cloudbuild.v1/UploadedGenericArtifact]]
   [:goModules
    {:optional true,
     :doc
       "Optional. Go module artifacts uploaded to Artifact Registry at the end of\nthe build.\n\n`repeated .google.devtools.cloudbuild.v1.UploadedGoModule go_modules = 10 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/UploadedGoModule]]
   [:images
    {:optional true,
     :doc
       "Container images that were built as a part of the build.\n\n`repeated .google.devtools.cloudbuild.v1.BuiltImage images = 2;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/BuiltImage]]
   [:mavenArtifacts
    {:optional true,
     :doc
       "Maven artifacts uploaded to Artifact Registry at the end of the build.\n\n`repeated .google.devtools.cloudbuild.v1.UploadedMavenArtifact maven_artifacts = 9;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/UploadedMavenArtifact]]
   [:npmPackages
    {:optional true,
     :doc
       "Npm packages uploaded to Artifact Registry at the end of the build.\n\n`repeated .google.devtools.cloudbuild.v1.UploadedNpmPackage npm_packages = 12;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/UploadedNpmPackage]]
   [:numArtifacts
    {:optional true,
     :doc
       "Number of non-container artifacts uploaded to Cloud Storage. Only populated\nwhen artifacts are uploaded to Cloud Storage.\n\n`int64 num_artifacts = 5;`"}
    :i64]
   [:pythonPackages
    {:optional true,
     :doc
       "Python artifacts uploaded to Artifact Registry at the end of the build.\n\n`repeated .google.devtools.cloudbuild.v1.UploadedPythonPackage python_packages = 8;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/UploadedPythonPackage]]
   [:resourceUsage
    {:optional true,
     :read-only true,
     :doc
       "Output only. Aggregated metrics for the build.\n\n`.google.devtools.cloudbuild.v1.BuildResourceUsage resource_usage = 18 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/BuildResourceUsage]])

(global/include-registry! "gcp.cloudbuild.v1.Results"
                          {:gcp.cloudbuild.v1/Results schema})