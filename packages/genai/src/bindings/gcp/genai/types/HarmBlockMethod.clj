;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmBlockMethod
  {:doc
     "The method for blocking content. If not specified, the default behavior is to use the probability\nscore. This enum is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmBlockMethod"
   :gcp.dev/certification
     {:base-seed 1797534433466
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534433466 :standard 1797534433467 :stress 1797534433468}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:14.378480675Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HarmBlockMethod HarmBlockMethod$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for HarmBlockMethod.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/HarmBlockMethod.Known}
   "HARM_BLOCK_METHOD_UNSPECIFIED" "SEVERITY" "PROBABILITY"])

(defn ^HarmBlockMethod from-edn
  [arg]
  (global/strict! :gcp.genai.types/HarmBlockMethod arg :from-edn)
  (HarmBlockMethod. arg))

(defn to-edn
  [^HarmBlockMethod arg]
  {:post [(global/strict! :gcp.genai.types/HarmBlockMethod % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The method for blocking content. If not specified, the default behavior is to use the probability\nscore. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/HarmBlockMethod} "HARM_BLOCK_METHOD_UNSPECIFIED"
   "SEVERITY" "PROBABILITY"])

(global/include-registry! "gcp.genai.types.HarmBlockMethod"
                          {:gcp.genai.types/HarmBlockMethod schema,
                           :gcp.genai.types/HarmBlockMethod.Known Known-schema})