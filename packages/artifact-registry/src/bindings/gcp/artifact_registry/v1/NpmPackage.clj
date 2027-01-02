;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.NpmPackage
  {:doc
     "NpmPackage represents an npm artifact.\n\nProtobuf type `google.devtools.artifactregistry.v1.NpmPackage`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.NpmPackage"
   :gcp.dev/certification
     {:base-seed 1798842798706
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798706 :standard 1798842798707 :stress 1798842798708}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.720553853Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 NpmPackage
            NpmPackage$Builder]
           [com.google.protobuf ProtocolStringList Timestamp]))

(declare from-edn to-edn)

(defn ^NpmPackage from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/NpmPackage arg :from-edn)
  (let [builder (NpmPackage/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :packageName))
      (.setPackageName builder (get arg :packageName)))
    (when (seq (get arg :tags)) (.addAllTags builder (seq (get arg :tags))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^NpmPackage arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getPackageName arg)
                         (not= ""))
                  (assoc :packageName (.getPackageName arg))
                (seq (.getTagsList arg)) (assoc :tags
                                           (protobuf/ProtocolStringList-to-edn
                                             (.getTagsList arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.artifact-registry.v1/NpmPackage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "NpmPackage represents an npm artifact.\n\nProtobuf type `google.devtools.artifactregistry.v1.NpmPackage`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/NpmPackage}
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time the package was created.\n\n`.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:doc
       "Required. registry_location, project_id, repository_name and npm_package\nforms a unique package For example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/npmPackages/\nnpm_test:1.0.0\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\nnpm_test:1.0.0\" is the npm package.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:packageName
    {:optional true,
     :doc "Package for the artifact.\n\n`string package_name = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:tags
    {:optional true,
     :doc "Tags attached to this package.\n\n`repeated string tags = 5;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time the package was updated.\n\n`.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:version
    {:optional true, :doc "Version of this package.\n\n`string version = 4;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.NpmPackage"
                          {:gcp.artifact-registry.v1/NpmPackage schema})