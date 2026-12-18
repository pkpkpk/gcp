;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkMapsPlaceAnswerSources
  {:doc
     "The sources that were used to generate the place answer.\n\n<p>This includes review snippets and photos that were used to generate the answer, as well as\nURIs to flag content."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GroundingChunkMapsPlaceAnswerSources"
   :gcp.dev/certification
     {:base-seed 1797534465178
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534465178 :standard 1797534465179 :stress 1797534465180}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:46.111254036Z"}}
  (:require [gcp.genai.types.GroundingChunkMapsPlaceAnswerSourcesReviewSnippet
             :as GroundingChunkMapsPlaceAnswerSourcesReviewSnippet]
            [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkMapsPlaceAnswerSources
            GroundingChunkMapsPlaceAnswerSources$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkMapsPlaceAnswerSources from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkMapsPlaceAnswerSources
                  arg
                  :from-edn)
  (let [builder (GroundingChunkMapsPlaceAnswerSources/builder)]
    (when (some? (get arg :flagContentUri))
      (.flagContentUri builder (get arg :flagContentUri)))
    (when (seq (get arg :reviewSnippet))
      (.reviewSnippet
        builder
        (mapv GroundingChunkMapsPlaceAnswerSourcesReviewSnippet/from-edn
          (get arg :reviewSnippet))))
    (when (seq (get arg :reviewSnippets))
      (.reviewSnippets
        builder
        (mapv GroundingChunkMapsPlaceAnswerSourcesReviewSnippet/from-edn
          (get arg :reviewSnippets))))
    (.build builder)))

(defn to-edn
  [^GroundingChunkMapsPlaceAnswerSources arg]
  {:post [(global/strict! :gcp.genai.types/GroundingChunkMapsPlaceAnswerSources
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.flagContentUri arg)) (assoc :flagContentUri
                                           (when (.isPresent (.flagContentUri
                                                               arg))
                                             (.get (.flagContentUri arg))))
      (.isPresent (.reviewSnippet arg))
        (assoc :reviewSnippet
          (when (.isPresent (.reviewSnippet arg))
            (mapv GroundingChunkMapsPlaceAnswerSourcesReviewSnippet/to-edn
              (.get (.reviewSnippet arg)))))
      (.isPresent (.reviewSnippets arg))
        (assoc :reviewSnippets
          (when (.isPresent (.reviewSnippets arg))
            (mapv GroundingChunkMapsPlaceAnswerSourcesReviewSnippet/to-edn
              (.get (.reviewSnippets arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The sources that were used to generate the place answer.\n\n<p>This includes review snippets and photos that were used to generate the answer, as well as\nURIs to flag content.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkMapsPlaceAnswerSources}
   [:flagContentUri
    {:optional true,
     :getter-doc
       "A link where users can flag a problem with the generated answer.",
     :setter-doc
       "Setter for flagContentUri.\n\n<p>flagContentUri: A link where users can flag a problem with the generated answer."}
    [:string {:min 1, :gen/max 1}]]
   [:reviewSnippet
    {:optional true,
     :getter-doc "Snippets of reviews that were used to generate the answer.",
     :setter-doc
       "Setter for reviewSnippet.\n\n<p>reviewSnippet: Snippets of reviews that were used to generate the answer."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesReviewSnippet]]
   [:reviewSnippets
    {:optional true,
     :getter-doc "Snippets of reviews that were used to generate the answer.",
     :setter-doc
       "Setter for reviewSnippets.\n\n<p>reviewSnippets: Snippets of reviews that were used to generate the answer."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesReviewSnippet]]])

(global/include-registry! "gcp.genai.types.GroundingChunkMapsPlaceAnswerSources"
                          {:gcp.genai.types/GroundingChunkMapsPlaceAnswerSources
                             schema})