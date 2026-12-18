;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GetOperationConfig
  {:doc ""
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.GetOperationConfig"
   :gcp.dev/certification
     {:base-seed 1797600163550
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600163550 :standard 1797600163551 :stress 1797600163552}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:44.496095865Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types GetOperationConfig
            GetOperationConfig$Builder]))

(declare from-edn to-edn)

(defn ^GetOperationConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GetOperationConfig arg :from-edn)
  (let [builder (GetOperationConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^GetOperationConfig arg]
  {:post [(global/strict! :gcp.genai.types/GetOperationConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GetOperationConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.GetOperationConfig"
                          {:gcp.genai.types/GetOperationConfig schema})