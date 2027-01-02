;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulCriteria
  {:doc
     "NoulCriteria\n\nCriteria descriptions for the `true` and `false` outcomes."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.NoulCriteria"
   :gcp.dev/certification
     {:base-seed 1798842858412
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842858412 :standard 1798842858413 :stress 1798842858414}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:18.416211311Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions NoulCriteria
            NoulCriteria$Builder]))

(declare from-edn to-edn)

(defn ^NoulCriteria from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/NoulCriteria arg :from-edn)
  (let [builder (NoulCriteria/builder)]
    (when (some? (get arg :falseDescription))
      (.falseDescription builder (get arg :falseDescription)))
    (when (some? (get arg :trueDescription))
      (.trueDescription builder (get arg :trueDescription)))
    (.build builder)))

(defn to-edn
  [^NoulCriteria arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.falseDescription arg))
                  (assoc :falseDescription
                    (when (.isPresent (.falseDescription arg))
                      (.get (.falseDescription arg))))
                (.isPresent (.trueDescription arg))
                  (assoc :trueDescription
                    (when (.isPresent (.trueDescription arg))
                      (.get (.trueDescription arg)))))]
      (global/strict! :gcp.genai.gaos.models.decisions/NoulCriteria res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "NoulCriteria\n\nCriteria descriptions for the `true` and `false` outcomes.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/NoulCriteria}
   [:falseDescription
    {:optional true,
     :doc "Optional. Optional criteria or description for the `false` outcome."}
    [:string {:min 1, :gen/max 1}]]
   [:trueDescription
    {:optional true,
     :doc "Optional. Optional criteria or description for the `true` outcome."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.NoulCriteria"
                          {:gcp.genai.gaos.models.decisions/NoulCriteria
                             schema})