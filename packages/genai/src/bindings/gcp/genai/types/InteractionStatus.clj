;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InteractionStatus
  {:doc "The different activity states of the live session."
   :file-git-sha "8259f12284375218b940a9ac71c9aaef09f92da5"
   :fqcn "com.google.genai.types.InteractionStatus"
   :gcp.dev/certification
     {:base-seed 1798842848785
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842848785 :standard 1798842848786 :stress 1798842848787}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:08.788529450Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/InteractionStatus res :to-edn)
      res)))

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