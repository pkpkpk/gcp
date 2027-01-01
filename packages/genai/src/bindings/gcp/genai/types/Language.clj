;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Language
  {:doc "Programming language of the `code`."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Language"
   :gcp.dev/certification
     {:base-seed 1798637220866
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220866 :standard 1798637220867 :stress 1798637220868}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.868591673Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/Language res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Programming language of the `code`.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Language} "LANGUAGE_UNSPECIFIED" "PYTHON"])

(global/include-registry! "gcp.genai.types.Language"
                          {:gcp.genai.types/Language schema,
                           :gcp.genai.types/Language.Known Known-schema})