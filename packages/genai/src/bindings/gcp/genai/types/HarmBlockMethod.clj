;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmBlockMethod
  {:doc
     "The method for blocking content. If not specified, the default behavior is to use the probability\nscore. This enum is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmBlockMethod"
   :gcp.dev/certification
     {:base-seed 1798842845227
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842845227 :standard 1798842845228 :stress 1798842845229}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:05.229439107Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/HarmBlockMethod res :to-edn)
      res)))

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