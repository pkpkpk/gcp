;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TurnCompleteReason
  {:doc "The reason why the turn is complete."
   :file-git-sha "8e8146a3a8d6d37e8fe691a6f96e7fd2b055d988"
   :fqcn "com.google.genai.types.TurnCompleteReason"
   :gcp.dev/certification
     {:base-seed 1798842848813
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842848813 :standard 1798842848814 :stress 1798842848815}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:08.815944610Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TurnCompleteReason
            TurnCompleteReason$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for TurnCompleteReason.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/TurnCompleteReason.Known}
   "TURN_COMPLETE_REASON_UNSPECIFIED" "MALFORMED_FUNCTION_CALL"
   "RESPONSE_REJECTED" "NEED_MORE_INPUT" "PROHIBITED_INPUT_CONTENT"
   "IMAGE_PROHIBITED_INPUT_CONTENT"
   "INPUT_TEXT_CONTAIN_PROMINENT_PERSON_PROHIBITED" "INPUT_IMAGE_CELEBRITY"
   "INPUT_IMAGE_PHOTO_REALISTIC_CHILD_PROHIBITED" "INPUT_TEXT_NCII_PROHIBITED"
   "INPUT_OTHER" "INPUT_IP_PROHIBITED" "BLOCKLIST"
   "UNSAFE_PROMPT_FOR_IMAGE_GENERATION" "GENERATED_IMAGE_SAFETY"
   "GENERATED_CONTENT_SAFETY" "GENERATED_AUDIO_SAFETY" "GENERATED_VIDEO_SAFETY"
   "GENERATED_CONTENT_PROHIBITED" "GENERATED_CONTENT_BLOCKLIST"
   "GENERATED_IMAGE_PROHIBITED" "GENERATED_IMAGE_CELEBRITY"
   "GENERATED_IMAGE_PROMINENT_PEOPLE_DETECTED_BY_REWRITER"
   "GENERATED_IMAGE_IDENTIFIABLE_PEOPLE" "GENERATED_IMAGE_MINORS"
   "OUTPUT_IMAGE_IP_PROHIBITED" "GENERATED_OTHER" "MAX_REGENERATION_REACHED"])

(defn ^TurnCompleteReason from-edn
  [arg]
  (global/strict! :gcp.genai.types/TurnCompleteReason arg :from-edn)
  (TurnCompleteReason. arg))

(defn to-edn
  [^TurnCompleteReason arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/TurnCompleteReason res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The reason why the turn is complete.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/TurnCompleteReason}
   "TURN_COMPLETE_REASON_UNSPECIFIED" "MALFORMED_FUNCTION_CALL"
   "RESPONSE_REJECTED" "NEED_MORE_INPUT" "PROHIBITED_INPUT_CONTENT"
   "IMAGE_PROHIBITED_INPUT_CONTENT"
   "INPUT_TEXT_CONTAIN_PROMINENT_PERSON_PROHIBITED" "INPUT_IMAGE_CELEBRITY"
   "INPUT_IMAGE_PHOTO_REALISTIC_CHILD_PROHIBITED" "INPUT_TEXT_NCII_PROHIBITED"
   "INPUT_OTHER" "INPUT_IP_PROHIBITED" "BLOCKLIST"
   "UNSAFE_PROMPT_FOR_IMAGE_GENERATION" "GENERATED_IMAGE_SAFETY"
   "GENERATED_CONTENT_SAFETY" "GENERATED_AUDIO_SAFETY" "GENERATED_VIDEO_SAFETY"
   "GENERATED_CONTENT_PROHIBITED" "GENERATED_CONTENT_BLOCKLIST"
   "GENERATED_IMAGE_PROHIBITED" "GENERATED_IMAGE_CELEBRITY"
   "GENERATED_IMAGE_PROMINENT_PEOPLE_DETECTED_BY_REWRITER"
   "GENERATED_IMAGE_IDENTIFIABLE_PEOPLE" "GENERATED_IMAGE_MINORS"
   "OUTPUT_IMAGE_IP_PROHIBITED" "GENERATED_OTHER" "MAX_REGENERATION_REACHED"])

(global/include-registry! "gcp.genai.types.TurnCompleteReason"
                          {:gcp.genai.types/TurnCompleteReason schema,
                           :gcp.genai.types/TurnCompleteReason.Known
                             Known-schema})