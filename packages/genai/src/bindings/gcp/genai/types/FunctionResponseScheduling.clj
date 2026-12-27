;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseScheduling
  {:doc
     "Specifies how the response should be scheduled in the conversation. Only applicable to\nNON_BLOCKING function calls, is ignored otherwise. Defaults to WHEN_IDLE."
   :file-git-sha "29724c1c022b1b273e5785abc42679b54aae2c4e"
   :fqcn "com.google.genai.types.FunctionResponseScheduling"
   :gcp.dev/certification
     {:base-seed 1798405433487
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405433487 :standard 1798405433488 :stress 1798405433489}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:03:56.086415087Z"}}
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