;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CountTokensResponse
  {:doc "Response for counting tokens."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CountTokensResponse"
   :gcp.dev/certification
     {:base-seed 1798842862648
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842862648 :standard 1798842862649 :stress 1798842862650}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:22.655357650Z"}}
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
     :doc
       "Setter for cachedContentTokenCount.\n\ncachedContentTokenCount: Number of tokens in the cached part of the prompt (the cached\ncontent)."}
    :i32]
   [:sdkHttpResponse
    {:optional true,
     :doc
       "Setter for sdkHttpResponse.\n\nsdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]
   [:totalTokens
    {:optional true,
     :doc "Setter for totalTokens.\n\ntotalTokens: Total number of tokens."}
    :i32]])

(global/include-registry! "gcp.genai.types.CountTokensResponse"
                          {:gcp.genai.types/CountTokensResponse schema})