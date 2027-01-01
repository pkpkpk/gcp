;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Attachment
  {:doc
     "<pre>\nAn Attachment refers to additional metadata that can be attached to\nartifacts in Artifact Registry. An attachment consists of one or more files.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Attachment}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Attachment"
   :gcp.dev/certification
     {:base-seed 1798637250532
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250532 :standard 1798637250533 :stress 1798637250534}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.554976784Z"}}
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
      "<pre>\nAn Attachment refers to additional metadata that can be attached to\nartifacts in Artifact Registry. An attachment consists of one or more files.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Attachment}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Attachment}
   [:annotations
    {:optional true,
     :getter-doc
       "<pre>\nOptional. User annotations. These attributes can only be set and used by\nthe user, and not by Artifact Registry. See\nhttps://google.aip.dev/128#annotations for more details such as format and\nsize limitations.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. User annotations. These attributes can only be set and used by\nthe user, and not by Artifact Registry. See\nhttps://google.aip.dev/128#annotations for more details such as format and\nsize limitations.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:attachmentNamespace
    {:optional true,
     :getter-doc
       "<pre>\nThe namespace this attachment belongs to.\nE.g. If an attachment is created by artifact analysis, namespace is set\nto `artifactanalysis.googleapis.com`.\n</pre>\n\n<code>string attachment_namespace = 4;</code>\n\n@return The attachmentNamespace.",
     :setter-doc
       "<pre>\nThe namespace this attachment belongs to.\nE.g. If an attachment is created by artifact analysis, namespace is set\nto `artifactanalysis.googleapis.com`.\n</pre>\n\n<code>string attachment_namespace = 4;</code>\n\n@param value The attachmentNamespace to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the attachment was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:files
    {:getter-doc
       "<pre>\nRequired. The files that belong to this attachment.\nIf the file ID part contains slashes, they are escaped. E.g.\n`projects/p1/locations/us-central1/repositories/repo1/files/sha:&lt;sha-of-file&gt;`.\n</pre>\n\n<code>\nrepeated string files = 8 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return A list containing the files.",
     :setter-doc
       "<pre>\nRequired. The files that belong to this attachment.\nIf the file ID part contains slashes, they are escaped. E.g.\n`projects/p1/locations/us-central1/repositories/repo1/files/sha:&lt;sha-of-file&gt;`.\n</pre>\n\n<code>\nrepeated string files = 8 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param values The files to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the attachment. E.g.\n`projects/p1/locations/us/repositories/repo/attachments/sbom`.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the attachment. E.g.\n`projects/p1/locations/us/repositories/repo/attachments/sbom`.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:ociVersionName
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The name of the OCI version that this attachment created. Only\npopulated for Docker attachments. E.g.\n`projects/p1/locations/us-central1/repositories/repo1/packages/p1/versions/v1`.\n</pre>\n\n<code>string oci_version_name = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The ociVersionName."}
    [:string {:min 1, :gen/max 1}]]
   [:target
    {:getter-doc
       "<pre>\nRequired. The target the attachment is for, can be a Version, Package or\nRepository. E.g.\n`projects/p1/locations/us-central1/repositories/repo1/packages/p1/versions/v1`.\n</pre>\n\n<code>string target = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The target.",
     :setter-doc
       "<pre>\nRequired. The target the attachment is for, can be a Version, Package or\nRepository. E.g.\n`projects/p1/locations/us-central1/repositories/repo1/packages/p1/versions/v1`.\n</pre>\n\n<code>string target = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The target to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nType of attachment.\nE.g. `application/vnd.spdx+json`\n</pre>\n\n<code>string type = 3;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nType of attachment.\nE.g. `application/vnd.spdx+json`\n</pre>\n\n<code>string type = 3;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the attachment was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.artifact-registry.v1.Attachment"
                          {:gcp.artifact-registry.v1/Attachment schema})