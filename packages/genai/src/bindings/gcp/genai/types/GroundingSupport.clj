;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingSupport
  {:doc "Grounding support."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.GroundingSupport"
   :gcp.dev/certification
     {:base-seed 1797534483935
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534483935 :standard 1797534483936 :stress 1797534483937}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:05.053906641Z"}}
  (:require [gcp.genai.types.Segment :as Segment]
            [gcp.global :as global])
  (:import [com.google.genai.types GroundingSupport GroundingSupport$Builder]))

(declare from-edn to-edn)

(defn ^GroundingSupport from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingSupport arg :from-edn)
  (let [builder (GroundingSupport/builder)]
    (when (seq (get arg :confidenceScores))
      (.confidenceScores builder (seq (get arg :confidenceScores))))
    (when (seq (get arg :groundingChunkIndices))
      (.groundingChunkIndices builder (seq (get arg :groundingChunkIndices))))
    (when (seq (get arg :renderedParts))
      (.renderedParts builder (seq (get arg :renderedParts))))
    (when (some? (get arg :segment))
      (.segment builder (Segment/from-edn (get arg :segment))))
    (.build builder)))

(defn to-edn
  [^GroundingSupport arg]
  {:post [(global/strict! :gcp.genai.types/GroundingSupport % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.confidenceScores arg))
        (assoc :confidenceScores
          (when (.isPresent (.confidenceScores arg))
            (seq (.get (.confidenceScores arg)))))
      (.isPresent (.groundingChunkIndices arg))
        (assoc :groundingChunkIndices
          (when (.isPresent (.groundingChunkIndices arg))
            (seq (.get (.groundingChunkIndices arg)))))
      (.isPresent (.renderedParts arg)) (assoc :renderedParts
                                          (when (.isPresent (.renderedParts
                                                              arg))
                                            (seq (.get (.renderedParts arg)))))
      (.isPresent (.segment arg)) (assoc :segment
                                    (when (.isPresent (.segment arg))
                                      (Segment/to-edn (.get (.segment
                                                              arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Grounding support.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingSupport}
   [:confidenceScores
    {:optional true,
     :getter-doc
       "Confidence score of the support references.\n\n<p>Ranges from 0 to 1. 1 is the most confident. This list must have the same size as the\ngrounding_chunk_indices.",
     :setter-doc
       "Setter for confidenceScores.\n\n<p>confidenceScores: Confidence score of the support references.\n\n<p>Ranges from 0 to 1. 1 is the most confident. This list must have the same size as the\ngrounding_chunk_indices."}
    [:sequential {:min 1, :gen/max 2} :f32]]
   [:groundingChunkIndices
    {:optional true,
     :getter-doc
       "A list of indices (into 'grounding_chunk') specifying the citations associated with the claim.\nFor instance [1,3,4] means that grounding_chunk[1], grounding_chunk[3], grounding_chunk[4] are\nthe retrieved content attributed to the claim.",
     :setter-doc
       "Setter for groundingChunkIndices.\n\n<p>groundingChunkIndices: A list of indices (into 'grounding_chunk') specifying the citations\nassociated with the claim. For instance [1,3,4] means that grounding_chunk[1],\ngrounding_chunk[3], grounding_chunk[4] are the retrieved content attributed to the claim."}
    [:sequential {:min 1, :gen/max 2} :i32]]
   [:renderedParts
    {:optional true,
     :getter-doc
       "Indices into the `rendered_parts` field of the `GroundingMetadata` message. These indices\nspecify which rendered parts are associated with this support message.",
     :setter-doc
       "Setter for renderedParts.\n\n<p>renderedParts: Indices into the `rendered_parts` field of the `GroundingMetadata` message.\nThese indices specify which rendered parts are associated with this support message."}
    [:sequential {:min 1, :gen/max 2} :i32]]
   [:segment
    {:optional true,
     :getter-doc "Segment of the content this support belongs to.",
     :setter-doc
       "Setter for segment.\n\n<p>segment: Segment of the content this support belongs to."}
    :gcp.genai.types/Segment]])

(global/include-registry! "gcp.genai.types.GroundingSupport"
                          {:gcp.genai.types/GroundingSupport schema})