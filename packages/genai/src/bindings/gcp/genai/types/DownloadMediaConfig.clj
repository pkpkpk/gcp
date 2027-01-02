;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DownloadMediaConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "aaf0c40d15cc9c8a128d75c7fa71c6f9fb6ea480"
   :fqcn "com.google.genai.types.DownloadMediaConfig"
   :gcp.dev/certification
     {:base-seed 1798842867475
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842867475 :standard 1798842867476 :stress 1798842867477}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:27.487196678Z"}}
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
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.DownloadMediaConfig"
                          {:gcp.genai.types/DownloadMediaConfig schema})