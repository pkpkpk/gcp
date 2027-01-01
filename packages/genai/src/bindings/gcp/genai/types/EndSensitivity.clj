;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EndSensitivity
  {:doc "End of speech sensitivity."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.EndSensitivity"
   :gcp.dev/certification
     {:base-seed 1798637236205
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637236205 :standard 1798637236206 :stress 1798637236207}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:16.207544786Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types EndSensitivity EndSensitivity$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for EndSensitivity.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/EndSensitivity.Known}
   "END_SENSITIVITY_UNSPECIFIED" "END_SENSITIVITY_HIGH" "END_SENSITIVITY_LOW"])

(defn ^EndSensitivity from-edn
  [arg]
  (global/strict! :gcp.genai.types/EndSensitivity arg :from-edn)
  (EndSensitivity. arg))

(defn to-edn
  [^EndSensitivity arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/EndSensitivity res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "End of speech sensitivity.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/EndSensitivity} "END_SENSITIVITY_UNSPECIFIED"
   "END_SENSITIVITY_HIGH" "END_SENSITIVITY_LOW"])

(global/include-registry! "gcp.genai.types.EndSensitivity"
                          {:gcp.genai.types/EndSensitivity schema,
                           :gcp.genai.types/EndSensitivity.Known Known-schema})