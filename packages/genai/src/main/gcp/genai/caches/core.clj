(ns gcp.genai.caches.core
  "Core execution helpers for gcp.genai.caches."
  (:require
   [gcp.genai.types.CachedContent :as CachedContent]
   [gcp.genai.types.CreateCachedContentConfig :as CreateCachedContentConfig]
   [gcp.genai.types.DeleteCachedContentConfig :as DeleteCachedContentConfig]
   [gcp.genai.types.DeleteCachedContentResponse :as DeleteCachedContentResponse]
   [gcp.genai.types.GetCachedContentConfig :as GetCachedContentConfig]
   [gcp.genai.types.ListCachedContentsConfig :as ListCachedContentsConfig]
   [gcp.genai.types.UpdateCachedContentConfig :as UpdateCachedContentConfig])
  (:import
   [com.google.genai Client Pager]))

(defn create
  [^Client cli ^String model config]
  (let [cfg (when config (CreateCachedContentConfig/from-edn config))]
    (CachedContent/to-edn (.create (.caches cli) model cfg))))

(defn get-cache
  [^Client cli ^String name config]
  (let [cfg (when config (GetCachedContentConfig/from-edn config))]
    (CachedContent/to-edn (.get (.caches cli) name cfg))))

(defn update-cache
  [^Client cli ^String name config]
  (let [cfg (when config (UpdateCachedContentConfig/from-edn config))]
    (CachedContent/to-edn (.update (.caches cli) name cfg))))

(defn delete
  [^Client cli ^String name config]
  (let [cfg (when config (DeleteCachedContentConfig/from-edn config))]
    (DeleteCachedContentResponse/to-edn (.delete (.caches cli) name cfg))))

(defn list-caches
  [^Client cli config]
  (let [cfg   (when config (ListCachedContentsConfig/from-edn config))
        ^Pager pager (.list (.caches cli) cfg)]
    (eduction (map CachedContent/to-edn) pager)))
