;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CreateAttachmentRequest
  {:doc
     "The request to create a new attachment.\n\nProtobuf type `google.devtools.artifactregistry.v1.CreateAttachmentRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CreateAttachmentRequest"
   :gcp.dev/certification
     {:base-seed 1798842798981
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798981 :standard 1798842798982 :stress 1798842798983}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.010479480Z"}}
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
      "The request to create a new attachment.\n\nProtobuf type `google.devtools.artifactregistry.v1.CreateAttachmentRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CreateAttachmentRequest}
   [:attachment
    {:doc
       "Required. The attachment to be created.\n\n`.google.devtools.artifactregistry.v1.Attachment attachment = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.artifact-registry.v1/Attachment]
   [:attachmentId
    {:doc
       "Required. The attachment id to use for this attachment.\n\n`string attachment_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The name of the parent resource where the attachment will be\ncreated.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.CreateAttachmentRequest"
                          {:gcp.artifact-registry.v1/CreateAttachmentRequest
                             schema})