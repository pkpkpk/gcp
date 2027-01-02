;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.BatchJobDestination
  {:doc "Config for `dest` parameter."
   :file-git-sha "88f6e069a97c2f6115e2e3f0cecbd8a393d026bb"
   :fqcn "com.google.genai.types.BatchJobDestination"
   :gcp.dev/certification
     {:base-seed 1798842853832
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842853832 :standard 1798842853833 :stress 1798842853834}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:14.574315385Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.InlinedEmbedContentResponse :as
             InlinedEmbedContentResponse]
            [gcp.genai.types.InlinedResponse :as InlinedResponse]
            [gcp.genai.types.VertexMultimodalDatasetDestination :as
             VertexMultimodalDatasetDestination]
            [gcp.global :as global])
  (:import [com.google.genai.types BatchJobDestination
            BatchJobDestination$Builder]))

(declare from-edn to-edn)

(defn ^BatchJobDestination from-edn
  [arg]
  (global/strict! :gcp.genai.types/BatchJobDestination arg :from-edn)
  (let [builder (BatchJobDestination/builder)]
    (when (some? (get arg :bigqueryUri))
      (.bigqueryUri builder (get arg :bigqueryUri)))
    (when (some? (get arg :fileName)) (.fileName builder (get arg :fileName)))
    (when (some? (get arg :format)) (.format builder (get arg :format)))
    (when (some? (get arg :gcsUri)) (.gcsUri builder (get arg :gcsUri)))
    (when (seq (get arg :inlinedEmbedContentResponses))
      (.inlinedEmbedContentResponses builder
                                     (mapv InlinedEmbedContentResponse/from-edn
                                       (get arg
                                            :inlinedEmbedContentResponses))))
    (when (seq (get arg :inlinedResponses))
      (.inlinedResponses builder
                         (mapv InlinedResponse/from-edn
                           (get arg :inlinedResponses))))
    (when (some? (get arg :vertexDataset))
      (.vertexDataset builder
                      (VertexMultimodalDatasetDestination/from-edn
                        (get arg :vertexDataset))))
    (.build builder)))

(defn to-edn
  [^BatchJobDestination arg]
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
                                               (.get (.gcsUri arg))))
                (.isPresent (.inlinedEmbedContentResponses arg))
                  (assoc :inlinedEmbedContentResponses
                    (when (.isPresent (.inlinedEmbedContentResponses arg))
                      (mapv InlinedEmbedContentResponse/to-edn
                        (.get (.inlinedEmbedContentResponses arg)))))
                (.isPresent (.inlinedResponses arg))
                  (assoc :inlinedResponses
                    (when (.isPresent (.inlinedResponses arg))
                      (mapv InlinedResponse/to-edn
                        (.get (.inlinedResponses arg)))))
                (.isPresent (.vertexDataset arg))
                  (assoc :vertexDataset
                    (when (.isPresent (.vertexDataset arg))
                      (VertexMultimodalDatasetDestination/to-edn
                        (.get (.vertexDataset arg))))))]
      (global/strict! :gcp.genai.types/BatchJobDestination res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for `dest` parameter.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/BatchJobDestination}
   [:bigqueryUri
    {:optional true,
     :doc
       "Setter for bigqueryUri.\n\nbigqueryUri: The BigQuery URI to the output table."}
    [:string {:min 1, :gen/max 1}]]
   [:fileName
    {:optional true,
     :doc
       "Setter for fileName.\n\nfileName: The Gemini Developer API's file resource name of the output data (e.g.\n\"files/12345\"). The file will be a JSONL file with a single response per line. The responses\nwill be GenerateContentResponse messages formatted as JSON. The responses will be written in\nthe same order as the input requests."}
    [:string {:min 1, :gen/max 1}]]
   [:format
    {:optional true,
     :doc
       "Setter for format.\n\nformat: Storage format of the output files. Must be one of: 'jsonl', 'bigquery',\n'vertex-dataset'."}
    [:string {:min 1, :gen/max 1}]]
   [:gcsUri
    {:optional true,
     :doc
       "Setter for gcsUri.\n\ngcsUri: The Google Cloud Storage URI to the output file."}
    [:string {:min 1, :gen/max 1}]]
   [:inlinedEmbedContentResponses
    {:optional true,
     :doc
       "Setter for inlinedEmbedContentResponses.\n\ninlinedEmbedContentResponses: The responses to the requests in the batch. Returned when\nthe batch was built using inlined requests. The responses will be in the same order as the\ninput requests."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/InlinedEmbedContentResponse]]
   [:inlinedResponses
    {:optional true,
     :doc
       "Setter for inlinedResponses.\n\ninlinedResponses: The responses to the requests in the batch. Returned when the batch was\nbuilt using inlined requests. The responses will be in the same order as the input requests."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/InlinedResponse]]
   [:vertexDataset
    {:optional true,
     :doc
       "Setter for vertexDataset.\n\nvertexDataset: This field is experimental and may change in future versions. The Vertex AI\ndataset destination."}
    :gcp.genai.types/VertexMultimodalDatasetDestination]])

(global/include-registry! "gcp.genai.types.BatchJobDestination"
                          {:gcp.genai.types/BatchJobDestination schema})