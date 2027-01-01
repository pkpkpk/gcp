;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexRagStore
  {:doc
     "Retrieve from Vertex RAG Store for grounding. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VertexRagStore"
   :gcp.dev/certification
     {:base-seed 1798637220079
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220079 :standard 1798637220080 :stress 1798637220081}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.106513068Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get int let mapv seq some?
                   when])
  (:require [gcp.genai.types.RagRetrievalConfig :as RagRetrievalConfig]
            [gcp.genai.types.VertexRagStoreRagResource :as
             VertexRagStoreRagResource]
            [gcp.global :as global])
  (:import [com.google.genai.types VertexRagStore VertexRagStore$Builder]))

(declare from-edn to-edn)

(defn ^VertexRagStore from-edn
  [arg]
  (global/strict! :gcp.genai.types/VertexRagStore arg :from-edn)
  (let [builder (VertexRagStore/builder)]
    (when (seq (get arg :ragCorpora))
      (.ragCorpora builder (seq (get arg :ragCorpora))))
    (when (seq (get arg :ragResources))
      (.ragResources builder
                     (mapv VertexRagStoreRagResource/from-edn
                       (get arg :ragResources))))
    (when (some? (get arg :ragRetrievalConfig))
      (.ragRetrievalConfig builder
                           (RagRetrievalConfig/from-edn
                             (get arg :ragRetrievalConfig))))
    (when (some? (get arg :similarityTopK))
      (.similarityTopK builder (int (get arg :similarityTopK))))
    (when (some? (get arg :storeContext))
      (.storeContext builder (get arg :storeContext)))
    (when (some? (get arg :vectorDistanceThreshold))
      (.vectorDistanceThreshold builder
                                (double (get arg :vectorDistanceThreshold))))
    (.build builder)))

(defn to-edn
  [^VertexRagStore arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.ragCorpora arg))
                  (assoc :ragCorpora
                    (when (.isPresent (.ragCorpora arg))
                      (seq (.get (.ragCorpora arg)))))
                (.isPresent (.ragResources arg))
                  (assoc :ragResources
                    (when (.isPresent (.ragResources arg))
                      (mapv VertexRagStoreRagResource/to-edn
                        (.get (.ragResources arg)))))
                (.isPresent (.ragRetrievalConfig arg))
                  (assoc :ragRetrievalConfig
                    (when (.isPresent (.ragRetrievalConfig arg))
                      (RagRetrievalConfig/to-edn (.get (.ragRetrievalConfig
                                                         arg)))))
                (.isPresent (.similarityTopK arg))
                  (assoc :similarityTopK
                    (when (.isPresent (.similarityTopK arg))
                      (.get (.similarityTopK arg))))
                (.isPresent (.storeContext arg))
                  (assoc :storeContext
                    (when (.isPresent (.storeContext arg))
                      (.get (.storeContext arg))))
                (.isPresent (.vectorDistanceThreshold arg))
                  (assoc :vectorDistanceThreshold
                    (when (.isPresent (.vectorDistanceThreshold arg))
                      (.get (.vectorDistanceThreshold arg)))))]
      (global/strict! :gcp.genai.types/VertexRagStore res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Retrieve from Vertex RAG Store for grounding. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VertexRagStore}
   [:ragCorpora
    {:optional true,
     :getter-doc "Optional. Deprecated. Please use rag_resources instead.",
     :setter-doc
       "Setter for ragCorpora.\n\n<p>ragCorpora: Optional. Deprecated. Please use rag_resources instead."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:ragResources
    {:optional true,
     :getter-doc
       "Optional. The representation of the rag source. It can be used to specify corpus only or\nragfiles. Currently only support one corpus or multiple files from one corpus. In the future we\nmay open up multiple corpora support.",
     :setter-doc
       "Setter for ragResources.\n\n<p>ragResources: Optional. The representation of the rag source. It can be used to specify\ncorpus only or ragfiles. Currently only support one corpus or multiple files from one corpus.\nIn the future we may open up multiple corpora support."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/VertexRagStoreRagResource]]
   [:ragRetrievalConfig
    {:optional true,
     :getter-doc "Optional. The retrieval config for the Rag query.",
     :setter-doc
       "Setter for ragRetrievalConfig.\n\n<p>ragRetrievalConfig: Optional. The retrieval config for the Rag query."}
    :gcp.genai.types/RagRetrievalConfig]
   [:similarityTopK
    {:optional true,
     :getter-doc
       "Optional. Number of top k results to return from the selected corpora.",
     :setter-doc
       "Setter for similarityTopK.\n\n<p>similarityTopK: Optional. Number of top k results to return from the selected corpora."}
    :i32]
   [:storeContext
    {:optional true,
     :getter-doc
       "Optional. Currently only supported for Gemini Multimodal Live API. In Gemini Multimodal Live\nAPI, if `store_context` bool is specified, Gemini will leverage it to automatically memorize\nthe interactions between the client and Gemini, and retrieve context when needed to augment the\nresponse generation for users' ongoing and future interactions.",
     :setter-doc
       "Setter for storeContext.\n\n<p>storeContext: Optional. Currently only supported for Gemini Multimodal Live API. In Gemini\nMultimodal Live API, if `store_context` bool is specified, Gemini will leverage it to\nautomatically memorize the interactions between the client and Gemini, and retrieve context\nwhen needed to augment the response generation for users' ongoing and future interactions."}
    :boolean]
   [:vectorDistanceThreshold
    {:optional true,
     :getter-doc
       "Optional. Only return results with vector distance smaller than the threshold.",
     :setter-doc
       "Setter for vectorDistanceThreshold.\n\n<p>vectorDistanceThreshold: Optional. Only return results with vector distance smaller than\nthe threshold."}
    :f64]])

(global/include-registry! "gcp.genai.types.VertexRagStore"
                          {:gcp.genai.types/VertexRagStore schema})