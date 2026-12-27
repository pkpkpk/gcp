;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Background
  {:doc "Background transparency mode for generated images."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.Background"
   :gcp.dev/certification
     {:base-seed 1798405675331
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405675331 :standard 1798405675332 :stress 1798405675333}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:07:57.514277369Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Background Background$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Background.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Background.Known} "BACKGROUND_UNSPECIFIED" "AUTO"
   "TRANSPARENT" "OPAQUE"])

(defn ^Background from-edn
  [arg]
  (global/strict! :gcp.genai.types/Background arg :from-edn)
  (Background. arg))

(defn to-edn
  [^Background arg]
  {:post [(global/strict! :gcp.genai.types/Background % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Background transparency mode for generated images.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Background} "BACKGROUND_UNSPECIFIED" "AUTO"
   "TRANSPARENT" "OPAQUE"])

(global/include-registry! "gcp.genai.types.Background"
                          {:gcp.genai.types/Background schema,
                           :gcp.genai.types/Background.Known Known-schema})