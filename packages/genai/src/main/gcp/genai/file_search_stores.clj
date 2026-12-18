(ns gcp.genai.file-search-stores
  "Idiomatic Clojure facade for Google GenAI FileSearchStores & Documents."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.file-search-stores.core :as core])
  (:import
   [com.google.genai Client]))

(defn create
  "Creates a file search store."
  ([]
   (core/create (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/create arg nil)
     (core/create (genai-core/client) arg)))
  ([^Client cli config]
   (core/create cli config)))

(defn get
  "Gets a file search store by name."
  ([name]
   (core/get-store (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-store a b nil)
     (core/get-store (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-store cli name config)))

(defn delete
  "Deletes a file search store by name."
  ([name]
   (core/delete (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete a b nil)
     (core/delete (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete cli name config)))

(defn list
  "Lists file search stores."
  ([]
   (core/list-stores (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-stores arg nil)
     (core/list-stores (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-stores cli config)))

(defn import-file
  "Imports a file into a file search store."
  ([store-name file-name]
   (core/import-file (genai-core/client) store-name file-name nil))
  ([a b c]
   (if (instance? Client a)
     (core/import-file a b c nil)
     (core/import-file (genai-core/client) a b c)))
  ([^Client cli store-name file-name config]
   (core/import-file cli store-name file-name config)))

(defn upload-to-file-search-store
  "Uploads a file (String path, File, byte[], or InputStream + size) to a file search store."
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
  "Downloads media bytes from a file search store."
  ([name]
   (core/download-media (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/download-media a b nil)
     (core/download-media (genai-core/client) a b)))
  ([^Client cli name config]
   (core/download-media cli name config)))

(defn get-document
  "Gets a document by name."
  ([name]
   (core/get-document (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-document a b nil)
     (core/get-document (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-document cli name config)))

(defn delete-document
  "Deletes a document by name."
  ([name]
   (core/delete-document (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete-document a b nil)
     (core/delete-document (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete-document cli name config)))

(defn list-documents
  "Lists documents in a file search store."
  ([parent]
   (core/list-documents (genai-core/client) parent nil))
  ([a b]
   (if (instance? Client a)
     (core/list-documents a b nil)
     (core/list-documents (genai-core/client) a b)))
  ([^Client cli parent config]
   (core/list-documents cli parent config)))
