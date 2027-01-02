;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.BatchJobOutputInfo
  {:doc "Represents the `output_info` field in batch jobs."
   :file-git-sha "5f70d375ff234e628d64562c4811ab7f3f52b472"
   :fqcn "com.google.genai.types.BatchJobOutputInfo"
   :gcp.dev/certification
     {:base-seed 1798842854614
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842854614 :standard 1798842854615 :stress 1798842854616}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:14.618388907Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types BatchJobOutputInfo
            BatchJobOutputInfo$Builder]))

(declare from-edn to-edn)

(defn ^BatchJobOutputInfo from-edn
  [arg]
  (global/strict! :gcp.genai.types/BatchJobOutputInfo arg :from-edn)
  (let [builder (BatchJobOutputInfo/builder)]
    (when (some? (get arg :bigqueryOutputTable))
      (.bigqueryOutputTable builder (get arg :bigqueryOutputTable)))
    (when (some? (get arg :gcsOutputDirectory))
      (.gcsOutputDirectory builder (get arg :gcsOutputDirectory)))
    (when (some? (get arg :vertexMultimodalDatasetName))
      (.vertexMultimodalDatasetName builder
                                    (get arg :vertexMultimodalDatasetName)))
    (.build builder)))

(defn to-edn
  [^BatchJobOutputInfo arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.bigqueryOutputTable arg))
                  (assoc :bigqueryOutputTable
                    (when (.isPresent (.bigqueryOutputTable arg))
                      (.get (.bigqueryOutputTable arg))))
                (.isPresent (.gcsOutputDirectory arg))
                  (assoc :gcsOutputDirectory
                    (when (.isPresent (.gcsOutputDirectory arg))
                      (.get (.gcsOutputDirectory arg))))
                (.isPresent (.vertexMultimodalDatasetName arg))
                  (assoc :vertexMultimodalDatasetName
                    (when (.isPresent (.vertexMultimodalDatasetName arg))
                      (.get (.vertexMultimodalDatasetName arg)))))]
      (global/strict! :gcp.genai.types/BatchJobOutputInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Represents the `output_info` field in batch jobs.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/BatchJobOutputInfo}
   [:bigqueryOutputTable
    {:optional true,
     :doc
       "Setter for bigqueryOutputTable.\n\nbigqueryOutputTable: The name of the BigQuery table created, in `predictions_TIMESTAMP`\nformat, into which the prediction output is written."}
    [:string {:min 1, :gen/max 1}]]
   [:gcsOutputDirectory
    {:optional true,
     :doc
       "Setter for gcsOutputDirectory.\n\ngcsOutputDirectory: The full path of the Cloud Storage directory created, into which the\nprediction output is written."}
    [:string {:min 1, :gen/max 1}]]
   [:vertexMultimodalDatasetName
    {:optional true,
     :doc
       "Setter for vertexMultimodalDatasetName.\n\nvertexMultimodalDatasetName: This field is experimental and may change in future versions.\nThe Vertex AI dataset name containing the output data."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.BatchJobOutputInfo"
                          {:gcp.genai.types/BatchJobOutputInfo schema})