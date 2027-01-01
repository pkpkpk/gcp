;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SlidingWindow
  {:doc
     "Context window will be truncated by keeping only suffix of it.\n\n<p>Context window will always be cut at start of USER role turn. System instructions and\n`BidiGenerateContentSetup.prefix_turns` will not be subject to the sliding window mechanism, they\nwill always stay at the beginning of context window."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.SlidingWindow"
   :gcp.dev/certification
     {:base-seed 1798637224753
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637224753 :standard 1798637224754 :stress 1798637224755}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:04.757089605Z"}}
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
      "Context window will be truncated by keeping only suffix of it.\n\n<p>Context window will always be cut at start of USER role turn. System instructions and\n`BidiGenerateContentSetup.prefix_turns` will not be subject to the sliding window mechanism, they\nwill always stay at the beginning of context window.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SlidingWindow}
   [:targetTokens
    {:optional true,
     :getter-doc
       "Session reduction target -- how many tokens we should keep. Window shortening operation has\nsome latency costs, so we should avoid running it on every turn. Should be &lt; trigger_tokens.\nIf not set, trigger_tokens/2 is assumed.",
     :setter-doc
       "Setter for targetTokens.\n\n<p>targetTokens: Session reduction target -- how many tokens we should keep. Window\nshortening operation has some latency costs, so we should avoid running it on every turn.\nShould be &lt; trigger_tokens. If not set, trigger_tokens/2 is assumed."}
    :i64]])

(global/include-registry! "gcp.genai.types.SlidingWindow"
                          {:gcp.genai.types/SlidingWindow schema})