;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportYumArtifactsErrorInfo
  {:doc
     "Error information explaining why a package was not imported.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImportYumArtifactsErrorInfo`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportYumArtifactsErrorInfo"
   :gcp.dev/certification
     {:base-seed 1798842799342
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799342 :standard 1798842799343 :stress 1798842799344}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.374892128Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.artifact-registry.v1.ImportYumArtifactsGcsSource :as
             ImportYumArtifactsGcsSource]
            [gcp.foreign.com.google.rpc :as rpc]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportYumArtifactsErrorInfo
            ImportYumArtifactsErrorInfo$Builder
            ImportYumArtifactsErrorInfo$SourceCase]
           [com.google.rpc Status]))

(declare from-edn to-edn SourceCase-from-edn SourceCase-to-edn)

(def SourceCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/ImportYumArtifactsErrorInfo.SourceCase}
   "GCS_SOURCE" "SOURCE_NOT_SET"])

(defn ^ImportYumArtifactsErrorInfo from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsErrorInfo
                  arg
                  :from-edn)
  (let [builder (ImportYumArtifactsErrorInfo/newBuilder)]
    (when (some? (get arg :error))
      (.setError builder (rpc/Status-from-edn (get arg :error))))
    (cond (contains? arg :gcsSource) (.setGcsSource
                                       builder
                                       (ImportYumArtifactsGcsSource/from-edn
                                         (get arg :gcsSource))))
    (.build builder)))

(defn to-edn
  [^ImportYumArtifactsErrorInfo arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (.hasError arg)
                            (assoc :error (rpc/Status-to-edn (.getError arg))))
                    res (case (.name (.getSourceCase arg))
                          "GCS_SOURCE" (assoc res
                                         :gcsSource
                                           (ImportYumArtifactsGcsSource/to-edn
                                             (.getGcsSource arg)))
                          res)]
                res)]
      (global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsErrorInfo
                      res
                      :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Error information explaining why a package was not imported.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImportYumArtifactsErrorInfo`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/ImportYumArtifactsErrorInfo}
   [:map {:closed true}
    [:error
     {:optional true,
      :doc "The detailed error status.\n\n`.google.rpc.Status error = 2;`"}
     :gcp.foreign.com.google.rpc/Status]
    [:gcsSource
     {:optional true,
      :doc
        "Google Cloud Storage location requested.\n\n`.google.devtools.artifactregistry.v1.ImportYumArtifactsGcsSource gcs_source = 1;`"}
     :gcp.artifact-registry.v1/ImportYumArtifactsGcsSource]]
   [:fn {:error/message "Only one of these keys may be present: #{:gcsSource}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:gcsSource})) 1)))]])

(global/include-registry!
  "gcp.artifact-registry.v1.ImportYumArtifactsErrorInfo"
  {:gcp.artifact-registry.v1/ImportYumArtifactsErrorInfo schema,
   :gcp.artifact-registry.v1/ImportYumArtifactsErrorInfo.SourceCase
     SourceCase-schema})