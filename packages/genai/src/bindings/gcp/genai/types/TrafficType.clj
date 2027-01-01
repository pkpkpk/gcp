;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TrafficType
  {:doc
     "Output only. The traffic type for this request. This enum is not supported in Gemini API."
   :file-git-sha "7af0777878476d8b84442583446c65d4c4ab1b57"
   :fqcn "com.google.genai.types.TrafficType"
   :gcp.dev/certification
     {:base-seed 1798637220266
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220266 :standard 1798637220267 :stress 1798637220268}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.268398770Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/TrafficType res :to-edn)
      res)))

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