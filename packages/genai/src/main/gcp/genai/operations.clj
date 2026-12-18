(ns gcp.genai.operations
  "Idiomatic Clojure facade for Google GenAI Operations (client.operations)."
  (:refer-clojure :exclude [get])
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.operations.core :as core])
  (:import
   [com.google.genai Client]))

(defn get
  "Gets an operation."
  ([op]
   (core/get-operation (genai-core/client) op nil))
  ([a b]
   (if (instance? Client a)
     (core/get-operation a b nil)
     (core/get-operation (genai-core/client) a b)))
  ([^Client cli op config]
   (core/get-operation cli op config)))

(defn get-videos-operation
  "Gets a GenerateVideosOperation."
  ([op]
   (core/get-videos-operation (genai-core/client) op nil))
  ([a b]
   (if (instance? Client a)
     (core/get-videos-operation a b nil)
     (core/get-videos-operation (genai-core/client) a b)))
  ([^Client cli op config]
   (core/get-videos-operation cli op config)))
