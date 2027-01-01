;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.PythonPackage
  {:doc
     "<pre>\nPythonPackage represents a python artifact.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.PythonPackage}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.PythonPackage"
   :gcp.dev/certification
     {:base-seed 1798637251616
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251616 :standard 1798637251617 :stress 1798637251618}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:31.620902583Z"}}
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
      "<pre>\nPythonPackage represents a python artifact.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.PythonPackage}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/PythonPackage}
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Time the package was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:getter-doc
       "<pre>\nRequired. registry_location, project_id, repository_name and python_package\nforms a unique package\nname:`projects/&lt;project_id&gt;/locations/&lt;location&gt;/repository/&lt;repository_name&gt;/pythonPackages/&lt;python_package&gt;`.\nFor example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/pythonPackages/\npython_package:1.0.0\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\npython_package:1.0.0\" is the python package.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. registry_location, project_id, repository_name and python_package\nforms a unique package\nname:`projects/&lt;project_id&gt;/locations/&lt;location&gt;/repository/&lt;repository_name&gt;/pythonPackages/&lt;python_package&gt;`.\nFor example,\n\"projects/test-project/locations/us-west4/repositories/test-repo/pythonPackages/\npython_package:1.0.0\",\nwhere \"us-west4\" is the registry_location, \"test-project\" is the\nproject_id, \"test-repo\" is the repository_name and\npython_package:1.0.0\" is the python package.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:packageName
    {:optional true,
     :getter-doc
       "<pre>\nPackage for the artifact.\n</pre>\n\n<code>string package_name = 3;</code>\n\n@return The packageName.",
     :setter-doc
       "<pre>\nPackage for the artifact.\n</pre>\n\n<code>string package_name = 3;</code>\n\n@param value The packageName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Time the package was updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uri
    {:getter-doc
       "<pre>\nRequired. URL to access the package.\nExample:\nus-west4-python.pkg.dev/test-project/test-repo/python_package/file-name-1.0.0.tar.gz\n</pre>\n\n<code>string uri = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nRequired. URL to access the package.\nExample:\nus-west4-python.pkg.dev/test-project/test-repo/python_package/file-name-1.0.0.tar.gz\n</pre>\n\n<code>string uri = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nVersion of this package.\n</pre>\n\n<code>string version = 4;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nVersion of this package.\n</pre>\n\n<code>string version = 4;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.PythonPackage"
                          {:gcp.artifact-registry.v1/PythonPackage schema})