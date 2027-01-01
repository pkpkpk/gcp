;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkRetrievedContext
  {:doc
     "Context retrieved from a data source to ground the model's response. This is used when a\nretrieval tool fetches information from a user-provided corpus or a public dataset."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GroundingChunkRetrievedContext"
   :gcp.dev/certification
     {:base-seed 1798637228252
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228252 :standard 1798637228253 :stress 1798637228254}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.278039129Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.genai.types.GroundingChunkCustomMetadata :as
             GroundingChunkCustomMetadata]
            [gcp.genai.types.RagChunk :as RagChunk]
            [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkRetrievedContext
            GroundingChunkRetrievedContext$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkRetrievedContext from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkRetrievedContext arg :from-edn)
  (let [builder (GroundingChunkRetrievedContext/builder)]
    (when (seq (get arg :customMetadata))
      (.customMetadata builder
                       (mapv GroundingChunkCustomMetadata/from-edn
                         (get arg :customMetadata))))
    (when (some? (get arg :documentName))
      (.documentName builder (get arg :documentName)))
    (when (some? (get arg :fileSearchStore))
      (.fileSearchStore builder (get arg :fileSearchStore)))
    (when (some? (get arg :mediaId)) (.mediaId builder (get arg :mediaId)))
    (when (some? (get arg :pageNumber))
      (.pageNumber builder (int (get arg :pageNumber))))
    (when (some? (get arg :ragChunk))
      (.ragChunk builder (RagChunk/from-edn (get arg :ragChunk))))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkRetrievedContext arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.customMetadata arg))
                (assoc :customMetadata
                  (when (.isPresent (.customMetadata arg))
                    (mapv GroundingChunkCustomMetadata/to-edn
                      (.get (.customMetadata arg)))))
              (.isPresent (.documentName arg)) (assoc :documentName
                                                 (when (.isPresent
                                                         (.documentName arg))
                                                   (.get (.documentName arg))))
              (.isPresent (.fileSearchStore arg))
                (assoc :fileSearchStore
                  (when (.isPresent (.fileSearchStore arg))
                    (.get (.fileSearchStore arg))))
              (.isPresent (.mediaId arg)) (assoc :mediaId
                                            (when (.isPresent (.mediaId arg))
                                              (.get (.mediaId arg))))
              (.isPresent (.pageNumber arg)) (assoc :pageNumber
                                               (when (.isPresent (.pageNumber
                                                                   arg))
                                                 (.get (.pageNumber arg))))
              (.isPresent (.ragChunk arg)) (assoc :ragChunk
                                             (when (.isPresent (.ragChunk arg))
                                               (RagChunk/to-edn (.get (.ragChunk
                                                                        arg)))))
              (.isPresent (.text arg))
                (assoc :text (when (.isPresent (.text arg)) (.get (.text arg))))
              (.isPresent (.title arg)) (assoc :title
                                          (when (.isPresent (.title arg))
                                            (.get (.title arg))))
              (.isPresent (.uri arg))
                (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))]
      (global/strict! :gcp.genai.types/GroundingChunkRetrievedContext
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Context retrieved from a data source to ground the model's response. This is used when a\nretrieval tool fetches information from a user-provided corpus or a public dataset.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkRetrievedContext}
   [:customMetadata
    {:optional true,
     :getter-doc
       "Optional. User-provided metadata about the retrieved context. This field is not supported in\nGemini platform.",
     :setter-doc
       "Setter for customMetadata.\n\n<p>customMetadata: Optional. User-provided metadata about the retrieved context. This field\nis not supported in Gemini platform."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/GroundingChunkCustomMetadata]]
   [:documentName
    {:optional true,
     :getter-doc
       "Output only. The full resource name of the referenced Vertex AI Search document. This is used\nto identify the specific document that was retrieved. The format is\n`projects/{project}/locations/{location}/collections/{collection}/dataStores/{data_store}/branches/{branch}/documents/{document}`.\nThis field is not supported in Gemini API.",
     :setter-doc
       "Setter for documentName.\n\n<p>documentName: Output only. The full resource name of the referenced Vertex AI Search\ndocument. This is used to identify the specific document that was retrieved. The format is\n`projects/{project}/locations/{location}/collections/{collection}/dataStores/{data_store}/branches/{branch}/documents/{document}`.\nThis field is not supported in Gemini API."}
    [:string {:min 1, :gen/max 1}]]
   [:fileSearchStore
    {:optional true,
     :getter-doc
       "Optional. Name of the `FileSearchStore` containing the document. Example:\n`fileSearchStores/123`. This field is not supported in Gemini platform.",
     :setter-doc
       "Setter for fileSearchStore.\n\n<p>fileSearchStore: Optional. Name of the `FileSearchStore` containing the document. Example:\n`fileSearchStores/123`. This field is not supported in Gemini platform."}
    [:string {:min 1, :gen/max 1}]]
   [:mediaId
    {:optional true,
     :getter-doc
       "Optional. The media blob resource name for multimodal file search results. Format:\nfileSearchStores/{file_search_store_id}/media/{blob_id}. This field is not supported in Gemini\nplatform.",
     :setter-doc
       "Setter for mediaId.\n\n<p>mediaId: Optional. The media blob resource name for multimodal file search results.\nFormat: fileSearchStores/{file_search_store_id}/media/{blob_id}. This field is not supported\nin Gemini platform."}
    [:string {:min 1, :gen/max 1}]]
   [:pageNumber
    {:optional true,
     :getter-doc
       "Optional. Page number of the retrieved context, if applicable. This field is not supported in\nGemini platform.",
     :setter-doc
       "Setter for pageNumber.\n\n<p>pageNumber: Optional. Page number of the retrieved context, if applicable. This field is\nnot supported in Gemini platform."}
    :i32]
   [:ragChunk
    {:optional true,
     :getter-doc
       "Additional context for a Retrieval-Augmented Generation (RAG) retrieval result. This is\npopulated only when the RAG retrieval tool is used. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for ragChunk.\n\n<p>ragChunk: Additional context for a Retrieval-Augmented Generation (RAG) retrieval result.\nThis is populated only when the RAG retrieval tool is used. This field is not supported in\nGemini API."}
    :gcp.genai.types/RagChunk]
   [:text
    {:optional true,
     :getter-doc "The content of the retrieved data source.",
     :setter-doc
       "Setter for text.\n\n<p>text: The content of the retrieved data source."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc "The title of the retrieved data source.",
     :setter-doc
       "Setter for title.\n\n<p>title: The title of the retrieved data source."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :getter-doc "The URI of the retrieved data source.",
     :setter-doc
       "Setter for uri.\n\n<p>uri: The URI of the retrieved data source."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GroundingChunkRetrievedContext"
                          {:gcp.genai.types/GroundingChunkRetrievedContext
                             schema})