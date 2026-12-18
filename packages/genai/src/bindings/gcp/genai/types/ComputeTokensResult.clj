;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ComputeTokensResult
  {:doc "Local tokenizer compute tokens result."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ComputeTokensResult"
   :gcp.dev/certification
     {:base-seed 1797534746764
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534746764 :standard 1797534746765 :stress 1797534746766}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:12:27.900706697Z"}}
  (:require [gcp.genai.types.TokensInfo :as TokensInfo]
            [gcp.global :as global])
  (:import [com.google.genai.types ComputeTokensResult
            ComputeTokensResult$Builder]))

(declare from-edn to-edn)

(defn ^ComputeTokensResult from-edn
  [arg]
  (global/strict! :gcp.genai.types/ComputeTokensResult arg :from-edn)
  (let [builder (ComputeTokensResult/builder)]
    (when (seq (get arg :tokensInfo))
      (.tokensInfo builder (mapv TokensInfo/from-edn (get arg :tokensInfo))))
    (.build builder)))

(defn to-edn
  [^ComputeTokensResult arg]
  {:post [(global/strict! :gcp.genai.types/ComputeTokensResult % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.tokensInfo arg)) (assoc :tokensInfo
                                       (when (.isPresent (.tokensInfo arg))
                                         (mapv TokensInfo/to-edn
                                           (.get (.tokensInfo arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Local tokenizer compute tokens result.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ComputeTokensResult}
   [:tokensInfo
    {:optional true,
     :getter-doc "Lists of tokens info from the input.",
     :setter-doc
       "Setter for tokensInfo.\n\n<p>tokensInfo: Lists of tokens info from the input."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/TokensInfo]]])

(global/include-registry! "gcp.genai.types.ComputeTokensResult"
                          {:gcp.genai.types/ComputeTokensResult schema})