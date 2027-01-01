;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.MavenArtifact
  {:doc
     "<pre>\nMavenArtifact represents a maven artifact.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.MavenArtifact}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.MavenArtifact"
   :gcp.dev/certification
     {:base-seed 1798637251945
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251945 :standard 1798637251946 :stress 1798637251947}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:31.952198606Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 MavenArtifact
            MavenArtifact$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^MavenArtifact from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/MavenArtifact arg :from-edn)
  (let [builder (MavenArtifact/newBuilder)]
    (when (some? (get arg :artifactId))
      (.setArtifactId builder (get arg :artifactId)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :groupId)) (.setGroupId builder (get arg :groupId)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pomUri)) (.setPomUri builder (get arg :pomUri)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^MavenArtifact arg]
  (when arg
    (let [res (cond-> {:name (.getName arg), :pomUri (.getPomUri arg)}
                (some->> (.getArtifactId arg)
                         (not= ""))
                  (assoc :artifactId (.getArtifactId arg))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getGroupId arg)
                         (not= ""))
                  (assoc :groupId (.getGroupId arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.artifact-registry.v1/MavenArtifact res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMavenArtifact represents a maven artifact.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.MavenArtifact}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/MavenArtifact}
   [:artifactId
    {:optional true,
     :getter-doc
       "<pre>\nArtifact ID for the artifact.\n</pre>\n\n<code>string artifact_id = 4;</code>\n\n@return The artifactId.",
     :setter-doc
       "<pre>\nArtifact ID for the artifact.\n</pre>\n\n<code>string artifact_id = 4;</code>\n\n@param value The artifactId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Time the artifact was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:groupId
    {:optional true,
     :getter-doc
       "<pre>\nGroup ID for the artifact.\nExample:\ncom.google.guava\n</pre>\n\n<code>string group_id = 3;</code>\n\n@return The groupId.",
     :setter-doc
       "<pre>\nGroup ID for the artifact.\nExample:\ncom.google.guava\n</pre>\n\n<code>string group_id = 3;</code>\n\n@param value The groupId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. registry_location, project_id, repository_name and maven_artifact\nforms a unique artifact For example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/mavenArtifacts/\ncom.google.guava:guava:31.0-jre\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\n\"com.google.guava:guava:31.0-jre\"\nis the maven artifact.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. registry_location, project_id, repository_name and maven_artifact\nforms a unique artifact For example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/mavenArtifacts/\ncom.google.guava:guava:31.0-jre\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\n\"com.google.guava:guava:31.0-jre\"\nis the maven artifact.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pomUri
    {:getter-doc
       "<pre>\nRequired. URL to access the pom file of the artifact.\nExample:\nus-west4-maven.pkg.dev/test-project/test-repo/com/google/guava/guava/31.0/guava-31.0.pom\n</pre>\n\n<code>string pom_uri = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The pomUri.",
     :setter-doc
       "<pre>\nRequired. URL to access the pom file of the artifact.\nExample:\nus-west4-maven.pkg.dev/test-project/test-repo/com/google/guava/guava/31.0/guava-31.0.pom\n</pre>\n\n<code>string pom_uri = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The pomUri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Time the artifact was updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nVersion of this artifact.\n</pre>\n\n<code>string version = 5;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nVersion of this artifact.\n</pre>\n\n<code>string version = 5;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.MavenArtifact"
                          {:gcp.artifact-registry.v1/MavenArtifact schema})