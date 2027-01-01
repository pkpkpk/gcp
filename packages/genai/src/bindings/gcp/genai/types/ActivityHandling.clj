;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ActivityHandling
  {:doc "The different ways of handling user activity."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ActivityHandling"
   :gcp.dev/certification
     {:base-seed 1798637239210
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637239210 :standard 1798637239211 :stress 1798637239212}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.212107042Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ActivityHandling res :to-edn)
      res)))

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