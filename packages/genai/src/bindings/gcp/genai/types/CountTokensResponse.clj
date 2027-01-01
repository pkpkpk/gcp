;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CountTokensResponse
  {:doc "Response for counting tokens."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CountTokensResponse"
   :gcp.dev/certification
     {:base-seed 1798637240968
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637240968 :standard 1798637240969 :stress 1798637240970}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:20.974456954Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types CountTokensResponse
            CountTokensResponse$Builder]))

(declare from-edn to-edn)

(defn ^CountTokensResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/CountTokensResponse arg :from-edn)
  (let [builder (CountTokensResponse/builder)]
    (when (some? (get arg :cachedContentTokenCount))
      (.cachedContentTokenCount builder
                                (int (get arg :cachedContentTokenCount))))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (when (some? (get arg :totalTokens))
      (.totalTokens builder (int (get arg :totalTokens))))
    (.build builder)))

(defn to-edn
  [^CountTokensResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.cachedContentTokenCount arg))
                  (assoc :cachedContentTokenCount
                    (when (.isPresent (.cachedContentTokenCount arg))
                      (.get (.cachedContentTokenCount arg))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg)))))
                (.isPresent (.totalTokens arg))
                  (assoc :totalTokens
                    (when (.isPresent (.totalTokens arg))
                      (.get (.totalTokens arg)))))]
      (global/strict! :gcp.genai.types/CountTokensResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response for counting tokens.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CountTokensResponse}
   [:cachedContentTokenCount
    {:optional true,
     :getter-doc
       "Number of tokens in the cached part of the prompt (the cached content).",
     :setter-doc
       "Setter for cachedContentTokenCount.\n\n<p>cachedContentTokenCount: Number of tokens in the cached part of the prompt (the cached\ncontent)."}
    :i32]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]
   [:totalTokens
    {:optional true,
     :getter-doc "Total number of tokens.",
     :setter-doc
       "Setter for totalTokens.\n\n<p>totalTokens: Total number of tokens."}
    :i32]])

(global/include-registry! "gcp.genai.types.CountTokensResponse"
                          {:gcp.genai.types/CountTokensResponse schema})