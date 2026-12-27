(ns gcp.genai.caches
  "Idiomatic Clojure facade for Google GenAI Caches (client.caches)."
  (:refer-clojure :exclude [get list update])
  (:require
   [gcp.genai.caches.core :as core]
   [gcp.genai.core :as genai-core])
  (:import
   [com.google.genai Client]))

(defn create
  "Creates a server-side context cache for a model to reuse large prompts across requests.

  Arities:
    [model]
    [model config]
    [cli model]
    [cli model config]

  Parameters:
    `config` — optional `:gcp.genai.types/CreateCachedContentConfig` EDN map
               (`:contents`, `:systemInstruction`, `:ttl`, `:expireTime`, `:displayName`)

  Returns: `:gcp.genai.types/CachedContent` EDN map (`:name`, `:expireTime`, `:usageMetadata`)."
  ([model]
   (core/create (genai-core/client) model nil))
  ([a b]
   (if (instance? Client a)
     (core/create a b nil)
     (core/create (genai-core/client) a b)))
  ([^Client cli model config]
   (core/create cli model config)))

(defn get
  "Retrieves metadata for a context cache by resource name.

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/GetCachedContentConfig` EDN map

  Returns: `:gcp.genai.types/CachedContent` EDN map."
  ([name]
   (core/get-cache (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-cache a b nil)
     (core/get-cache (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-cache cli name config)))

(defn update
  "Updates TTL or expiration time for an existing context cache.

  Arities:
    [name config]
    [cli name config]

  Parameters:
    `config` — `:gcp.genai.types/UpdateCachedContentConfig` EDN map (`:ttl`, `:expireTime`)

  Returns: updated `:gcp.genai.types/CachedContent` EDN map."
  ([name config]
   (core/update-cache (genai-core/client) name config))
  ([^Client cli name config]
   (core/update-cache cli name config)))

(defn delete
  "Deletes a context cache by resource name (destructive operation).

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/DeleteCachedContentConfig` EDN map

  Returns: `:gcp.genai.types/DeleteCachedContentResponse` EDN map."
  ([name]
   (core/delete (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete a b nil)
     (core/delete (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete cli name config)))

(defn list
  "Lists context caches as a lazy eduction of `:gcp.genai.types/CachedContent` EDN maps.

  Arities:
    []
    [config]
    [cli]
    [cli config]

  Parameters:
    `config` — optional `:gcp.genai.types/ListCachedContentsConfig` EDN map (`:pageSize`, `:pageToken`)

  Pitfalls:
    - Returns a lazy eduction over a `Pager`; bound with `(take n ...)`.

  Returns: lazy eduction of `:gcp.genai.types/CachedContent` EDN maps."
  ([]
   (core/list-caches (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-caches arg nil)
     (core/list-caches (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-caches cli config)))
