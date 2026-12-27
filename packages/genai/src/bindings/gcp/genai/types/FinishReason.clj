;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FinishReason
  {:doc
     "Output only. The reason why the model stopped generating tokens. If empty, the model has not\nstopped generating."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.FinishReason"
   :gcp.dev/certification
     {:base-seed 1798405959961
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405959961 :standard 1798405959962 :stress 1798405959963}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:12:42.211930222Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FinishReason FinishReason$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for FinishReason.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/FinishReason.Known} "FINISH_REASON_UNSPECIFIED"
   "STOP" "MAX_TOKENS" "SAFETY" "RECITATION" "LANGUAGE" "OTHER" "BLOCKLIST"
   "PROHIBITED_CONTENT" "SPII" "MALFORMED_FUNCTION_CALL" "IMAGE_SAFETY"
   "IMAGE_PROHIBITED_CONTENT" "IMAGE_OTHER" "NO_IMAGE" "IMAGE_RECITATION"
   "UNEXPECTED_TOOL_CALL" "TOO_MANY_TOOL_CALLS" "MISSING_THOUGHT_SIGNATURE"
   "MALFORMED_RESPONSE" "ESCALATION" "PUP_LIMITED_DISABLED" "CONTINUATION"
   "MODEL_ARMOR"])

(defn ^FinishReason from-edn
  [arg]
  (global/strict! :gcp.genai.types/FinishReason arg :from-edn)
  (FinishReason. arg))

(defn to-edn
  [^FinishReason arg]
  {:post [(global/strict! :gcp.genai.types/FinishReason % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Output only. The reason why the model stopped generating tokens. If empty, the model has not\nstopped generating.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/FinishReason} "FINISH_REASON_UNSPECIFIED" "STOP"
   "MAX_TOKENS" "SAFETY" "RECITATION" "LANGUAGE" "OTHER" "BLOCKLIST"
   "PROHIBITED_CONTENT" "SPII" "MALFORMED_FUNCTION_CALL" "IMAGE_SAFETY"
   "IMAGE_PROHIBITED_CONTENT" "IMAGE_OTHER" "NO_IMAGE" "IMAGE_RECITATION"
   "UNEXPECTED_TOOL_CALL" "TOO_MANY_TOOL_CALLS" "MISSING_THOUGHT_SIGNATURE"
   "MALFORMED_RESPONSE" "ESCALATION" "PUP_LIMITED_DISABLED" "CONTINUATION"
   "MODEL_ARMOR"])

(global/include-registry! "gcp.genai.types.FinishReason"
                          {:gcp.genai.types/FinishReason schema,
                           :gcp.genai.types/FinishReason.Known Known-schema})