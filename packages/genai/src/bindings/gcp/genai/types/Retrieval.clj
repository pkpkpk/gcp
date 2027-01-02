;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Retrieval
  {:doc
     "Defines a retrieval tool that model can call to access external knowledge. This data type is not\nsupported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Retrieval"
   :gcp.dev/certification
     {:base-seed 1798842837870
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842837870 :standard 1798842837871 :stress 1798842837872}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:57.921086866Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.disableAttribution arg))
                  (assoc :disableAttribution
                    (when (.isPresent (.disableAttribution arg))
                      (.get (.disableAttribution arg))))
                (.isPresent (.externalApi arg))
                  (assoc :externalApi
                    (when (.isPresent (.externalApi arg))
                      (ExternalApi/to-edn (.get (.externalApi arg)))))
                (.isPresent (.vertexAiSearch arg))
                  (assoc :vertexAiSearch
                    (when (.isPresent (.vertexAiSearch arg))
                      (VertexAISearch/to-edn (.get (.vertexAiSearch arg)))))
                (.isPresent (.vertexRagStore arg))
                  (assoc :vertexRagStore
                    (when (.isPresent (.vertexRagStore arg))
                      (VertexRagStore/to-edn (.get (.vertexRagStore arg))))))]
      (global/strict! :gcp.genai.types/Retrieval res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Defines a retrieval tool that model can call to access external knowledge. This data type is not\nsupported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Retrieval}
   [:disableAttribution
    {:optional true,
     :doc
       "Setter for disableAttribution.\n\ndisableAttribution: Optional. Deprecated. This option is no longer supported."}
    :boolean]
   [:externalApi
    {:optional true,
     :doc
       "Setter for externalApi.\n\nexternalApi: Use data source powered by external API for grounding."}
    :gcp.genai.types/ExternalApi]
   [:vertexAiSearch
    {:optional true,
     :doc
       "Setter for vertexAiSearch.\n\nvertexAiSearch: Set to use data source powered by Vertex AI Search."}
    :gcp.genai.types/VertexAISearch]
   [:vertexRagStore
    {:optional true,
     :doc
       "Setter for vertexRagStore.\n\nvertexRagStore: Set to use data source powered by Vertex RAG store. User data is uploaded\nvia the VertexRagDataService."}
    :gcp.genai.types/VertexRagStore]])

(global/include-registry! "gcp.genai.types.Retrieval"
                          {:gcp.genai.types/Retrieval schema})