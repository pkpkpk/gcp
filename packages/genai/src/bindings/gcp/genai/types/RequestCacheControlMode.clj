;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RequestCacheControlMode
  {:doc
     "Request-level prefix caching mode.\n\n<p>Omitting `cache_control` applies the project or platform default. This enum is not supported\nin Gemini platform."
   :file-git-sha "a955c64ab69a3429e13de759fc332fb7984fd05c"
   :fqcn "com.google.genai.types.RequestCacheControlMode"
   :gcp.dev/certification
     {:base-seed 1797534430438
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534430438 :standard 1797534430439 :stress 1797534430440}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:11.395817720Z"}}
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
      "Request-level prefix caching mode.\n\n<p>Omitting `cache_control` applies the project or platform default. This enum is not supported\nin Gemini platform.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/RequestCacheControlMode} "MODE_UNSPECIFIED" "OFF"
   "REQUEST_CACHE_CONTROL_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.RequestCacheControlMode"
                          {:gcp.genai.types/RequestCacheControlMode schema,
                           :gcp.genai.types/RequestCacheControlMode.Known
                             Known-schema})