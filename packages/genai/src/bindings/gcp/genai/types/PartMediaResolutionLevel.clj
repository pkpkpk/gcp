;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PartMediaResolutionLevel
  {:doc "The tokenization quality used for given media."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PartMediaResolutionLevel"
   :gcp.dev/certification
     {:base-seed 1798842839330
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839330 :standard 1798842839331 :stress 1798842839332}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.332785362Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types PartMediaResolutionLevel
            PartMediaResolutionLevel$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for PartMediaResolutionLevel.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/PartMediaResolutionLevel.Known}
   "MEDIA_RESOLUTION_UNSPECIFIED" "MEDIA_RESOLUTION_LOW"
   "MEDIA_RESOLUTION_MEDIUM" "MEDIA_RESOLUTION_HIGH"
   "MEDIA_RESOLUTION_ULTRA_HIGH" "PART_MEDIA_RESOLUTION_LEVEL_UNSPECIFIED"])

(defn ^PartMediaResolutionLevel from-edn
  [arg]
  (global/strict! :gcp.genai.types/PartMediaResolutionLevel arg :from-edn)
  (PartMediaResolutionLevel. arg))

(defn to-edn
  [^PartMediaResolutionLevel arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/PartMediaResolutionLevel res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The tokenization quality used for given media.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/PartMediaResolutionLevel}
   "MEDIA_RESOLUTION_UNSPECIFIED" "MEDIA_RESOLUTION_LOW"
   "MEDIA_RESOLUTION_MEDIUM" "MEDIA_RESOLUTION_HIGH"
   "MEDIA_RESOLUTION_ULTRA_HIGH" "PART_MEDIA_RESOLUTION_LEVEL_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.PartMediaResolutionLevel"
                          {:gcp.genai.types/PartMediaResolutionLevel schema,
                           :gcp.genai.types/PartMediaResolutionLevel.Known
                             Known-schema})