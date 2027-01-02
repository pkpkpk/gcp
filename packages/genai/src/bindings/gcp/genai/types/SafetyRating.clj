;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyRating
  {:doc
     "A safety rating for a piece of content. The safety rating contains the harm category and the harm\nprobability level."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.SafetyRating"
   :gcp.dev/certification
     {:base-seed 1798842851227
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842851227 :standard 1798842851228 :stress 1798842851229}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:11.256820222Z"}}
  (:refer-clojure :only [assoc cond-> declare defn float get let some? when])
  (:require [gcp.genai.types.HarmBlockThreshold :as HarmBlockThreshold]
            [gcp.genai.types.HarmCategory :as HarmCategory]
            [gcp.genai.types.HarmProbability :as HarmProbability]
            [gcp.genai.types.HarmSeverity :as HarmSeverity]
            [gcp.global :as global])
  (:import [com.google.genai.types SafetyRating SafetyRating$Builder]))

(declare from-edn to-edn)

(defn ^SafetyRating from-edn
  [arg]
  (global/strict! :gcp.genai.types/SafetyRating arg :from-edn)
  (let [builder (SafetyRating/builder)]
    (when (some? (get arg :blocked)) (.blocked builder (get arg :blocked)))
    (when (some? (get arg :category))
      (.category builder (HarmCategory/from-edn (get arg :category))))
    (when (some? (get arg :overwrittenThreshold))
      (.overwrittenThreshold builder
                             (HarmBlockThreshold/from-edn
                               (get arg :overwrittenThreshold))))
    (when (some? (get arg :probability))
      (.probability builder (HarmProbability/from-edn (get arg :probability))))
    (when (some? (get arg :probabilityScore))
      (.probabilityScore builder (float (get arg :probabilityScore))))
    (when (some? (get arg :severity))
      (.severity builder (HarmSeverity/from-edn (get arg :severity))))
    (when (some? (get arg :severityScore))
      (.severityScore builder (float (get arg :severityScore))))
    (.build builder)))

(defn to-edn
  [^SafetyRating arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.blocked arg)) (assoc :blocked
                                              (when (.isPresent (.blocked arg))
                                                (.get (.blocked arg))))
                (.isPresent (.category arg))
                  (assoc :category
                    (when (.isPresent (.category arg))
                      (HarmCategory/to-edn (.get (.category arg)))))
                (.isPresent (.overwrittenThreshold arg))
                  (assoc :overwrittenThreshold
                    (when (.isPresent (.overwrittenThreshold arg))
                      (HarmBlockThreshold/to-edn (.get (.overwrittenThreshold
                                                         arg)))))
                (.isPresent (.probability arg))
                  (assoc :probability
                    (when (.isPresent (.probability arg))
                      (HarmProbability/to-edn (.get (.probability arg)))))
                (.isPresent (.probabilityScore arg))
                  (assoc :probabilityScore
                    (when (.isPresent (.probabilityScore arg))
                      (.get (.probabilityScore arg))))
                (.isPresent (.severity arg))
                  (assoc :severity
                    (when (.isPresent (.severity arg))
                      (HarmSeverity/to-edn (.get (.severity arg)))))
                (.isPresent (.severityScore arg))
                  (assoc :severityScore
                    (when (.isPresent (.severityScore arg))
                      (.get (.severityScore arg)))))]
      (global/strict! :gcp.genai.types/SafetyRating res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A safety rating for a piece of content. The safety rating contains the harm category and the harm\nprobability level.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SafetyRating}
   [:blocked
    {:optional true,
     :doc
       "Setter for blocked.\n\nblocked: Output only. Indicates whether the content was blocked because of this rating."}
    :boolean]
   [:category
    {:optional true,
     :doc
       "Setter for category.\n\ncategory: Output only. The harm category of this rating."}
    :gcp.genai.types/HarmCategory]
   [:overwrittenThreshold
    {:optional true,
     :doc
       "Setter for overwrittenThreshold.\n\noverwrittenThreshold: Output only. The overwritten threshold for the safety category of\nGemini 2.0 image out. If minors are detected in the output image, the threshold of each\nsafety category will be overwritten if user sets a lower threshold. This field is not\nsupported in Gemini API."}
    :gcp.genai.types/HarmBlockThreshold]
   [:probability
    {:optional true,
     :doc
       "Setter for probability.\n\nprobability: Output only. The probability of harm for this category."}
    :gcp.genai.types/HarmProbability]
   [:probabilityScore
    {:optional true,
     :doc
       "Setter for probabilityScore.\n\nprobabilityScore: Output only. The probability score of harm for this category. This field\nis not supported in Gemini API."}
    :f32]
   [:severity
    {:optional true,
     :doc
       "Setter for severity.\n\nseverity: Output only. The severity of harm for this category. This field is not supported\nin Gemini API."}
    :gcp.genai.types/HarmSeverity]
   [:severityScore
    {:optional true,
     :doc
       "Setter for severityScore.\n\nseverityScore: Output only. The severity score of harm for this category. This field is\nnot supported in Gemini API."}
    :f32]])

(global/include-registry! "gcp.genai.types.SafetyRating"
                          {:gcp.genai.types/SafetyRating schema})