;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WebSearch
  {:doc
     "Standard web search for grounding and related configurations. Only text results are returned."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.WebSearch"
   :gcp.dev/certification
     {:base-seed 1797599761347
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599761347 :standard 1797599761348 :stress 1797599761349}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:02.221120114Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types WebSearch WebSearch$Builder]))

(declare from-edn to-edn)

(defn ^WebSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/WebSearch arg :from-edn)
  (let [builder (WebSearch/builder)] (.build builder)))

(defn to-edn
  [^WebSearch arg]
  {:post [(global/strict! :gcp.genai.types/WebSearch % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "Standard web search for grounding and related configurations. Only text results are returned.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/WebSearch}])

(global/include-registry! "gcp.genai.types.WebSearch"
                          {:gcp.genai.types/WebSearch schema})