;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MediaResolution
  {:doc
     "The token resolution at which input media content is sampled. This is used to control the\ntrade-off between the quality of the response and the number of tokens used to represent the\nmedia. A higher resolution allows the model to perceive more detail, which can lead to a more\nnuanced response, but it will also use more tokens. This does not affect the image dimensions\nsent to the model."
   :file-git-sha "db8f5b5002559246cbf87223dbc327aa1bee341c"
   :fqcn "com.google.genai.types.MediaResolution"
   :gcp.dev/certification
     {:base-seed 1797599842901
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599842901 :standard 1797599842902 :stress 1797599842903}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:23.726268353Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types MediaResolution MediaResolution$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for MediaResolution.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/MediaResolution.Known}
   "MEDIA_RESOLUTION_UNSPECIFIED" "MEDIA_RESOLUTION_LOW"
   "MEDIA_RESOLUTION_MEDIUM" "MEDIA_RESOLUTION_HIGH"])

(defn ^MediaResolution from-edn
  [arg]
  (global/strict! :gcp.genai.types/MediaResolution arg :from-edn)
  (MediaResolution. arg))

(defn to-edn
  [^MediaResolution arg]
  {:post [(global/strict! :gcp.genai.types/MediaResolution % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The token resolution at which input media content is sampled. This is used to control the\ntrade-off between the quality of the response and the number of tokens used to represent the\nmedia. A higher resolution allows the model to perceive more detail, which can lead to a more\nnuanced response, but it will also use more tokens. This does not affect the image dimensions\nsent to the model.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/MediaResolution} "MEDIA_RESOLUTION_UNSPECIFIED"
   "MEDIA_RESOLUTION_LOW" "MEDIA_RESOLUTION_MEDIUM" "MEDIA_RESOLUTION_HIGH"])

(global/include-registry! "gcp.genai.types.MediaResolution"
                          {:gcp.genai.types/MediaResolution schema,
                           :gcp.genai.types/MediaResolution.Known Known-schema})