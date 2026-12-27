;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InteractionStatus
  {:doc "The different activity states of the live session."
   :file-git-sha "8259f12284375218b940a9ac71c9aaef09f92da5"
   :fqcn "com.google.genai.types.InteractionStatus"
   :gcp.dev/certification
     {:base-seed 1798405833459
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405833459 :standard 1798405833460 :stress 1798405833461}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:10:35.731598513Z"}}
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