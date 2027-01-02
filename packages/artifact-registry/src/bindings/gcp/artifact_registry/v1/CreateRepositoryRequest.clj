;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CreateRepositoryRequest
  {:doc
     "The request to create a new repository.\n\nProtobuf type `google.devtools.artifactregistry.v1.CreateRepositoryRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CreateRepositoryRequest"
   :gcp.dev/certification
     {:base-seed 1798842801859
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842801859 :standard 1798842801860 :stress 1798842801861}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:21.990173971Z"}}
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
      "The request to create a new repository.\n\nProtobuf type `google.devtools.artifactregistry.v1.CreateRepositoryRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CreateRepositoryRequest}
   [:parent
    {:doc
       "Required. The name of the parent resource where the repository will be\ncreated.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:repository
    {:doc
       "Required. The repository to be created.\n\n`.google.devtools.artifactregistry.v1.Repository repository = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.artifact-registry.v1/Repository]
   [:repositoryId
    {:doc
       "Required. The repository id to use for this repository.\n\n`string repository_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.CreateRepositoryRequest"
                          {:gcp.artifact-registry.v1/CreateRepositoryRequest
                             schema})