;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SlidingWindow
  {:doc
     "Context window will be truncated by keeping only suffix of it.\n\nContext window will always be cut at start of USER role turn. System instructions and\n`BidiGenerateContentSetup.prefix_turns` will not be subject to the sliding window mechanism, they\nwill always stay at the beginning of context window."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.SlidingWindow"
   :gcp.dev/certification
     {:base-seed 1798842843808
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842843808 :standard 1798842843809 :stress 1798842843810}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:03.811769887Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SlidingWindow SlidingWindow$Builder]))

(declare from-edn to-edn)

(defn ^SlidingWindow from-edn
  [arg]
  (global/strict! :gcp.genai.types/SlidingWindow arg :from-edn)
  (let [builder (SlidingWindow/builder)]
    (when (some? (get arg :targetTokens))
      (.targetTokens builder (long (get arg :targetTokens))))
    (.build builder)))

(defn to-edn
  [^SlidingWindow arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.targetTokens arg))
                  (assoc :targetTokens
                    (when (.isPresent (.targetTokens arg))
                      (.get (.targetTokens arg)))))]
      (global/strict! :gcp.genai.types/SlidingWindow res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Context window will be truncated by keeping only suffix of it.\n\nContext window will always be cut at start of USER role turn. System instructions and\n`BidiGenerateContentSetup.prefix_turns` will not be subject to the sliding window mechanism, they\nwill always stay at the beginning of context window.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SlidingWindow}
   [:targetTokens
    {:optional true,
     :doc
       "Setter for targetTokens.\n\ntargetTokens: Session reduction target -- how many tokens we should keep. Window\nshortening operation has some latency costs, so we should avoid running it on every turn.\nShould be < trigger_tokens. If not set, trigger_tokens/2 is assumed."}
    :i64]])

(global/include-registry! "gcp.genai.types.SlidingWindow"
                          {:gcp.genai.types/SlidingWindow schema})