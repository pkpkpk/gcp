;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.PythonPackage
  {:doc
     "PythonPackage represents a python artifact.\n\nProtobuf type `google.devtools.artifactregistry.v1.PythonPackage`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.PythonPackage"
   :gcp.dev/certification
     {:base-seed 1798842800374
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842800374 :standard 1798842800375 :stress 1798842800376}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:20.379806384Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 PythonPackage
            PythonPackage$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^PythonPackage from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/PythonPackage arg :from-edn)
  (let [builder (PythonPackage/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :packageName))
      (.setPackageName builder (get arg :packageName)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^PythonPackage arg]
  (when arg
    (let [res (cond-> {:name (.getName arg), :uri (.getUri arg)}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getPackageName arg)
                         (not= ""))
                  (assoc :packageName (.getPackageName arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.artifact-registry.v1/PythonPackage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "PythonPackage represents a python artifact.\n\nProtobuf type `google.devtools.artifactregistry.v1.PythonPackage`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/PythonPackage}
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time the package was created.\n\n`.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:doc
       "Required. registry_location, project_id, repository_name and python_package\nforms a unique package\nname:`projects/<project_id>/locations/<location>/repository/<repository_name>/pythonPackages/<python_package>`.\nFor example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/pythonPackages/\npython_package:1.0.0\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\npython_package:1.0.0\" is the python package.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:packageName
    {:optional true,
     :doc "Package for the artifact.\n\n`string package_name = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time the package was updated.\n\n`.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uri
    {:doc
       "Required. URL to access the package.\nExample:\nus-west4-python.pkg.dev/test-project/test-repo/python_package/file-name-1.0.0.tar.gz\n\n`string uri = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true, :doc "Version of this package.\n\n`string version = 4;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.PythonPackage"
                          {:gcp.artifact-registry.v1/PythonPackage schema})