;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingSupport
  {:doc "Grounding support."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.GroundingSupport"
   :gcp.dev/certification
     {:base-seed 1798637228482
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228482 :standard 1798637228483 :stress 1798637228484}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.503178208Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.confidenceScores arg))
                  (assoc :confidenceScores
                    (when (.isPresent (.confidenceScores arg))
                      (seq (.get (.confidenceScores arg)))))
                (.isPresent (.groundingChunkIndices arg))
                  (assoc :groundingChunkIndices
                    (when (.isPresent (.groundingChunkIndices arg))
                      (seq (.get (.groundingChunkIndices arg)))))
                (.isPresent (.renderedParts arg))
                  (assoc :renderedParts
                    (when (.isPresent (.renderedParts arg))
                      (seq (.get (.renderedParts arg)))))
                (.isPresent (.segment arg)) (assoc :segment
                                              (when (.isPresent (.segment arg))
                                                (Segment/to-edn
                                                  (.get (.segment arg))))))]
      (global/strict! :gcp.genai.types/GroundingSupport res :to-edn)
      res)))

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