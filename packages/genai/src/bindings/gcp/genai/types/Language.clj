;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Language
  {:doc "Programming language of the `code`."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Language"
   :gcp.dev/certification
     {:base-seed 1798405381957
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405381957 :standard 1798405381958 :stress 1798405381959}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:03:04.115181802Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Language Language$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Language.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Language.Known} "LANGUAGE_UNSPECIFIED" "PYTHON"])

(defn ^Language from-edn
  [arg]
  (global/strict! :gcp.genai.types/Language arg :from-edn)
  (Language. arg))

(defn to-edn
  [^Language arg]
  {:post [(global/strict! :gcp.genai.types/Language % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Programming language of the `code`.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Language} "LANGUAGE_UNSPECIFIED" "PYTHON"])

(global/include-registry! "gcp.genai.types.Language"
                          {:gcp.genai.types/Language schema,
                           :gcp.genai.types/Language.Known Known-schema})