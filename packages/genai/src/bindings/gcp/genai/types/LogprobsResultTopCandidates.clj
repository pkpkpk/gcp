;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LogprobsResultTopCandidates
  {:doc
     "A list of the top candidate tokens and their log probabilities at each decoding step. This can be\nused to see what other tokens the model considered."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.LogprobsResultTopCandidates"
   :gcp.dev/certification
     {:base-seed 1798637230551
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230551 :standard 1798637230552 :stress 1798637230553}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.569798972Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.genai.types.LogprobsResultCandidate :as
             LogprobsResultCandidate]
            [gcp.global :as global])
  (:import [com.google.genai.types LogprobsResultTopCandidates
            LogprobsResultTopCandidates$Builder]))

(declare from-edn to-edn)

(defn ^LogprobsResultTopCandidates from-edn
  [arg]
  (global/strict! :gcp.genai.types/LogprobsResultTopCandidates arg :from-edn)
  (let [builder (LogprobsResultTopCandidates/builder)]
    (when (seq (get arg :candidates))
      (.candidates builder
                   (mapv LogprobsResultCandidate/from-edn
                     (get arg :candidates))))
    (.build builder)))

(defn to-edn
  [^LogprobsResultTopCandidates arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.candidates arg))
                  (assoc :candidates
                    (when (.isPresent (.candidates arg))
                      (mapv LogprobsResultCandidate/to-edn
                        (.get (.candidates arg))))))]
      (global/strict! :gcp.genai.types/LogprobsResultTopCandidates res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A list of the top candidate tokens and their log probabilities at each decoding step. This can be\nused to see what other tokens the model considered.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LogprobsResultTopCandidates}
   [:candidates
    {:optional true,
     :getter-doc
       "The list of candidate tokens, sorted by log probability in descending order.",
     :setter-doc
       "Setter for candidates.\n\n<p>candidates: The list of candidate tokens, sorted by log probability in descending order."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/LogprobsResultCandidate]]])

(global/include-registry! "gcp.genai.types.LogprobsResultTopCandidates"
                          {:gcp.genai.types/LogprobsResultTopCandidates schema})