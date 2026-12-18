;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.MediaResolution
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.MediaResolution"
   :gcp.dev/certification
     {:base-seed 1797598474930
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598474930 :standard 1797598474931 :stress 1797598474932}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:35.784032985Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions MediaResolution
            MediaResolution$MediaResolutionEnum]))

(declare from-edn
         to-edn
         MediaResolutionEnum-from-edn
         MediaResolutionEnum-to-edn)

(def MediaResolutionEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/MediaResolution.MediaResolutionEnum}
   "LOW" "MEDIUM" "HIGH" "ULTRA_HIGH"])

(defn ^MediaResolution from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/MediaResolution
                  arg
                  :from-edn)
  (MediaResolution/of arg))

(defn to-edn
  [^MediaResolution arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/MediaResolution
                          %
                          :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/MediaResolution} "low" "medium"
   "high" "ultra_high"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.MediaResolution"
  {:gcp.genai.gaos.models.interactions/MediaResolution schema,
   :gcp.genai.gaos.models.interactions/MediaResolution.MediaResolutionEnum
     MediaResolutionEnum-schema})