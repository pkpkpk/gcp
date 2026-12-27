;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ComputeTokensResponse
  {:doc "Response for computing tokens."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ComputeTokensResponse"
   :gcp.dev/certification
     {:base-seed 1798406582286
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406582286 :standard 1798406582287 :stress 1798406582288}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:23:05.323564414Z"}}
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