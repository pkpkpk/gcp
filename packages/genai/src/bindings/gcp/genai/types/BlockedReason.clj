;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.BlockedReason
  {:doc "Output only. The reason why the prompt was blocked."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.BlockedReason"
   :gcp.dev/certification
     {:base-seed 1798637231182
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637231182 :standard 1798637231183 :stress 1798637231184}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:11.184707347Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/BlockedReason res :to-edn)
      res)))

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