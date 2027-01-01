;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateContentResponse
  {:doc "Response message for PredictionService.GenerateContent."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GenerateContentResponse"
   :gcp.dev/certification
     {:base-seed 1798637231428
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637231428 :standard 1798637231429 :stress 1798637231430}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:12.226068545Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let mapv not= seq
                   some->> some? when])
  (:require [gcp.genai.types.Candidate :as Candidate]
            [gcp.genai.types.Content :as Content]
            [gcp.genai.types.FinishReason :as FinishReason]
            [gcp.genai.types.FunctionCall :as FunctionCall]
            [gcp.genai.types.GenerateContentResponsePromptFeedback :as
             GenerateContentResponsePromptFeedback]
            [gcp.genai.types.GenerateContentResponseUsageMetadata :as
             GenerateContentResponseUsageMetadata]
            [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.genai.types.ModelStatus :as ModelStatus]
            [gcp.genai.types.Part :as Part]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateContentResponse
            GenerateContentResponse$Builder]))

(declare from-edn to-edn)

(defn ^GenerateContentResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateContentResponse arg :from-edn)
  (let [builder (GenerateContentResponse/builder)]
    (when (seq (get arg :automaticFunctionCallingHistory))
      (.automaticFunctionCallingHistory
        builder
        (mapv Content/from-edn (get arg :automaticFunctionCallingHistory))))
    (when (seq (get arg :candidates))
      (.candidates builder (mapv Candidate/from-edn (get arg :candidates))))
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
    (when (some? (get arg :modelStatus))
      (.modelStatus builder (ModelStatus/from-edn (get arg :modelStatus))))
    (when (some? (get arg :modelVersion))
      (.modelVersion builder (get arg :modelVersion)))
    (when (some? (get arg :promptFeedback))
      (.promptFeedback builder
                       (GenerateContentResponsePromptFeedback/from-edn
                         (get arg :promptFeedback))))
    (when (some? (get arg :responseId))
      (.responseId builder (get arg :responseId)))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (when (some? (get arg :usageMetadata))
      (.usageMetadata builder
                      (GenerateContentResponseUsageMetadata/from-edn
                        (get arg :usageMetadata))))
    (.build builder)))

