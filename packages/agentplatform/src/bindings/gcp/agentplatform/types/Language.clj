;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.Language
  {:doc "The coding language supported in this environment."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.Language"
   :gcp.dev/certification
     {:base-seed 1798888671469
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671469 :standard 1798888671470 :stress 1798888671471}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.472032348Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types Language Language$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Language.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/Language.Known} "LANGUAGE_UNSPECIFIED"
   "LANGUAGE_PYTHON" "LANGUAGE_JAVASCRIPT"])

(defn ^Language from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/Language arg :from-edn)
  (Language. arg))

(defn to-edn
  [^Language arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/Language res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The coding language supported in this environment.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/Language} "LANGUAGE_UNSPECIFIED"
   "LANGUAGE_PYTHON" "LANGUAGE_JAVASCRIPT"])

(global/include-registry! "gcp.agentplatform.types.Language"
                          {:gcp.agentplatform.types/Language schema,
                           :gcp.agentplatform.types/Language.Known
                             Known-schema})