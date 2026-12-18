;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Delivery
  {:doc "Delivery mode for the generated content."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.Delivery"
   :gcp.dev/certification
     {:base-seed 1797600073332
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600073332 :standard 1797600073333 :stress 1797600073334}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:14.255248329Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Delivery Delivery$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Delivery.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Delivery.Known} "DELIVERY_UNSPECIFIED" "INLINE"
   "URI"])

(defn ^Delivery from-edn
  [arg]
  (global/strict! :gcp.genai.types/Delivery arg :from-edn)
  (Delivery. arg))

(defn to-edn
  [^Delivery arg]
  {:post [(global/strict! :gcp.genai.types/Delivery % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Delivery mode for the generated content.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Delivery} "DELIVERY_UNSPECIFIED" "INLINE" "URI"])

(global/include-registry! "gcp.genai.types.Delivery"
                          {:gcp.genai.types/Delivery schema,
                           :gcp.genai.types/Delivery.Known Known-schema})