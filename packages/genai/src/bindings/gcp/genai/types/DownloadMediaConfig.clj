;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DownloadMediaConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "aaf0c40d15cc9c8a128d75c7fa71c6f9fb6ea480"
   :fqcn "com.google.genai.types.DownloadMediaConfig"
   :gcp.dev/certification
     {:base-seed 1798637245050
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637245050 :standard 1798637245051 :stress 1798637245052}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:25.061724673Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/DownloadMediaConfig res :to-edn)
      res)))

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