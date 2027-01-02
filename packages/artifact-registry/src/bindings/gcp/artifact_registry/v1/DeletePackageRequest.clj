;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.DeletePackageRequest
  {:doc
     "The request to delete a package.\n\nProtobuf type `google.devtools.artifactregistry.v1.DeletePackageRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.DeletePackageRequest"
   :gcp.dev/certification
     {:base-seed 1798842802091
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802091 :standard 1798842802092 :stress 1798842802093}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.095116126Z"}}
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
      "The request to delete a package.\n\nProtobuf type `google.devtools.artifactregistry.v1.DeletePackageRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/DeletePackageRequest}
   [:name
    {:doc
       "Required. The name of the package to delete.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.DeletePackageRequest"
                          {:gcp.artifact-registry.v1/DeletePackageRequest
                             schema})