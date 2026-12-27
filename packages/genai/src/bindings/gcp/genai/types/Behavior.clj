;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Behavior
  {:doc
     "Specifies the function Behavior. If not specified, the system keeps the current function call\nbehavior. This field is currently only supported by the BidiGenerateContent method."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.Behavior"
   :gcp.dev/certification
     {:base-seed 1798405505960
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405505960 :standard 1798405505961 :stress 1798405505962}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:05:08.126743704Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Behavior Behavior$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Behavior.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Behavior.Known} "UNSPECIFIED" "BLOCKING"
   "NON_BLOCKING" "BEHAVIOR_UNSPECIFIED"])

(defn ^Behavior from-edn
  [arg]
  (global/strict! :gcp.genai.types/Behavior arg :from-edn)
  (Behavior. arg))

(defn to-edn
  [^Behavior arg]
  {:post [(global/strict! :gcp.genai.types/Behavior % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Specifies the function Behavior. If not specified, the system keeps the current function call\nbehavior. This field is currently only supported by the BidiGenerateContent method.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Behavior} "UNSPECIFIED" "BLOCKING" "NON_BLOCKING"
   "BEHAVIOR_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.Behavior"
                          {:gcp.genai.types/Behavior schema,
                           :gcp.genai.types/Behavior.Known Known-schema})