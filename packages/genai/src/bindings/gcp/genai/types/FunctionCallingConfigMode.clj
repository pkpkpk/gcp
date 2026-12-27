;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionCallingConfigMode
  {:doc "Function calling mode."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FunctionCallingConfigMode"
   :gcp.dev/certification
     {:base-seed 1798405581983
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405581983 :standard 1798405581984 :stress 1798405581985}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:06:24.136895527Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FunctionCallingConfigMode
            FunctionCallingConfigMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for FunctionCallingConfigMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/FunctionCallingConfigMode.Known}
   "MODE_UNSPECIFIED" "AUTO" "ANY" "NONE" "VALIDATED"
   "FUNCTION_CALLING_CONFIG_MODE_UNSPECIFIED"])

(defn ^FunctionCallingConfigMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionCallingConfigMode arg :from-edn)
  (FunctionCallingConfigMode. arg))

(defn to-edn
  [^FunctionCallingConfigMode arg]
  {:post
     [(global/strict! :gcp.genai.types/FunctionCallingConfigMode % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Function calling mode.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/FunctionCallingConfigMode} "MODE_UNSPECIFIED"
   "AUTO" "ANY" "NONE" "VALIDATED" "FUNCTION_CALLING_CONFIG_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.FunctionCallingConfigMode"
                          {:gcp.genai.types/FunctionCallingConfigMode schema,
                           :gcp.genai.types/FunctionCallingConfigMode.Known
                             Known-schema})