;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UsageMetadata
  {:doc "Usage metadata about response(s)."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.UsageMetadata"
   :gcp.dev/certification
     {:base-seed 1797599958782
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599958782 :standard 1797599958783 :stress 1797599958784}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:19.737174418Z"}}
  (:require [gcp.genai.types.ModalityTokenCount :as ModalityTokenCount]
            [gcp.genai.types.ServiceTier :as ServiceTier]
            [gcp.genai.types.TrafficType :as TrafficType]
            [gcp.global :as global])
  (:import [com.google.genai.types UsageMetadata UsageMetadata$Builder]))

(declare from-edn to-edn)

(defn ^UsageMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/UsageMetadata arg :from-edn)
  (let [builder (UsageMetadata/builder)]
    (when (seq (get arg :cacheTokensDetails))
      (.cacheTokensDetails builder
                           (mapv ModalityTokenCount/from-edn
                             (get arg :cacheTokensDetails))))
    (when (some? (get arg :cachedContentTokenCount))
      (.cachedContentTokenCount builder
                                (int (get arg :cachedContentTokenCount))))
    (when (some? (get arg :promptTokenCount))
      (.promptTokenCount builder (int (get arg :promptTokenCount))))
    (when (seq (get arg :promptTokensDetails))
      (.promptTokensDetails builder
                            (mapv ModalityTokenCount/from-edn
                              (get arg :promptTokensDetails))))
    (when (some? (get arg :responseTokenCount))
      (.responseTokenCount builder (int (get arg :responseTokenCount))))
    (when (seq (get arg :responseTokensDetails))
      (.responseTokensDetails builder
                              (mapv ModalityTokenCount/from-edn
                                (get arg :responseTokensDetails))))
    (when (some? (get arg :serviceTier))
      (.serviceTier builder (ServiceTier/from-edn (get arg :serviceTier))))
    (when (some? (get arg :thoughtsTokenCount))
      (.thoughtsTokenCount builder (int (get arg :thoughtsTokenCount))))
    (when (some? (get arg :toolUsePromptTokenCount))
      (.toolUsePromptTokenCount builder
                                (int (get arg :toolUsePromptTokenCount))))
    (when (seq (get arg :toolUsePromptTokensDetails))
      (.toolUsePromptTokensDetails builder
                                   (mapv ModalityTokenCount/from-edn
                                     (get arg :toolUsePromptTokensDetails))))
    (when (some? (get arg :totalTokenCount))
      (.totalTokenCount builder (int (get arg :totalTokenCount))))
    (when (some? (get arg :trafficType))
      (.trafficType builder (TrafficType/from-edn (get arg :trafficType))))
    (.build builder)))

