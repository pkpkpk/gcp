;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageSearch
  {:doc "Image search for grounding and related configurations."
   :file-git-sha "0daefbc3ea09a341162ff95b68bf7f2e25fa41ea"
   :fqcn "com.google.genai.types.ImageSearch"
   :gcp.dev/certification
     {:base-seed 1797534354856
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534354856 :standard 1797534354857 :stress 1797534354858}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:55.748055570Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageSearch ImageSearch$Builder]))

(declare from-edn to-edn)

(defn ^ImageSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageSearch arg :from-edn)
  (let [builder (ImageSearch/builder)] (.build builder)))

(defn to-edn
  [^ImageSearch arg]
  {:post [(global/strict! :gcp.genai.types/ImageSearch % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc "Image search for grounding and related configurations.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImageSearch}])

(global/include-registry! "gcp.genai.types.ImageSearch"
                          {:gcp.genai.types/ImageSearch schema})