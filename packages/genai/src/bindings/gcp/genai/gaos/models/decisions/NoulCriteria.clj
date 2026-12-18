;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulCriteria
  {:doc
     "NoulCriteria\n\n<p>Criteria descriptions for the `true` and `false` outcomes."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.NoulCriteria"
   :gcp.dev/certification
     {:base-seed 1797598512513
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598512513 :standard 1797598512514 :stress 1797598512515}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:13.356402387Z"}}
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