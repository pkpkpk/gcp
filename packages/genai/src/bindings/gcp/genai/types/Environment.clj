;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Environment
  {:doc "The target environment where the computer use tool operates."
   :file-git-sha "c00afaf6b4b30e27ee82a8e04e548a0b8212d85c"
   :fqcn "com.google.genai.types.Environment"
   :gcp.dev/certification
     {:base-seed 1798842841105
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842841105 :standard 1798842841106 :stress 1798842841107}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:01.108319353Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/Environment res :to-edn)
      res)))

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