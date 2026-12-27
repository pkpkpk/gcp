;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ReviewSnippet
  {:doc
     "ReviewSnippet\n\n<p>Encapsulates a snippet of a user review that answers a question about\nthe features of a specific place in Google Maps."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.ReviewSnippet"
   :gcp.dev/certification
     {:base-seed 1798405343676
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405343676 :standard 1798405343677 :stress 1798405343678}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:02:25.889744937Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ReviewSnippet
            ReviewSnippet$Builder]))

(declare from-edn to-edn)

(defn ^ReviewSnippet from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ReviewSnippet
                  arg
                  :from-edn)
  (let [builder (ReviewSnippet/builder)]
    (when (some? (get arg :reviewId)) (.reviewId builder (get arg :reviewId)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :url)) (.url builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^ReviewSnippet arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ReviewSnippet
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.reviewId arg)) (assoc :reviewId
                                     (when (.isPresent (.reviewId arg))
                                       (.get (.reviewId arg))))
      (.isPresent (.title arg))
        (assoc :title (when (.isPresent (.title arg)) (.get (.title arg))))
      (.isPresent (.url arg))
        (assoc :url (when (.isPresent (.url arg)) (.get (.url arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "ReviewSnippet\n\n<p>Encapsulates a snippet of a user review that answers a question about\nthe features of a specific place in Google Maps.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/ReviewSnippet}
   [:reviewId
    {:optional true,
     :getter-doc "The ID of the review snippet.",
     :setter-doc "The ID of the review snippet."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc "Title of the review.",
     :setter-doc "Title of the review."} [:string {:min 1, :gen/max 1}]]
   [:url
    {:optional true,
     :getter-doc "A link that corresponds to the user review on Google Maps.",
     :setter-doc "A link that corresponds to the user review on Google Maps."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.ReviewSnippet"
                          {:gcp.genai.gaos.models.interactions/ReviewSnippet
                             schema})