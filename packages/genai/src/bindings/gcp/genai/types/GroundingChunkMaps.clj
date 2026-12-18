;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkMaps
  {:doc
     "A `Maps` chunk is a piece of evidence that comes from Google Maps.\n\n<p>It contains information about a place, such as its name, address, and reviews. This is used to\nprovide the user with rich, location-based information."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.GroundingChunkMaps"
   :gcp.dev/certification
     {:base-seed 1797534468307
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534468307 :standard 1797534468308 :stress 1797534468309}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:49.380939933Z"}}
  (:require [gcp.genai.types.GroundingChunkMapsPlaceAnswerSources :as
             GroundingChunkMapsPlaceAnswerSources]
            [gcp.genai.types.GroundingChunkMapsRoute :as
             GroundingChunkMapsRoute]
            [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkMaps
            GroundingChunkMaps$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkMaps from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkMaps arg :from-edn)
  (let [builder (GroundingChunkMaps/builder)]
    (when (some? (get arg :placeAnswerSources))
      (.placeAnswerSources builder
                           (GroundingChunkMapsPlaceAnswerSources/from-edn
                             (get arg :placeAnswerSources))))
    (when (some? (get arg :placeId)) (.placeId builder (get arg :placeId)))
    (when (some? (get arg :route))
      (.route builder (GroundingChunkMapsRoute/from-edn (get arg :route))))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkMaps arg]
  {:post [(global/strict! :gcp.genai.types/GroundingChunkMaps % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.placeAnswerSources arg))
        (assoc :placeAnswerSources
          (when (.isPresent (.placeAnswerSources arg))
            (GroundingChunkMapsPlaceAnswerSources/to-edn
              (.get (.placeAnswerSources arg)))))
      (.isPresent (.placeId arg)) (assoc :placeId
                                    (when (.isPresent (.placeId arg))
                                      (.get (.placeId arg))))
      (.isPresent (.route arg)) (assoc :route
                                  (when (.isPresent (.route arg))
                                    (GroundingChunkMapsRoute/to-edn
                                      (.get (.route arg)))))
      (.isPresent (.text arg))
        (assoc :text (when (.isPresent (.text arg)) (.get (.text arg))))
      (.isPresent (.title arg))
        (assoc :title (when (.isPresent (.title arg)) (.get (.title arg))))
      (.isPresent (.uri arg))
        (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A `Maps` chunk is a piece of evidence that comes from Google Maps.\n\n<p>It contains information about a place, such as its name, address, and reviews. This is used to\nprovide the user with rich, location-based information.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkMaps}
   [:placeAnswerSources
    {:optional true,
     :getter-doc
       "The sources that were used to generate the place answer.\n\n<p>This includes review snippets and photos that were used to generate the answer, as well as\nURIs to flag content.",
     :setter-doc
       "Setter for placeAnswerSources.\n\n<p>placeAnswerSources: The sources that were used to generate the place answer.\n\n<p>This includes review snippets and photos that were used to generate the answer, as well as\nURIs to flag content."}
    :gcp.genai.types/GroundingChunkMapsPlaceAnswerSources]
   [:placeId
    {:optional true,
     :getter-doc
       "This Place's resource name, in `places/{place_id}` format.\n\n<p>This can be used to look up the place in the Google Maps API.",
     :setter-doc
       "Setter for placeId.\n\n<p>placeId: This Place's resource name, in `places/{place_id}` format.\n\n<p>This can be used to look up the place in the Google Maps API."}
    [:string {:min 1, :gen/max 1}]]
   [:route
    {:optional true,
     :getter-doc "Output only. Route information.",
     :setter-doc
       "Setter for route.\n\n<p>route: Output only. Route information."}
    :gcp.genai.types/GroundingChunkMapsRoute]
   [:text
    {:optional true,
     :getter-doc "The text of the place answer.",
     :setter-doc "Setter for text.\n\n<p>text: The text of the place answer."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc "The title of the place.",
     :setter-doc "Setter for title.\n\n<p>title: The title of the place."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :getter-doc "The URI of the place.",
     :setter-doc "Setter for uri.\n\n<p>uri: The URI of the place."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GroundingChunkMaps"
                          {:gcp.genai.types/GroundingChunkMaps schema})