(defn to-edn
  [^UsageMetadata arg]
  {:post [(global/strict! :gcp.genai.types/UsageMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.cacheTokensDetails arg))
        (assoc :cacheTokensDetails
          (when (.isPresent (.cacheTokensDetails arg))
            (mapv ModalityTokenCount/to-edn (.get (.cacheTokensDetails arg)))))
      (.isPresent (.cachedContentTokenCount arg))
        (assoc :cachedContentTokenCount
          (when (.isPresent (.cachedContentTokenCount arg))
            (.get (.cachedContentTokenCount arg))))
      (.isPresent (.promptTokenCount arg)) (assoc :promptTokenCount
                                             (when (.isPresent
                                                     (.promptTokenCount arg))
                                               (.get (.promptTokenCount arg))))
      (.isPresent (.promptTokensDetails arg))
        (assoc :promptTokensDetails
          (when (.isPresent (.promptTokensDetails arg))
            (mapv ModalityTokenCount/to-edn (.get (.promptTokensDetails arg)))))
      (.isPresent (.responseTokenCount arg))
        (assoc :responseTokenCount
          (when (.isPresent (.responseTokenCount arg))
            (.get (.responseTokenCount arg))))
      (.isPresent (.responseTokensDetails arg))
        (assoc :responseTokensDetails
          (when (.isPresent (.responseTokensDetails arg))
            (mapv ModalityTokenCount/to-edn
              (.get (.responseTokensDetails arg)))))
      (.isPresent (.serviceTier arg)) (assoc :serviceTier
                                        (when (.isPresent (.serviceTier arg))
                                          (ServiceTier/to-edn
                                            (.get (.serviceTier arg)))))
      (.isPresent (.thoughtsTokenCount arg))
        (assoc :thoughtsTokenCount
          (when (.isPresent (.thoughtsTokenCount arg))
            (.get (.thoughtsTokenCount arg))))
      (.isPresent (.toolUsePromptTokenCount arg))
        (assoc :toolUsePromptTokenCount
          (when (.isPresent (.toolUsePromptTokenCount arg))
            (.get (.toolUsePromptTokenCount arg))))
      (.isPresent (.toolUsePromptTokensDetails arg))
        (assoc :toolUsePromptTokensDetails
          (when (.isPresent (.toolUsePromptTokensDetails arg))
            (mapv ModalityTokenCount/to-edn
              (.get (.toolUsePromptTokensDetails arg)))))
      (.isPresent (.totalTokenCount arg)) (assoc :totalTokenCount
                                            (when (.isPresent (.totalTokenCount
                                                                arg))
                                              (.get (.totalTokenCount arg))))
      (.isPresent (.trafficType arg)) (assoc :trafficType
                                        (when (.isPresent (.trafficType arg))
                                          (TrafficType/to-edn
                                            (.get (.trafficType arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Usage metadata about response(s).",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UsageMetadata}
   [:cacheTokensDetails
    {:optional true,
     :getter-doc
       "Output only. A detailed breakdown of the token count for each modality in the cached content.",
     :setter-doc
       "Setter for cacheTokensDetails.\n\n<p>cacheTokensDetails: Output only. A detailed breakdown of the token count for each modality\nin the cached content."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:cachedContentTokenCount
    {:optional true,
     :getter-doc
       "Output only. The number of tokens in the cached content that was used for this request.",
     :setter-doc
       "Setter for cachedContentTokenCount.\n\n<p>cachedContentTokenCount: Output only. The number of tokens in the cached content that was\nused for this request."}
    :i32]
   [:promptTokenCount
    {:optional true,
     :getter-doc
       "The total number of tokens in the prompt. This includes any text, images, or other media\nprovided in the request. When `cached_content` is set, this also includes the number of tokens\nin the cached content.",
     :setter-doc
       "Setter for promptTokenCount.\n\n<p>promptTokenCount: The total number of tokens in the prompt. This includes any text,\nimages, or other media provided in the request. When `cached_content` is set, this also\nincludes the number of tokens in the cached content."}
    :i32]
   [:promptTokensDetails
    {:optional true,
     :getter-doc
       "Output only. A detailed breakdown of the token count for each modality in the prompt.",
     :setter-doc
       "Setter for promptTokensDetails.\n\n<p>promptTokensDetails: Output only. A detailed breakdown of the token count for each\nmodality in the prompt."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:responseTokenCount
    {:optional true,
     :getter-doc
       "Total number of tokens across all the generated response candidates.",
     :setter-doc
       "Setter for responseTokenCount.\n\n<p>responseTokenCount: Total number of tokens across all the generated response candidates."}
    :i32]
   [:responseTokensDetails
    {:optional true,
     :getter-doc "List of modalities that were returned in the response.",
     :setter-doc
       "Setter for responseTokensDetails.\n\n<p>responseTokensDetails: List of modalities that were returned in the response."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:serviceTier
    {:optional true,
     :getter-doc
       "Output only. Service tier of the request. This field is not supported in Gemini platform.",
     :setter-doc
       "Setter for serviceTier.\n\n<p>serviceTier: Output only. Service tier of the request. This field is not supported in\nGemini platform."}
    :gcp.genai.types/ServiceTier]
   [:thoughtsTokenCount
    {:optional true,
     :getter-doc
       "Output only. The number of tokens that were part of the model's generated \"thoughts\" output, if\napplicable.",
     :setter-doc
       "Setter for thoughtsTokenCount.\n\n<p>thoughtsTokenCount: Output only. The number of tokens that were part of the model's\ngenerated \"thoughts\" output, if applicable."}
    :i32]
   [:toolUsePromptTokenCount
    {:optional true,
     :getter-doc
       "Output only. The number of tokens in the results from tool executions, which are provided back\nto the model as input, if applicable.",
     :setter-doc
       "Setter for toolUsePromptTokenCount.\n\n<p>toolUsePromptTokenCount: Output only. The number of tokens in the results from tool\nexecutions, which are provided back to the model as input, if applicable."}
    :i32]
   [:toolUsePromptTokensDetails
    {:optional true,
     :getter-doc
       "Output only. A detailed breakdown by modality of the token counts from the results of tool\nexecutions, which are provided back to the model as input.",
     :setter-doc
       "Setter for toolUsePromptTokensDetails.\n\n<p>toolUsePromptTokensDetails: Output only. A detailed breakdown by modality of the token\ncounts from the results of tool executions, which are provided back to the model as input."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:totalTokenCount
    {:optional true,
     :getter-doc
       "The total number of tokens for the entire request. This is the sum of `prompt_token_count`,\n`candidates_token_count`, `tool_use_prompt_token_count`, and `thoughts_token_count`.",
     :setter-doc
       "Setter for totalTokenCount.\n\n<p>totalTokenCount: The total number of tokens for the entire request. This is the sum of\n`prompt_token_count`, `candidates_token_count`, `tool_use_prompt_token_count`, and\n`thoughts_token_count`."}
    :i32]
   [:trafficType
    {:optional true,
     :getter-doc
       "Output only. The traffic type for this request. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for trafficType.\n\n<p>trafficType: Output only. The traffic type for this request. This field is not supported\nin Gemini API."}
    :gcp.genai.types/TrafficType]])

(global/include-registry! "gcp.genai.types.UsageMetadata"
                          {:gcp.genai.types/UsageMetadata schema})