;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RequestCacheControlMode
  {:doc
     "Request-level prefix caching mode. Omitting `cache_control` applies the project or platform\ndefault. This enum is not supported in Gemini platform."
   :file-git-sha "ea37441dd1c3c9480288cc6af232c50967cc29e0"
   :fqcn "com.google.genai.types.RequestCacheControlMode"
   :gcp.dev/certification
     {:base-seed 1798637225790
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225790 :standard 1798637225791 :stress 1798637225792}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.792266580Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/RequestCacheControlMode res :to-edn)
      res)))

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