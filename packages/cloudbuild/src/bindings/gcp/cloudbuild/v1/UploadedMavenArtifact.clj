;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.UploadedMavenArtifact
  {:doc
     "A Maven artifact uploaded using the MavenArtifact directive.\n\nProtobuf type `google.devtools.cloudbuild.v1.UploadedMavenArtifact`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.UploadedMavenArtifact"
   :gcp.dev/certification
     {:base-seed 1798854184908
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184908 :standard 1798854184909 :stress 1798854184910}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.931107002Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.FileHashes :as FileHashes]
            [gcp.cloudbuild.v1.TimeSpan :as TimeSpan]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 UploadedMavenArtifact
            UploadedMavenArtifact$Builder]))

(declare from-edn to-edn)

(defn ^UploadedMavenArtifact from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/UploadedMavenArtifact arg :from-edn)
  (let [builder (UploadedMavenArtifact/newBuilder)]
    (when (some? (get arg :artifactRegistryPackage))
      (.setArtifactRegistryPackage builder (get arg :artifactRegistryPackage)))
    (when (some? (get arg :fileHashes))
      (.setFileHashes builder (FileHashes/from-edn (get arg :fileHashes))))
    (when (some? (get arg :pushTiming))
      (.setPushTiming builder (TimeSpan/from-edn (get arg :pushTiming))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^UploadedMavenArtifact arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getArtifactRegistryPackage arg)
                         (not= ""))
                  (assoc :artifactRegistryPackage
                    (.getArtifactRegistryPackage arg))
                (.hasFileHashes arg) (assoc :fileHashes
                                       (FileHashes/to-edn (.getFileHashes arg)))
                (.hasPushTiming arg) (assoc :pushTiming
                                       (TimeSpan/to-edn (.getPushTiming arg)))
                (some->> (.getUri arg)
                         (not= ""))
                  (assoc :uri (.getUri arg)))]
      (global/strict! :gcp.cloudbuild.v1/UploadedMavenArtifact res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A Maven artifact uploaded using the MavenArtifact directive.\n\nProtobuf type `google.devtools.cloudbuild.v1.UploadedMavenArtifact`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/UploadedMavenArtifact}
   [:artifactRegistryPackage
    {:optional true,
     :read-only true,
     :doc
       "Output only. Path to the artifact in Artifact Registry.\n\n`string artifact_registry_package = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:fileHashes
    {:optional true,
     :doc
       "Hash types and values of the Maven Artifact.\n\n`.google.devtools.cloudbuild.v1.FileHashes file_hashes = 2;`"}
    :gcp.cloudbuild.v1/FileHashes]
   [:pushTiming
    {:optional true,
     :read-only true,
     :doc
       "Output only. Stores timing information for pushing the specified artifact.\n\n`.google.devtools.cloudbuild.v1.TimeSpan push_timing = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/TimeSpan]
   [:uri
    {:optional true, :doc "URI of the uploaded artifact.\n\n`string uri = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.UploadedMavenArtifact"
                          {:gcp.cloudbuild.v1/UploadedMavenArtifact schema})