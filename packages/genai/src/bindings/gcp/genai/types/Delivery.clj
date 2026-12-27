;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Delivery
  {:doc "Delivery mode for the generated content."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.Delivery"
   :gcp.dev/certification
     {:base-seed 1798406125847
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406125847 :standard 1798406125848 :stress 1798406125849}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:15:28.221814836Z"}}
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