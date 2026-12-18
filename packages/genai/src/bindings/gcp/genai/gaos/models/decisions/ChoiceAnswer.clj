;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ChoiceAnswer
  {:doc "ChoiceAnswer\n\n<p>Calibrated result for a `ChoiceQuestion`."
   :file-git-sha "f3f34812e99d678f9dfa3e54931fb7e760c195ba"
   :fqcn "com.google.genai.gaos.models.decisions.ChoiceAnswer"
   :gcp.dev/certification
     {:base-seed 1797598496405
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598496405 :standard 1797598496406 :stress 1797598496407}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:57.252556854Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions ChoiceAnswer
            ChoiceAnswer$Builder]))

(declare from-edn to-edn)

(defn ^ChoiceAnswer from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/ChoiceAnswer arg :from-edn)
  (let [builder (ChoiceAnswer/builder)]
    (when (some? (get arg :choice)) (.choice builder (get arg :choice)))
    (when (some? (get arg :confidence))
      (.confidence builder (double (get arg :confidence))))
    (when (some? (get arg :probabilities))
      (.probabilities
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :probabilities))))
    (.build builder)))

(defn to-edn
  [^ChoiceAnswer arg]
  {:post
     [(global/strict! :gcp.genai.gaos.models.decisions/ChoiceAnswer % :to-edn)]}
  (when arg
    (cond-> {:choice (when (.isPresent (.choice arg)) (.get (.choice arg))),
             :probabilities (when (.isPresent (.probabilities arg))
                              (into {}
                                    (map (fn [[k v]] [(keyword k) v]))
                                    (.get (.probabilities arg))))}
      (.isPresent (.confidence arg)) (assoc :confidence
                                       (when (.isPresent (.confidence arg))
                                         (.get (.confidence arg))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

(def schema
  [:map
   {:closed true,
    :doc "ChoiceAnswer\n\n<p>Calibrated result for a `ChoiceQuestion`.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/ChoiceAnswer}
   [:choice
    {:getter-doc
       "Required. Output only. The option ID with the highest probability.",
     :setter-doc
       "Required. Output only. The option ID with the highest probability."}
    [:string {:min 1, :gen/max 1}]]
   [:confidence
    {:optional true,
     :getter-doc
       "Required. Output only. Closed-world confidence score in `[0, 1]`:\n- `NoulAnswer`: `max(noul, 1 - noul)`\n- `ChoiceAnswer`: `p_max` (the probability of `choice`)\n- `ScoreAnswer`: depending on the model, either how tightly predictions\ncluster around `score`, or `p_max` (the highest probability in\n`probabilities`).",
     :setter-doc
       "Required. Output only. Closed-world confidence score in `[0, 1]`:\n- `NoulAnswer`: `max(noul, 1 - noul)`\n- `ChoiceAnswer`: `p_max` (the probability of `choice`)\n- `ScoreAnswer`: depending on the model, either how tightly predictions\ncluster around `score`, or `p_max` (the highest probability in\n`probabilities`)."}
    :f64]
   [:probabilities
    {:getter-doc
       "Required. Output only. Closed-world normalized probability in `[0, 1]` for each option ID.",
     :setter-doc
       "Required. Output only. Closed-world normalized probability in `[0, 1]` for each option ID."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :f64]]
   [:type {:read-only? true} [:= "choice"]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.ChoiceAnswer"
                          {:gcp.genai.gaos.models.decisions/ChoiceAnswer
                             schema})