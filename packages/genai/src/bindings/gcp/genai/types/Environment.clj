;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Environment
  {:doc "The target environment where the computer use tool operates."
   :file-git-sha "c00afaf6b4b30e27ee82a8e04e548a0b8212d85c"
   :fqcn "com.google.genai.types.Environment"
   :gcp.dev/certification
     {:base-seed 1798405486778
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405486778 :standard 1798405486779 :stress 1798405486780}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:04:48.948771091Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Environment Environment$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Environment.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Environment.Known} "ENVIRONMENT_UNSPECIFIED"
   "ENVIRONMENT_BROWSER" "ENVIRONMENT_MOBILE" "ENVIRONMENT_DESKTOP"])

(defn ^Environment from-edn
  [arg]
  (global/strict! :gcp.genai.types/Environment arg :from-edn)
  (Environment. arg))

(defn to-edn
  [^Environment arg]
  {:post [(global/strict! :gcp.genai.types/Environment % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The target environment where the computer use tool operates.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Environment} "ENVIRONMENT_UNSPECIFIED"
   "ENVIRONMENT_BROWSER" "ENVIRONMENT_MOBILE" "ENVIRONMENT_DESKTOP"])

(global/include-registry! "gcp.genai.types.Environment"
                          {:gcp.genai.types/Environment schema,
                           :gcp.genai.types/Environment.Known Known-schema})