;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FileContentBuffer
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FileContentBuffer}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FileContentBuffer"
   :gcp.dev/certification
     {:base-seed 1798810096442
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096442 :standard 1798810096443 :stress 1798810096444}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.446214859Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FileContentBuffer
            FileContentBuffer$Builder FileContentBuffer$FileType]))

(declare from-edn to-edn FileType-from-edn FileType-to-edn)

(def FileType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe file type of source file.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FileContentBuffer.FileType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FileContentBuffer.FileType} "UNDEFINED_FILE_TYPE"
   "BIN" "UNDEFINED" "X509"])

(defn ^FileContentBuffer from-edn
  [arg]
  (global/strict! :gcp.compute.v1/FileContentBuffer arg :from-edn)
  (let [builder (FileContentBuffer/newBuilder)]
    (when (some? (get arg :content)) (.setContent builder (get arg :content)))
    (when (some? (get arg :fileType))
      (.setFileType builder (get arg :fileType)))
    (.build builder)))

(defn to-edn
  [^FileContentBuffer arg]
  (when arg
    (let [res (cond-> {}
                (.hasContent arg) (assoc :content (.getContent arg))
                (.hasFileType arg) (assoc :fileType (.getFileType arg)))]
      (global/strict! :gcp.compute.v1/FileContentBuffer res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FileContentBuffer}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FileContentBuffer}
   [:content
    {:optional true,
     :getter-doc
       "<pre>\nThe raw content in the secure keys file.\n</pre>\n\n<code>optional string content = 414659705;</code>\n\n@return The content.",
     :setter-doc
       "<pre>\nThe raw content in the secure keys file.\n</pre>\n\n<code>optional string content = 414659705;</code>\n\n@param value The content to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:fileType
    {:optional true,
     :getter-doc
       "<pre>\nThe file type of source file.\nCheck the FileType enum for the list of possible values.\n</pre>\n\n<code>optional string file_type = 294346781;</code>\n\n@return The fileType.",
     :setter-doc
       "<pre>\nThe file type of source file.\nCheck the FileType enum for the list of possible values.\n</pre>\n\n<code>optional string file_type = 294346781;</code>\n\n@param value The fileType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.FileContentBuffer"
                          {:gcp.compute.v1/FileContentBuffer schema,
                           :gcp.compute.v1/FileContentBuffer.FileType
                             FileType-schema})