;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WebSearch
  {:doc
     "Standard web search for grounding and related configurations. Only text results are returned."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.WebSearch"
   :gcp.dev/certification
     {:base-seed 1798637223397
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223397 :standard 1798637223398 :stress 1798637223399}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.399288619Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types WebSearch WebSearch$Builder]))

(declare from-edn to-edn)

(defn ^WebSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/WebSearch arg :from-edn)
  (let [builder (WebSearch/builder)] (.build builder)))

(defn to-edn
  [^WebSearch arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.genai.types/WebSearch res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Standard web search for grounding and related configurations. Only text results are returned.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/WebSearch}])

(global/include-registry! "gcp.genai.types.WebSearch"
                          {:gcp.genai.types/WebSearch schema})