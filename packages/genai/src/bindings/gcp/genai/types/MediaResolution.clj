;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MediaResolution
  {:doc
     "The token resolution at which input media content is sampled. This is used to control the\ntrade-off between the quality of the response and the number of tokens used to represent the\nmedia. A higher resolution allows the model to perceive more detail, which can lead to a more\nnuanced response, but it will also use more tokens. This does not affect the image dimensions\nsent to the model."
   :file-git-sha "db8f5b5002559246cbf87223dbc327aa1bee341c"
   :fqcn "com.google.genai.types.MediaResolution"
   :gcp.dev/certification
     {:base-seed 1798637225696
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225696 :standard 1798637225697 :stress 1798637225698}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.698238056Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/MediaResolution res :to-edn)
      res)))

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