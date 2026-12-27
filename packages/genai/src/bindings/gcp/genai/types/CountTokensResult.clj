;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CountTokensResult
  {:doc "Local tokenizer count tokens result."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CountTokensResult"
   :gcp.dev/certification
     {:base-seed 1798406632028
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406632028 :standard 1798406632029 :stress 1798406632030}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:23:54.446725847Z"}}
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