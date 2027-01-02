;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbeddingsBatchJobSource
  {:file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.EmbeddingsBatchJobSource"
   :gcp.dev/certification
     {:base-seed 1798842864258
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842864258 :standard 1798842864259 :stress 1798842864260}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:24.417636392Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.EmbedContentBatch :as EmbedContentBatch]
            [gcp.global :as global])
  (:import [com.google.genai.types EmbeddingsBatchJobSource
            EmbeddingsBatchJobSource$Builder]))

(declare from-edn to-edn)

(defn ^EmbeddingsBatchJobSource from-edn
  [arg]
  (global/strict! :gcp.genai.types/EmbeddingsBatchJobSource arg :from-edn)
  (let [builder (EmbeddingsBatchJobSource/builder)]
    (when (some? (get arg :fileName)) (.fileName builder (get arg :fileName)))
    (when (some? (get arg :inlinedRequests))
      (.inlinedRequests builder
                        (EmbedContentBatch/from-edn (get arg
                                                         :inlinedRequests))))
    (.build builder)))

(defn to-edn
  [^EmbeddingsBatchJobSource arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.fileName arg))
                  (assoc :fileName
                    (when (.isPresent (.fileName arg)) (.get (.fileName arg))))
                (.isPresent (.inlinedRequests arg))
                  (assoc :inlinedRequests
                    (when (.isPresent (.inlinedRequests arg))
                      (EmbedContentBatch/to-edn (.get (.inlinedRequests
                                                        arg))))))]
      (global/strict! :gcp.genai.types/EmbeddingsBatchJobSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EmbeddingsBatchJobSource}
   [:fileName
    {:optional true,
     :doc
       "Setter for fileName.\n\nfileName: The Gemini Developer API's file resource name of the input data (e.g.\n\"files/12345\")."}
    [:string {:min 1, :gen/max 1}]]
   [:inlinedRequests
    {:optional true,
     :doc
       "Setter for inlinedRequests.\n\ninlinedRequests: The Gemini Developer API's inlined input data to run batch job."}
    :gcp.genai.types/EmbedContentBatch]])

(global/include-registry! "gcp.genai.types.EmbeddingsBatchJobSource"
                          {:gcp.genai.types/EmbeddingsBatchJobSource schema})