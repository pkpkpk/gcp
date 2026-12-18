(ns gcp.genai.decisions
  "Idiomatic Clojure facade for Google GenAI Decisions (client.decisions)."
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.decisions.core :as core])
  (:import
   [com.google.genai Client]))

(defn create
  "Evaluates a batch of structured decision questions against a shared context state.

  Arities:
  - [request]: uses default client
  - [cli request] or [request opts]
  - [cli request opts], where opts supports {:api-version ...}"
  ([request]
   (core/create (genai-core/client) request))
  ([cli-or-request request-or-opts]
   (if (instance? Client cli-or-request)
     (core/create cli-or-request request-or-opts)
     (core/create (genai-core/client) cli-or-request request-or-opts)))
  ([^Client cli request opts]
   (core/create cli request opts)))
