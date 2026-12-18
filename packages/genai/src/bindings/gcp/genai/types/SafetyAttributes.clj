;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyAttributes
  {:doc "Safety attributes of a GeneratedImage or the user-provided prompt."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SafetyAttributes"
   :gcp.dev/certification
     {:base-seed 1797534400271
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534400271 :standard 1797534400272 :stress 1797534400273}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:41.212374294Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SafetyAttributes SafetyAttributes$Builder]))

(declare from-edn to-edn)

(defn ^SafetyAttributes from-edn
  [arg]
  (global/strict! :gcp.genai.types/SafetyAttributes arg :from-edn)
  (let [builder (SafetyAttributes/builder)]
    (when (seq (get arg :categories))
      (.categories builder (seq (get arg :categories))))
    (when (some? (get arg :contentType))
      (.contentType builder (get arg :contentType)))
    (when (seq (get arg :scores)) (.scores builder (seq (get arg :scores))))
    (.build builder)))

(defn to-edn
  [^SafetyAttributes arg]
  {:post [(global/strict! :gcp.genai.types/SafetyAttributes % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.categories arg)) (assoc :categories
                                       (when (.isPresent (.categories arg))
                                         (seq (.get (.categories arg)))))
      (.isPresent (.contentType arg)) (assoc :contentType
                                        (when (.isPresent (.contentType arg))
                                          (.get (.contentType arg))))
      (.isPresent (.scores arg)) (assoc :scores
                                   (when (.isPresent (.scores arg))
                                     (seq (.get (.scores arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Safety attributes of a GeneratedImage or the user-provided prompt.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SafetyAttributes}
   [:categories
    {:optional true,
     :getter-doc "List of RAI categories.",
     :setter-doc
       "Setter for categories.\n\n<p>categories: List of RAI categories."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:contentType
    {:optional true,
     :getter-doc "Internal use only.",
     :setter-doc
       "Setter for contentType.\n\n<p>contentType: Internal use only."}
    [:string {:min 1, :gen/max 1}]]
   [:scores
    {:optional true,
     :getter-doc "List of scores of each categories.",
     :setter-doc
       "Setter for scores.\n\n<p>scores: List of scores of each categories."}
    [:sequential {:min 1, :gen/max 2} :f32]]])

(global/include-registry! "gcp.genai.types.SafetyAttributes"
                          {:gcp.genai.types/SafetyAttributes schema})