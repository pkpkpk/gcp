;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.Usage
  {:doc "Usage\n\n<p>Statistics on the interaction request's token usage."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.Usage"
   :gcp.dev/certification
     {:base-seed 1798637229597
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229597 :standard 1798637229598 :stress 1798637229599}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.611033648Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.genai.gaos.models.interactions.GroundingToolCount :as
             GroundingToolCount]
            [gcp.genai.gaos.models.interactions.ModalityTokens :as
             ModalityTokens]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions Usage Usage$Builder]))

(declare from-edn to-edn)

(defn ^Usage from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/Usage arg :from-edn)
  (let [builder (Usage/builder)]
    (when (seq (get arg :cachedTokensByModality))
      (.cachedTokensByModality builder
                               (mapv ModalityTokens/from-edn
                                 (get arg :cachedTokensByModality))))
    (when (seq (get arg :groundingToolCount))
      (.groundingToolCount builder
                           (mapv GroundingToolCount/from-edn
                             (get arg :groundingToolCount))))
    (when (some? (get arg :initialInputTokens))
      (.initialInputTokens builder (int (get arg :initialInputTokens))))
    (when (seq (get arg :inputTokensByModality))
      (.inputTokensByModality builder
                              (mapv ModalityTokens/from-edn
                                (get arg :inputTokensByModality))))
    (when (seq (get arg :outputTokensByModality))
      (.outputTokensByModality builder
                               (mapv ModalityTokens/from-edn
                                 (get arg :outputTokensByModality))))
    (when (seq (get arg :toolUseTokensByModality))
      (.toolUseTokensByModality builder
                                (mapv ModalityTokens/from-edn
                                  (get arg :toolUseTokensByModality))))
    (when (some? (get arg :totalCachedTokens))
      (.totalCachedTokens builder (int (get arg :totalCachedTokens))))
    (when (some? (get arg :totalInputTokens))
      (.totalInputTokens builder (int (get arg :totalInputTokens))))
    (when (some? (get arg :totalOutputTokens))
      (.totalOutputTokens builder (int (get arg :totalOutputTokens))))
    (when (some? (get arg :totalThoughtTokens))
      (.totalThoughtTokens builder (int (get arg :totalThoughtTokens))))
    (when (some? (get arg :totalTokens))
      (.totalTokens builder (int (get arg :totalTokens))))
    (when (some? (get arg :totalToolUseTokens))
      (.totalToolUseTokens builder (int (get arg :totalToolUseTokens))))
    (.build builder)))

