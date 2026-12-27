;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WebSearch
  {:doc
     "Standard web search for grounding and related configurations. Only text results are returned."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.WebSearch"
   :gcp.dev/certification
     {:base-seed 1798405538881
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405538881 :standard 1798405538882 :stress 1798405538883}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:05:41.178595500Z"}}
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