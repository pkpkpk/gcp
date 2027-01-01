;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PhishBlockThreshold
  {:doc
     "Sites with confidence level chosen & above this value will be blocked from the search results.\nThis enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PhishBlockThreshold"
   :gcp.dev/certification
     {:base-seed 1798637222687
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637222687 :standard 1798637222688 :stress 1798637222689}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:02.689839358Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/PhishBlockThreshold res :to-edn)
      res)))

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