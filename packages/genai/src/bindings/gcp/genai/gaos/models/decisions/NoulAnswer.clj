;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulAnswer
  {:doc "NoulAnswer\n\n<p>Calibrated result for a `NoulQuestion`."
   :file-git-sha "f3f34812e99d678f9dfa3e54931fb7e760c195ba"
   :fqcn "com.google.genai.gaos.models.decisions.NoulAnswer"
   :gcp.dev/certification
     {:base-seed 1797598575200
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598575200 :standard 1797598575201 :stress 1797598575202}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:16.095775196Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions NoulAnswer
            NoulAnswer$Builder]))

(declare from-edn to-edn)

(defn ^NoulAnswer from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/NoulAnswer arg :from-edn)
  (let [builder (NoulAnswer/builder)]
    (when (some? (get arg :confidence))
      (.confidence builder (double (get arg :confidence))))
    (when (some? (get arg :noul)) (.noul builder (double (get arg :noul))))
    (.build builder)))

(defn to-edn
  [^NoulAnswer arg]
  {:post
     [(global/strict! :gcp.genai.gaos.models.decisions/NoulAnswer % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.confidence arg)) (assoc :confidence
                                       (when (.isPresent (.confidence arg))
                                         (.get (.confidence arg))))
      (.isPresent (.noul arg))
        (assoc :noul (when (.isPresent (.noul arg)) (.get (.noul arg))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

(def schema
  [:map
   {:closed true,
    :doc "NoulAnswer\n\n<p>Calibrated result for a `NoulQuestion`.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/NoulAnswer}
   [:confidence
    {:optional true,
     :getter-doc
       "Required. Output only. Closed-world confidence score in `[0, 1]`:\n- `NoulAnswer`: `max(noul, 1 - noul)`\n- `ChoiceAnswer`: `p_max` (the probability of `choice`)\n- `ScoreAnswer`: depending on the model, either how tightly predictions\ncluster around `score`, or `p_max` (the highest probability in\n`probabilities`).",
     :setter-doc
       "Required. Output only. Closed-world confidence score in `[0, 1]`:\n- `NoulAnswer`: `max(noul, 1 - noul)`\n- `ChoiceAnswer`: `p_max` (the probability of `choice`)\n- `ScoreAnswer`: depending on the model, either how tightly predictions\ncluster around `score`, or `p_max` (the highest probability in\n`probabilities`)."}
    :f64]
   [:noul
    {:optional true,
     :getter-doc
       "Required. Output only. Calibrated probability `P(true)` in `[0, 1]`.",
     :setter-doc
       "Required. Output only. Calibrated probability `P(true)` in `[0, 1]`."}
    :f64] [:type {:read-only? true} [:= "noul"]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.NoulAnswer"
                          {:gcp.genai.gaos.models.decisions/NoulAnswer schema})