;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionCallingConfigMode
  {:doc "Function calling mode."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FunctionCallingConfigMode"
   :gcp.dev/certification
     {:base-seed 1797534376249
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534376249 :standard 1797534376250 :stress 1797534376251}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:17.140708502Z"}}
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