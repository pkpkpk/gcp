;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageSearch
  {:doc "Image search for grounding and related configurations."
   :file-git-sha "0daefbc3ea09a341162ff95b68bf7f2e25fa41ea"
   :fqcn "com.google.genai.types.ImageSearch"
   :gcp.dev/certification
     {:base-seed 1798842842088
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842842088 :standard 1798842842089 :stress 1798842842090}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:02.090853117Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageSearch ImageSearch$Builder]))

(declare from-edn to-edn)

(defn ^ImageSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageSearch arg :from-edn)
  (let [builder (ImageSearch/builder)] (.build builder)))

(defn to-edn
  [^ImageSearch arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.genai.types/ImageSearch res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Image search for grounding and related configurations.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImageSearch}])

(global/include-registry! "gcp.genai.types.ImageSearch"
                          {:gcp.genai.types/ImageSearch schema})