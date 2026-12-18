;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PhishBlockThreshold
  {:doc
     "Sites with confidence level chosen & above this value will be blocked from the search results.\nThis enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PhishBlockThreshold"
   :gcp.dev/certification
     {:base-seed 1797599736623
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599736623 :standard 1797599736624 :stress 1797599736625}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:15:37.443181417Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types PhishBlockThreshold
            PhishBlockThreshold$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for PhishBlockThreshold.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/PhishBlockThreshold.Known}
   "PHISH_BLOCK_THRESHOLD_UNSPECIFIED" "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_HIGH_AND_ABOVE" "BLOCK_HIGHER_AND_ABOVE"
   "BLOCK_VERY_HIGH_AND_ABOVE" "BLOCK_ONLY_EXTREMELY_HIGH"])

(defn ^PhishBlockThreshold from-edn
  [arg]
  (global/strict! :gcp.genai.types/PhishBlockThreshold arg :from-edn)
  (PhishBlockThreshold. arg))

(defn to-edn
  [^PhishBlockThreshold arg]
  {:post [(global/strict! :gcp.genai.types/PhishBlockThreshold % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Sites with confidence level chosen & above this value will be blocked from the search results.\nThis enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/PhishBlockThreshold}
   "PHISH_BLOCK_THRESHOLD_UNSPECIFIED" "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_HIGH_AND_ABOVE" "BLOCK_HIGHER_AND_ABOVE"
   "BLOCK_VERY_HIGH_AND_ABOVE" "BLOCK_ONLY_EXTREMELY_HIGH"])

(global/include-registry! "gcp.genai.types.PhishBlockThreshold"
                          {:gcp.genai.types/PhishBlockThreshold schema,
                           :gcp.genai.types/PhishBlockThreshold.Known
                             Known-schema})