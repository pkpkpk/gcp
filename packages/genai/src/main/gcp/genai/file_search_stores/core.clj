(ns gcp.genai.file-search-stores.core
  "Core execution helpers for gcp.genai.file-search-stores."
  (:require
   [gcp.genai.types.CreateFileSearchStoreConfig :as CreateFileSearchStoreConfig]
   [gcp.genai.types.DeleteDocumentConfig :as DeleteDocumentConfig]
   [gcp.genai.types.DeleteFileSearchStoreConfig :as DeleteFileSearchStoreConfig]
   [gcp.genai.types.Document :as Document]
   [gcp.genai.types.DownloadMediaConfig :as DownloadMediaConfig]
   [gcp.genai.types.FileSearchStore :as FileSearchStore]
   [gcp.genai.types.GetDocumentConfig :as GetDocumentConfig]
   [gcp.genai.types.GetFileSearchStoreConfig :as GetFileSearchStoreConfig]
   [gcp.genai.types.ImportFileConfig :as ImportFileConfig]
   [gcp.genai.types.ImportFileOperation :as ImportFileOperation]
   [gcp.genai.types.ListDocumentsConfig :as ListDocumentsConfig]
   [gcp.genai.types.ListFileSearchStoresConfig :as ListFileSearchStoresConfig]
   [gcp.genai.types.UploadToFileSearchStoreConfig :as UploadToFileSearchStoreConfig]
   [gcp.genai.types.UploadToFileSearchStoreOperation :as UploadToFileSearchStoreOperation])
  (:import
   [com.google.genai Client Pager]
   [java.io File InputStream]))

(defn create
  [^Client cli config]
  (let [cfg (when config (CreateFileSearchStoreConfig/from-edn config))]
    (FileSearchStore/to-edn (.create (.fileSearchStores cli) cfg))))

(defn get-store
  [^Client cli ^String name config]
  (let [cfg (when config (GetFileSearchStoreConfig/from-edn config))]
    (FileSearchStore/to-edn (.get (.fileSearchStores cli) name cfg))))

(defn delete
  [^Client cli ^String name config]
  (let [cfg (when config (DeleteFileSearchStoreConfig/from-edn config))]
    (.delete (.fileSearchStores cli) name cfg)
    nil))

(defn list-stores
  [^Client cli config]
  (let [cfg   (when config (ListFileSearchStoresConfig/from-edn config))
        ^Pager pager (.list (.fileSearchStores cli) cfg)]
    (eduction (map FileSearchStore/to-edn) pager)))

(defn import-file
  [^Client cli ^String store-name ^String file-name config]
  (let [cfg (when config (ImportFileConfig/from-edn config))]
    (ImportFileOperation/to-edn (.importFile (.fileSearchStores cli) store-name file-name cfg))))

(defn upload-to-file-search-store
  ([^Client cli ^String store-name source config]
   (let [cfg (when config (UploadToFileSearchStoreConfig/from-edn config))]
     (UploadToFileSearchStoreOperation/to-edn
      (cond
        (string? source) (.uploadToFileSearchStore (.fileSearchStores cli) store-name ^String source cfg)
        (instance? File source) (.uploadToFileSearchStore (.fileSearchStores cli) store-name ^File source cfg)
        (bytes? source) (.uploadToFileSearchStore (.fileSearchStores cli) store-name ^bytes source cfg)
        :else (throw (ex-info "Unsupported upload source" {:source source}))))))
  ([^Client cli ^String store-name ^InputStream stream size config]
   (let [cfg (when config (UploadToFileSearchStoreConfig/from-edn config))]
     (UploadToFileSearchStoreOperation/to-edn
      (.uploadToFileSearchStore (.fileSearchStores cli) store-name stream (long size) cfg)))))

(defn download-media
  [^Client cli ^String name config]
  (let [cfg (when config (DownloadMediaConfig/from-edn config))]
    (.downloadMedia (.fileSearchStores cli) name cfg)))

(defn get-document
  [^Client cli ^String name config]
  (let [cfg (when config (GetDocumentConfig/from-edn config))]
    (Document/to-edn (.get (.documents (.fileSearchStores cli)) name cfg))))

(defn delete-document
  [^Client cli ^String name config]
  (let [cfg (when config (DeleteDocumentConfig/from-edn config))]
    (.delete (.documents (.fileSearchStores cli)) name cfg)
    nil))

(defn list-documents
  [^Client cli ^String parent config]
  (let [cfg   (when config (ListDocumentsConfig/from-edn config))
        ^Pager pager (.list (.documents (.fileSearchStores cli)) parent cfg)]
    (eduction (map Document/to-edn) pager)))
