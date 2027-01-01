;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ComputeTokensResult
  {:doc "Local tokenizer compute tokens result."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ComputeTokensResult"
   :gcp.dev/certification
     {:base-seed 1798637245931
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637245931 :standard 1798637245932 :stress 1798637245933}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:25.950890164Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.tokensInfo arg))
                  (assoc :tokensInfo
                    (when (.isPresent (.tokensInfo arg))
                      (mapv TokensInfo/to-edn (.get (.tokensInfo arg))))))]
      (global/strict! :gcp.genai.types/ComputeTokensResult res :to-edn)
      res)))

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