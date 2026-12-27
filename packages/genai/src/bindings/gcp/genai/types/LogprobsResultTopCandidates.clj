;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LogprobsResultTopCandidates
  {:doc
     "A list of the top candidate tokens and their log probabilities at each decoding step. This can be\nused to see what other tokens the model considered."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.LogprobsResultTopCandidates"
   :gcp.dev/certification
     {:base-seed 1798405966620
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405966620 :standard 1798405966621 :stress 1798405966622}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:12:48.860951864Z"}}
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
  {:post
     [(global/strict! :gcp.genai.types/LogprobsResultTopCandidates % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.candidates arg)) (assoc :candidates
                                       (when (.isPresent (.candidates arg))
                                         (mapv LogprobsResultCandidate/to-edn
                                           (.get (.candidates arg))))))))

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