;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ServiceTier
  {:doc "Pricing and performance service tier."
   :file-git-sha "d4641e422c4dff90fc6a62cdbbe3e0d634b64740"
   :fqcn "com.google.genai.types.ServiceTier"
   :gcp.dev/certification
     {:base-seed 1797598556986
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598556986 :standard 1797598556987 :stress 1797598556988}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:57.830141444Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ServiceTier ServiceTier$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ServiceTier.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ServiceTier.Known} "UNSPECIFIED" "FLEX" "STANDARD"
   "PRIORITY" "SERVICE_TIER_UNSPECIFIED"])

(defn ^ServiceTier from-edn
  [arg]
  (global/strict! :gcp.genai.types/ServiceTier arg :from-edn)
  (ServiceTier. arg))

(defn to-edn
  [^ServiceTier arg]
  {:post [(global/strict! :gcp.genai.types/ServiceTier % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Pricing and performance service tier.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ServiceTier} "UNSPECIFIED" "FLEX" "STANDARD"
   "PRIORITY" "SERVICE_TIER_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ServiceTier"
                          {:gcp.genai.types/ServiceTier schema,
                           :gcp.genai.types/ServiceTier.Known Known-schema})