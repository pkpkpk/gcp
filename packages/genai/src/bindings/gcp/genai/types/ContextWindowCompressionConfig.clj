;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ContextWindowCompressionConfig
  {:doc
     "Enables context window compression -- mechanism managing model context window so it does not\nexceed given length."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ContextWindowCompressionConfig"
   :gcp.dev/certification
     {:base-seed 1798637239137
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637239137 :standard 1798637239138 :stress 1798637239139}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.141808951Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.slidingWindow arg))
                  (assoc :slidingWindow
                    (when (.isPresent (.slidingWindow arg))
                      (SlidingWindow/to-edn (.get (.slidingWindow arg)))))
                (.isPresent (.triggerTokens arg))
                  (assoc :triggerTokens
                    (when (.isPresent (.triggerTokens arg))
                      (.get (.triggerTokens arg)))))]
      (global/strict! :gcp.genai.types/ContextWindowCompressionConfig
                      res
                      :to-edn)
      res)))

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