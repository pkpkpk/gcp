;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.URLCitation
  {:doc "URLCitation\n\n<p>A URL citation annotation."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.URLCitation"
   :gcp.dev/certification
     {:base-seed 1798405352974
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405352974 :standard 1798405352975 :stress 1798405352976}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:02:35.124135328Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions URLCitation
            URLCitation$Builder]))

(declare from-edn to-edn)

(defn ^URLCitation from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/URLCitation arg :from-edn)
  (let [builder (URLCitation/builder)]
    (when (some? (get arg :endIndex))
      (.endIndex builder (int (get arg :endIndex))))
    (when (some? (get arg :imageUrl)) (.imageUrl builder (get arg :imageUrl)))
    (when (some? (get arg :startIndex))
      (.startIndex builder (int (get arg :startIndex))))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :url)) (.url builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^URLCitation arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/URLCitation
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endIndex arg)) (assoc :endIndex
                                     (when (.isPresent (.endIndex arg))
                                       (.get (.endIndex arg))))
      (.isPresent (.imageUrl arg)) (assoc :imageUrl
                                     (when (.isPresent (.imageUrl arg))
                                       (.get (.imageUrl arg))))
      (.isPresent (.startIndex arg)) (assoc :startIndex
                                       (when (.isPresent (.startIndex arg))
                                         (.get (.startIndex arg))))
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
    :doc "URLCitation\n\n<p>A URL citation annotation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/URLCitation}
   [:endIndex
    {:optional true,
     :getter-doc "End of the attributed segment, exclusive.",
     :setter-doc "End of the attributed segment, exclusive."} :i32]
   [:imageUrl
    {:optional true,
     :getter-doc "The URL of the image from the source used for grounding.",
     :setter-doc "The URL of the image from the source used for grounding."}
    [:string {:min 1, :gen/max 1}]]
   [:startIndex
    {:optional true,
     :getter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes.",
     :setter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes."}
    :i32]
   [:title
    {:optional true,
     :getter-doc "The title of the URL.",
     :setter-doc "The title of the URL."} [:string {:min 1, :gen/max 1}]]
   [:type {:read-only? true} [:= "url_citation"]]
   [:url {:optional true, :getter-doc "The URL.", :setter-doc "The URL."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.URLCitation"
                          {:gcp.genai.gaos.models.interactions/URLCitation
                             schema})