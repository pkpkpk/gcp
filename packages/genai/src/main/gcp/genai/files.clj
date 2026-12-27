(ns gcp.genai.files
  "Idiomatic Clojure facade for Google GenAI Files (client.files)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.files.core :as core])
  (:import
   [com.google.genai Client]))

(defn upload
  "Uploads a file to the Gemini Developer Files API (usable for prompts, batches, and video/audio).

  Arities:
    [source]
    [source config]
    [cli source]
    [cli source config]
    [stream size config]
    [cli stream size config]

  Parameters:
    `source` — file path `String`, `java.io.File`, or `byte[]`
    `config` — optional `:gcp.genai.types/UploadFileConfig` EDN map (`:mimeType`, `:displayName`, `:name`)

  Returns: `:gcp.genai.types/File` EDN map (`:name`, `:uri`, `:state`, `:mimeType`)."
  ([source]
   (core/upload (genai-core/client) source nil))
  ([a b]
   (if (instance? Client a)
     (core/upload a b nil)
     (core/upload (genai-core/client) a b)))
  ([a b c]
   (cond
     (instance? Client a) (core/upload a b c)
     (integer? b)         (core/upload (genai-core/client) a b c)
     :else                (throw (ex-info "Invalid arguments to gcp.genai.files/upload" {:args [a b c]}))))
  ([^Client cli stream size config]
   (core/upload cli stream size config)))

(defn download
  "Downloads a file, video, or generated video to `download-path` on local disk.

  Arities:
    [target download-path]
    [target download-path config]
    [cli target download-path]
    [cli target download-path config]

  Parameters:
    `target`        — file name string, `File`, `Video`, or `GeneratedVideo` map/instance
    `download-path` — destination file path string
    `config`        — optional `:gcp.genai.types/DownloadFileConfig` EDN map"
  ([target download-path]
   (core/download (genai-core/client) target download-path nil))
  ([a b c]
   (if (instance? Client a)
     (core/download a b c nil)
     (core/download (genai-core/client) a b c)))
  ([^Client cli target download-path config]
   (core/download cli target download-path config)))

(defn register-files
  "Registers Google Cloud Storage URIs with the Files API using `GoogleCredentials`.

  Arities:
    [credentials uris]
    [credentials uris config]
    [cli credentials uris]
    [cli credentials uris config]

  Parameters:
    `config` — optional `:gcp.genai.types/RegisterFilesConfig` EDN map

  Returns: `:gcp.genai.types/RegisterFilesResponse` EDN map."
  ([credentials uris]
   (core/register-files (genai-core/client) credentials uris nil))
  ([a b c]
   (if (instance? Client a)
     (core/register-files a b c nil)
     (core/register-files (genai-core/client) a b c)))
  ([^Client cli credentials uris config]
   (core/register-files cli credentials uris config)))

(defn get
  "Retrieves metadata for an uploaded file by resource name (e.g. `\"files/abc123\"`).

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/GetFileConfig` EDN map

  Returns: `:gcp.genai.types/File` EDN map."
  ([name]
   (core/get-file (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-file a b nil)
     (core/get-file (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-file cli name config)))

(defn delete
  "Deletes an uploaded file by resource name (destructive operation).

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/DeleteFileConfig` EDN map

  Returns: `:gcp.genai.types/DeleteFileResponse` EDN map."
  ([name]
   (core/delete (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete a b nil)
     (core/delete (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete cli name config)))

(defn list
  "Lists uploaded files as a lazy eduction of `:gcp.genai.types/File` EDN maps.

  Arities:
    []
    [config]
    [cli]
    [cli config]

  Parameters:
    `config` — optional `:gcp.genai.types/ListFilesConfig` EDN map (`:pageSize`, `:pageToken`)

  Pitfalls:
    - Returns a lazy eduction over a `Pager`; bound with `(take n ...)`.

  Returns: lazy eduction of `:gcp.genai.types/File` EDN maps."
  ([]
   (core/list-files (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-files arg nil)
     (core/list-files (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-files cli config)))
