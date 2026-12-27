;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.BlockedReason
  {:doc "Output only. The reason why the prompt was blocked."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.BlockedReason"
   :gcp.dev/certification
     {:base-seed 1798405988408
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405988408 :standard 1798405988409 :stress 1798405988410}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:13:10.691102108Z"}}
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