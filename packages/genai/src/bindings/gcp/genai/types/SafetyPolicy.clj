;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyPolicy
  {:doc "SafetyPolicy"
   :file-git-sha "c00afaf6b4b30e27ee82a8e04e548a0b8212d85c"
   :fqcn "com.google.genai.types.SafetyPolicy"
   :gcp.dev/certification
     {:base-seed 1797599733048
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599733048 :standard 1797599733049 :stress 1797599733050}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:15:33.860422349Z"}}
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
  {:post [(global/strict! :gcp.genai.types/SafetyPolicy % :to-edn)]}
  (when arg (.toString arg)))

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