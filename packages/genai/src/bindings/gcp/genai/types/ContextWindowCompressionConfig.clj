;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ContextWindowCompressionConfig
  {:doc
     "Enables context window compression -- mechanism managing model context window so it does not\nexceed given length."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ContextWindowCompressionConfig"
   :gcp.dev/certification
     {:base-seed 1797534611832
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534611832 :standard 1797534611833 :stress 1797534611834}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:12.788765116Z"}}
  (:require [gcp.genai.types.SlidingWindow :as SlidingWindow]
            [gcp.global :as global])
  (:import [com.google.genai.types ContextWindowCompressionConfig
            ContextWindowCompressionConfig$Builder]))

(declare from-edn to-edn)

(defn ^ContextWindowCompressionConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ContextWindowCompressionConfig arg :from-edn)
  (let [builder (ContextWindowCompressionConfig/builder)]
    (when (some? (get arg :slidingWindow))
      (.slidingWindow builder
                      (SlidingWindow/from-edn (get arg :slidingWindow))))
    (when (some? (get arg :triggerTokens))
      (.triggerTokens builder (long (get arg :triggerTokens))))
    (.build builder)))

(defn to-edn
  [^ContextWindowCompressionConfig arg]
  {:post [(global/strict! :gcp.genai.types/ContextWindowCompressionConfig
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.slidingWindow arg))
        (assoc :slidingWindow
          (when (.isPresent (.slidingWindow arg))
            (SlidingWindow/to-edn (.get (.slidingWindow arg)))))
      (.isPresent (.triggerTokens arg)) (assoc :triggerTokens
                                          (when (.isPresent (.triggerTokens
                                                              arg))
                                            (.get (.triggerTokens arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Enables context window compression -- mechanism managing model context window so it does not\nexceed given length.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ContextWindowCompressionConfig}
   [:slidingWindow
    {:optional true,
     :getter-doc "Sliding window compression mechanism.",
     :setter-doc
       "Setter for slidingWindow.\n\n<p>slidingWindow: Sliding window compression mechanism."}
    :gcp.genai.types/SlidingWindow]
   [:triggerTokens
    {:optional true,
     :getter-doc
       "Number of tokens (before running turn) that triggers context window compression mechanism.",
     :setter-doc
       "Setter for triggerTokens.\n\n<p>triggerTokens: Number of tokens (before running turn) that triggers context window\ncompression mechanism."}
    :i64]])

(global/include-registry! "gcp.genai.types.ContextWindowCompressionConfig"
                          {:gcp.genai.types/ContextWindowCompressionConfig
                             schema})