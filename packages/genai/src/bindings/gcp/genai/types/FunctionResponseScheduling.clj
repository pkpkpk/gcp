;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseScheduling
  {:doc
     "Specifies how the response should be scheduled in the conversation. Only applicable to\nNON_BLOCKING function calls, is ignored otherwise. Defaults to WHEN_IDLE."
   :file-git-sha "29724c1c022b1b273e5785abc42679b54aae2c4e"
   :fqcn "com.google.genai.types.FunctionResponseScheduling"
   :gcp.dev/certification
     {:base-seed 1797599536134
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599536134 :standard 1797599536135 :stress 1797599536136}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:16.996539255Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FunctionResponseScheduling
            FunctionResponseScheduling$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for FunctionResponseScheduling.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/FunctionResponseScheduling.Known}
   "SCHEDULING_UNSPECIFIED" "SILENT" "WHEN_IDLE" "INTERRUPT"
   "FUNCTION_RESPONSE_SCHEDULING_UNSPECIFIED"])

(defn ^FunctionResponseScheduling from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionResponseScheduling arg :from-edn)
  (FunctionResponseScheduling. arg))

(defn to-edn
  [^FunctionResponseScheduling arg]
  {:post
     [(global/strict! :gcp.genai.types/FunctionResponseScheduling % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Specifies how the response should be scheduled in the conversation. Only applicable to\nNON_BLOCKING function calls, is ignored otherwise. Defaults to WHEN_IDLE.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/FunctionResponseScheduling}
   "SCHEDULING_UNSPECIFIED" "SILENT" "WHEN_IDLE" "INTERRUPT"
   "FUNCTION_RESPONSE_SCHEDULING_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.FunctionResponseScheduling"
                          {:gcp.genai.types/FunctionResponseScheduling schema,
                           :gcp.genai.types/FunctionResponseScheduling.Known
                             Known-schema})