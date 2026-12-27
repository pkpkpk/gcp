;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ServiceTier
  {:doc "Pricing and performance service tier."
   :file-git-sha "d4641e422c4dff90fc6a62cdbbe3e0d634b64740"
   :fqcn "com.google.genai.types.ServiceTier"
   :gcp.dev/certification
     {:base-seed 1798405321333
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405321333 :standard 1798405321334 :stress 1798405321335}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:02:03.455828143Z"}}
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