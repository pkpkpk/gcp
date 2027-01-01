;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateFileRequest
  {:doc
     "<pre>\nThe request to update a file.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateFileRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateFileRequest"
   :gcp.dev/certification
     {:base-seed 1798637250307
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250307 :standard 1798637250308 :stress 1798637250309}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.338089764Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.artifact-registry.v1.File :as File]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpdateFileRequest
            UpdateFileRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateFileRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpdateFileRequest arg :from-edn)
  (let [builder (UpdateFileRequest/newBuilder)]
    (when (some? (get arg :file))
      (.setFile builder (File/from-edn (get arg :file))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateFileRequest arg]
  (when arg
    (let [res (cond-> {:file (File/to-edn (.getFile arg)),
                       :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask
                                                                arg))})]
      (global/strict! :gcp.artifact-registry.v1/UpdateFileRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to update a file.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateFileRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateFileRequest}
   [:file
    {:getter-doc
       "<pre>\nRequired. The File that replaces the resource on the server.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.File file = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The file.",
     :setter-doc
       "<pre>\nRequired. The File that replaces the resource on the server.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.File file = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.artifact-registry.v1/File]
   [:updateMask
    {:getter-doc
       "<pre>\nRequired. The update mask applies to the resource. For the `FieldMask`\ndefinition, see\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nRequired. The update mask applies to the resource. For the `FieldMask`\ndefinition, see\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.artifact-registry.v1.UpdateFileRequest"
                          {:gcp.artifact-registry.v1/UpdateFileRequest schema})