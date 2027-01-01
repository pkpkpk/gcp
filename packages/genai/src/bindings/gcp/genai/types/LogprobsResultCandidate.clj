;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LogprobsResultCandidate
  {:doc "A single token and its associated log probability."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.LogprobsResultCandidate"
   :gcp.dev/certification
     {:base-seed 1798637230502
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230502 :standard 1798637230503 :stress 1798637230504}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.520292482Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types LogprobsResultCandidate
            LogprobsResultCandidate$Builder]))

(declare from-edn to-edn)

(defn ^LogprobsResultCandidate from-edn
  [arg]
  (global/strict! :gcp.genai.types/LogprobsResultCandidate arg :from-edn)
  (let [builder (LogprobsResultCandidate/builder)]
    (when (some? (get arg :logProbability))
      (.logProbability builder (float (get arg :logProbability))))
    (when (some? (get arg :token)) (.token builder (get arg :token)))
    (when (some? (get arg :tokenId))
      (.tokenId builder (int (get arg :tokenId))))
    (.build builder)))

(defn to-edn
  [^LogprobsResultCandidate arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.logProbability arg))
                  (assoc :logProbability
                    (when (.isPresent (.logProbability arg))
                      (.get (.logProbability arg))))
                (.isPresent (.token arg)) (assoc :token
                                            (when (.isPresent (.token arg))
                                              (.get (.token arg))))
                (.isPresent (.tokenId arg)) (assoc :tokenId
                                              (when (.isPresent (.tokenId arg))
                                                (.get (.tokenId arg)))))]
      (global/strict! :gcp.genai.types/LogprobsResultCandidate res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A single token and its associated log probability.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LogprobsResultCandidate}
   [:logProbability
    {:optional true,
     :getter-doc
       "The log probability of this token. A higher value indicates that the model was more confident\nin this token. The log probability can be used to assess the relative likelihood of different\ntokens and to identify when the model is uncertain.",
     :setter-doc
       "Setter for logProbability.\n\n<p>logProbability: The log probability of this token. A higher value indicates that the model\nwas more confident in this token. The log probability can be used to assess the relative\nlikelihood of different tokens and to identify when the model is uncertain."}
    :f32]
   [:token
    {:optional true,
     :getter-doc "The token's string representation.",
     :setter-doc
       "Setter for token.\n\n<p>token: The token's string representation."}
    [:string {:min 1, :gen/max 1}]]
   [:tokenId
    {:optional true,
     :getter-doc
       "The token's numerical ID. While the `token` field provides the string representation of the\ntoken, the `token_id` is the numerical representation that the model uses internally. This can\nbe useful for developers who want to build custom logic based on the model's vocabulary.",
     :setter-doc
       "Setter for tokenId.\n\n<p>tokenId: The token's numerical ID. While the `token` field provides the string\nrepresentation of the token, the `token_id` is the numerical representation that the model\nuses internally. This can be useful for developers who want to build custom logic based on\nthe model's vocabulary."}
    :i32]])

(global/include-registry! "gcp.genai.types.LogprobsResultCandidate"
                          {:gcp.genai.types/LogprobsResultCandidate schema})