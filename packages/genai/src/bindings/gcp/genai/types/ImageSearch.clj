;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageSearch
  {:doc "Image search for grounding and related configurations."
   :file-git-sha "0daefbc3ea09a341162ff95b68bf7f2e25fa41ea"
   :fqcn "com.google.genai.types.ImageSearch"
   :gcp.dev/certification
     {:base-seed 1798405535751
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405535751 :standard 1798405535752 :stress 1798405535753}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:05:37.935869350Z"}}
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