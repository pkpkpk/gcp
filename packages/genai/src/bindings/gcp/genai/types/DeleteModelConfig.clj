;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteModelConfig
  {:doc "Configuration for deleting a tuned model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteModelConfig"
   :gcp.dev/certification
     {:base-seed 1797600148365
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600148365 :standard 1797600148366 :stress 1797600148367}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:29.316996257Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteModelConfig
            DeleteModelConfig$Builder]))

(declare from-edn to-edn)

(defn ^DeleteModelConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteModelConfig arg :from-edn)
  (let [builder (DeleteModelConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^DeleteModelConfig arg]
  {:post [(global/strict! :gcp.genai.types/DeleteModelConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for deleting a tuned model.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteModelConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.DeleteModelConfig"
                          {:gcp.genai.types/DeleteModelConfig schema})