(defn to-edn
  [^Usage arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.cachedTokensByModality arg))
                  (assoc :cachedTokensByModality
                    (when (.isPresent (.cachedTokensByModality arg))
                      (mapv ModalityTokens/to-edn
                        (.get (.cachedTokensByModality arg)))))
                (.isPresent (.groundingToolCount arg))
                  (assoc :groundingToolCount
                    (when (.isPresent (.groundingToolCount arg))
                      (mapv GroundingToolCount/to-edn
                        (.get (.groundingToolCount arg)))))
                (.isPresent (.initialInputTokens arg))
                  (assoc :initialInputTokens
                    (when (.isPresent (.initialInputTokens arg))
                      (.get (.initialInputTokens arg))))
                (.isPresent (.inputTokensByModality arg))
                  (assoc :inputTokensByModality
                    (when (.isPresent (.inputTokensByModality arg))
                      (mapv ModalityTokens/to-edn
                        (.get (.inputTokensByModality arg)))))
                (.isPresent (.outputTokensByModality arg))
                  (assoc :outputTokensByModality
                    (when (.isPresent (.outputTokensByModality arg))
                      (mapv ModalityTokens/to-edn
                        (.get (.outputTokensByModality arg)))))
                (.isPresent (.toolUseTokensByModality arg))
                  (assoc :toolUseTokensByModality
                    (when (.isPresent (.toolUseTokensByModality arg))
                      (mapv ModalityTokens/to-edn
                        (.get (.toolUseTokensByModality arg)))))
                (.isPresent (.totalCachedTokens arg))
                  (assoc :totalCachedTokens
                    (when (.isPresent (.totalCachedTokens arg))
                      (.get (.totalCachedTokens arg))))
                (.isPresent (.totalInputTokens arg))
                  (assoc :totalInputTokens
                    (when (.isPresent (.totalInputTokens arg))
                      (.get (.totalInputTokens arg))))
                (.isPresent (.totalOutputTokens arg))
                  (assoc :totalOutputTokens
                    (when (.isPresent (.totalOutputTokens arg))
                      (.get (.totalOutputTokens arg))))
                (.isPresent (.totalThoughtTokens arg))
                  (assoc :totalThoughtTokens
                    (when (.isPresent (.totalThoughtTokens arg))
                      (.get (.totalThoughtTokens arg))))
                (.isPresent (.totalTokens arg)) (assoc :totalTokens
                                                  (when (.isPresent
                                                          (.totalTokens arg))
                                                    (.get (.totalTokens arg))))
                (.isPresent (.totalToolUseTokens arg))
                  (assoc :totalToolUseTokens
                    (when (.isPresent (.totalToolUseTokens arg))
                      (.get (.totalToolUseTokens arg)))))]
      (global/strict! :gcp.genai.gaos.models.interactions/Usage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Usage\n\n<p>Statistics on the interaction request's token usage.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/Usage}
   [:cachedTokensByModality
    {:optional true,
     :getter-doc "A breakdown of cached token usage by modality.",
     :setter-doc "A breakdown of cached token usage by modality."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/ModalityTokens]]
   [:groundingToolCount
    {:optional true,
     :getter-doc "Grounding tool count.",
     :setter-doc "Grounding tool count."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/GroundingToolCount]]
   [:initialInputTokens
    {:optional true,
     :getter-doc
       "Number of input tokens used in the first turn of this interaction.",
     :setter-doc
       "Number of input tokens used in the first turn of this interaction."}
    :i32]
   [:inputTokensByModality
    {:optional true,
     :getter-doc "A breakdown of input token usage by modality.",
     :setter-doc "A breakdown of input token usage by modality."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/ModalityTokens]]
   [:outputTokensByModality
    {:optional true,
     :getter-doc "A breakdown of output token usage by modality.",
     :setter-doc "A breakdown of output token usage by modality."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/ModalityTokens]]
   [:toolUseTokensByModality
    {:optional true,
     :getter-doc "A breakdown of tool-use token usage by modality.",
     :setter-doc "A breakdown of tool-use token usage by modality."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/ModalityTokens]]
   [:totalCachedTokens
    {:optional true,
     :getter-doc
       "Number of tokens in the cached part of the prompt (the cached content).",
     :setter-doc
       "Number of tokens in the cached part of the prompt (the cached content)."}
    :i32]
   [:totalInputTokens
    {:optional true,
     :getter-doc "Number of tokens in the prompt (context).",
     :setter-doc "Number of tokens in the prompt (context)."} :i32]
   [:totalOutputTokens
    {:optional true,
     :getter-doc "Total number of tokens across all the generated responses.",
     :setter-doc "Total number of tokens across all the generated responses."}
    :i32]
   [:totalThoughtTokens
    {:optional true,
     :getter-doc "Number of tokens of thoughts for thinking models.",
     :setter-doc "Number of tokens of thoughts for thinking models."} :i32]
   [:totalTokens
    {:optional true,
     :getter-doc
       "Total token count for the interaction request (prompt + responses + other\ninternal tokens).",
     :setter-doc
       "Total token count for the interaction request (prompt + responses + other\ninternal tokens)."}
    :i32]
   [:totalToolUseTokens
    {:optional true,
     :getter-doc "Number of tokens present in tool-use prompt(s).",
     :setter-doc "Number of tokens present in tool-use prompt(s)."} :i32]])

(global/include-registry! "gcp.genai.gaos.models.interactions.Usage"
                          {:gcp.genai.gaos.models.interactions/Usage schema})