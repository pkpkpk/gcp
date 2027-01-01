;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CreateAttachmentRequest
  {:doc
     "<pre>\nThe request to create a new attachment.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CreateAttachmentRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CreateAttachmentRequest"
   :gcp.dev/certification
     {:base-seed 1798637250581
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250581 :standard 1798637250582 :stress 1798637250583}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.608063820Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.artifact-registry.v1.Attachment :as Attachment]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 CreateAttachmentRequest
            CreateAttachmentRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateAttachmentRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/CreateAttachmentRequest
                  arg
                  :from-edn)
  (let [builder (CreateAttachmentRequest/newBuilder)]
    (when (some? (get arg :attachment))
      (.setAttachment builder (Attachment/from-edn (get arg :attachment))))
    (when (some? (get arg :attachmentId))
      (.setAttachmentId builder (get arg :attachmentId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^CreateAttachmentRequest arg]
  (when arg
    (let [res (cond-> {:attachment (Attachment/to-edn (.getAttachment arg)),
                       :attachmentId (.getAttachmentId arg),
                       :parent (.getParent arg)})]
      (global/strict! :gcp.artifact-registry.v1/CreateAttachmentRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to create a new attachment.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CreateAttachmentRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CreateAttachmentRequest}
   [:attachment
    {:getter-doc
       "<pre>\nRequired. The attachment to be created.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Attachment attachment = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The attachment.",
     :setter-doc
       "<pre>\nRequired. The attachment to be created.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Attachment attachment = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.artifact-registry.v1/Attachment]
   [:attachmentId
    {:getter-doc
       "<pre>\nRequired. The attachment id to use for this attachment.\n</pre>\n\n<code>string attachment_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The attachmentId.",
     :setter-doc
       "<pre>\nRequired. The attachment id to use for this attachment.\n</pre>\n\n<code>string attachment_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The attachmentId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The name of the parent resource where the attachment will be\ncreated.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the parent resource where the attachment will be\ncreated.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.CreateAttachmentRequest"
                          {:gcp.artifact-registry.v1/CreateAttachmentRequest
                             schema})