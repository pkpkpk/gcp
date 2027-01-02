;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UsageMetadata
  {:doc "Usage metadata about response(s)."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.UsageMetadata"
   :gcp.dev/certification
     {:base-seed 1798842849377
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842849377 :standard 1798842849378 :stress 1798842849379}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:09.391927294Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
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
                (.isPresent (.promptTokenCount arg))
                  (assoc :promptTokenCount
                    (when (.isPresent (.promptTokenCount arg))
                      (.get (.promptTokenCount arg))))
                (.isPresent (.promptTokensDetails arg))
                  (assoc :promptTokensDetails
                    (when (.isPresent (.promptTokensDetails arg))
                      (mapv ModalityTokenCount/to-edn
                        (.get (.promptTokensDetails arg)))))
                (.isPresent (.responseTokenCount arg))
                  (assoc :responseTokenCount
                    (when (.isPresent (.responseTokenCount arg))
                      (.get (.responseTokenCount arg))))
                (.isPresent (.responseTokensDetails arg))
                  (assoc :responseTokensDetails
                    (when (.isPresent (.responseTokensDetails arg))
                      (mapv ModalityTokenCount/to-edn
                        (.get (.responseTokensDetails arg)))))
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
      (global/strict! :gcp.genai.types/UsageMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Usage metadata about response(s).",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UsageMetadata}
   [:cacheTokensDetails
    {:optional true,
     :doc
       "Setter for cacheTokensDetails.\n\ncacheTokensDetails: Output only. A detailed breakdown of the token count for each modality\nin the cached content."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:cachedContentTokenCount
    {:optional true,
     :doc
       "Setter for cachedContentTokenCount.\n\ncachedContentTokenCount: Output only. The number of tokens in the cached content that was\nused for this request."}
    :i32]
   [:promptTokenCount
    {:optional true,
     :doc
       "Setter for promptTokenCount.\n\npromptTokenCount: The total number of tokens in the prompt. This includes any text,\nimages, or other media provided in the request. When `cached_content` is set, this also\nincludes the number of tokens in the cached content."}
    :i32]
   [:promptTokensDetails
    {:optional true,
     :doc
       "Setter for promptTokensDetails.\n\npromptTokensDetails: Output only. A detailed breakdown of the token count for each\nmodality in the prompt."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:responseTokenCount
    {:optional true,
     :doc
       "Setter for responseTokenCount.\n\nresponseTokenCount: Total number of tokens across all the generated response candidates."}
    :i32]
   [:responseTokensDetails
    {:optional true,
     :doc
       "Setter for responseTokensDetails.\n\nresponseTokensDetails: List of modalities that were returned in the response."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:serviceTier
    {:optional true,
     :doc
       "Setter for serviceTier.\n\nserviceTier: Output only. Service tier of the request. This field is not supported in\nGemini platform."}
    :gcp.genai.types/ServiceTier]
   [:thoughtsTokenCount
    {:optional true,
     :doc
       "Setter for thoughtsTokenCount.\n\nthoughtsTokenCount: Output only. The number of tokens that were part of the model's\ngenerated \"thoughts\" output, if applicable."}
    :i32]
   [:toolUsePromptTokenCount
    {:optional true,
     :doc
       "Setter for toolUsePromptTokenCount.\n\ntoolUsePromptTokenCount: Output only. The number of tokens in the results from tool\nexecutions, which are provided back to the model as input, if applicable."}
    :i32]
   [:toolUsePromptTokensDetails
    {:optional true,
     :doc
       "Setter for toolUsePromptTokensDetails.\n\ntoolUsePromptTokensDetails: Output only. A detailed breakdown by modality of the token\ncounts from the results of tool executions, which are provided back to the model as input."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:totalTokenCount
    {:optional true,
     :doc
       "Setter for totalTokenCount.\n\ntotalTokenCount: The total number of tokens for the entire request. This is the sum of\n`prompt_token_count`, `candidates_token_count`, `tool_use_prompt_token_count`, and\n`thoughts_token_count`."}
    :i32]
   [:trafficType
    {:optional true,
     :doc
       "Setter for trafficType.\n\ntrafficType: Output only. The traffic type for this request. This field is not supported\nin Gemini API."}
    :gcp.genai.types/TrafficType]])

(global/include-registry! "gcp.genai.types.UsageMetadata"
                          {:gcp.genai.types/UsageMetadata schema})