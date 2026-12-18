;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DownloadMediaConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "aaf0c40d15cc9c8a128d75c7fa71c6f9fb6ea480"
   :fqcn "com.google.genai.types.DownloadMediaConfig"
   :gcp.dev/certification
     {:base-seed 1797600254501
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600254501 :standard 1797600254502 :stress 1797600254503}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:15.477350725Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types DownloadMediaConfig
            DownloadMediaConfig$Builder]))

(declare from-edn to-edn)

(defn ^DownloadMediaConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/DownloadMediaConfig arg :from-edn)
  (let [builder (DownloadMediaConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^DownloadMediaConfig arg]
  {:post [(global/strict! :gcp.genai.types/DownloadMediaConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Used to override the default configuration.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DownloadMediaConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.DownloadMediaConfig"
                          {:gcp.genai.types/DownloadMediaConfig schema})