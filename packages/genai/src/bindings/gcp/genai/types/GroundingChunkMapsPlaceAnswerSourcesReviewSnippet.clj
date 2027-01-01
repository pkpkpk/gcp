;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkMapsPlaceAnswerSourcesReviewSnippet
  {:doc "Encapsulates a review snippet."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn
     "com.google.genai.types.GroundingChunkMapsPlaceAnswerSourcesReviewSnippet"
   :gcp.dev/certification
     {:base-seed 1798637227920
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637227920 :standard 1798637227921 :stress 1798637227922}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:07.927790393Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require
    [gcp.genai.types.GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution :as
     GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution]
    [gcp.global :as global])
  (:import [com.google.genai.types
            GroundingChunkMapsPlaceAnswerSourcesReviewSnippet
            GroundingChunkMapsPlaceAnswerSourcesReviewSnippet$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkMapsPlaceAnswerSourcesReviewSnippet from-edn
  [arg]
  (global/strict!
    :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesReviewSnippet
    arg
    :from-edn)
  (let [builder (GroundingChunkMapsPlaceAnswerSourcesReviewSnippet/builder)]
    (when (some? (get arg :authorAttribution))
      (.authorAttribution
        builder
        (GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution/from-edn
          (get arg :authorAttribution))))
    (when (some? (get arg :flagContentUri))
      (.flagContentUri builder (get arg :flagContentUri)))
    (when (some? (get arg :googleMapsUri))
      (.googleMapsUri builder (get arg :googleMapsUri)))
    (when (some? (get arg :relativePublishTimeDescription))
      (.relativePublishTimeDescription builder
                                       (get arg
                                            :relativePublishTimeDescription)))
    (when (some? (get arg :review)) (.review builder (get arg :review)))
    (when (some? (get arg :reviewId)) (.reviewId builder (get arg :reviewId)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkMapsPlaceAnswerSourcesReviewSnippet arg]
  (when arg
    (let
      [res (cond-> {}
             (.isPresent (.authorAttribution arg))
               (assoc :authorAttribution
                 (when (.isPresent (.authorAttribution arg))
                   (GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution/to-edn
                     (.get (.authorAttribution arg)))))
             (.isPresent (.flagContentUri arg))
               (assoc :flagContentUri
                 (when (.isPresent (.flagContentUri arg))
                   (.get (.flagContentUri arg))))
             (.isPresent (.googleMapsUri arg)) (assoc :googleMapsUri
                                                 (when (.isPresent
                                                         (.googleMapsUri arg))
                                                   (.get (.googleMapsUri arg))))
             (.isPresent (.relativePublishTimeDescription arg))
               (assoc :relativePublishTimeDescription
                 (when (.isPresent (.relativePublishTimeDescription arg))
                   (.get (.relativePublishTimeDescription arg))))
             (.isPresent (.review arg)) (assoc :review
                                          (when (.isPresent (.review arg))
                                            (.get (.review arg))))
             (.isPresent (.reviewId arg)) (assoc :reviewId
                                            (when (.isPresent (.reviewId arg))
                                              (.get (.reviewId arg))))
             (.isPresent (.title arg)) (assoc :title
                                         (when (.isPresent (.title arg))
                                           (.get (.title arg)))))]
      (global/strict!
        :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesReviewSnippet
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Encapsulates a review snippet.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesReviewSnippet}
   [:authorAttribution
    {:optional true,
     :getter-doc "This review's author.",
     :setter-doc
       "Setter for authorAttribution.\n\n<p>authorAttribution: This review's author."}
    :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution]
   [:flagContentUri
    {:optional true,
     :getter-doc "A link where users can flag a problem with the review.",
     :setter-doc
       "Setter for flagContentUri.\n\n<p>flagContentUri: A link where users can flag a problem with the review."}
    [:string {:min 1, :gen/max 1}]]
   [:googleMapsUri
    {:optional true,
     :getter-doc "A link to show the review on Google Maps.",
     :setter-doc
       "Setter for googleMapsUri.\n\n<p>googleMapsUri: A link to show the review on Google Maps."}
    [:string {:min 1, :gen/max 1}]]
   [:relativePublishTimeDescription
    {:optional true,
     :getter-doc
       "A string of formatted recent time, expressing the review time relative to the current time in a\nform appropriate for the language and country.",
     :setter-doc
       "Setter for relativePublishTimeDescription.\n\n<p>relativePublishTimeDescription: A string of formatted recent time, expressing the review\ntime relative to the current time in a form appropriate for the language and country."}
    [:string {:min 1, :gen/max 1}]]
   [:review
    {:optional true,
     :getter-doc
       "A reference representing this place review which may be used to look up this place review\nagain.",
     :setter-doc
       "Setter for review.\n\n<p>review: A reference representing this place review which may be used to look up this place\nreview again."}
    [:string {:min 1, :gen/max 1}]]
   [:reviewId
    {:optional true,
     :getter-doc "Id of the review referencing the place.",
     :setter-doc
       "Setter for reviewId.\n\n<p>reviewId: Id of the review referencing the place."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc "Title of the review.",
     :setter-doc "Setter for title.\n\n<p>title: Title of the review."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.genai.types.GroundingChunkMapsPlaceAnswerSourcesReviewSnippet"
  {:gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesReviewSnippet schema})