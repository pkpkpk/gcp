;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceActivityType
  {:doc "The type of the voice activity signal."
   :file-git-sha "5ffcf2b20c95bf7cd84070700383b105e849d7a3"
   :fqcn "com.google.genai.types.VoiceActivityType"
   :gcp.dev/certification
     {:base-seed 1798842857959
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842857959 :standard 1798842857960 :stress 1798842857961}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:17.962543315Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VoiceActivityType VoiceActivityType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VoiceActivityType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VoiceActivityType.Known} "TYPE_UNSPECIFIED"
   "ACTIVITY_START" "ACTIVITY_END" "VOICE_ACTIVITY_TYPE_UNSPECIFIED"])

(defn ^VoiceActivityType from-edn
  [arg]
  (global/strict! :gcp.genai.types/VoiceActivityType arg :from-edn)
  (VoiceActivityType. arg))

(defn to-edn
  [^VoiceActivityType arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/VoiceActivityType res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The type of the voice activity signal.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VoiceActivityType} "TYPE_UNSPECIFIED"
   "ACTIVITY_START" "ACTIVITY_END" "VOICE_ACTIVITY_TYPE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.VoiceActivityType"
                          {:gcp.genai.types/VoiceActivityType schema,
                           :gcp.genai.types/VoiceActivityType.Known
                             Known-schema})