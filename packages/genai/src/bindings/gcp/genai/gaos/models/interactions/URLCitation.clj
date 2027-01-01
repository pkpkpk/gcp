;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.URLCitation
  {:doc "URLCitation\n\n<p>A URL citation annotation."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.URLCitation"
   :gcp.dev/certification
     {:base-seed 1798637220574
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220574 :standard 1798637220575 :stress 1798637220576}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.580202046Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.endIndex arg))
                  (assoc :endIndex
                    (when (.isPresent (.endIndex arg)) (.get (.endIndex arg))))
                (.isPresent (.imageUrl arg))
                  (assoc :imageUrl
                    (when (.isPresent (.imageUrl arg)) (.get (.imageUrl arg))))
                (.isPresent (.startIndex arg)) (assoc :startIndex
                                                 (when (.isPresent (.startIndex
                                                                     arg))
                                                   (.get (.startIndex arg))))
                (.isPresent (.title arg)) (assoc :title
                                            (when (.isPresent (.title arg))
                                              (.get (.title arg))))
                (some->> (.type arg)
                         (not= ""))
                  (assoc :type (.type arg))
                (.isPresent (.url arg)) (assoc :url
                                          (when (.isPresent (.url arg))
                                            (.get (.url arg)))))]
      (global/strict! :gcp.genai.gaos.models.interactions/URLCitation
                      res
                      :to-edn)
      res)))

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