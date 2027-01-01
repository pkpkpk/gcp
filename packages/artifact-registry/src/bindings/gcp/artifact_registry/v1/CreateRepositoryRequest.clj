;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CreateRepositoryRequest
  {:doc
     "<pre>\nThe request to create a new repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CreateRepositoryRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CreateRepositoryRequest"
   :gcp.dev/certification
     {:base-seed 1798637252660
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252660 :standard 1798637252661 :stress 1798637252662}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.787294196Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.artifact-registry.v1.Repository :as Repository]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 CreateRepositoryRequest
            CreateRepositoryRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateRepositoryRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/CreateRepositoryRequest
                  arg
                  :from-edn)
  (let [builder (CreateRepositoryRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :repository))
      (.setRepository builder (Repository/from-edn (get arg :repository))))
    (when (some? (get arg :repositoryId))
      (.setRepositoryId builder (get arg :repositoryId)))
    (.build builder)))

(defn to-edn
  [^CreateRepositoryRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :repository (Repository/to-edn (.getRepository arg)),
                       :repositoryId (.getRepositoryId arg)})]
      (global/strict! :gcp.artifact-registry.v1/CreateRepositoryRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to create a new repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CreateRepositoryRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CreateRepositoryRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The name of the parent resource where the repository will be\ncreated.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the parent resource where the repository will be\ncreated.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:repository
    {:getter-doc
       "<pre>\nRequired. The repository to be created.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository repository = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The repository.",
     :setter-doc
       "<pre>\nRequired. The repository to be created.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository repository = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.artifact-registry.v1/Repository]
   [:repositoryId
    {:getter-doc
       "<pre>\nRequired. The repository id to use for this repository.\n</pre>\n\n<code>string repository_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The repositoryId.",
     :setter-doc
       "<pre>\nRequired. The repository id to use for this repository.\n</pre>\n\n<code>string repository_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The repositoryId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.CreateRepositoryRequest"
                          {:gcp.artifact-registry.v1/CreateRepositoryRequest
                             schema})