;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbedContentResponse
  {:doc "Response for the embed_content method."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.EmbedContentResponse"
   :gcp.dev/certification
     {:base-seed 1798637242041
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637242041 :standard 1798637242042 :stress 1798637242043}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:22.087092632Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.ContentEmbedding :as ContentEmbedding]
            [gcp.genai.types.EmbedContentMetadata :as EmbedContentMetadata]
            [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.genai.types.UsageMetadata :as UsageMetadata]
            [gcp.global :as global])
  (:import [com.google.genai.types EmbedContentResponse
            EmbedContentResponse$Builder]))

(declare from-edn to-edn)

(defn ^EmbedContentResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/EmbedContentResponse arg :from-edn)
  (let [builder (EmbedContentResponse/builder)]
    (when (seq (get arg :embeddings))
      (.embeddings builder
                   (mapv ContentEmbedding/from-edn (get arg :embeddings))))
    (when (some? (get arg :metadata))
      (.metadata builder (EmbedContentMetadata/from-edn (get arg :metadata))))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (when (some? (get arg :truncated))
      (.truncated builder (get arg :truncated)))
    (when (some? (get arg :usageMetadata))
      (.usageMetadata builder
                      (UsageMetadata/from-edn (get arg :usageMetadata))))
    (.build builder)))

(defn to-edn
  [^EmbedContentResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.embeddings arg))
                  (assoc :embeddings
                    (when (.isPresent (.embeddings arg))
                      (mapv ContentEmbedding/to-edn (.get (.embeddings arg)))))
                (.isPresent (.metadata arg))
                  (assoc :metadata
                    (when (.isPresent (.metadata arg))
                      (EmbedContentMetadata/to-edn (.get (.metadata arg)))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg)))))
                (.isPresent (.truncated arg)) (assoc :truncated
                                                (when (.isPresent (.truncated
                                                                    arg))
                                                  (.get (.truncated arg))))
                (.isPresent (.usageMetadata arg))
                  (assoc :usageMetadata
                    (when (.isPresent (.usageMetadata arg))
                      (UsageMetadata/to-edn (.get (.usageMetadata arg))))))]
      (global/strict! :gcp.genai.types/EmbedContentResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response for the embed_content method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EmbedContentResponse}
   [:embeddings
    {:optional true,
     :getter-doc
       "The embeddings for each request, in the same order as provided in the batch request.",
     :setter-doc
       "Setter for embeddings.\n\n<p>embeddings: The embeddings for each request, in the same order as provided in the batch\nrequest."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ContentEmbedding]]
   [:metadata
    {:optional true,
     :getter-doc "Gemini platform only. Metadata about the request.",
     :setter-doc
       "Setter for metadata.\n\n<p>metadata: Gemini platform only. Metadata about the request."}
    :gcp.genai.types/EmbedContentMetadata]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]
   [:truncated
    {:optional true,
     :getter-doc
       "Whether the input content was truncated before generating the embedding. This field is not\nsupported in Gemini API.",
     :setter-doc
       "Setter for truncated.\n\n<p>truncated: Whether the input content was truncated before generating the embedding. This\nfield is not supported in Gemini API."}
    :boolean]
   [:usageMetadata
    {:optional true,
     :getter-doc "Usage metadata about the response(s).",
     :setter-doc
       "Setter for usageMetadata.\n\n<p>usageMetadata: Usage metadata about the response(s)."}
    :gcp.genai.types/UsageMetadata]])

(global/include-registry! "gcp.genai.types.EmbedContentResponse"
                          {:gcp.genai.types/EmbedContentResponse schema})