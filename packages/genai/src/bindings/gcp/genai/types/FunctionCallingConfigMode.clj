;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionCallingConfigMode
  {:doc "Function calling mode."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FunctionCallingConfigMode"
   :gcp.dev/certification
     {:base-seed 1798842842857
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842842857 :standard 1798842842858 :stress 1798842842859}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:02.859987656Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/FunctionCallingConfigMode res :to-edn)
      res)))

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