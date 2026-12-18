(ns gcp.genai.tokens
  "Idiomatic Clojure facade for Google GenAI AuthTokens (client.authTokens)."
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.tokens.core :as core])
  (:import
   [com.google.genai Client]))

(defn create
  "Creates an ephemeral auth token."
  ([]
   (core/create (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/create arg nil)
     (core/create (genai-core/client) arg)))
  ([^Client cli config]
   (core/create cli config)))
