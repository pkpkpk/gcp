;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LogprobsResultCandidate
  {:doc "A single token and its associated log probability."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.LogprobsResultCandidate"
   :gcp.dev/certification
     {:base-seed 1797534530199
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534530199 :standard 1797534530200 :stress 1797534530201}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:51.266421139Z"}}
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
  {:post [(global/strict! :gcp.genai.types/LogprobsResultCandidate % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.logProbability arg)) (assoc :logProbability
                                           (when (.isPresent (.logProbability
                                                               arg))
                                             (.get (.logProbability arg))))
      (.isPresent (.token arg))
        (assoc :token (when (.isPresent (.token arg)) (.get (.token arg))))
      (.isPresent (.tokenId arg)) (assoc :tokenId
                                    (when (.isPresent (.tokenId arg))
                                      (.get (.tokenId arg)))))))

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