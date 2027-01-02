;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GetFileSearchStoreConfig
  {:doc "Optional parameters for getting a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GetFileSearchStoreConfig"
   :gcp.dev/certification
     {:base-seed 1798842836800
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842836800 :standard 1798842836801 :stress 1798842836802}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.814695500Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/GetFileSearchStoreConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for getting a FileSearchStore.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GetFileSearchStoreConfig}
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.GetFileSearchStoreConfig"
                          {:gcp.genai.types/GetFileSearchStoreConfig schema})