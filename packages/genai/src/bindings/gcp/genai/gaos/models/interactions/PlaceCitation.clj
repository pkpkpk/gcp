;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.PlaceCitation
  {:doc "PlaceCitation\n\nA place citation annotation."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.PlaceCitation"
   :gcp.dev/certification
     {:base-seed 1798842838414
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842838414 :standard 1798842838415 :stress 1798842838416}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:58.426084332Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv not= seq some->>
                   some? when])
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
  (when arg
    (let [res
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
                                               (when (.isPresent (.startIndex
                                                                   arg))
                                                 (.get (.startIndex arg))))
              (some->> (.type arg)
                       (not= ""))
                (assoc :type (.type arg))
              (.isPresent (.url arg))
                (assoc :url (when (.isPresent (.url arg)) (.get (.url arg)))))]
      (global/strict! :gcp.genai.gaos.models.interactions/PlaceCitation
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "PlaceCitation\n\nA place citation annotation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/PlaceCitation}
   [:endIndex {:optional true, :doc "End of the attributed segment, exclusive."}
    :i32]
   [:name {:optional true, :doc "Title of the place."}
    [:string {:min 1, :gen/max 1}]]
   [:placeId
    {:optional true, :doc "The ID of the place, in `places/{place_id}` format."}
    [:string {:min 1, :gen/max 1}]]
   [:reviewSnippets
    {:optional true,
     :doc
       "Snippets of reviews that are used to generate answers about the\nfeatures of a given place in Google Maps."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/ReviewSnippet]]
   [:startIndex
    {:optional true,
     :doc
       "Start of segment of the response that is attributed to this source.\n\nIndex indicates the start of the segment, measured in bytes."}
    :i32] [:type {:read-only? true} [:= "place_citation"]]
   [:url {:optional true, :doc "URI reference of the place."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.PlaceCitation"
                          {:gcp.genai.gaos.models.interactions/PlaceCitation
                             schema})