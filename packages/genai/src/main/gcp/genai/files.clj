(ns gcp.genai.files
  "Idiomatic Clojure facade for Google GenAI Files (client.files)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.files.core :as core])
  (:import
   [com.google.genai Client]))

(defn upload
  "Uploads a file (String path, java.io.File, byte[], or InputStream + size)."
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
  "Downloads a file, video, or generated video to download-path."
  ([target download-path]
   (core/download (genai-core/client) target download-path nil))
  ([a b c]
   (if (instance? Client a)
     (core/download a b c nil)
     (core/download (genai-core/client) a b c)))
  ([^Client cli target download-path config]
   (core/download cli target download-path config)))

(defn register-files
  "Registers GCS files with GoogleCredentials."
  ([credentials uris]
   (core/register-files (genai-core/client) credentials uris nil))
  ([a b c]
   (if (instance? Client a)
     (core/register-files a b c nil)
     (core/register-files (genai-core/client) a b c)))
  ([^Client cli credentials uris config]
   (core/register-files cli credentials uris config)))

(defn get
  "Gets a file by name."
  ([name]
   (core/get-file (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-file a b nil)
     (core/get-file (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-file cli name config)))

(defn delete
  "Deletes a file by name."
  ([name]
   (core/delete (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete a b nil)
     (core/delete (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete cli name config)))

(defn list
  "Lists files."
  ([]
   (core/list-files (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-files arg nil)
     (core/list-files (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-files cli config)))
