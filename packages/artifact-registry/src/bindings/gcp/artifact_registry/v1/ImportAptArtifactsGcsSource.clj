;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportAptArtifactsGcsSource
  {:doc
     "<pre>\nGoogle Cloud Storage location where the artifacts currently reside.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportAptArtifactsGcsSource}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportAptArtifactsGcsSource"
   :gcp.dev/certification
     {:base-seed 1798637249985
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249985 :standard 1798637249986 :stress 1798637249987}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.995342005Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportAptArtifactsGcsSource
            ImportAptArtifactsGcsSource$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^ImportAptArtifactsGcsSource from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsGcsSource
                  arg
                  :from-edn)
  (let [builder (ImportAptArtifactsGcsSource/newBuilder)]
    (when (seq (get arg :uris)) (.addAllUris builder (seq (get arg :uris))))
    (when (some? (get arg :useWildcards))
      (.setUseWildcards builder (get arg :useWildcards)))
    (.build builder)))

(defn to-edn
  [^ImportAptArtifactsGcsSource arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getUrisList arg)) (assoc :uris
                                           (protobuf/ProtocolStringList-to-edn
                                             (.getUrisList arg)))
                (.getUseWildcards arg) (assoc :useWildcards
                                         (.getUseWildcards arg)))]
      (global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsGcsSource
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nGoogle Cloud Storage location where the artifacts currently reside.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportAptArtifactsGcsSource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImportAptArtifactsGcsSource}
   [:uris
    {:optional true,
     :getter-doc
       "<pre>\nCloud Storage paths URI (e.g., gs://my_bucket//my_object).\n</pre>\n\n<code>repeated string uris = 1;</code>\n\n@return A list containing the uris.",
     :setter-doc
       "<pre>\nCloud Storage paths URI (e.g., gs://my_bucket//my_object).\n</pre>\n\n<code>repeated string uris = 1;</code>\n\n@param values The uris to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:useWildcards
    {:optional true,
     :getter-doc
       "<pre>\nSupports URI wildcards for matching multiple objects from a single URI.\n</pre>\n\n<code>bool use_wildcards = 2;</code>\n\n@return The useWildcards.",
     :setter-doc
       "<pre>\nSupports URI wildcards for matching multiple objects from a single URI.\n</pre>\n\n<code>bool use_wildcards = 2;</code>\n\n@param value The useWildcards to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.artifact-registry.v1.ImportAptArtifactsGcsSource"
                          {:gcp.artifact-registry.v1/ImportAptArtifactsGcsSource
                             schema})