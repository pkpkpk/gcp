;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.BatchJobSource
  {:doc "Config for `src` parameter."
   :file-git-sha "612601da1c5b26f7650bc148124cb568ee52af67"
   :fqcn "com.google.genai.types.BatchJobSource"
   :gcp.dev/certification
     {:base-seed 1798637234014
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637234014 :standard 1798637234015 :stress 1798637234016}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:14.662306826Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.InlinedRequest :as InlinedRequest]
            [gcp.global :as global])
  (:import [com.google.genai.types BatchJobSource BatchJobSource$Builder]))

(declare from-edn to-edn)

(defn ^BatchJobSource from-edn
  [arg]
  (global/strict! :gcp.genai.types/BatchJobSource arg :from-edn)
  (let [builder (BatchJobSource/builder)]
    (when (some? (get arg :bigqueryUri))
      (.bigqueryUri builder (get arg :bigqueryUri)))
    (when (some? (get arg :fileName)) (.fileName builder (get arg :fileName)))
    (when (some? (get arg :format)) (.format builder (get arg :format)))
    (when (seq (get arg :gcsUri)) (.gcsUri builder (seq (get arg :gcsUri))))
    (when (seq (get arg :inlinedRequests))
      (.inlinedRequests builder
                        (mapv InlinedRequest/from-edn
                          (get arg :inlinedRequests))))
    (when (some? (get arg :vertexDatasetName))
      (.vertexDatasetName builder (get arg :vertexDatasetName)))
    (.build builder)))

(defn to-edn
  [^BatchJobSource arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.bigqueryUri arg)) (assoc :bigqueryUri
                                                  (when (.isPresent
                                                          (.bigqueryUri arg))
                                                    (.get (.bigqueryUri arg))))
                (.isPresent (.fileName arg))
                  (assoc :fileName
                    (when (.isPresent (.fileName arg)) (.get (.fileName arg))))
                (.isPresent (.format arg)) (assoc :format
                                             (when (.isPresent (.format arg))
                                               (.get (.format arg))))
                (.isPresent (.gcsUri arg)) (assoc :gcsUri
                                             (when (.isPresent (.gcsUri arg))
                                               (seq (.get (.gcsUri arg)))))
                (.isPresent (.inlinedRequests arg))
                  (assoc :inlinedRequests
                    (when (.isPresent (.inlinedRequests arg))
                      (mapv InlinedRequest/to-edn
                        (.get (.inlinedRequests arg)))))
                (.isPresent (.vertexDatasetName arg))
                  (assoc :vertexDatasetName
                    (when (.isPresent (.vertexDatasetName arg))
                      (.get (.vertexDatasetName arg)))))]
      (global/strict! :gcp.genai.types/BatchJobSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for `src` parameter.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/BatchJobSource}
   [:bigqueryUri
    {:optional true,
     :getter-doc "The BigQuery URI to input table.",
     :setter-doc
       "Setter for bigqueryUri.\n\n<p>bigqueryUri: The BigQuery URI to input table."}
    [:string {:min 1, :gen/max 1}]]
   [:fileName
    {:optional true,
     :getter-doc
       "The Gemini Developer API's file resource name of the input data (e.g. \"files/12345\").",
     :setter-doc
       "Setter for fileName.\n\n<p>fileName: The Gemini Developer API's file resource name of the input data (e.g.\n\"files/12345\")."}
    [:string {:min 1, :gen/max 1}]]
   [:format
    {:optional true,
     :getter-doc
       "Storage format of the input files. Must be one of: 'jsonl', 'bigquery', 'vertex-dataset'.",
     :setter-doc
       "Setter for format.\n\n<p>format: Storage format of the input files. Must be one of: 'jsonl', 'bigquery',\n'vertex-dataset'."}
    [:string {:min 1, :gen/max 1}]]
   [:gcsUri
    {:optional true,
     :getter-doc "The Google Cloud Storage URIs to input files.",
     :setter-doc
       "Setter for gcsUri.\n\n<p>gcsUri: The Google Cloud Storage URIs to input files."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:inlinedRequests
    {:optional true,
     :getter-doc
       "The Gemini Developer API's inlined input data to run batch job.",
     :setter-doc
       "Setter for inlinedRequests.\n\n<p>inlinedRequests: The Gemini Developer API's inlined input data to run batch job."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/InlinedRequest]]
   [:vertexDatasetName
    {:optional true,
     :getter-doc
       "This field is experimental and may change in future versions. The Vertex AI dataset resource\nname to use as input. Must be of type multimodal.",
     :setter-doc
       "Setter for vertexDatasetName.\n\n<p>vertexDatasetName: This field is experimental and may change in future versions. The\nVertex AI dataset resource name to use as input. Must be of type multimodal."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.BatchJobSource"
                          {:gcp.genai.types/BatchJobSource schema})