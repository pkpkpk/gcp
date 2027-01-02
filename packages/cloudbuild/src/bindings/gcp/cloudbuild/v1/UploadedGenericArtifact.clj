;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.UploadedGenericArtifact
  {:doc
     "A generic artifact uploaded to Artifact Registry using the GenericArtifact\ndirective.\n\nProtobuf type `google.devtools.cloudbuild.v1.UploadedGenericArtifact`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.UploadedGenericArtifact"
   :gcp.dev/certification
     {:base-seed 1798854184775
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184775 :standard 1798854184776 :stress 1798854184777}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.817920649Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.cloudbuild.v1.FileHashes :as FileHashes]
            [gcp.cloudbuild.v1.TimeSpan :as TimeSpan]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 UploadedGenericArtifact
            UploadedGenericArtifact$Builder]))

(declare from-edn to-edn)

(defn ^UploadedGenericArtifact from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/UploadedGenericArtifact arg :from-edn)
  (let [builder (UploadedGenericArtifact/newBuilder)]
    (when (some? (get arg :artifactFingerprint))
      (.setArtifactFingerprint builder
                               (FileHashes/from-edn
                                 (get arg :artifactFingerprint))))
    (when (some? (get arg :artifactRegistryPackage))
      (.setArtifactRegistryPackage builder (get arg :artifactRegistryPackage)))
    (when (seq (get arg :fileHashes))
      (.putAllFileHashes builder
                         (global/stringify-keys (get arg :fileHashes)
                                                FileHashes/from-edn)))
    (when (some? (get arg :pushTiming))
      (.setPushTiming builder (TimeSpan/from-edn (get arg :pushTiming))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^UploadedGenericArtifact arg]
  (when arg
    (let [res (cond-> {}
                (.hasArtifactFingerprint arg)
                  (assoc :artifactFingerprint
                    (FileHashes/to-edn (.getArtifactFingerprint arg)))
                (some->> (.getArtifactRegistryPackage arg)
                         (not= ""))
                  (assoc :artifactRegistryPackage
                    (.getArtifactRegistryPackage arg))
                (seq (.getFileHashesMap arg)) (assoc :fileHashes
                                                (global/keywordize-keys
                                                  (.getFileHashesMap arg)
                                                  FileHashes/to-edn))
                (.hasPushTiming arg) (assoc :pushTiming
                                       (TimeSpan/to-edn (.getPushTiming arg)))
                (some->> (.getUri arg)
                         (not= ""))
                  (assoc :uri (.getUri arg)))]
      (global/strict! :gcp.cloudbuild.v1/UploadedGenericArtifact res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A generic artifact uploaded to Artifact Registry using the GenericArtifact\ndirective.\n\nProtobuf type `google.devtools.cloudbuild.v1.UploadedGenericArtifact`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/UploadedGenericArtifact}
   [:artifactFingerprint
    {:optional true,
     :read-only true,
     :doc
       "Output only. The hash of the whole artifact.\n\n`.google.devtools.cloudbuild.v1.FileHashes artifact_fingerprint = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/FileHashes]
   [:artifactRegistryPackage
    {:optional true,
     :read-only true,
     :doc
       "Output only. Path to the artifact in Artifact Registry.\n\n`string artifact_registry_package = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:fileHashes
    {:optional true,
     :read-only true,
     :doc
       "Output only. The file hashes that make up the generic artifact.\n\n`map<string, .google.devtools.cloudbuild.v1.FileHashes> file_hashes = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.cloudbuild.v1/FileHashes]]
   [:pushTiming
    {:optional true,
     :read-only true,
     :doc
       "Output only. Stores timing information for pushing the specified artifact.\n\n`.google.devtools.cloudbuild.v1.TimeSpan push_timing = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/TimeSpan]
   [:uri
    {:optional true,
     :read-only true,
     :doc
       "Output only. URI of the uploaded artifact. Ex:\nprojects/p1/locations/us/repositories/r1/packages/p1/versions/v1\n\n`string uri = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.UploadedGenericArtifact"
                          {:gcp.cloudbuild.v1/UploadedGenericArtifact schema})