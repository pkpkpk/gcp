;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyRating
  {:doc
     "A safety rating for a piece of content. The safety rating contains the harm category and the harm\nprobability level."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.SafetyRating"
   :gcp.dev/certification
     {:base-seed 1797534537967
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534537967 :standard 1797534537968 :stress 1797534537969}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:58.892438884Z"}}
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
  {:post [(global/strict! :gcp.genai.types/SafetyRating % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.blocked arg)) (assoc :blocked
                                    (when (.isPresent (.blocked arg))
                                      (.get (.blocked arg))))
      (.isPresent (.category arg)) (assoc :category
                                     (when (.isPresent (.category arg))
                                       (HarmCategory/to-edn (.get (.category
                                                                    arg)))))
      (.isPresent (.overwrittenThreshold arg))
        (assoc :overwrittenThreshold
          (when (.isPresent (.overwrittenThreshold arg))
            (HarmBlockThreshold/to-edn (.get (.overwrittenThreshold arg)))))
      (.isPresent (.probability arg)) (assoc :probability
                                        (when (.isPresent (.probability arg))
                                          (HarmProbability/to-edn
                                            (.get (.probability arg)))))
      (.isPresent (.probabilityScore arg)) (assoc :probabilityScore
                                             (when (.isPresent
                                                     (.probabilityScore arg))
                                               (.get (.probabilityScore arg))))
      (.isPresent (.severity arg)) (assoc :severity
                                     (when (.isPresent (.severity arg))
                                       (HarmSeverity/to-edn (.get (.severity
                                                                    arg)))))
      (.isPresent (.severityScore arg)) (assoc :severityScore
                                          (when (.isPresent (.severityScore
                                                              arg))
                                            (.get (.severityScore arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A safety rating for a piece of content. The safety rating contains the harm category and the harm\nprobability level.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SafetyRating}
   [:blocked
    {:optional true,
     :getter-doc
       "Output only. Indicates whether the content was blocked because of this rating.",
     :setter-doc
       "Setter for blocked.\n\n<p>blocked: Output only. Indicates whether the content was blocked because of this rating."}
    :boolean]
   [:category
    {:optional true,
     :getter-doc "Output only. The harm category of this rating.",
     :setter-doc
       "Setter for category.\n\n<p>category: Output only. The harm category of this rating."}
    :gcp.genai.types/HarmCategory]
   [:overwrittenThreshold
    {:optional true,
     :getter-doc
       "Output only. The overwritten threshold for the safety category of Gemini 2.0 image out. If\nminors are detected in the output image, the threshold of each safety category will be\noverwritten if user sets a lower threshold. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for overwrittenThreshold.\n\n<p>overwrittenThreshold: Output only. The overwritten threshold for the safety category of\nGemini 2.0 image out. If minors are detected in the output image, the threshold of each\nsafety category will be overwritten if user sets a lower threshold. This field is not\nsupported in Gemini API."}
    :gcp.genai.types/HarmBlockThreshold]
   [:probability
    {:optional true,
     :getter-doc "Output only. The probability of harm for this category.",
     :setter-doc
       "Setter for probability.\n\n<p>probability: Output only. The probability of harm for this category."}
    :gcp.genai.types/HarmProbability]
   [:probabilityScore
    {:optional true,
     :getter-doc
       "Output only. The probability score of harm for this category. This field is not supported in\nGemini API.",
     :setter-doc
       "Setter for probabilityScore.\n\n<p>probabilityScore: Output only. The probability score of harm for this category. This field\nis not supported in Gemini API."}
    :f32]
   [:severity
    {:optional true,
     :getter-doc
       "Output only. The severity of harm for this category. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for severity.\n\n<p>severity: Output only. The severity of harm for this category. This field is not supported\nin Gemini API."}
    :gcp.genai.types/HarmSeverity]
   [:severityScore
    {:optional true,
     :getter-doc
       "Output only. The severity score of harm for this category. This field is not supported in\nGemini API.",
     :setter-doc
       "Setter for severityScore.\n\n<p>severityScore: Output only. The severity score of harm for this category. This field is\nnot supported in Gemini API."}
    :f32]])

(global/include-registry! "gcp.genai.types.SafetyRating"
                          {:gcp.genai.types/SafetyRating schema})