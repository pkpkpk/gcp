(ns gcp.genai.file-search-stores
  "Idiomatic Clojure facade for Google GenAI FileSearchStores & Documents."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.file-search-stores.core :as core])
  (:import
   [com.google.genai Client]))

(defn create
  "Creates a RAG file search store for indexing and querying documents.

  Arities:
    []
    [config]
    [cli]
    [cli config]

  Parameters:
    `config` — optional `:gcp.genai.types/CreateFileSearchStoreConfig` EDN map (`:displayName`)

  Returns: `:gcp.genai.types/FileSearchStore` EDN map."
  ([]
   (core/create (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/create arg nil)
     (core/create (genai-core/client) arg)))
  ([^Client cli config]
   (core/create cli config)))

(defn get
  "Retrieves a file search store by resource name.

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/GetFileSearchStoreConfig` EDN map

  Returns: `:gcp.genai.types/FileSearchStore` EDN map."
  ([name]
   (core/get-store (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-store a b nil)
     (core/get-store (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-store cli name config)))

(defn delete
  "Deletes a file search store by resource name (destructive operation).

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/DeleteFileSearchStoreConfig` EDN map (`:force`)"
  ([name]
   (core/delete (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete a b nil)
     (core/delete (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete cli name config)))

(defn list
  "Lists file search stores as a lazy eduction of `:gcp.genai.types/FileSearchStore` EDN maps.

  Arities:
    []
    [config]
    [cli]
    [cli config]

  Parameters:
    `config` — optional `:gcp.genai.types/ListFileSearchStoresConfig` EDN map (`:pageSize`, `:pageToken`)

  Pitfalls:
    - Returns a lazy eduction over a `Pager`; bound with `(take n ...)`."
  ([]
   (core/list-stores (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-stores arg nil)
     (core/list-stores (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-stores cli config)))

(defn import-file
  "Imports an already-uploaded GenAI file into a file search store (long-running operation).

  Arities:
    [store-name file-name]
    [store-name file-name config]
    [cli store-name file-name]
    [cli store-name file-name config]

  Parameters:
    `config` — optional `:gcp.genai.types/ImportFileConfig` EDN map

  Returns: `:gcp.genai.types/ImportFileOperation` EDN map."
  ([store-name file-name]
   (core/import-file (genai-core/client) store-name file-name nil))
  ([a b c]
   (if (instance? Client a)
     (core/import-file a b c nil)
     (core/import-file (genai-core/client) a b c)))
  ([^Client cli store-name file-name config]
   (core/import-file cli store-name file-name config)))

(defn upload-to-file-search-store
  "Uploads a file (`String` path, `File`, `byte[]`, or `InputStream` + `size`) directly into a file search store.

  Arities:
    [store-name source]
    [store-name source config]
    [cli store-name source]
    [cli store-name source config]
    [store-name stream size config]
    [cli store-name stream size config]

  Parameters:
    `config` — optional `:gcp.genai.types/UploadToFileSearchStoreConfig` EDN map

  Returns: `:gcp.genai.types/UploadToFileSearchStoreOperation` EDN map."
  ([store-name source]
   (core/upload-to-file-search-store (genai-core/client) store-name source nil))
  ([a b c]
   (if (instance? Client a)
     (core/upload-to-file-search-store a b c nil)
     (core/upload-to-file-search-store (genai-core/client) a b c)))
  ([a b c d]
   (cond
     (instance? Client a) (core/upload-to-file-search-store a b c d)
     (integer? c)         (core/upload-to-file-search-store (genai-core/client) a b c d)
     :else                (throw (ex-info "Invalid arguments to upload-to-file-search-store" {:args [a b c d]}))))
  ([^Client cli store-name stream size config]
   (core/upload-to-file-search-store cli store-name stream size config)))

(defn download-media
  "Downloads raw media bytes from a file search store resource.

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/DownloadMediaConfig` EDN map

  Returns: `byte[]`."
  ([name]
   (core/download-media (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/download-media a b nil)
     (core/download-media (genai-core/client) a b)))
  ([^Client cli name config]
   (core/download-media cli name config)))

(defn get-document
  "Retrieves metadata for a document inside a file search store by resource name.

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/GetDocumentConfig` EDN map

  Returns: `:gcp.genai.types/Document` EDN map."
  ([name]
   (core/get-document (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-document a b nil)
     (core/get-document (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-document cli name config)))

(defn delete-document
  "Deletes a document inside a file search store by resource name (destructive operation).

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/DeleteDocumentConfig` EDN map (`:force`)"
  ([name]
   (core/delete-document (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete-document a b nil)
     (core/delete-document (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete-document cli name config)))

(defn list-documents
  "Lists documents in a file search store as a lazy eduction of `:gcp.genai.types/Document` EDN maps.

  Arities:
    [parent]
    [parent config]
    [cli parent]
    [cli parent config]

  Parameters:
    `config` — optional `:gcp.genai.types/ListDocumentsConfig` EDN map (`:pageSize`, `:pageToken`)

  Pitfalls:
    - Returns a lazy eduction over a `Pager`; bound with `(take n ...)`."
  ([parent]
   (core/list-documents (genai-core/client) parent nil))
  ([a b]
   (if (instance? Client a)
     (core/list-documents a b nil)
     (core/list-documents (genai-core/client) a b)))
  ([^Client cli parent config]
   (core/list-documents cli parent config)))
