;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmBlockThreshold
  {:doc
     "The threshold for blocking content. If the harm probability exceeds this threshold, the content\nwill be blocked."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmBlockThreshold"
   :gcp.dev/certification
     {:base-seed 1798405715462
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405715462 :standard 1798405715463 :stress 1798405715464}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:37.722958491Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HarmBlockThreshold
            HarmBlockThreshold$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for HarmBlockThreshold.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/HarmBlockThreshold.Known}
   "HARM_BLOCK_THRESHOLD_UNSPECIFIED" "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_ONLY_HIGH" "BLOCK_NONE" "OFF"])

(defn ^HarmBlockThreshold from-edn
  [arg]
  (global/strict! :gcp.genai.types/HarmBlockThreshold arg :from-edn)
  (HarmBlockThreshold. arg))

(defn to-edn
  [^HarmBlockThreshold arg]
  {:post [(global/strict! :gcp.genai.types/HarmBlockThreshold % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The threshold for blocking content. If the harm probability exceeds this threshold, the content\nwill be blocked.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/HarmBlockThreshold}
   "HARM_BLOCK_THRESHOLD_UNSPECIFIED" "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_ONLY_HIGH" "BLOCK_NONE" "OFF"])

(global/include-registry! "gcp.genai.types.HarmBlockThreshold"
                          {:gcp.genai.types/HarmBlockThreshold schema,
                           :gcp.genai.types/HarmBlockThreshold.Known
                             Known-schema})