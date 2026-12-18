;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SlidingWindow
  {:doc
     "Context window will be truncated by keeping only suffix of it.\n\n<p>Context window will always be cut at start of USER role turn. System instructions and\n`BidiGenerateContentSetup.prefix_turns` will not be subject to the sliding window mechanism, they\nwill always stay at the beginning of context window."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.SlidingWindow"
   :gcp.dev/certification
     {:base-seed 1797599796084
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599796084 :standard 1797599796085 :stress 1797599796086}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:36.955661279Z"}}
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
  {:post [(global/strict! :gcp.genai.types/SlidingWindow % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.targetTokens arg)) (assoc :targetTokens
                                         (when (.isPresent (.targetTokens arg))
                                           (.get (.targetTokens arg)))))))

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