;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RequestCacheControlMode
  {:doc
     "Request-level prefix caching mode. Omitting `cache_control` applies the project or platform\ndefault. This enum is not supported in Gemini platform."
   :file-git-sha "ea37441dd1c3c9480288cc6af232c50967cc29e0"
   :fqcn "com.google.genai.types.RequestCacheControlMode"
   :gcp.dev/certification
     {:base-seed 1798405705236
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405705236 :standard 1798405705237 :stress 1798405705238}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:27.414145184Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RequestCacheControlMode
            RequestCacheControlMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for RequestCacheControlMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/RequestCacheControlMode.Known} "MODE_UNSPECIFIED"
   "OFF" "REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED"])

(defn ^RequestCacheControlMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/RequestCacheControlMode arg :from-edn)
  (RequestCacheControlMode. arg))

(defn to-edn
  [^RequestCacheControlMode arg]
  {:post [(global/strict! :gcp.genai.types/RequestCacheControlMode % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Request-level prefix caching mode. Omitting `cache_control` applies the project or platform\ndefault. This enum is not supported in Gemini platform.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/RequestCacheControlMode} "MODE_UNSPECIFIED" "OFF"
   "REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.RequestCacheControlMode"
                          {:gcp.genai.types/RequestCacheControlMode schema,
                           :gcp.genai.types/RequestCacheControlMode.Known
                             Known-schema})