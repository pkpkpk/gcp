;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.BlockedReason
  {:doc "Output only. The reason why the prompt was blocked."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.BlockedReason"
   :gcp.dev/certification
     {:base-seed 1797534541976
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534541976 :standard 1797534541977 :stress 1797534541978}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:09:02.887796185Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types BlockedReason BlockedReason$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for BlockedReason.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/BlockedReason.Known} "BLOCKED_REASON_UNSPECIFIED"
   "SAFETY" "OTHER" "BLOCKLIST" "PROHIBITED_CONTENT" "IMAGE_SAFETY"
   "MODEL_ARMOR" "JAILBREAK"])

(defn ^BlockedReason from-edn
  [arg]
  (global/strict! :gcp.genai.types/BlockedReason arg :from-edn)
  (BlockedReason. arg))

(defn to-edn
  [^BlockedReason arg]
  {:post [(global/strict! :gcp.genai.types/BlockedReason % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Output only. The reason why the prompt was blocked.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/BlockedReason} "BLOCKED_REASON_UNSPECIFIED"
   "SAFETY" "OTHER" "BLOCKLIST" "PROHIBITED_CONTENT" "IMAGE_SAFETY"
   "MODEL_ARMOR" "JAILBREAK"])

(global/include-registry! "gcp.genai.types.BlockedReason"
                          {:gcp.genai.types/BlockedReason schema,
                           :gcp.genai.types/BlockedReason.Known Known-schema})