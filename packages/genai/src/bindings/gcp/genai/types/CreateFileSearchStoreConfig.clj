;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CreateFileSearchStoreConfig
  {:doc "Optional parameters for creating a file search store."
   :file-git-sha "aaf0c40d15cc9c8a128d75c7fa71c6f9fb6ea480"
   :fqcn "com.google.genai.types.CreateFileSearchStoreConfig"
   :gcp.dev/certification
     {:base-seed 1798637241044
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241044 :standard 1798637241045 :stress 1798637241046}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.053121689Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types CreateFileSearchStoreConfig
            CreateFileSearchStoreConfig$Builder]))

(declare from-edn to-edn)

(defn ^CreateFileSearchStoreConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/CreateFileSearchStoreConfig arg :from-edn)
  (let [builder (CreateFileSearchStoreConfig/builder)]
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :embeddingModel))
      (.embeddingModel builder (get arg :embeddingModel)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^CreateFileSearchStoreConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.embeddingModel arg))
                  (assoc :embeddingModel
                    (when (.isPresent (.embeddingModel arg))
                      (.get (.embeddingModel arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/CreateFileSearchStoreConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for creating a file search store.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CreateFileSearchStoreConfig}
   [:displayName
    {:optional true,
     :getter-doc "The human-readable display name for the file search store.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: The human-readable display name for the file search store."}
    [:string {:min 1, :gen/max 1}]]
   [:embeddingModel
    {:optional true,
     :getter-doc
       "The embedding model to use for the FileSearchStore. Format: `models/{model}`. If not specified,\nthe default embedding model will be used.",
     :setter-doc
       "Setter for embeddingModel.\n\n<p>embeddingModel: The embedding model to use for the FileSearchStore. Format:\n`models/{model}`. If not specified, the default embedding model will be used."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.CreateFileSearchStoreConfig"
                          {:gcp.genai.types/CreateFileSearchStoreConfig schema})