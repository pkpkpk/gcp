;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ComputeTokensResult
  {:doc "Local tokenizer compute tokens result."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ComputeTokensResult"
   :gcp.dev/certification
     {:base-seed 1798406564069
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406564069 :standard 1798406564070 :stress 1798406564071}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:22:46.441323863Z"}}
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