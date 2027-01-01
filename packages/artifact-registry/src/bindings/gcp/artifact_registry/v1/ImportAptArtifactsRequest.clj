;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportAptArtifactsRequest
  {:doc
     "<pre>\nThe request to import new apt artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportAptArtifactsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportAptArtifactsRequest"
   :gcp.dev/certification
     {:base-seed 1798637250032
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250032 :standard 1798637250033 :stress 1798637250034}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.056212245Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.artifact-registry.v1.ImportAptArtifactsGcsSource :as
             ImportAptArtifactsGcsSource]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportAptArtifactsRequest
            ImportAptArtifactsRequest$Builder
            ImportAptArtifactsRequest$SourceCase]))

(declare from-edn to-edn SourceCase-from-edn SourceCase-to-edn)

(def SourceCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/ImportAptArtifactsRequest.SourceCase}
   "GCS_SOURCE" "SOURCE_NOT_SET"])

(defn ^ImportAptArtifactsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsRequest
                  arg
                  :from-edn)
  (let [builder (ImportAptArtifactsRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (cond (contains? arg :gcsSource) (.setGcsSource
                                       builder
                                       (ImportAptArtifactsGcsSource/from-edn
                                         (get arg :gcsSource))))
    (.build builder)))

(defn to-edn
  [^ImportAptArtifactsRequest arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getParent arg)
                                   (not= ""))
                            (assoc :parent (.getParent arg)))
                    res (case (.name (.getSourceCase arg))
                          "GCS_SOURCE" (assoc res
                                         :gcsSource
                                           (ImportAptArtifactsGcsSource/to-edn
                                             (.getGcsSource arg)))
                          res)]
                res)]
      (global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe request to import new apt artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportAptArtifactsRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/ImportAptArtifactsRequest}
   [:map {:closed true}
    [:gcsSource
     {:optional true,
      :getter-doc
        "<pre>\nGoogle Cloud Storage location where input content is located.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.ImportAptArtifactsGcsSource gcs_source = 2;</code>\n\n@return The gcsSource.",
      :setter-doc
        "<pre>\nGoogle Cloud Storage location where input content is located.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.ImportAptArtifactsGcsSource gcs_source = 2;</code>"}
     :gcp.artifact-registry.v1/ImportAptArtifactsGcsSource]
    [:parent
     {:optional true,
      :getter-doc
        "<pre>\nThe name of the parent resource where the artifacts will be imported.\n</pre>\n\n<code>string parent = 1;</code>\n\n@return The parent.",
      :setter-doc
        "<pre>\nThe name of the parent resource where the artifacts will be imported.\n</pre>\n\n<code>string parent = 1;</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn {:error/message "Only one of these keys may be present: #{:gcsSource}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:gcsSource})) 1)))]])

(global/include-registry!
  "gcp.artifact-registry.v1.ImportAptArtifactsRequest"
  {:gcp.artifact-registry.v1/ImportAptArtifactsRequest schema,
   :gcp.artifact-registry.v1/ImportAptArtifactsRequest.SourceCase
     SourceCase-schema})