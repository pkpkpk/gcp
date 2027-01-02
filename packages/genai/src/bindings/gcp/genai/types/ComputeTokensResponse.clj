;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ComputeTokensResponse
  {:doc "Response for computing tokens."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ComputeTokensResponse"
   :gcp.dev/certification
     {:base-seed 1798842868792
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842868792 :standard 1798842868793 :stress 1798842868794}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:28.813327922Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.genai.types.TokensInfo :as TokensInfo]
            [gcp.global :as global])
  (:import [com.google.genai.types ComputeTokensResponse
            ComputeTokensResponse$Builder]))

(declare from-edn to-edn)

(defn ^ComputeTokensResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/ComputeTokensResponse arg :from-edn)
  (let [builder (ComputeTokensResponse/builder)]
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (when (seq (get arg :tokensInfo))
      (.tokensInfo builder (mapv TokensInfo/from-edn (get arg :tokensInfo))))
    (.build builder)))

(defn to-edn
  [^ComputeTokensResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg)))))
                (.isPresent (.tokensInfo arg))
                  (assoc :tokensInfo
                    (when (.isPresent (.tokensInfo arg))
                      (mapv TokensInfo/to-edn (.get (.tokensInfo arg))))))]
      (global/strict! :gcp.genai.types/ComputeTokensResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response for computing tokens.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ComputeTokensResponse}
   [:sdkHttpResponse
    {:optional true,
     :doc
       "Setter for sdkHttpResponse.\n\nsdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]
   [:tokensInfo
    {:optional true,
     :doc
       "Setter for tokensInfo.\n\ntokensInfo: Lists of tokens info from the input. A ComputeTokensRequest could have\nmultiple instances with a prompt in each instance. We also need to return lists of tokens\ninfo for the request with multiple instances."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/TokensInfo]]])

(global/include-registry! "gcp.genai.types.ComputeTokensResponse"
                          {:gcp.genai.types/ComputeTokensResponse schema})