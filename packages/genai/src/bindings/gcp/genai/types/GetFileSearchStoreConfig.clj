;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GetFileSearchStoreConfig
  {:doc "Optional parameters for getting a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GetFileSearchStoreConfig"
   :gcp.dev/certification
     {:base-seed 1797534224699
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534224699 :standard 1797534224700 :stress 1797534224701}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:03:45.605927297Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types GetFileSearchStoreConfig
            GetFileSearchStoreConfig$Builder]))

(declare from-edn to-edn)

(defn ^GetFileSearchStoreConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GetFileSearchStoreConfig arg :from-edn)
  (let [builder (GetFileSearchStoreConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^GetFileSearchStoreConfig arg]
  {:post [(global/strict! :gcp.genai.types/GetFileSearchStoreConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for getting a FileSearchStore.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GetFileSearchStoreConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.GetFileSearchStoreConfig"
                          {:gcp.genai.types/GetFileSearchStoreConfig schema})