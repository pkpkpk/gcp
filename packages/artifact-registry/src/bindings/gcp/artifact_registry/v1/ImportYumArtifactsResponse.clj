;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportYumArtifactsResponse
  {:doc
     "<pre>\nThe response message from importing YUM artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportYumArtifactsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportYumArtifactsResponse"
   :gcp.dev/certification
     {:base-seed 1798404229582
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404229582 :standard 1798404229583 :stress 1798404229584}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:43:50.972242095Z"}}
  (:require [gcp.artifact-registry.v1.ImportYumArtifactsErrorInfo :as
             ImportYumArtifactsErrorInfo]
            [gcp.artifact-registry.v1.YumArtifact :as YumArtifact]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportYumArtifactsResponse
            ImportYumArtifactsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ImportYumArtifactsResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsResponse
                  arg
                  :from-edn)
  (let [builder (ImportYumArtifactsResponse/newBuilder)]
    (when (seq (get arg :errors))
      (.addAllErrors builder
                     (mapv ImportYumArtifactsErrorInfo/from-edn
                       (get arg :errors))))
    (when (seq (get arg :yumArtifacts))
      (.addAllYumArtifacts builder
                           (mapv YumArtifact/from-edn (get arg :yumArtifacts))))
    (.build builder)))

(defn to-edn
  [^ImportYumArtifactsResponse arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getErrorsList arg)) (assoc :errors
                                   (mapv ImportYumArtifactsErrorInfo/to-edn
                                     (.getErrorsList arg)))
      (seq (.getYumArtifactsList arg)) (assoc :yumArtifacts
                                         (mapv YumArtifact/to-edn
                                           (.getYumArtifactsList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response message from importing YUM artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportYumArtifactsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImportYumArtifactsResponse}
   [:errors
    {:optional true,
     :getter-doc
       "<pre>\nDetailed error info for packages that were not imported.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.ImportYumArtifactsErrorInfo errors = 2;\n</code>",
     :setter-doc
       "<pre>\nDetailed error info for packages that were not imported.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.ImportYumArtifactsErrorInfo errors = 2;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.artifact-registry.v1/ImportYumArtifactsErrorInfo]]
   [:yumArtifacts
    {:optional true,
     :getter-doc
       "<pre>\nThe yum artifacts imported.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.YumArtifact yum_artifacts = 1;</code>",
     :setter-doc
       "<pre>\nThe yum artifacts imported.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.YumArtifact yum_artifacts = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/YumArtifact]]])

(global/include-registry! "gcp.artifact-registry.v1.ImportYumArtifactsResponse"
                          {:gcp.artifact-registry.v1/ImportYumArtifactsResponse
                             schema})