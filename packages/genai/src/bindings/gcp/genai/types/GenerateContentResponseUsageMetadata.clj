;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateContentResponseUsageMetadata
  {:doc "Usage metadata about the content generation request and response."
   :file-git-sha "2144df9107b500e6dbd354f04c3bb28ab8ced8df"
   :fqcn "com.google.genai.types.GenerateContentResponseUsageMetadata"
   :gcp.dev/certification
     {:base-seed 1798637220312
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220312 :standard 1798637220313 :stress 1798637220314}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.326265891Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.genai.types.ModalityTokenCount :as ModalityTokenCount]
            [gcp.genai.types.ServiceTier :as ServiceTier]
            [gcp.genai.types.TrafficType :as TrafficType]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateContentResponseUsageMetadata
            GenerateContentResponseUsageMetadata$Builder]))

(declare from-edn to-edn)

(defn ^GenerateContentResponseUsageMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateContentResponseUsageMetadata
                  arg
                  :from-edn)
  (let [builder (GenerateContentResponseUsageMetadata/builder)]
    (when (seq (get arg :cacheTokensDetails))
      (.cacheTokensDetails builder
                           (mapv ModalityTokenCount/from-edn
                             (get arg :cacheTokensDetails))))
    (when (some? (get arg :cachedContentTokenCount))
      (.cachedContentTokenCount builder
                                (int (get arg :cachedContentTokenCount))))
    (when (some? (get arg :candidatesTokenCount))
      (.candidatesTokenCount builder (int (get arg :candidatesTokenCount))))
    (when (seq (get arg :candidatesTokensDetails))
      (.candidatesTokensDetails builder
                                (mapv ModalityTokenCount/from-edn
                                  (get arg :candidatesTokensDetails))))
    (when (some? (get arg :promptTokenCount))
      (.promptTokenCount builder (int (get arg :promptTokenCount))))
    (when (seq (get arg :promptTokensDetails))
      (.promptTokensDetails builder
                            (mapv ModalityTokenCount/from-edn
                              (get arg :promptTokensDetails))))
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
  [^GenerateContentResponseUsageMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.cacheTokensDetails arg))
                  (assoc :cacheTokensDetails
                    (when (.isPresent (.cacheTokensDetails arg))
                      (mapv ModalityTokenCount/to-edn
                        (.get (.cacheTokensDetails arg)))))
                (.isPresent (.cachedContentTokenCount arg))
                  (assoc :cachedContentTokenCount
                    (when (.isPresent (.cachedContentTokenCount arg))
                      (.get (.cachedContentTokenCount arg))))
                (.isPresent (.candidatesTokenCount arg))
                  (assoc :candidatesTokenCount
                    (when (.isPresent (.candidatesTokenCount arg))
                      (.get (.candidatesTokenCount arg))))
                (.isPresent (.candidatesTokensDetails arg))
                  (assoc :candidatesTokensDetails
                    (when (.isPresent (.candidatesTokensDetails arg))
                      (mapv ModalityTokenCount/to-edn
                        (.get (.candidatesTokensDetails arg)))))
                (.isPresent (.initialPromptTokenCount arg))
                  (assoc :initialPromptTokenCount
                    (when (.isPresent (.initialPromptTokenCount arg))
                      (.get (.initialPromptTokenCount arg))))
                (.isPresent (.promptTokenCount arg))
                  (assoc :promptTokenCount
                    (when (.isPresent (.promptTokenCount arg))
                      (.get (.promptTokenCount arg))))
                (.isPresent (.promptTokensDetails arg))
                  (assoc :promptTokensDetails
                    (when (.isPresent (.promptTokensDetails arg))
                      (mapv ModalityTokenCount/to-edn
                        (.get (.promptTokensDetails arg)))))
                (.isPresent (.serviceTier arg))
                  (assoc :serviceTier
                    (when (.isPresent (.serviceTier arg))
                      (ServiceTier/to-edn (.get (.serviceTier arg)))))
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
                (.isPresent (.totalTokenCount arg))
                  (assoc :totalTokenCount
                    (when (.isPresent (.totalTokenCount arg))
                      (.get (.totalTokenCount arg))))
                (.isPresent (.trafficType arg))
                  (assoc :trafficType
                    (when (.isPresent (.trafficType arg))
                      (TrafficType/to-edn (.get (.trafficType arg))))))]
      (global/strict! :gcp.genai.types/GenerateContentResponseUsageMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Usage metadata about the content generation request and response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateContentResponseUsageMetadata}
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
   [:candidatesTokenCount
    {:optional true,
     :getter-doc "The total number of tokens in the generated candidates.",
     :setter-doc
       "Setter for candidatesTokenCount.\n\n<p>candidatesTokenCount: The total number of tokens in the generated candidates."}
    :i32]
   [:candidatesTokensDetails
    {:optional true,
     :getter-doc
       "Output only. A detailed breakdown of the token count for each modality in the generated\ncandidates.",
     :setter-doc
       "Setter for candidatesTokensDetails.\n\n<p>candidatesTokensDetails: Output only. A detailed breakdown of the token count for each\nmodality in the generated candidates."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:initialPromptTokenCount
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the prompt token count from the initial request prior to any continuation hops.\n\n<p>If this response was not produced by multi-hop continuation, or if no explicit initial count\nwas set, this defaults to {@link #promptTokenCount()}."}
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
   [:serviceTier
    {:optional true,
     :getter-doc "Output only. Service tier of the request.",
     :setter-doc
       "Setter for serviceTier.\n\n<p>serviceTier: Output only. Service tier of the request."}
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
     :getter-doc "Output only. The traffic type for this request.",
     :setter-doc
       "Setter for trafficType.\n\n<p>trafficType: Output only. The traffic type for this request."}
    :gcp.genai.types/TrafficType]])

(global/include-registry! "gcp.genai.types.GenerateContentResponseUsageMetadata"
                          {:gcp.genai.types/GenerateContentResponseUsageMetadata
                             schema})