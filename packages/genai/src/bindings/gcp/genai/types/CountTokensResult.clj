;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CountTokensResult
  {:doc "Local tokenizer count tokens result."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CountTokensResult"
   :gcp.dev/certification
     {:base-seed 1798637247362
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637247362 :standard 1798637247363 :stress 1798637247364}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:27.365729593Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.totalTokens arg))
                  (assoc :totalTokens
                    (when (.isPresent (.totalTokens arg))
                      (.get (.totalTokens arg)))))]
      (global/strict! :gcp.genai.types/CountTokensResult res :to-edn)
      res)))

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