;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ProminentPeople
  {:doc
     "Controls whether prominent people (celebrities) generation is allowed. If used with\npersonGeneration, personGeneration enum would take precedence. For instance, if ALLOW_NONE is\nset, all person generation would be blocked. If this field is unspecified, the default behavior\nis to allow prominent people. This enum is not supported in Gemini API."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.ProminentPeople"
   :gcp.dev/certification
     {:base-seed 1798842844943
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842844943 :standard 1798842844944 :stress 1798842844945}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:04.946379905Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ProminentPeople ProminentPeople$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ProminentPeople.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ProminentPeople.Known}
   "PROMINENT_PEOPLE_UNSPECIFIED" "ALLOW_PROMINENT_PEOPLE"
   "BLOCK_PROMINENT_PEOPLE"])

(defn ^ProminentPeople from-edn
  [arg]
  (global/strict! :gcp.genai.types/ProminentPeople arg :from-edn)
  (ProminentPeople. arg))

(defn to-edn
  [^ProminentPeople arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ProminentPeople res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Controls whether prominent people (celebrities) generation is allowed. If used with\npersonGeneration, personGeneration enum would take precedence. For instance, if ALLOW_NONE is\nset, all person generation would be blocked. If this field is unspecified, the default behavior\nis to allow prominent people. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ProminentPeople} "PROMINENT_PEOPLE_UNSPECIFIED"
   "ALLOW_PROMINENT_PEOPLE" "BLOCK_PROMINENT_PEOPLE"])

(global/include-registry! "gcp.genai.types.ProminentPeople"
                          {:gcp.genai.types/ProminentPeople schema,
                           :gcp.genai.types/ProminentPeople.Known Known-schema})