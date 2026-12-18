;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmBlockThreshold
  {:doc
     "The threshold for blocking content. If the harm probability exceeds this threshold, the content\nwill be blocked."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmBlockThreshold"
   :gcp.dev/certification
     {:base-seed 1797599855562
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599855562 :standard 1797599855563 :stress 1797599855564}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:36.397662817Z"}}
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