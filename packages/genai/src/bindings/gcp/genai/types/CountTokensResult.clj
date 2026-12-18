;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CountTokensResult
  {:doc "Local tokenizer count tokens result."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CountTokensResult"
   :gcp.dev/certification
     {:base-seed 1797600307677
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600307677 :standard 1797600307678 :stress 1797600307679}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:25:08.645367047Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types CountTokensResult
            CountTokensResult$Builder]))

(declare from-edn to-edn)

(defn ^CountTokensResult from-edn
  [arg]
  (global/strict! :gcp.genai.types/CountTokensResult arg :from-edn)
  (let [builder (CountTokensResult/builder)]
    (when (some? (get arg :totalTokens))
      (.totalTokens builder (int (get arg :totalTokens))))
    (.build builder)))

(defn to-edn
  [^CountTokensResult arg]
  {:post [(global/strict! :gcp.genai.types/CountTokensResult % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.totalTokens arg)) (assoc :totalTokens
                                        (when (.isPresent (.totalTokens arg))
                                          (.get (.totalTokens arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Local tokenizer count tokens result.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CountTokensResult}
   [:totalTokens
    {:optional true,
     :getter-doc "The total number of tokens.",
     :setter-doc
       "Setter for totalTokens.\n\n<p>totalTokens: The total number of tokens."}
    :i32]])

(global/include-registry! "gcp.genai.types.CountTokensResult"
                          {:gcp.genai.types/CountTokensResult schema})