(defn to-edn
  [^GenerateContentResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.automaticFunctionCallingHistory arg))
                  (assoc :automaticFunctionCallingHistory
                    (when (.isPresent (.automaticFunctionCallingHistory arg))
                      (mapv Content/to-edn
                        (.get (.automaticFunctionCallingHistory arg)))))
                (.isPresent (.candidates arg))
                  (assoc :candidates
                    (when (.isPresent (.candidates arg))
                      (mapv Candidate/to-edn (.get (.candidates arg)))))
                (some->> (.codeExecutionResult arg)
                         (not= ""))
                  (assoc :codeExecutionResult (.codeExecutionResult arg))
                (.isPresent (.createTime arg)) (assoc :createTime
                                                 (when (.isPresent (.createTime
                                                                     arg))
                                                   (.get (.createTime arg))))
                (some->> (.executableCode arg)
                         (not= ""))
                  (assoc :executableCode (.executableCode arg))
                (seq (.functionCalls arg)) (assoc :functionCalls
                                             (mapv FunctionCall/to-edn
                                               (.functionCalls arg)))
                (.isPresent (.initialPromptTokenCount arg))
                  (assoc :initialPromptTokenCount
                    (when (.isPresent (.initialPromptTokenCount arg))
                      (.get (.initialPromptTokenCount arg))))
                (.finishReason arg) (assoc :logger
                                      (FinishReason/to-edn (.finishReason arg)))
                (.isPresent (.modelStatus arg))
                  (assoc :modelStatus
                    (when (.isPresent (.modelStatus arg))
                      (ModelStatus/to-edn (.get (.modelStatus arg)))))
                (.isPresent (.modelVersion arg))
                  (assoc :modelVersion
                    (when (.isPresent (.modelVersion arg))
                      (.get (.modelVersion arg))))
                (seq (.parts arg)) (assoc :parts
                                     (mapv Part/to-edn (.parts arg)))
                (.isPresent (.promptFeedback arg))
                  (assoc :promptFeedback
                    (when (.isPresent (.promptFeedback arg))
                      (GenerateContentResponsePromptFeedback/to-edn
                        (.get (.promptFeedback arg)))))
                (.isPresent (.responseId arg)) (assoc :responseId
                                                 (when (.isPresent (.responseId
                                                                     arg))
                                                   (.get (.responseId arg))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg)))))
                (some->> (.text arg)
                         (not= ""))
                  (assoc :text (.text arg))
                (.isPresent (.usageMetadata arg))
                  (assoc :usageMetadata
                    (when (.isPresent (.usageMetadata arg))
                      (GenerateContentResponseUsageMetadata/to-edn
                        (.get (.usageMetadata arg))))))]
      (global/strict! :gcp.genai.types/GenerateContentResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response message for PredictionService.GenerateContent.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateContentResponse}
   [:automaticFunctionCallingHistory
    {:optional true,
     :getter-doc "The history of automatic function calling.",
     :setter-doc
       "Setter for automaticFunctionCallingHistory.\n\n<p>automaticFunctionCallingHistory: The history of automatic function calling."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Content]]
   [:candidates
    {:optional true,
     :getter-doc "Response variations returned by the model.",
     :setter-doc
       "Setter for candidates.\n\n<p>candidates: Response variations returned by the model."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Candidate]]
   [:codeExecutionResult
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the code execution result in the response.\n\n<p>Returns null if there is no candidate, no content in the first candidate, or no parts in the\ncontent, or no code execution result in the parts."}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :getter-doc
       "Output only. Timestamp when the request is made to the server. This field is not supported in\nGemini API.",
     :setter-doc
       "Setter for createTime.\n\n<p>createTime: Output only. Timestamp when the request is made to the server. This field is\nnot supported in Gemini API."}
    :inst]
   [:executableCode
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the executable code in the response.\n\n<p>Returns null if there is no candidate, no content in the first candidate, or no parts in the\ncontent, or no executable code in the parts."}
    [:string {:min 1, :gen/max 1}]]
   [:functionCalls
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the list of function calls in the response.\n\n<p>Returns null if there is no candidate, no content in the first candidate, or no parts in the\ncontent."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/FunctionCall]]
   [:initialPromptTokenCount
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the prompt token count from the initial request prior to any continuation hops."}
    :i32]
   [:logger
    {:optional true,
     :read-only? true,
     :getter-doc "Gets the finish reason in a GenerateContentResponse."}
    :gcp.genai.types/FinishReason]
   [:modelStatus
    {:optional true,
     :getter-doc
       "Output only. The current model status of this model. This field is not supported in Gemini\nplatform.",
     :setter-doc
       "Setter for modelStatus.\n\n<p>modelStatus: Output only. The current model status of this model. This field is not\nsupported in Gemini platform."}
    :gcp.genai.types/ModelStatus]
   [:modelVersion
    {:optional true,
     :getter-doc
       "Output only. The model version used to generate the response.",
     :setter-doc
       "Setter for modelVersion.\n\n<p>modelVersion: Output only. The model version used to generate the response."}
    [:string {:min 1, :gen/max 1}]]
   [:parts
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the list of parts in the first candidate of the response.\n\n<p>Returns null if there is no candidate or no content in the first candidate"}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Part]]
   [:promptFeedback
    {:optional true,
     :getter-doc
       "Output only. Content filter results for a prompt sent in the request. Note: Sent only in the\nfirst stream chunk. Only happens when no candidates were generated due to content violations.",
     :setter-doc
       "Setter for promptFeedback.\n\n<p>promptFeedback: Output only. Content filter results for a prompt sent in the request.\nNote: Sent only in the first stream chunk. Only happens when no candidates were generated due\nto content violations."}
    :gcp.genai.types/GenerateContentResponsePromptFeedback]
   [:responseId
    {:optional true,
     :getter-doc
       "Output only. response_id is used to identify each response. It is the encoding of the event_id.",
     :setter-doc
       "Setter for responseId.\n\n<p>responseId: Output only. response_id is used to identify each response. It is the encoding\nof the event_id."}
    [:string {:min 1, :gen/max 1}]]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]
   [:text
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the concatenation of all text parts in the first candidate of the response.\n\n<p>Returns null if there is no candidate, no content in the first candidate, or no parts in the\ncontent."}
    [:string {:min 1, :gen/max 1}]]
   [:usageMetadata
    {:optional true,
     :getter-doc "Usage metadata about the response(s).",
     :setter-doc
       "Setter for usageMetadata.\n\n<p>usageMetadata: Usage metadata about the response(s)."}
    :gcp.genai.types/GenerateContentResponseUsageMetadata]])

(global/include-registry! "gcp.genai.types.GenerateContentResponse"
                          {:gcp.genai.types/GenerateContentResponse schema})