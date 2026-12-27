;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulCriteria
  {:doc
     "NoulCriteria\n\n<p>Criteria descriptions for the `true` and `false` outcomes."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.NoulCriteria"
   :gcp.dev/certification
     {:base-seed 1798406103942
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406103942 :standard 1798406103943 :stress 1798406103944}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:15:06.235223641Z"}}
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
  {:post
     [(global/strict! :gcp.genai.gaos.models.decisions/NoulCriteria % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.falseDescription arg)) (assoc :falseDescription
                                             (when (.isPresent
                                                     (.falseDescription arg))
                                               (.get (.falseDescription arg))))
      (.isPresent (.trueDescription arg)) (assoc :trueDescription
                                            (when (.isPresent (.trueDescription
                                                                arg))
                                              (.get (.trueDescription arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "NoulCriteria\n\n<p>Criteria descriptions for the `true` and `false` outcomes.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/NoulCriteria}
   [:falseDescription
    {:optional true,
     :getter-doc
       "Optional. Optional criteria or description for the `false` outcome.",
     :setter-doc
       "Optional. Optional criteria or description for the `false` outcome."}
    [:string {:min 1, :gen/max 1}]]
   [:trueDescription
    {:optional true,
     :getter-doc
       "Optional. Optional criteria or description for the `true` outcome.",
     :setter-doc
       "Optional. Optional criteria or description for the `true` outcome."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.NoulCriteria"
                          {:gcp.genai.gaos.models.decisions/NoulCriteria
                             schema})