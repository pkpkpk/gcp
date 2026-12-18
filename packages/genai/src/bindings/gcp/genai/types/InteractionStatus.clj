;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InteractionStatus
  {:doc "The different activity states of the live session."
   :file-git-sha "8259f12284375218b940a9ac71c9aaef09f92da5"
   :fqcn "com.google.genai.types.InteractionStatus"
   :gcp.dev/certification
     {:base-seed 1797534490435
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534490435 :standard 1797534490436 :stress 1797534490437}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:11.354118961Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types InteractionStatus InteractionStatus$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for InteractionStatus.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/InteractionStatus.Known}
   "INTERACTION_STATUS_UNSPECIFIED" "IN_PROGRESS" "REQUIRES_ACTION" "IDLE"])

(defn ^InteractionStatus from-edn
  [arg]
  (global/strict! :gcp.genai.types/InteractionStatus arg :from-edn)
  (InteractionStatus. arg))

(defn to-edn
  [^InteractionStatus arg]
  {:post [(global/strict! :gcp.genai.types/InteractionStatus % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The different activity states of the live session.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/InteractionStatus}
   "INTERACTION_STATUS_UNSPECIFIED" "IN_PROGRESS" "REQUIRES_ACTION" "IDLE"])

(global/include-registry! "gcp.genai.types.InteractionStatus"
                          {:gcp.genai.types/InteractionStatus schema,
                           :gcp.genai.types/InteractionStatus.Known
                             Known-schema})