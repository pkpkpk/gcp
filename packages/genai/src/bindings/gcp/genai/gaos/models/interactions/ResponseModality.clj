;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ResponseModality
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.ResponseModality"
   :gcp.dev/certification
     {:base-seed 1798637229527
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229527 :standard 1798637229528 :stress 1798637229529}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.529731360Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.interactions/ResponseModality
                      res
                      :to-edn)
      res)))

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