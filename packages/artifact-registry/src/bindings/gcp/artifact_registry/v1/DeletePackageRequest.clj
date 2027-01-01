;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.DeletePackageRequest
  {:doc
     "<pre>\nThe request to delete a package.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DeletePackageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.DeletePackageRequest"
   :gcp.dev/certification
     {:base-seed 1798637252906
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252906 :standard 1798637252907 :stress 1798637252908}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.909706537Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.artifact-registry.v1/DeletePackageRequest
                      res
                      :to-edn)
      res)))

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