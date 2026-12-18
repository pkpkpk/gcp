;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RegisterFilesConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "ce0b6389330762ba649d25fc40d52b926232e7d1"
   :fqcn "com.google.genai.types.RegisterFilesConfig"
   :gcp.dev/certification
     {:base-seed 1797534743675
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534743675 :standard 1797534743676 :stress 1797534743677}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:12:24.624452884Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types RegisterFilesConfig
            RegisterFilesConfig$Builder]))

(declare from-edn to-edn)

(defn ^RegisterFilesConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/RegisterFilesConfig arg :from-edn)
  (let [builder (RegisterFilesConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :shouldReturnHttpResponse))
      (.shouldReturnHttpResponse builder (get arg :shouldReturnHttpResponse)))
    (.build builder)))

(defn to-edn
  [^RegisterFilesConfig arg]
  {:post [(global/strict! :gcp.genai.types/RegisterFilesConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.shouldReturnHttpResponse arg))
        (assoc :shouldReturnHttpResponse
          (when (.isPresent (.shouldReturnHttpResponse arg))
            (.get (.shouldReturnHttpResponse arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Used to override the default configuration.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RegisterFilesConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:shouldReturnHttpResponse
    {:optional true,
     :getter-doc
       "If true, the raw HTTP response will be returned in the 'sdk_http_response' field.",
     :setter-doc
       "Setter for shouldReturnHttpResponse.\n\n<p>shouldReturnHttpResponse: If true, the raw HTTP response will be returned in the\n'sdk_http_response' field."}
    :boolean]])

(global/include-registry! "gcp.genai.types.RegisterFilesConfig"
                          {:gcp.genai.types/RegisterFilesConfig schema})