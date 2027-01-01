;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Version
  {:doc
     "<pre>\nThe body of a version resource. A version resource represents a\ncollection of components, such as files and other data. This may correspond\nto a version in many package management schemes.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Version}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Version"
   :gcp.dev/certification
     {:base-seed 1798637251342
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251342 :standard 1798637251343 :stress 1798637251344}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:31.383737702Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.artifact-registry.v1.Hash :as Hash]
            [gcp.artifact-registry.v1.Tag :as Tag]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 Version Version$Builder]
           [com.google.protobuf Struct Timestamp]))

(declare from-edn to-edn)

(defn ^Version from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/Version arg :from-edn)
  (let [builder (Version/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (seq (get arg :fingerprints))
      (.addAllFingerprints builder
                           (mapv Hash/from-edn (get arg :fingerprints))))
    (when (some? (get arg :metadata))
      (.setMetadata builder (protobuf/Struct-from-edn (get arg :metadata))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :relatedTags))
      (.addAllRelatedTags builder (mapv Tag/from-edn (get arg :relatedTags))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^Version arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (seq (.getFingerprintsList arg))
                  (assoc :fingerprints
                    (mapv Hash/to-edn (.getFingerprintsList arg)))
                (.hasMetadata arg)
                  (assoc :metadata (protobuf/Struct-to-edn (.getMetadata arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (seq (.getRelatedTagsList arg)) (assoc :relatedTags
                                                  (mapv Tag/to-edn
                                                    (.getRelatedTagsList arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.artifact-registry.v1/Version res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe body of a version resource. A version resource represents a\ncollection of components, such as files and other data. This may correspond\nto a version in many package management schemes.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Version}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Version}
   [:annotations
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Client specified annotations.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 9 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Client specified annotations.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 9 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :getter-doc
       "<pre>\nThe time when the version was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 5;</code>\n\n@return The createTime.",
     :setter-doc
       "<pre>\nThe time when the version was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 5;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Description of the version, as specified in its metadata.\n</pre>\n\n<code>string description = 3;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nOptional. Description of the version, as specified in its metadata.\n</pre>\n\n<code>string description = 3;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:fingerprints
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Immutable reference for the version, calculated based on the\nversion's content. Currently we only support dirsum_sha256 hash algorithm.\nAdditional hash algorithms may be added in the future.\n</pre>\n\n<code>\nrepeated .google.devtools.artifactregistry.v1.Hash fingerprints = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Hash]]
   [:metadata
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Repository-specific Metadata stored against this version.\nThe fields returned are defined by the underlying repository-specific\nresource. Currently, the resources could be:\n[DockerImage][google.devtools.artifactregistry.v1.DockerImage]\n[MavenArtifact][google.devtools.artifactregistry.v1.MavenArtifact]\n</pre>\n\n<code>.google.protobuf.Struct metadata = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The metadata."}
    :gcp.foreign.com.google.protobuf/Struct]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the version, for example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/versions/art1`.\nIf the package or version ID parts contain slashes, the slashes are\nescaped.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the version, for example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/versions/art1`.\nIf the package or version ID parts contain slashes, the slashes are\nescaped.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:relatedTags
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A list of related tags. Will contain up to 100 tags that\nreference this version.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Tag related_tags = 7;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Tag]]
   [:updateTime
    {:optional true,
     :getter-doc
       "<pre>\nThe time when the version was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 6;</code>\n\n@return The updateTime.",
     :setter-doc
       "<pre>\nThe time when the version was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 6;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.artifact-registry.v1.Version"
                          {:gcp.artifact-registry.v1/Version schema})