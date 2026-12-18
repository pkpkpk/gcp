;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ComputeTokensResponse
  {:doc "Response for computing tokens."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ComputeTokensResponse"
   :gcp.dev/certification
     {:base-seed 1797534754745
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534754745 :standard 1797534754746 :stress 1797534754747}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:12:35.709286678Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ComputeTokensResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg)))))
      (.isPresent (.tokensInfo arg)) (assoc :tokensInfo
                                       (when (.isPresent (.tokensInfo arg))
                                         (mapv TokensInfo/to-edn
                                           (.get (.tokensInfo arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Response for computing tokens.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ComputeTokensResponse}
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]
   [:tokensInfo
    {:optional true,
     :getter-doc
       "Lists of tokens info from the input. A ComputeTokensRequest could have multiple instances with\na prompt in each instance. We also need to return lists of tokens info for the request with\nmultiple instances.",
     :setter-doc
       "Setter for tokensInfo.\n\n<p>tokensInfo: Lists of tokens info from the input. A ComputeTokensRequest could have\nmultiple instances with a prompt in each instance. We also need to return lists of tokens\ninfo for the request with multiple instances."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/TokensInfo]]])

(global/include-registry! "gcp.genai.types.ComputeTokensResponse"
                          {:gcp.genai.types/ComputeTokensResponse schema})