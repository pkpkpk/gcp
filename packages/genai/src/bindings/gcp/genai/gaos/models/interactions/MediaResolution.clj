;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.MediaResolution
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.MediaResolution"
   :gcp.dev/certification
     {:base-seed 1798405904970
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405904970 :standard 1798405904971 :stress 1798405904972}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:47.167069219Z"}}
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