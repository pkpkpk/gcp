;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyAttributes
  {:doc "Safety attributes of a GeneratedImage or the user-provided prompt."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SafetyAttributes"
   :gcp.dev/certification
     {:base-seed 1798842844363
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842844363 :standard 1798842844364 :stress 1798842844365}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:04.382395457Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.categories arg))
                  (assoc :categories
                    (when (.isPresent (.categories arg))
                      (seq (.get (.categories arg)))))
                (.isPresent (.contentType arg)) (assoc :contentType
                                                  (when (.isPresent
                                                          (.contentType arg))
                                                    (.get (.contentType arg))))
                (.isPresent (.scores arg)) (assoc :scores
                                             (when (.isPresent (.scores arg))
                                               (seq (.get (.scores arg))))))]
      (global/strict! :gcp.genai.types/SafetyAttributes res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Safety attributes of a GeneratedImage or the user-provided prompt.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SafetyAttributes}
   [:categories
    {:optional true,
     :doc "Setter for categories.\n\ncategories: List of RAI categories."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:contentType
    {:optional true,
     :doc "Setter for contentType.\n\ncontentType: Internal use only."}
    [:string {:min 1, :gen/max 1}]]
   [:scores
    {:optional true,
     :doc "Setter for scores.\n\nscores: List of scores of each categories."}
    [:sequential {:min 1, :gen/max 2} :f32]]])

(global/include-registry! "gcp.genai.types.SafetyAttributes"
                          {:gcp.genai.types/SafetyAttributes schema})