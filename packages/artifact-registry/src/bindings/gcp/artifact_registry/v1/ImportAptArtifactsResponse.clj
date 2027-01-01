;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportAptArtifactsResponse
  {:doc
     "<pre>\nThe response message from importing APT artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportAptArtifactsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportAptArtifactsResponse"
   :gcp.dev/certification
     {:base-seed 1798637252202
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252202 :standard 1798637252203 :stress 1798637252204}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.247111970Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.artifact-registry.v1.AptArtifact :as AptArtifact]
            [gcp.artifact-registry.v1.ImportAptArtifactsErrorInfo :as
             ImportAptArtifactsErrorInfo]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportAptArtifactsResponse
            ImportAptArtifactsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ImportAptArtifactsResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsResponse
                  arg
                  :from-edn)
  (let [builder (ImportAptArtifactsResponse/newBuilder)]
    (when (seq (get arg :aptArtifacts))
      (.addAllAptArtifacts builder
                           (mapv AptArtifact/from-edn (get arg :aptArtifacts))))
    (when (seq (get arg :errors))
      (.addAllErrors builder
                     (mapv ImportAptArtifactsErrorInfo/from-edn
                       (get arg :errors))))
    (.build builder)))

(defn to-edn
  [^ImportAptArtifactsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAptArtifactsList arg))
                  (assoc :aptArtifacts
                    (mapv AptArtifact/to-edn (.getAptArtifactsList arg)))
                (seq (.getErrorsList arg))
                  (assoc :errors
                    (mapv ImportAptArtifactsErrorInfo/to-edn
                      (.getErrorsList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response message from importing APT artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportAptArtifactsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImportAptArtifactsResponse}
   [:aptArtifacts
    {:optional true,
     :getter-doc
       "<pre>\nThe Apt artifacts imported.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.AptArtifact apt_artifacts = 1;</code>",
     :setter-doc
       "<pre>\nThe Apt artifacts imported.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.AptArtifact apt_artifacts = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/AptArtifact]]
   [:errors
    {:optional true,
     :getter-doc
       "<pre>\nDetailed error info for packages that were not imported.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.ImportAptArtifactsErrorInfo errors = 2;\n</code>",
     :setter-doc
       "<pre>\nDetailed error info for packages that were not imported.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.ImportAptArtifactsErrorInfo errors = 2;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.artifact-registry.v1/ImportAptArtifactsErrorInfo]]])

(global/include-registry! "gcp.artifact-registry.v1.ImportAptArtifactsResponse"
                          {:gcp.artifact-registry.v1/ImportAptArtifactsResponse
                             schema})