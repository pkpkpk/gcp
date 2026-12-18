;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CountTokensResponse
  {:doc "Response for counting tokens."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CountTokensResponse"
   :gcp.dev/certification
     {:base-seed 1797534653197
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534653197 :standard 1797534653198 :stress 1797534653199}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:54.152743124Z"}}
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
  {:post [(global/strict! :gcp.genai.types/CountTokensResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.cachedContentTokenCount arg))
        (assoc :cachedContentTokenCount
          (when (.isPresent (.cachedContentTokenCount arg))
            (.get (.cachedContentTokenCount arg))))
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg)))))
      (.isPresent (.totalTokens arg)) (assoc :totalTokens
                                        (when (.isPresent (.totalTokens arg))
                                          (.get (.totalTokens arg)))))))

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