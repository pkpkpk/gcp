;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageTask
  {:doc
     "Optional image task.\n\n<p>If not set, the model decides what to do from the prompt and input images."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageTask"
   :gcp.dev/certification
     {:base-seed 1797599837449
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599837449 :standard 1797599837450 :stress 1797599837451}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:18.264679538Z"}}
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