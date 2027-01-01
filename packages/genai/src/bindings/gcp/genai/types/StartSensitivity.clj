;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.StartSensitivity
  {:doc "Start of speech sensitivity."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.StartSensitivity"
   :gcp.dev/certification
     {:base-seed 1798637239228
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637239228 :standard 1798637239229 :stress 1798637239230}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.230728722Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types StartSensitivity StartSensitivity$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for StartSensitivity.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/StartSensitivity.Known}
   "START_SENSITIVITY_UNSPECIFIED" "START_SENSITIVITY_HIGH"
   "START_SENSITIVITY_LOW"])

(defn ^StartSensitivity from-edn
  [arg]
  (global/strict! :gcp.genai.types/StartSensitivity arg :from-edn)
  (StartSensitivity. arg))

(defn to-edn
  [^StartSensitivity arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/StartSensitivity res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Start of speech sensitivity.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/StartSensitivity} "START_SENSITIVITY_UNSPECIFIED"
   "START_SENSITIVITY_HIGH" "START_SENSITIVITY_LOW"])

(global/include-registry! "gcp.genai.types.StartSensitivity"
                          {:gcp.genai.types/StartSensitivity schema,
                           :gcp.genai.types/StartSensitivity.Known
                             Known-schema})