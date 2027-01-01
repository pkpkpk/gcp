;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FinishReason
  {:doc
     "Output only. The reason why the model stopped generating tokens. If empty, the model has not\nstopped generating."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.FinishReason"
   :gcp.dev/certification
     {:base-seed 1798637230473
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230473 :standard 1798637230474 :stress 1798637230475}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.475581807Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/FinishReason res :to-edn)
      res)))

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