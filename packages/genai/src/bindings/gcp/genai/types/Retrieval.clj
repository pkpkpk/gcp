;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Retrieval
  {:doc
     "Defines a retrieval tool that model can call to access external knowledge. This data type is not\nsupported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Retrieval"
   :gcp.dev/certification
     {:base-seed 1798405311613
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405311613 :standard 1798405311614 :stress 1798405311615}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:54.231788971Z"}}
  (:require [gcp.genai.types.ExternalApi :as ExternalApi]
            [gcp.genai.types.VertexAISearch :as VertexAISearch]
            [gcp.genai.types.VertexRagStore :as VertexRagStore]
            [gcp.global :as global])
  (:import [com.google.genai.types Retrieval Retrieval$Builder]))

(declare from-edn to-edn)

(defn ^Retrieval from-edn
  [arg]
  (global/strict! :gcp.genai.types/Retrieval arg :from-edn)
  (let [builder (Retrieval/builder)]
    (when (some? (get arg :disableAttribution))
      (.disableAttribution builder (get arg :disableAttribution)))
    (when (some? (get arg :externalApi))
      (.externalApi builder (ExternalApi/from-edn (get arg :externalApi))))
    (when (some? (get arg :vertexAiSearch))
      (.vertexAiSearch builder
                       (VertexAISearch/from-edn (get arg :vertexAiSearch))))
    (when (some? (get arg :vertexRagStore))
      (.vertexRagStore builder
                       (VertexRagStore/from-edn (get arg :vertexRagStore))))
    (.build builder)))

(defn to-edn
  [^Retrieval arg]
  {:post [(global/strict! :gcp.genai.types/Retrieval % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.disableAttribution arg))
        (assoc :disableAttribution
          (when (.isPresent (.disableAttribution arg))
            (.get (.disableAttribution arg))))
      (.isPresent (.externalApi arg)) (assoc :externalApi
                                        (when (.isPresent (.externalApi arg))
                                          (ExternalApi/to-edn
                                            (.get (.externalApi arg)))))
      (.isPresent (.vertexAiSearch arg))
        (assoc :vertexAiSearch
          (when (.isPresent (.vertexAiSearch arg))
            (VertexAISearch/to-edn (.get (.vertexAiSearch arg)))))
      (.isPresent (.vertexRagStore arg))
        (assoc :vertexRagStore
          (when (.isPresent (.vertexRagStore arg))
            (VertexRagStore/to-edn (.get (.vertexRagStore arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Defines a retrieval tool that model can call to access external knowledge. This data type is not\nsupported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Retrieval}
   [:disableAttribution
    {:optional true,
     :getter-doc "Optional. Deprecated. This option is no longer supported.",
     :setter-doc
       "Setter for disableAttribution.\n\n<p>disableAttribution: Optional. Deprecated. This option is no longer supported."}
    :boolean]
   [:externalApi
    {:optional true,
     :getter-doc "Use data source powered by external API for grounding.",
     :setter-doc
       "Setter for externalApi.\n\n<p>externalApi: Use data source powered by external API for grounding."}
    :gcp.genai.types/ExternalApi]
   [:vertexAiSearch
    {:optional true,
     :getter-doc "Set to use data source powered by Vertex AI Search.",
     :setter-doc
       "Setter for vertexAiSearch.\n\n<p>vertexAiSearch: Set to use data source powered by Vertex AI Search."}
    :gcp.genai.types/VertexAISearch]
   [:vertexRagStore
    {:optional true,
     :getter-doc
       "Set to use data source powered by Vertex RAG store. User data is uploaded via the\nVertexRagDataService.",
     :setter-doc
       "Setter for vertexRagStore.\n\n<p>vertexRagStore: Set to use data source powered by Vertex RAG store. User data is uploaded\nvia the VertexRagDataService."}
    :gcp.genai.types/VertexRagStore]])

(global/include-registry! "gcp.genai.types.Retrieval"
                          {:gcp.genai.types/Retrieval schema})