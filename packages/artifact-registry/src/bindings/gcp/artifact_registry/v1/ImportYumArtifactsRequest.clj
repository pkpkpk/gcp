;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportYumArtifactsRequest
  {:doc
     "<pre>\nThe request to import new yum artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportYumArtifactsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportYumArtifactsRequest"
   :gcp.dev/certification
     {:base-seed 1798404271782
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404271782 :standard 1798404271783 :stress 1798404271784}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:44:33.293708333Z"}}
  (:require [gcp.artifact-registry.v1.ImportYumArtifactsGcsSource :as
             ImportYumArtifactsGcsSource]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportYumArtifactsRequest
            ImportYumArtifactsRequest$Builder
            ImportYumArtifactsRequest$SourceCase]))

(declare from-edn to-edn SourceCase-from-edn SourceCase-to-edn)

(def SourceCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/ImportYumArtifactsRequest.SourceCase}
   "GCS_SOURCE" "SOURCE_NOT_SET"])

(defn ^ImportYumArtifactsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsRequest
                  arg
                  :from-edn)
  (let [builder (ImportYumArtifactsRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (cond (contains? arg :gcsSource) (.setGcsSource
                                       builder
                                       (ImportYumArtifactsGcsSource/from-edn
                                         (get arg :gcsSource))))
    (.build builder)))

(defn to-edn
  [^ImportYumArtifactsRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsRequest
                          %
                          :to-edn)]}
  (when arg
    (let [res (cond-> {}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg)))
          res (case (.name (.getSourceCase arg))
                "GCS_SOURCE" (assoc res
                               :gcsSource (ImportYumArtifactsGcsSource/to-edn
                                            (.getGcsSource arg)))
                res)]
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe request to import new yum artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportYumArtifactsRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/ImportYumArtifactsRequest}
   [:map {:closed true}
    [:gcsSource
     {:optional true,
      :getter-doc
        "<pre>\nGoogle Cloud Storage location where input content is located.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.ImportYumArtifactsGcsSource gcs_source = 2;</code>\n\n@return The gcsSource.",
      :setter-doc
        "<pre>\nGoogle Cloud Storage location where input content is located.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.ImportYumArtifactsGcsSource gcs_source = 2;</code>"}
     :gcp.artifact-registry.v1/ImportYumArtifactsGcsSource]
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
  "gcp.artifact-registry.v1.ImportYumArtifactsRequest"
  {:gcp.artifact-registry.v1/ImportYumArtifactsRequest schema,
   :gcp.artifact-registry.v1/ImportYumArtifactsRequest.SourceCase
     SourceCase-schema})