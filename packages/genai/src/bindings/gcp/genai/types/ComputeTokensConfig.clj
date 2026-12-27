;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ComputeTokensConfig
  {:doc "Optional parameters for computing tokens."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ComputeTokensConfig"
   :gcp.dev/certification
     {:base-seed 1798406526416
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406526416 :standard 1798406526417 :stress 1798406526418}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:22:08.881106740Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types ComputeTokensConfig
            ComputeTokensConfig$Builder]))

(declare from-edn to-edn)

(defn ^ComputeTokensConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ComputeTokensConfig arg :from-edn)
  (let [builder (ComputeTokensConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^ComputeTokensConfig arg]
  {:post [(global/strict! :gcp.genai.types/ComputeTokensConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for computing tokens.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ComputeTokensConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.ComputeTokensConfig"
                          {:gcp.genai.types/ComputeTokensConfig schema})