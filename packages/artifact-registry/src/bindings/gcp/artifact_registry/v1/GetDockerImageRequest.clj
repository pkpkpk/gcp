;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GetDockerImageRequest
  {:doc
     "<pre>\nThe request to get docker images.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GetDockerImageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GetDockerImageRequest"
   :gcp.dev/certification
     {:base-seed 1798637251499
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251499 :standard 1798637251500 :stress 1798637251501}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:31.502306768Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 GetDockerImageRequest
            GetDockerImageRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetDockerImageRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/GetDockerImageRequest arg :from-edn)
  (let [builder (GetDockerImageRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetDockerImageRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.artifact-registry.v1/GetDockerImageRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to get docker images.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GetDockerImageRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GetDockerImageRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the docker images.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the docker images.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.GetDockerImageRequest"
                          {:gcp.artifact-registry.v1/GetDockerImageRequest
                             schema})