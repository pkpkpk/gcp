(ns gcp.genai.decisions
  "Idiomatic Clojure facade for Google GenAI Decisions (client.decisions)."
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.decisions.core :as core])
  (:import
   [com.google.genai Client]))

(defn ^{:gcp/contract {:returns {:schema :gcp.genai.gaos.models.decisions/CreateDecisionResponse}}}
  create
  "Evaluates a batch of structured decision questions against a shared context state
  (`totalOutputTokens` = 0).

  Arities:
    [request]          — uses default client and default API version
    [cli request]      — explicit `Client`, default API version
    [request opts]     — default client with opts map (e.g. `{:api-version \"v1beta\"}`)
    [cli request opts] — explicit `Client`, request map, and opts map

  Parameters:
    `request` — `:gcp.genai.gaos.models.decisions/CreateDecisionRequest` EDN map:
                - `:model`     — required string INSIDE `request` (use \"gemini-decision-1\" or \"gemini-decision-2\")
                - `:input`     — shared context string
                - `:questions` — map of `{question-key question-map}` where each question requires:
                                 - `:type`         — discriminator string: \"noul\", \"choice\", or \"score\"
                                 - `:instructions` — per-question prompt string (NOT top-level)
                                 - `:criteria`     — map (`:trueDescription`/`:falseDescription` for noul;
                                                     choice map for choice) or vector (for score)
    `opts`    — `{:api-version \"v1beta\"}` (required for `/v1beta/decisions`)

  Pitfalls:
    - Regular chat models (e.g. `gemini-3.5-flash-lite`) return 404 on `/v1beta/decisions`.
      Always use `\"gemini-decision-1\"` or `\"gemini-decision-2\"`.
    - `:model` lives inside `request`, `:instructions` lives inside EACH question map,
      and `:type` is mandatory on every question.
    - Pass `{:api-version \"v1beta\"}` as `opts`.

  Returns: `:gcp.genai.gaos.models.decisions/CreateDecisionResponse` EDN map
           (`:answers {q-key {:type ... :noul/:choice/:score ... :confidence ...}}`, `:usage`).

  Example:
    (gcp.genai.decisions/create
      (gcp.genai/client)
      {:model \"gemini-decision-1\"
       :input \"Deletes the bucket permanently.\"
       :questions {:destructive {:type \"noul\"
                                 :instructions \"Is this operation destructive?\"
                                 :criteria {:trueDescription \"Deletes/destroys state.\"
                                            :falseDescription \"Read-only or non-destructive.\"}}}}
      {:api-version \"v1beta\"})"
  ([request]
   (core/create (genai-core/client) request))
  ([cli-or-request request-or-opts]
   (if (instance? Client cli-or-request)
     (core/create cli-or-request request-or-opts)
     (core/create (genai-core/client) cli-or-request request-or-opts)))
  ([^Client cli request opts]
   (core/create cli request opts)))
