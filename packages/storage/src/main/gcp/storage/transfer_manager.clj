(ns gcp.storage.transfer-manager
  (:require
   [gcp.global.manifest :as manifest]
   [gcp.storage.transfer-manager.core :as core]))

(def client core/client)

(defn discovery
  "Returns discovery metadata for gcp.storage.transfer-manager."
  []
  ;; TODO: implement discovery metadata
  {:package 'gcp.storage.transfer-manager})

(defn build-info
  "Returns build and SDK version metadata for gcp.storage.transfer-manager."
  []
  (manifest/build-info 'gcp.storage.transfer-manager))

#!----------------------------------------------------------------------------------------------------------------------

(defn download-blobs [& args]
  (core/execute! (core/->DownloadBlobs (vec args))))

(defn upload-files [& args]
  (core/execute! (core/->UploadFiles (vec args))))
