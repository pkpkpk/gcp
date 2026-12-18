;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ActivityHandling
  {:doc "The different ways of handling user activity."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ActivityHandling"
   :gcp.dev/certification
     {:base-seed 1797600109679
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600109679 :standard 1797600109680 :stress 1797600109681}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:50.615587759Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ActivityHandling ActivityHandling$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ActivityHandling.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ActivityHandling.Known}
   "ACTIVITY_HANDLING_UNSPECIFIED" "START_OF_ACTIVITY_INTERRUPTS"
   "NO_INTERRUPTION"])

(defn ^ActivityHandling from-edn
  [arg]
  (global/strict! :gcp.genai.types/ActivityHandling arg :from-edn)
  (ActivityHandling. arg))

(defn to-edn
  [^ActivityHandling arg]
  {:post [(global/strict! :gcp.genai.types/ActivityHandling % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The different ways of handling user activity.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ActivityHandling} "ACTIVITY_HANDLING_UNSPECIFIED"
   "START_OF_ACTIVITY_INTERRUPTS" "NO_INTERRUPTION"])

(global/include-registry! "gcp.genai.types.ActivityHandling"
                          {:gcp.genai.types/ActivityHandling schema,
                           :gcp.genai.types/ActivityHandling.Known
                             Known-schema})