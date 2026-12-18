;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CreateFileSearchStoreConfig
  {:doc "Optional parameters for creating a file search store."
   :file-git-sha "aaf0c40d15cc9c8a128d75c7fa71c6f9fb6ea480"
   :fqcn "com.google.genai.types.CreateFileSearchStoreConfig"
   :gcp.dev/certification
     {:base-seed 1797534656543
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534656543 :standard 1797534656544 :stress 1797534656545}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:57.531190609Z"}}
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
  {:post
     [(global/strict! :gcp.genai.types/CreateFileSearchStoreConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.embeddingModel arg)) (assoc :embeddingModel
                                           (when (.isPresent (.embeddingModel
                                                               arg))
                                             (.get (.embeddingModel arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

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