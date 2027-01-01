;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GetBatchJobConfig
  {:doc "Optional parameters."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GetBatchJobConfig"
   :gcp.dev/certification
     {:base-seed 1798637245632
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637245632 :standard 1798637245633 :stress 1798637245634}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:25.642249846Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types GetBatchJobConfig
            GetBatchJobConfig$Builder]))

(declare from-edn to-edn)

(defn ^GetBatchJobConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GetBatchJobConfig arg :from-edn)
  (let [builder (GetBatchJobConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^GetBatchJobConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/GetBatchJobConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GetBatchJobConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.GetBatchJobConfig"
                          {:gcp.genai.types/GetBatchJobConfig schema})