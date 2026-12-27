;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GetRepositoryRequest
  {:doc
     "<pre>\nThe request to retrieve a repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GetRepositoryRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GetRepositoryRequest"
   :gcp.dev/certification
     {:base-seed 1798404320446
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404320446 :standard 1798404320447 :stress 1798404320448}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:21.893689100Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 GetRepositoryRequest
            GetRepositoryRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetRepositoryRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/GetRepositoryRequest arg :from-edn)
  (let [builder (GetRepositoryRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetRepositoryRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/GetRepositoryRequest
                          %
                          :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to retrieve a repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GetRepositoryRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GetRepositoryRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the repository to retrieve.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the repository to retrieve.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.GetRepositoryRequest"
                          {:gcp.artifact-registry.v1/GetRepositoryRequest
                             schema})