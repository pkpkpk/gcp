(ns gcp.genai.files.core
  "Core execution helpers for gcp.genai.files."
  (:require
   [gcp.genai.types.DeleteFileConfig :as DeleteFileConfig]
   [gcp.genai.types.DeleteFileResponse :as DeleteFileResponse]
   [gcp.genai.types.DownloadFileConfig :as DownloadFileConfig]
   [gcp.genai.types.File :as File]
   [gcp.genai.types.GeneratedVideo :as GeneratedVideo]
   [gcp.genai.types.GetFileConfig :as GetFileConfig]
   [gcp.genai.types.ListFilesConfig :as ListFilesConfig]
   [gcp.genai.types.RegisterFilesConfig :as RegisterFilesConfig]
   [gcp.genai.types.RegisterFilesResponse :as RegisterFilesResponse]
   [gcp.genai.types.UploadFileConfig :as UploadFileConfig]
   [gcp.genai.types.Video :as Video])
  (:import
   [com.google.auth.oauth2 GoogleCredentials]
   [com.google.genai Client Pager]
   [java.io File InputStream]
   [java.util List]))

(defn upload
  ([^Client cli source config]
   (let [cfg (when config (UploadFileConfig/from-edn config))]
     (File/to-edn
      (cond
        (string? source) (.upload (.files cli) ^String source cfg)
        (instance? File source) (.upload (.files cli) ^File source cfg)
        (bytes? source) (.upload (.files cli) ^bytes source cfg)
        :else (throw (ex-info "Unsupported upload source" {:source source}))))))
  ([^Client cli ^InputStream stream ^long size config]
   (let [cfg (when config (UploadFileConfig/from-edn config))]
     (File/to-edn (.upload (.files cli) stream size cfg)))))

(defn download
  [^Client cli target ^String download-path config]
  (let [cfg (when config (DownloadFileConfig/from-edn config))]
    (cond
      (string? target) (.download (.files cli) ^String target download-path cfg)
      (instance? com.google.genai.types.File target) (.download (.files cli) ^com.google.genai.types.File target download-path cfg)
      (instance? com.google.genai.types.Video target) (.download (.files cli) ^com.google.genai.types.Video target download-path cfg)
      (instance? com.google.genai.types.GeneratedVideo target) (.download (.files cli) ^com.google.genai.types.GeneratedVideo target download-path cfg)
      :else (throw (ex-info "Unsupported download target" {:target target})))
    nil))

(defn register-files
  [^Client cli ^GoogleCredentials credentials ^List uris config]
  (let [cfg (when config (RegisterFilesConfig/from-edn config))]
    (RegisterFilesResponse/to-edn (.registerFiles (.files cli) credentials uris cfg))))

(defn get-file
  [^Client cli ^String name config]
  (let [cfg (when config (GetFileConfig/from-edn config))]
    (File/to-edn (.get (.files cli) name cfg))))

(defn delete
  [^Client cli ^String name config]
  (let [cfg (when config (DeleteFileConfig/from-edn config))]
    (DeleteFileResponse/to-edn (.delete (.files cli) name cfg))))

(defn list-files
  [^Client cli config]
  (let [cfg   (when config (ListFilesConfig/from-edn config))
        ^Pager pager (.list (.files cli) cfg)]
    (eduction (map File/to-edn) pager)))
