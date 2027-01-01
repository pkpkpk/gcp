;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CreateEmbeddingsBatchJobConfig
  {:doc "Config for optional parameters."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CreateEmbeddingsBatchJobConfig"
   :gcp.dev/certification
     {:base-seed 1798637243340
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637243340 :standard 1798637243341 :stress 1798637243342}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:23.350771326Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types CreateEmbeddingsBatchJobConfig
            CreateEmbeddingsBatchJobConfig$Builder]))

(declare from-edn to-edn)

(defn ^CreateEmbeddingsBatchJobConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/CreateEmbeddingsBatchJobConfig arg :from-edn)
  (let [builder (CreateEmbeddingsBatchJobConfig/builder)]
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^CreateEmbeddingsBatchJobConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/CreateEmbeddingsBatchJobConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for optional parameters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CreateEmbeddingsBatchJobConfig}
   [:displayName
    {:optional true,
     :getter-doc "The user-defined name of this BatchJob.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: The user-defined name of this BatchJob."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.CreateEmbeddingsBatchJobConfig"
                          {:gcp.genai.types/CreateEmbeddingsBatchJobConfig
                             schema})