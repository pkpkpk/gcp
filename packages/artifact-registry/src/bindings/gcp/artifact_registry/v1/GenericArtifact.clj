;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GenericArtifact
  {:doc
     "GenericArtifact represents a generic artifact\n\nProtobuf type `google.devtools.artifactregistry.v1.GenericArtifact`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GenericArtifact"
   :gcp.dev/certification
     {:base-seed 1798842803027
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842803027 :standard 1798842803028 :stress 1798842803029}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:23.032988193Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 GenericArtifact
            GenericArtifact$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^GenericArtifact from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/GenericArtifact arg :from-edn)
  (let [builder (GenericArtifact/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^GenericArtifact arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.artifact-registry.v1/GenericArtifact res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "GenericArtifact represents a generic artifact\n\nProtobuf type `google.devtools.artifactregistry.v1.GenericArtifact`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GenericArtifact}
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the Generic module is created.\n\n`.google.protobuf.Timestamp create_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:optional true,
     :doc
       "Resource name of the generic artifact.\nproject, location, repository, package_id and version_id\ncreate a unique generic artifact.\ni.e. \"projects/test-project/locations/us-west4/repositories/test-repo/\ngenericArtifacts/package_id:version_id\"\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the Generic module is updated.\n\n`.google.protobuf.Timestamp update_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:version
    {:optional true,
     :doc "The version of the generic artifact.\n\n`string version = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.GenericArtifact"
                          {:gcp.artifact-registry.v1/GenericArtifact schema})