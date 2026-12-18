;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.PlaceCitation
  {:doc "PlaceCitation\n\n<p>A place citation annotation."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.PlaceCitation"
   :gcp.dev/certification
     {:base-seed 1797598450127
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598450127 :standard 1797598450128 :stress 1797598450129}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:10.969898393Z"}}
  (:require [gcp.genai.gaos.models.interactions.ReviewSnippet :as ReviewSnippet]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions PlaceCitation
            PlaceCitation$Builder]))

(declare from-edn to-edn)

(defn ^PlaceCitation from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/PlaceCitation
                  arg
                  :from-edn)
  (let [builder (PlaceCitation/builder)]
    (when (some? (get arg :endIndex))
      (.endIndex builder (int (get arg :endIndex))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :placeId)) (.placeId builder (get arg :placeId)))
    (when (seq (get arg :reviewSnippets))
      (.reviewSnippets builder
                       (mapv ReviewSnippet/from-edn (get arg :reviewSnippets))))
    (when (some? (get arg :startIndex))
      (.startIndex builder (int (get arg :startIndex))))
    (when (some? (get arg :url)) (.url builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^PlaceCitation arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/PlaceCitation
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endIndex arg)) (assoc :endIndex
                                     (when (.isPresent (.endIndex arg))
                                       (.get (.endIndex arg))))
      (.isPresent (.name arg))
        (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
      (.isPresent (.placeId arg)) (assoc :placeId
                                    (when (.isPresent (.placeId arg))
                                      (.get (.placeId arg))))
      (.isPresent (.reviewSnippets arg))
        (assoc :reviewSnippets
          (when (.isPresent (.reviewSnippets arg))
            (mapv ReviewSnippet/to-edn (.get (.reviewSnippets arg)))))
      (.isPresent (.startIndex arg)) (assoc :startIndex
                                       (when (.isPresent (.startIndex arg))
                                         (.get (.startIndex arg))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg))
      (.isPresent (.url arg))
        (assoc :url (when (.isPresent (.url arg)) (.get (.url arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "PlaceCitation\n\n<p>A place citation annotation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/PlaceCitation}
   [:endIndex
    {:optional true,
     :getter-doc "End of the attributed segment, exclusive.",
     :setter-doc "End of the attributed segment, exclusive."} :i32]
   [:name
    {:optional true,
     :getter-doc "Title of the place.",
     :setter-doc "Title of the place."} [:string {:min 1, :gen/max 1}]]
   [:placeId
    {:optional true,
     :getter-doc "The ID of the place, in `places/{place_id}` format.",
     :setter-doc "The ID of the place, in `places/{place_id}` format."}
    [:string {:min 1, :gen/max 1}]]
   [:reviewSnippets
    {:optional true,
     :getter-doc
       "Snippets of reviews that are used to generate answers about the\nfeatures of a given place in Google Maps.",
     :setter-doc
       "Snippets of reviews that are used to generate answers about the\nfeatures of a given place in Google Maps."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/ReviewSnippet]]
   [:startIndex
    {:optional true,
     :getter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes.",
     :setter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes."}
    :i32] [:type {:read-only? true} [:= "place_citation"]]
   [:url
    {:optional true,
     :getter-doc "URI reference of the place.",
     :setter-doc "URI reference of the place."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.PlaceCitation"
                          {:gcp.genai.gaos.models.interactions/PlaceCitation
                             schema})