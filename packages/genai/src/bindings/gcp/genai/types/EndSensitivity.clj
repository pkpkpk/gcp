;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EndSensitivity
  {:doc "End of speech sensitivity."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.EndSensitivity"
   :gcp.dev/certification
     {:base-seed 1798406042479
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406042479 :standard 1798406042480 :stress 1798406042481}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:04.771795838Z"}}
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
  {:post [(global/strict! :gcp.genai.types/EndSensitivity % :to-edn)]}
  (when arg (.toString arg)))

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