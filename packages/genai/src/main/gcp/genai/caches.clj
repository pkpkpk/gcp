(ns gcp.genai.caches
  "Idiomatic Clojure facade for Google GenAI Caches (client.caches)."
  (:refer-clojure :exclude [get list update])
  (:require
   [gcp.genai.caches.core :as core]
   [gcp.genai.core :as genai-core])
  (:import
   [com.google.genai Client]))

(defn create
  "Creates cached content for a model."
  ([model]
   (core/create (genai-core/client) model nil))
  ([a b]
   (if (instance? Client a)
     (core/create a b nil)
     (core/create (genai-core/client) a b)))
  ([^Client cli model config]
   (core/create cli model config)))

(defn get
  "Gets cached content by name."
  ([name]
   (core/get-cache (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-cache a b nil)
     (core/get-cache (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-cache cli name config)))

(defn update
  "Updates cached content by name."
  ([name config]
   (core/update-cache (genai-core/client) name config))
  ([^Client cli name config]
   (core/update-cache cli name config)))

(defn delete
  "Deletes cached content by name."
  ([name]
   (core/delete (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete a b nil)
     (core/delete (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete cli name config)))

(defn list
  "Lists cached contents."
  ([]
   (core/list-caches (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-caches arg nil)
     (core/list-caches (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-caches cli config)))
