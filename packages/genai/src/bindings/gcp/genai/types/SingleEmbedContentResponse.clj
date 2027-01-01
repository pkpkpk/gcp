;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SingleEmbedContentResponse
  {:doc "Config for `response` parameter."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SingleEmbedContentResponse"
   :gcp.dev/certification
     {:base-seed 1798637230266
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230266 :standard 1798637230267 :stress 1798637230268}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.294675346Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.genai.types.ContentEmbedding :as ContentEmbedding]
            [gcp.global :as global])
  (:import [com.google.genai.types SingleEmbedContentResponse
            SingleEmbedContentResponse$Builder]))

(declare from-edn to-edn)

(defn ^SingleEmbedContentResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/SingleEmbedContentResponse arg :from-edn)
  (let [builder (SingleEmbedContentResponse/builder)]
    (when (some? (get arg :embedding))
      (.embedding builder (ContentEmbedding/from-edn (get arg :embedding))))
    (when (some? (get arg :tokenCount))
      (.tokenCount builder (long (get arg :tokenCount))))
    (.build builder)))

(defn to-edn
  [^SingleEmbedContentResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.embedding arg))
                  (assoc :embedding
                    (when (.isPresent (.embedding arg))
                      (ContentEmbedding/to-edn (.get (.embedding arg)))))
                (.isPresent (.tokenCount arg)) (assoc :tokenCount
                                                 (when (.isPresent (.tokenCount
                                                                     arg))
                                                   (.get (.tokenCount arg)))))]
      (global/strict! :gcp.genai.types/SingleEmbedContentResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for `response` parameter.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SingleEmbedContentResponse}
   [:embedding
    {:optional true,
     :getter-doc "The response to the request.",
     :setter-doc
       "Setter for embedding.\n\n<p>embedding: The response to the request."}
    :gcp.genai.types/ContentEmbedding]
   [:tokenCount
    {:optional true,
     :getter-doc "The error encountered while processing the request.",
     :setter-doc
       "Setter for tokenCount.\n\n<p>tokenCount: The error encountered while processing the request."}
    :i64]])

(global/include-registry! "gcp.genai.types.SingleEmbedContentResponse"
                          {:gcp.genai.types/SingleEmbedContentResponse schema})