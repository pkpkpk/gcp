;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyPolicy
  {:doc "SafetyPolicy"
   :file-git-sha "c00afaf6b4b30e27ee82a8e04e548a0b8212d85c"
   :fqcn "com.google.genai.types.SafetyPolicy"
   :gcp.dev/certification
     {:base-seed 1798637222620
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637222620 :standard 1798637222621 :stress 1798637222622}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:02.622605910Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SafetyPolicy SafetyPolicy$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for SafetyPolicy.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/SafetyPolicy.Known} "SAFETY_POLICY_UNSPECIFIED"
   "FINANCIAL_TRANSACTIONS" "SENSITIVE_DATA_MODIFICATION" "COMMUNICATION_TOOL"
   "ACCOUNT_CREATION" "DATA_MODIFICATION" "USER_CONSENT_MANAGEMENT"
   "LEGAL_TERMS_AND_AGREEMENTS"])

(defn ^SafetyPolicy from-edn
  [arg]
  (global/strict! :gcp.genai.types/SafetyPolicy arg :from-edn)
  (SafetyPolicy. arg))

(defn to-edn
  [^SafetyPolicy arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/SafetyPolicy res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "SafetyPolicy",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/SafetyPolicy} "SAFETY_POLICY_UNSPECIFIED"
   "FINANCIAL_TRANSACTIONS" "SENSITIVE_DATA_MODIFICATION" "COMMUNICATION_TOOL"
   "ACCOUNT_CREATION" "DATA_MODIFICATION" "USER_CONSENT_MANAGEMENT"
   "LEGAL_TERMS_AND_AGREEMENTS"])

(global/include-registry! "gcp.genai.types.SafetyPolicy"
                          {:gcp.genai.types/SafetyPolicy schema,
                           :gcp.genai.types/SafetyPolicy.Known Known-schema})