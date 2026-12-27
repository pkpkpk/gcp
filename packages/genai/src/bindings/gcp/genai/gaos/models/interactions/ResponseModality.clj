;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ResponseModality
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.ResponseModality"
   :gcp.dev/certification
     {:base-seed 1798405874328
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405874328 :standard 1798405874329 :stress 1798405874330}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:16.533268371Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ResponseModality
            ResponseModality$ResponseModalityEnum]))

(declare from-edn
         to-edn
         ResponseModalityEnum-from-edn
         ResponseModalityEnum-to-edn)

(def ResponseModalityEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/ResponseModality.ResponseModalityEnum}
   "TEXT" "IMAGE" "AUDIO" "VIDEO" "DOCUMENT"])

(defn ^ResponseModality from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ResponseModality
                  arg
                  :from-edn)
  (ResponseModality/of arg))

(defn to-edn
  [^ResponseModality arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ResponseModality
                          %
                          :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/ResponseModality} "text"
   "image" "audio" "video" "document"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.ResponseModality"
  {:gcp.genai.gaos.models.interactions/ResponseModality schema,
   :gcp.genai.gaos.models.interactions/ResponseModality.ResponseModalityEnum
     ResponseModalityEnum-schema})