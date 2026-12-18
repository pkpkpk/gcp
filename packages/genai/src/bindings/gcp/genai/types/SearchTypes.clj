;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SearchTypes
  {:doc "Different types of search that can be enabled on the GoogleSearch tool."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.SearchTypes"
   :gcp.dev/certification
     {:base-seed 1797599763207
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599763207 :standard 1797599763208 :stress 1797599763209}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:04.089692114Z"}}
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
  {:post [(global/strict! :gcp.genai.types/SearchTypes % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.imageSearch arg)) (assoc :imageSearch
                                        (when (.isPresent (.imageSearch arg))
                                          (ImageSearch/to-edn
                                            (.get (.imageSearch arg)))))
      (.isPresent (.webSearch arg)) (assoc :webSearch
                                      (when (.isPresent (.webSearch arg))
                                        (WebSearch/to-edn (.get (.webSearch
                                                                  arg))))))))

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