;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageTask
  {:doc
     "Optional image task.\n\n<p>If not set, the model decides what to do from the prompt and input images."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageTask"
   :gcp.dev/certification
     {:base-seed 1798405682343
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405682343 :standard 1798405682344 :stress 1798405682345}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:04.610086730Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageTask ImageTask$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ImageTask.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ImageTask.Known} "TASK_UNSPECIFIED" "UPSCALE"
   "SVG_LAYERING" "IMAGE_TASK_UNSPECIFIED"])

(defn ^ImageTask from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageTask arg :from-edn)
  (ImageTask. arg))

(defn to-edn
  [^ImageTask arg]
  {:post [(global/strict! :gcp.genai.types/ImageTask % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Optional image task.\n\n<p>If not set, the model decides what to do from the prompt and input images.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ImageTask} "TASK_UNSPECIFIED" "UPSCALE"
   "SVG_LAYERING" "IMAGE_TASK_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ImageTask"
                          {:gcp.genai.types/ImageTask schema,
                           :gcp.genai.types/ImageTask.Known Known-schema})