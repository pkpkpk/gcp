;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WhiteSpaceConfig
  {:doc "Configuration for a white space chunking algorithm."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.WhiteSpaceConfig"
   :gcp.dev/certification
     {:base-seed 1798637229680
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229680 :standard 1798637229681 :stress 1798637229682}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.684398737Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types WhiteSpaceConfig WhiteSpaceConfig$Builder]))

(declare from-edn to-edn)

(defn ^WhiteSpaceConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/WhiteSpaceConfig arg :from-edn)
  (let [builder (WhiteSpaceConfig/builder)]
    (when (some? (get arg :maxOverlapTokens))
      (.maxOverlapTokens builder (int (get arg :maxOverlapTokens))))
    (when (some? (get arg :maxTokensPerChunk))
      (.maxTokensPerChunk builder (int (get arg :maxTokensPerChunk))))
    (.build builder)))

(defn to-edn
  [^WhiteSpaceConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.maxOverlapTokens arg))
                  (assoc :maxOverlapTokens
                    (when (.isPresent (.maxOverlapTokens arg))
                      (.get (.maxOverlapTokens arg))))
                (.isPresent (.maxTokensPerChunk arg))
                  (assoc :maxTokensPerChunk
                    (when (.isPresent (.maxTokensPerChunk arg))
                      (.get (.maxTokensPerChunk arg)))))]
      (global/strict! :gcp.genai.types/WhiteSpaceConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for a white space chunking algorithm.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/WhiteSpaceConfig}
   [:maxOverlapTokens
    {:optional true,
     :getter-doc
       "Maximum number of overlapping tokens between two adjacent chunks.",
     :setter-doc
       "Setter for maxOverlapTokens.\n\n<p>maxOverlapTokens: Maximum number of overlapping tokens between two adjacent chunks."}
    :i32]
   [:maxTokensPerChunk
    {:optional true,
     :getter-doc "Maximum number of tokens per chunk.",
     :setter-doc
       "Setter for maxTokensPerChunk.\n\n<p>maxTokensPerChunk: Maximum number of tokens per chunk."}
    :i32]])

(global/include-registry! "gcp.genai.types.WhiteSpaceConfig"
                          {:gcp.genai.types/WhiteSpaceConfig schema})