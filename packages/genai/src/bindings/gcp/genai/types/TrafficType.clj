;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TrafficType
  {:doc
     "Output only. The traffic type for this request. This enum is not supported in Gemini API."
   :file-git-sha "7af0777878476d8b84442583446c65d4c4ab1b57"
   :fqcn "com.google.genai.types.TrafficType"
   :gcp.dev/certification
     {:base-seed 1797534266510
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534266510 :standard 1797534266511 :stress 1797534266512}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:27.343232247Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TrafficType TrafficType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for TrafficType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/TrafficType.Known} "TRAFFIC_TYPE_UNSPECIFIED"
   "ON_DEMAND" "ON_DEMAND_PRIORITY" "ON_DEMAND_FLEX" "ON_DEMAND_OFFPEAK"
   "PROVISIONED_THROUGHPUT"])

(defn ^TrafficType from-edn
  [arg]
  (global/strict! :gcp.genai.types/TrafficType arg :from-edn)
  (TrafficType. arg))

(defn to-edn
  [^TrafficType arg]
  {:post [(global/strict! :gcp.genai.types/TrafficType % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Output only. The traffic type for this request. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/TrafficType} "TRAFFIC_TYPE_UNSPECIFIED"
   "ON_DEMAND" "ON_DEMAND_PRIORITY" "ON_DEMAND_FLEX" "ON_DEMAND_OFFPEAK"
   "PROVISIONED_THROUGHPUT"])

(global/include-registry! "gcp.genai.types.TrafficType"
                          {:gcp.genai.types/TrafficType schema,
                           :gcp.genai.types/TrafficType.Known Known-schema})