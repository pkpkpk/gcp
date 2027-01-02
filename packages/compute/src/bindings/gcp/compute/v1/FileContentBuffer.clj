;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FileContentBuffer
  {:doc "Protobuf type `google.cloud.compute.v1.FileContentBuffer`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FileContentBuffer"
   :gcp.dev/certification
     {:base-seed 1798842822592
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842822592 :standard 1798842822593 :stress 1798842822594}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:42.595752257Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FileContentBuffer
            FileContentBuffer$Builder FileContentBuffer$FileType]))

(declare from-edn to-edn FileType-from-edn FileType-to-edn)

(def FileType-schema
  [:enum
   {:closed true,
    :doc
      "The file type of source file.\n\nProtobuf enum `google.cloud.compute.v1.FileContentBuffer.FileType`",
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
    :doc "Protobuf type `google.cloud.compute.v1.FileContentBuffer`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FileContentBuffer}
   [:content
    {:optional true,
     :doc
       "The raw content in the secure keys file.\n\n`optional string content = 414659705;`"}
    [:string {:gen/max 1}]]
   [:fileType
    {:optional true,
     :doc
       "The file type of source file.\nCheck the FileType enum for the list of possible values.\n\n`optional string file_type = 294346781;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.FileContentBuffer"
                          {:gcp.compute.v1/FileContentBuffer schema,
                           :gcp.compute.v1/FileContentBuffer.FileType
                             FileType-schema})