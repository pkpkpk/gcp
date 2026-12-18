;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ScoreAnswer
  {:doc "ScoreAnswer\n\n<p>Calibrated result for a `ScoreQuestion`."
   :file-git-sha "f3f34812e99d678f9dfa3e54931fb7e760c195ba"
   :fqcn "com.google.genai.gaos.models.decisions.ScoreAnswer"
   :gcp.dev/certification
     {:base-seed 1797598499066
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598499066 :standard 1797598499067 :stress 1797598499068}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:59.928546019Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions ScoreAnswer
            ScoreAnswer$Builder]))

(declare from-edn to-edn)

(defn ^ScoreAnswer from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/ScoreAnswer arg :from-edn)
  (let [builder (ScoreAnswer/builder)]
    (when (some? (get arg :confidence))
      (.confidence builder (double (get arg :confidence))))
    (when (some? (get arg :legend))
      (.legend builder
               (into {} (map (fn [[k v]] [(name k) v])) (get arg :legend))))
    (when (some? (get arg :probabilities))
      (.probabilities
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :probabilities))))
    (when (some? (get arg :score)) (.score builder (double (get arg :score))))
    (.build builder)))

(defn to-edn
  [^ScoreAnswer arg]
  {:post
     [(global/strict! :gcp.genai.gaos.models.decisions/ScoreAnswer % :to-edn)]}
  (when arg
    (cond-> {:legend (when (.isPresent (.legend arg))
                       (into {}
                             (map (fn [[k v]] [(keyword k) v]))
                             (.get (.legend arg)))),
             :probabilities (when (.isPresent (.probabilities arg))
                              (into {}
                                    (map (fn [[k v]] [(keyword k) v]))
                                    (.get (.probabilities arg))))}
      (.isPresent (.confidence arg)) (assoc :confidence
                                       (when (.isPresent (.confidence arg))
                                         (.get (.confidence arg))))
      (.isPresent (.score arg))
        (assoc :score (when (.isPresent (.score arg)) (.get (.score arg))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

(def schema
  [:map
   {:closed true,
    :doc "ScoreAnswer\n\n<p>Calibrated result for a `ScoreQuestion`.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/ScoreAnswer}
   [:confidence
    {:optional true,
     :getter-doc
       "Required. Output only. Closed-world confidence score in `[0, 1]`:\n- `NoulAnswer`: `max(noul, 1 - noul)`\n- `ChoiceAnswer`: `p_max` (the probability of `choice`)\n- `ScoreAnswer`: depending on the model, either how tightly predictions\ncluster around `score`, or `p_max` (the highest probability in\n`probabilities`).",
     :setter-doc
       "Required. Output only. Closed-world confidence score in `[0, 1]`:\n- `NoulAnswer`: `max(noul, 1 - noul)`\n- `ChoiceAnswer`: `p_max` (the probability of `choice`)\n- `ScoreAnswer`: depending on the model, either how tightly predictions\ncluster around `score`, or `p_max` (the highest probability in\n`probabilities`)."}
    :f64]
   [:legend
    {:getter-doc
       "Required. Output only. Rubric description for each non-empty 0-based level index.",
     :setter-doc
       "Required. Output only. Rubric description for each non-empty 0-based level index."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:probabilities
    {:getter-doc
       "Required. Output only. Closed-world normalized probability in `[0, 1]` for each 0-based level\nindex.",
     :setter-doc
       "Required. Output only. Closed-world normalized probability in `[0, 1]` for each 0-based level\nindex."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :f64]]
   [:score
    {:optional true,
     :getter-doc
       "Required. Output only. Probability-weighted expected score (`sum_k k * probability_k`).",
     :setter-doc
       "Required. Output only. Probability-weighted expected score (`sum_k k * probability_k`)."}
    :f64] [:type {:read-only? true} [:= "score"]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.ScoreAnswer"
                          {:gcp.genai.gaos.models.decisions/ScoreAnswer schema})