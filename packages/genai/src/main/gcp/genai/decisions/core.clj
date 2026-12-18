(ns gcp.genai.decisions.core
  "Core execution helpers for gcp.genai.decisions (client.decisions)."
  (:require
   [gcp.genai.gaos.models.decisions.CreateDecisionRequest :as CreateDecisionRequest]
   [gcp.genai.gaos.models.decisions.CreateDecisionResponse :as CreateDecisionResponse])
  (:import
   [com.google.genai Client]))

(defn ->op-request
  "Builds an operations CreateDecisionRequest from an EDN decision request and optional opts."
  ^com.google.genai.gaos.models.operations.CreateDecisionRequest
  [request {:keys [api-version]}]
  (let [body    (if (map? request) (CreateDecisionRequest/from-edn request) request)
        builder (.body (com.google.genai.gaos.models.operations.CreateDecisionRequest/builder) body)]
    (when api-version
      (.apiVersion builder ^String api-version))
    (.build builder)))

(defn unwrap-response
  "Unwraps an operations CreateDecisionResponse into EDN."
  [resp]
  (let [opt (.createDecisionResponse resp)]
    (when (.isPresent opt)
      (CreateDecisionResponse/to-edn (.get opt)))))

(defn create
  "Evaluates a batch of structured decision questions against a shared context state."
  ([^Client cli request]
   (create cli request nil))
  ([^Client cli request opts]
   (unwrap-response (.create (.decisions cli) (->op-request request opts)))))
