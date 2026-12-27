;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateVersionRequest
  {:doc
     "<pre>\nThe request to update a version.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateVersionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798404254909
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404254909 :standard 1798404254910 :stress 1798404254911}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:44:16.396923162Z"}}
  (:require [gcp.artifact-registry.v1.Version :as Version]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpdateVersionRequest
            UpdateVersionRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateVersionRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpdateVersionRequest arg :from-edn)
  (let [builder (UpdateVersionRequest/newBuilder)]
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (when (some? (get arg :version))
      (.setVersion builder (Version/from-edn (get arg :version))))
    (.build builder)))

(defn to-edn
  [^UpdateVersionRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/UpdateVersionRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:version (Version/to-edn (.getVersion arg))}
      (.hasUpdateMask arg)
        (assoc :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to update a version.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateVersionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateVersionRequest}
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nThe update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nThe update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:version
    {:getter-doc
       "<pre>\nRequired. The Version that replaces the resource on the server.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Version version = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nRequired. The Version that replaces the resource on the server.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Version version = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.artifact-registry.v1/Version]])

(global/include-registry! "gcp.artifact-registry.v1.UpdateVersionRequest"
                          {:gcp.artifact-registry.v1/UpdateVersionRequest
                             schema})