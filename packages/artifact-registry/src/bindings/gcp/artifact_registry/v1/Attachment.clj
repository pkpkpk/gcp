;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Attachment
  {:doc
     "An Attachment refers to additional metadata that can be attached to\nartifacts in Artifact Registry. An attachment consists of one or more files.\n\nProtobuf type `google.devtools.artifactregistry.v1.Attachment`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Attachment"
   :gcp.dev/certification
     {:base-seed 1798842798920
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798920 :standard 1798842798921 :stress 1798842798922}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.946118290Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 Attachment
            Attachment$Builder]
           [com.google.protobuf ProtocolStringList Timestamp]))

(declare from-edn to-edn)

(defn ^Attachment from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/Attachment arg :from-edn)
  (let [builder (Attachment/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :attachmentNamespace))
      (.setAttachmentNamespace builder (get arg :attachmentNamespace)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (seq (get arg :files)) (.addAllFiles builder (seq (get arg :files))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :ociVersionName))
      (.setOciVersionName builder (get arg :ociVersionName)))
    (when (some? (get arg :target)) (.setTarget builder (get arg :target)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^Attachment arg]
  (when arg
    (let [res (cond-> {:files (protobuf/ProtocolStringList-to-edn (.getFilesList
                                                                    arg)),
                       :target (.getTarget arg)}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (some->> (.getAttachmentNamespace arg)
                         (not= ""))
                  (assoc :attachmentNamespace (.getAttachmentNamespace arg))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getOciVersionName arg)
                         (not= ""))
                  (assoc :ociVersionName (.getOciVersionName arg))
                (some->> (.getType arg)
                         (not= ""))
                  (assoc :type (.getType arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.artifact-registry.v1/Attachment res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "An Attachment refers to additional metadata that can be attached to\nartifacts in Artifact Registry. An attachment consists of one or more files.\n\nProtobuf type `google.devtools.artifactregistry.v1.Attachment`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Attachment}
   [:annotations
    {:optional true,
     :doc
       "Optional. User annotations. These attributes can only be set and used by\nthe user, and not by Artifact Registry. See\nhttps://google.aip.dev/128#annotations for more details such as format and\nsize limitations.\n\n`map<string, string> annotations = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:attachmentNamespace
    {:optional true,
     :doc
       "The namespace this attachment belongs to.\nE.g. If an attachment is created by artifact analysis, namespace is set\nto `artifactanalysis.googleapis.com`.\n\n`string attachment_namespace = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the attachment was created.\n\n`.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:files
    {:doc
       "Required. The files that belong to this attachment.\nIf the file ID part contains slashes, they are escaped. E.g.\n`projects/p1/locations/us-central1/repositories/repo1/files/sha:<sha-of-file>`.\n\n`repeated string files = 8 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:name
    {:optional true,
     :doc
       "The name of the attachment. E.g.\n`projects/p1/locations/us/repositories/repo/attachments/sbom`.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:ociVersionName
    {:optional true,
     :read-only true,
     :doc
       "Output only. The name of the OCI version that this attachment created. Only\npopulated for Docker attachments. E.g.\n`projects/p1/locations/us-central1/repositories/repo1/packages/p1/versions/v1`.\n\n`string oci_version_name = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:target
    {:doc
       "Required. The target the attachment is for, can be a Version, Package or\nRepository. E.g.\n`projects/p1/locations/us-central1/repositories/repo1/packages/p1/versions/v1`.\n\n`string target = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :doc
       "Type of attachment.\nE.g. `application/vnd.spdx+json`\n\n`string type = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the attachment was last updated.\n\n`.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.artifact-registry.v1.Attachment"
                          {:gcp.artifact-registry.v1/Attachment schema})