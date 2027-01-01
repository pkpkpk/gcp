;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RegisterFilesConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "ce0b6389330762ba649d25fc40d52b926232e7d1"
   :fqcn "com.google.genai.types.RegisterFilesConfig"
   :gcp.dev/certification
     {:base-seed 1798637245858
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637245858 :standard 1798637245859 :stress 1798637245860}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:25.869428Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.shouldReturnHttpResponse arg))
                  (assoc :shouldReturnHttpResponse
                    (when (.isPresent (.shouldReturnHttpResponse arg))
                      (.get (.shouldReturnHttpResponse arg)))))]
      (global/strict! :gcp.genai.types/RegisterFilesConfig res :to-edn)
      res)))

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