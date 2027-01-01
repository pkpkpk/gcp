;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SearchTypes
  {:doc "Different types of search that can be enabled on the GoogleSearch tool."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.SearchTypes"
   :gcp.dev/certification
     {:base-seed 1798637223431
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223431 :standard 1798637223432 :stress 1798637223433}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.435685169Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.ImageSearch :as ImageSearch]
            [gcp.genai.types.WebSearch :as WebSearch]
            [gcp.global :as global])
  (:import [com.google.genai.types SearchTypes SearchTypes$Builder]))

(declare from-edn to-edn)

(defn ^SearchTypes from-edn
  [arg]
  (global/strict! :gcp.genai.types/SearchTypes arg :from-edn)
  (let [builder (SearchTypes/builder)]
    (when (some? (get arg :imageSearch))
      (.imageSearch builder (ImageSearch/from-edn (get arg :imageSearch))))
    (when (some? (get arg :webSearch))
      (.webSearch builder (WebSearch/from-edn (get arg :webSearch))))
    (.build builder)))

(defn to-edn
  [^SearchTypes arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.imageSearch arg))
                  (assoc :imageSearch
                    (when (.isPresent (.imageSearch arg))
                      (ImageSearch/to-edn (.get (.imageSearch arg)))))
                (.isPresent (.webSearch arg))
                  (assoc :webSearch
                    (when (.isPresent (.webSearch arg))
                      (WebSearch/to-edn (.get (.webSearch arg))))))]
      (global/strict! :gcp.genai.types/SearchTypes res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Different types of search that can be enabled on the GoogleSearch tool.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SearchTypes}
   [:imageSearch
    {:optional true,
     :getter-doc
       "Optional. Setting this field enables image search. Image bytes are returned.",
     :setter-doc
       "Setter for imageSearch.\n\n<p>imageSearch: Optional. Setting this field enables image search. Image bytes are returned."}
    :gcp.genai.types/ImageSearch]
   [:webSearch
    {:optional true,
     :getter-doc
       "Optional. Setting this field enables web search. Only text results are returned.",
     :setter-doc
       "Setter for webSearch.\n\n<p>webSearch: Optional. Setting this field enables web search. Only text results are\nreturned."}
    :gcp.genai.types/WebSearch]])

(global/include-registry! "gcp.genai.types.SearchTypes"
                          {:gcp.genai.types/SearchTypes schema})