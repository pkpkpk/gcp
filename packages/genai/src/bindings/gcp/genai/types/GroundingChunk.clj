;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunk
  {:doc
     "A piece of evidence that supports a claim made by the model.\n\nThis is used to show a citation for a claim made by the model. When grounding is enabled, the\nmodel returns a `GroundingChunk` that contains a reference to the source of the information."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.GroundingChunk"
   :gcp.dev/certification
     {:base-seed 1798842848267
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842848267 :standard 1798842848268 :stress 1798842848269}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:08.317836156Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.GroundingChunkImage :as GroundingChunkImage]
            [gcp.genai.types.GroundingChunkMaps :as GroundingChunkMaps]
            [gcp.genai.types.GroundingChunkRetrievedContext :as
             GroundingChunkRetrievedContext]
            [gcp.genai.types.GroundingChunkWeb :as GroundingChunkWeb]
            [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunk GroundingChunk$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunk from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunk arg :from-edn)
  (let [builder (GroundingChunk/builder)]
    (when (some? (get arg :image))
      (.image builder (GroundingChunkImage/from-edn (get arg :image))))
    (when (some? (get arg :maps))
      (.maps builder (GroundingChunkMaps/from-edn (get arg :maps))))
    (when (some? (get arg :retrievedContext))
      (.retrievedContext builder
                         (GroundingChunkRetrievedContext/from-edn
                           (get arg :retrievedContext))))
    (when (some? (get arg :web))
      (.web builder (GroundingChunkWeb/from-edn (get arg :web))))
    (.build builder)))

(defn to-edn
  [^GroundingChunk arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.image arg)) (assoc :image
                                            (when (.isPresent (.image arg))
                                              (GroundingChunkImage/to-edn
                                                (.get (.image arg)))))
                (.isPresent (.maps arg)) (assoc :maps
                                           (when (.isPresent (.maps arg))
                                             (GroundingChunkMaps/to-edn
                                               (.get (.maps arg)))))
                (.isPresent (.retrievedContext arg))
                  (assoc :retrievedContext
                    (when (.isPresent (.retrievedContext arg))
                      (GroundingChunkRetrievedContext/to-edn
                        (.get (.retrievedContext arg)))))
                (.isPresent (.web arg)) (assoc :web
                                          (when (.isPresent (.web arg))
                                            (GroundingChunkWeb/to-edn
                                              (.get (.web arg))))))]
      (global/strict! :gcp.genai.types/GroundingChunk res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A piece of evidence that supports a claim made by the model.\n\nThis is used to show a citation for a claim made by the model. When grounding is enabled, the\nmodel returns a `GroundingChunk` that contains a reference to the source of the information.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunk}
   [:image
    {:optional true,
     :doc
       "Setter for image.\n\nimage: A grounding chunk from an image search result. See the `Image` message for details."}
    :gcp.genai.types/GroundingChunkImage]
   [:maps
    {:optional true,
     :doc
       "Setter for maps.\n\nmaps: A `Maps` chunk is a piece of evidence that comes from Google Maps.\n\nIt contains information about a place, such as its name, address, and reviews. This is\nused to provide the user with rich, location-based information."}
    :gcp.genai.types/GroundingChunkMaps]
   [:retrievedContext
    {:optional true,
     :doc
       "Setter for retrievedContext.\n\nretrievedContext: A grounding chunk from a data source retrieved by a retrieval tool, such\nas Vertex AI Search. See the `RetrievedContext` message for details"}
    :gcp.genai.types/GroundingChunkRetrievedContext]
   [:web
    {:optional true,
     :doc
       "Setter for web.\n\nweb: A grounding chunk from a web page, typically from Google Search. See the `Web`\nmessage for details."}
    :gcp.genai.types/GroundingChunkWeb]])

(global/include-registry! "gcp.genai.types.GroundingChunk"
                          {:gcp.genai.types/GroundingChunk schema})