;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ChoiceAnswer
  {:doc "ChoiceAnswer\n\n<p>Calibrated result for a `ChoiceQuestion`."
   :file-git-sha "f3f34812e99d678f9dfa3e54931fb7e760c195ba"
   :fqcn "com.google.genai.gaos.models.decisions.ChoiceAnswer"
   :gcp.dev/certification
     {:base-seed 1798406067592
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406067592 :standard 1798406067593 :stress 1798406067594}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:29.968940159Z"}}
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
    (when (seq (get arg :probabilities))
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