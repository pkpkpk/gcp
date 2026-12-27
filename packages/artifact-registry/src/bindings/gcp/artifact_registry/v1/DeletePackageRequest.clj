;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.DeletePackageRequest
  {:doc
     "<pre>\nThe request to delete a package.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DeletePackageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.DeletePackageRequest"
   :gcp.dev/certification
     {:base-seed 1798404324089
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404324089 :standard 1798404324090 :stress 1798404324091}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:25.449356765Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 DeletePackageRequest
            DeletePackageRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeletePackageRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/DeletePackageRequest arg :from-edn)
  (let [builder (DeletePackageRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeletePackageRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/DeletePackageRequest
                          %
                          :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to delete a package.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DeletePackageRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/DeletePackageRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the package to delete.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the package to delete.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.DeletePackageRequest"
                          {:gcp.artifact-registry.v1/DeletePackageRequest
                             schema})