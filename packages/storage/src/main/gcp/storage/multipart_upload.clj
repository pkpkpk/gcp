(ns gcp.storage.multipart-upload
  (:require
   [gcp.storage.multipart-upload.core :as core]))

(def client core/client)

(defn discovery
  "Returns discovery metadata for gcp.storage.multipart-upload."
  []
  ;; TODO: implement discovery metadata
  {:package 'gcp.storage.multipart-upload})

(defn build-info
  "Returns build and SDK version metadata for gcp.storage.multipart-upload."
  []
  ;; TODO: implement build-info metadata
  {:package 'gcp.storage.multipart-upload})

#!----------------------------------------------------------------------------------------------------------------------

(defn abort-multipart-upload [& args]
  (core/execute! (core/->AbortMultipartUpload (vec args))))

(defn complete-multipart-upload [& args]
  (core/execute! (core/->CompleteMultipartUpload (vec args))))

(defn create-multipart-upload [& args]
  (core/execute! (core/->CreateMultipartUpload (vec args))))

(defn list-multipart-uploads [& args]
  (core/execute! (core/->ListMultipartUploads (vec args))))

(defn list-parts [& args]
  (core/execute! (core/->ListParts (vec args))))

(defn upload-part [& args]
  (core/execute! (core/->UploadPart (vec args))))
