;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DownloadFileConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DownloadFileConfig"
   :gcp.dev/certification
     {:base-seed 1798405884803
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405884803 :standard 1798405884804 :stress 1798405884805}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:27.039056641Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types DownloadFileConfig
            DownloadFileConfig$Builder]))

(declare from-edn to-edn)

(defn ^DownloadFileConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/DownloadFileConfig arg :from-edn)
  (let [builder (DownloadFileConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^DownloadFileConfig arg]
  {:post [(global/strict! :gcp.genai.types/DownloadFileConfig % :to-edn)]}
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
    :gcp/key :gcp.genai.types/DownloadFileConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.DownloadFileConfig"
                          {:gcp.genai.types/DownloadFileConfig schema})