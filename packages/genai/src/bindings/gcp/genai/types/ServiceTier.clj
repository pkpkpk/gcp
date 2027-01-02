;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ServiceTier
  {:doc "Pricing and performance service tier."
   :file-git-sha "d4641e422c4dff90fc6a62cdbbe3e0d634b64740"
   :fqcn "com.google.genai.types.ServiceTier"
   :gcp.dev/certification
     {:base-seed 1798842838018
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842838018 :standard 1798842838019 :stress 1798842838020}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:58.021921194Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ServiceTier res :to-edn)
      res)))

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