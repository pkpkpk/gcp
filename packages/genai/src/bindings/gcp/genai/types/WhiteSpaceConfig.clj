;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WhiteSpaceConfig
  {:doc "Configuration for a white space chunking algorithm."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.WhiteSpaceConfig"
   :gcp.dev/certification
     {:base-seed 1797599970249
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599970249 :standard 1797599970250 :stress 1797599970251}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:31.170898829Z"}}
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
  {:post [(global/strict! :gcp.genai.types/WhiteSpaceConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.maxOverlapTokens arg)) (assoc :maxOverlapTokens
                                             (when (.isPresent
                                                     (.maxOverlapTokens arg))
                                               (.get (.maxOverlapTokens arg))))
      (.isPresent (.maxTokensPerChunk arg))
        (assoc :maxTokensPerChunk
          (when (.isPresent (.maxTokensPerChunk arg))
            (.get (.maxTokensPerChunk arg)))))))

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