;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ReviewSnippet
  {:doc
     "ReviewSnippet\n\n<p>Encapsulates a snippet of a user review that answers a question about\nthe features of a specific place in Google Maps."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.ReviewSnippet"
   :gcp.dev/certification
     {:base-seed 1797598448342
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598448342 :standard 1797598448343 :stress 1797598448344}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:09.135712144Z"}}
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