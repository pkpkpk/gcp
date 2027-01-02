;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingMetadata
  {:doc "Information for various kinds of grounding."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GroundingMetadata"
   :gcp.dev/certification
     {:base-seed 1798842848666
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842848666 :standard 1798842848667 :stress 1798842848668}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:08.762819388Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.GroundingChunk :as GroundingChunk]
            [gcp.genai.types.GroundingMetadataSourceFlaggingUri :as
             GroundingMetadataSourceFlaggingUri]
            [gcp.genai.types.GroundingSupport :as GroundingSupport]
            [gcp.genai.types.RetrievalMetadata :as RetrievalMetadata]
            [gcp.genai.types.SearchEntryPoint :as SearchEntryPoint]
            [gcp.global :as global])
  (:import [com.google.genai.types GroundingMetadata
            GroundingMetadata$Builder]))

(declare from-edn to-edn)

(defn ^GroundingMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingMetadata arg :from-edn)
  (let [builder (GroundingMetadata/builder)]
    (when (some? (get arg :googleMapsWidgetContextToken))
      (.googleMapsWidgetContextToken builder
                                     (get arg :googleMapsWidgetContextToken)))
    (when (seq (get arg :groundingChunks))
      (.groundingChunks builder
                        (mapv GroundingChunk/from-edn
                          (get arg :groundingChunks))))
    (when (seq (get arg :groundingSupports))
      (.groundingSupports builder
                          (mapv GroundingSupport/from-edn
                            (get arg :groundingSupports))))
    (when (seq (get arg :imageSearchQueries))
      (.imageSearchQueries builder (seq (get arg :imageSearchQueries))))
    (when (some? (get arg :retrievalMetadata))
      (.retrievalMetadata builder
                          (RetrievalMetadata/from-edn
                            (get arg :retrievalMetadata))))
    (when (seq (get arg :retrievalQueries))
      (.retrievalQueries builder (seq (get arg :retrievalQueries))))
    (when (some? (get arg :searchEntryPoint))
      (.searchEntryPoint builder
                         (SearchEntryPoint/from-edn (get arg
                                                         :searchEntryPoint))))
    (when (seq (get arg :sourceFlaggingUris))
      (.sourceFlaggingUris builder
                           (mapv GroundingMetadataSourceFlaggingUri/from-edn
                             (get arg :sourceFlaggingUris))))
    (when (seq (get arg :webSearchQueries))
      (.webSearchQueries builder (seq (get arg :webSearchQueries))))
    (.build builder)))

(defn to-edn
  [^GroundingMetadata arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.googleMapsWidgetContextToken arg))
                (assoc :googleMapsWidgetContextToken
                  (when (.isPresent (.googleMapsWidgetContextToken arg))
                    (.get (.googleMapsWidgetContextToken arg))))
              (.isPresent (.groundingChunks arg))
                (assoc :groundingChunks
                  (when (.isPresent (.groundingChunks arg))
                    (mapv GroundingChunk/to-edn (.get (.groundingChunks arg)))))
              (.isPresent (.groundingSupports arg))
                (assoc :groundingSupports
                  (when (.isPresent (.groundingSupports arg))
                    (mapv GroundingSupport/to-edn
                      (.get (.groundingSupports arg)))))
              (.isPresent (.imageSearchQueries arg))
                (assoc :imageSearchQueries
                  (when (.isPresent (.imageSearchQueries arg))
                    (seq (.get (.imageSearchQueries arg)))))
              (.isPresent (.retrievalMetadata arg))
                (assoc :retrievalMetadata
                  (when (.isPresent (.retrievalMetadata arg))
                    (RetrievalMetadata/to-edn (.get (.retrievalMetadata arg)))))
              (.isPresent (.retrievalQueries arg))
                (assoc :retrievalQueries
                  (when (.isPresent (.retrievalQueries arg))
                    (seq (.get (.retrievalQueries arg)))))
              (.isPresent (.searchEntryPoint arg))
                (assoc :searchEntryPoint
                  (when (.isPresent (.searchEntryPoint arg))
                    (SearchEntryPoint/to-edn (.get (.searchEntryPoint arg)))))
              (.isPresent (.sourceFlaggingUris arg))
                (assoc :sourceFlaggingUris
                  (when (.isPresent (.sourceFlaggingUris arg))
                    (mapv GroundingMetadataSourceFlaggingUri/to-edn
                      (.get (.sourceFlaggingUris arg)))))
              (.isPresent (.webSearchQueries arg))
                (assoc :webSearchQueries
                  (when (.isPresent (.webSearchQueries arg))
                    (seq (.get (.webSearchQueries arg))))))]
      (global/strict! :gcp.genai.types/GroundingMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Information for various kinds of grounding.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingMetadata}
   [:googleMapsWidgetContextToken
    {:optional true,
     :doc
       "Setter for googleMapsWidgetContextToken.\n\ngoogleMapsWidgetContextToken: Optional. Output only. Deprecated: The Google Maps\ncontextual widget behavior in Grounding with Google Maps is being deprecated; this field is\nplanned for removal and will no longer be populated once removed. A token that can be used to\nrender a Google Maps widget with the contextual data. This field is populated only when the\ngrounding source is Google Maps."}
    [:string {:min 1, :gen/max 1}]]
   [:groundingChunks
    {:optional true,
     :doc
       "Setter for groundingChunks.\n\ngroundingChunks: A list of supporting references retrieved from the grounding source. This\nfield is populated when the grounding source is Google Search, Vertex AI Search, or Google\nMaps."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/GroundingChunk]]
   [:groundingSupports
    {:optional true,
     :doc
       "Setter for groundingSupports.\n\ngroundingSupports: List of grounding support."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/GroundingSupport]]
   [:imageSearchQueries
    {:optional true,
     :doc
       "Setter for imageSearchQueries.\n\nimageSearchQueries: Optional. The image search queries that were used to generate the\ncontent. This field is populated only when the grounding source is Google Search with the\nImage Search search_type enabled."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:retrievalMetadata
    {:optional true,
     :doc
       "Setter for retrievalMetadata.\n\nretrievalMetadata: Optional. Output only. Metadata related to the retrieval grounding\nsource."}
    :gcp.genai.types/RetrievalMetadata]
   [:retrievalQueries
    {:optional true,
     :doc
       "Setter for retrievalQueries.\n\nretrievalQueries: Optional. The queries that were executed by the retrieval tools. This\nfield is populated only when the grounding source is a retrieval tool, such as Vertex AI\nSearch. This field is not supported in Gemini API."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:searchEntryPoint
    {:optional true,
     :doc
       "Setter for searchEntryPoint.\n\nsearchEntryPoint: Optional. A web search entry point that can be used to display search\nresults. This field is populated only when the grounding source is Google Search."}
    :gcp.genai.types/SearchEntryPoint]
   [:sourceFlaggingUris
    {:optional true,
     :doc
       "Setter for sourceFlaggingUris.\n\nsourceFlaggingUris: Optional. Output only. A list of URIs that can be used to flag a place\nor review for inappropriate content. This field is populated only when the grounding source\nis Google Maps. This field is not supported in Gemini API."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/GroundingMetadataSourceFlaggingUri]]
   [:webSearchQueries
    {:optional true,
     :doc
       "Setter for webSearchQueries.\n\nwebSearchQueries: Optional. The web search queries that were used to generate the content.\nThis field is populated only when the grounding source is Google Search."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.GroundingMetadata"
                          {:gcp.genai.types/GroundingMetadata schema})