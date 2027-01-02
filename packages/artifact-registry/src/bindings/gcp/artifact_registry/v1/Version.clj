;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Version
  {:doc
     "The body of a version resource. A version resource represents a\ncollection of components, such as files and other data. This may correspond\nto a version in many package management schemes.\n\nProtobuf type `google.devtools.artifactregistry.v1.Version`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Version"
   :gcp.dev/certification
     {:base-seed 1798842800005
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842800005 :standard 1798842800006 :stress 1798842800007}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:20.051439509Z"}}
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
      "The body of a version resource. A version resource represents a\ncollection of components, such as files and other data. This may correspond\nto a version in many package management schemes.\n\nProtobuf type `google.devtools.artifactregistry.v1.Version`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Version}
   [:annotations
    {:optional true,
     :doc
       "Optional. Client specified annotations.\n\n`map<string, string> annotations = 9 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :doc
       "The time when the version was created.\n\n`.google.protobuf.Timestamp create_time = 5;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:description
    {:optional true,
     :doc
       "Optional. Description of the version, as specified in its metadata.\n\n`string description = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:fingerprints
    {:optional true,
     :read-only true,
     :doc
       "Output only. Immutable reference for the version, calculated based on the\nversion's content. Currently we only support dirsum_sha256 hash algorithm.\nAdditional hash algorithms may be added in the future.\n\n`repeated .google.devtools.artifactregistry.v1.Hash fingerprints = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Hash]]
   [:metadata
    {:optional true,
     :read-only true,
     :doc
       "Output only. Repository-specific Metadata stored against this version.\nThe fields returned are defined by the underlying repository-specific\nresource. Currently, the resources could be:\n[DockerImage][google.devtools.artifactregistry.v1.DockerImage]\n[MavenArtifact][google.devtools.artifactregistry.v1.MavenArtifact]\n\n`.google.protobuf.Struct metadata = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Struct]
   [:name
    {:optional true,
     :doc
       "The name of the version, for example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/versions/art1`.\nIf the package or version ID parts contain slashes, the slashes are\nescaped.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:relatedTags
    {:optional true,
     :read-only true,
     :doc
       "Output only. A list of related tags. Will contain up to 100 tags that\nreference this version.\n\n`repeated .google.devtools.artifactregistry.v1.Tag related_tags = 7;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Tag]]
   [:updateTime
    {:optional true,
     :doc
       "The time when the version was last updated.\n\n`.google.protobuf.Timestamp update_time = 6;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.artifact-registry.v1.Version"
                          {:gcp.artifact-registry.v1/Version schema})