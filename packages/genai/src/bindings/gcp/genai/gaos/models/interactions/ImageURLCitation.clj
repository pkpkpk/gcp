;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageURLCitation
  {:doc "ImageURLCitation\n\n<p>A URL citation annotation."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageURLCitation"
   :gcp.dev/certification
     {:base-seed 1797598442671
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598442671 :standard 1797598442672 :stress 1797598442673}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:03.488467313Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ImageURLCitation
            ImageURLCitation$Builder]))

(declare from-edn to-edn)

(defn ^ImageURLCitation from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ImageURLCitation
                  arg
                  :from-edn)
  (let [builder (ImageURLCitation/builder)]
    (when (some? (get arg :imageUrl)) (.imageUrl builder (get arg :imageUrl)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :url)) (.url builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^ImageURLCitation arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ImageURLCitation
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.imageUrl arg)) (assoc :imageUrl
                                     (when (.isPresent (.imageUrl arg))
                                       (.get (.imageUrl arg))))
      (.isPresent (.title arg))
        (assoc :title (when (.isPresent (.title arg)) (.get (.title arg))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg))
      (.isPresent (.url arg))
        (assoc :url (when (.isPresent (.url arg)) (.get (.url arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "ImageURLCitation\n\n<p>A URL citation annotation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/ImageURLCitation}
   [:imageUrl
    {:optional true,
     :getter-doc "The URL of the image from the source used for grounding.",
     :setter-doc "The URL of the image from the source used for grounding."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc "The title of the URL.",
     :setter-doc "The title of the URL."} [:string {:min 1, :gen/max 1}]]
   [:type {:read-only? true} [:= "url_citation"]]
   [:url {:optional true, :getter-doc "The URL.", :setter-doc "The URL."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.ImageURLCitation"
                          {:gcp.genai.gaos.models.interactions/ImageURLCitation
                             schema})