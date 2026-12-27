;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ActivityHandling
  {:doc "The different ways of handling user activity."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ActivityHandling"
   :gcp.dev/certification
     {:base-seed 1798406247049
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406247049 :standard 1798406247050 :stress 1798406247051}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:17:29.570192712Z"}}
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