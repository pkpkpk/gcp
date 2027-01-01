;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulAnswer
  {:doc "NoulAnswer\n\n<p>Calibrated result for a `NoulQuestion`."
   :file-git-sha "f3f34812e99d678f9dfa3e54931fb7e760c195ba"
   :fqcn "com.google.genai.gaos.models.decisions.NoulAnswer"
   :gcp.dev/certification
     {:base-seed 1798637241564
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241564 :standard 1798637241565 :stress 1798637241566}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.568466454Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let not= some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.confidence arg)) (assoc :confidence
                                                 (when (.isPresent (.confidence
                                                                     arg))
                                                   (.get (.confidence arg))))
                (.isPresent (.noul arg)) (assoc :noul
                                           (when (.isPresent (.noul arg))
                                             (.get (.noul arg))))
                (some->> (.type arg)
                         (not= ""))
                  (assoc :type (.type arg)))]
      (global/strict! :gcp.genai.gaos.models.decisions/NoulAnswer res :to-edn)
      res)))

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