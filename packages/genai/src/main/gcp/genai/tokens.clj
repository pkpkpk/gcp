(ns gcp.genai.tokens
  "Idiomatic Clojure facade for Google GenAI AuthTokens (client.authTokens)."
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.tokens.core :as core])
  (:import
   [com.google.genai Client]))

(defn create
  "Creates an ephemeral authentication token (for short-lived client/Live API sessions).

  Arities:
    []
    [config]
    [cli]
    [cli config]

  Parameters:
    `config` — optional `:gcp.genai.types/CreateAuthTokenConfig` EDN map
               (`:uses`, `:expireTime`, `:newSessionExpireTime`, `:liveConnectConstraints`)

  Returns: `:gcp.genai.types/AuthToken` EDN map (`:name`)."
  ([]
   (core/create (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/create arg nil)
     (core/create (genai-core/client) arg)))
  ([^Client cli config]
   (core/create cli config)))
