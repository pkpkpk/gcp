;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseScheduling
  {:doc
     "Specifies how the response should be scheduled in the conversation. Only applicable to\nNON_BLOCKING function calls, is ignored otherwise. Defaults to WHEN_IDLE."
   :file-git-sha "29724c1c022b1b273e5785abc42679b54aae2c4e"
   :fqcn "com.google.genai.types.FunctionResponseScheduling"
   :gcp.dev/certification
     {:base-seed 1798842839710
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839710 :standard 1798842839711 :stress 1798842839712}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.713695180Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/FunctionResponseScheduling res :to-edn)
      res)))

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