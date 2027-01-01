;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateTagRequest
  {:doc
     "<pre>\nThe request to create or update a tag.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateTagRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateTagRequest"
   :gcp.dev/certification
     {:base-seed 1798637253334
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637253334 :standard 1798637253335 :stress 1798637253336}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:33.339417810Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.artifact-registry.v1.Tag :as Tag]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpdateTagRequest
            UpdateTagRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateTagRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpdateTagRequest arg :from-edn)
  (let [builder (UpdateTagRequest/newBuilder)]
    (when (some? (get arg :tag))
      (.setTag builder (Tag/from-edn (get arg :tag))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateTagRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasTag arg) (assoc :tag (Tag/to-edn (.getTag arg)))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.artifact-registry.v1/UpdateTagRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to create or update a tag.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateTagRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateTagRequest}
   [:tag
    {:optional true,
     :getter-doc
       "<pre>\nThe tag that replaces the resource on the server.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Tag tag = 1;</code>\n\n@return The tag.",
     :setter-doc
       "<pre>\nThe tag that replaces the resource on the server.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Tag tag = 1;</code>"}
    :gcp.artifact-registry.v1/Tag]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nThe update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nThe update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.artifact-registry.v1.UpdateTagRequest"
                          {:gcp.artifact-registry.v1/UpdateTagRequest schema})