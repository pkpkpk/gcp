;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdatePackageRequest
  {:doc
     "<pre>\nThe request to update a package.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdatePackageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdatePackageRequest"
   :gcp.dev/certification
     {:base-seed 1798404314474
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404314474 :standard 1798404314475 :stress 1798404314476}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:15.899541706Z"}}
  (:require [gcp.artifact-registry.v1.Package :as Package]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpdatePackageRequest
            UpdatePackageRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdatePackageRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpdatePackageRequest arg :from-edn)
  (let [builder (UpdatePackageRequest/newBuilder)]
    (when (some? (get arg :package))
      (.setPackage builder (Package/from-edn (get arg :package))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdatePackageRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/UpdatePackageRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.hasPackage arg) (assoc :package (Package/to-edn (.getPackage arg)))
      (.hasUpdateMask arg)
        (assoc :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to update a package.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdatePackageRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdatePackageRequest}
   [:package
    {:optional true,
     :getter-doc
       "<pre>\nThe package that replaces the resource on the server.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Package package = 1;</code>\n\n@return The package.",
     :setter-doc
       "<pre>\nThe package that replaces the resource on the server.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Package package = 1;</code>"}
    :gcp.artifact-registry.v1/Package]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nThe update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nThe update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.artifact-registry.v1.UpdatePackageRequest"
                          {:gcp.artifact-registry.v1/UpdatePackageRequest
                             schema})