;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexMultimodalDatasetDestination
  {:doc
     "This class is experimental and may change in future versions.\n\n<p>The specification for an output Vertex AI multimodal dataset."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.VertexMultimodalDatasetDestination"
   :gcp.dev/certification
     {:base-seed 1798637233058
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637233058 :standard 1798637233059 :stress 1798637233060}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:13.062299845Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VertexMultimodalDatasetDestination
            VertexMultimodalDatasetDestination$Builder]))

(declare from-edn to-edn)

(defn ^VertexMultimodalDatasetDestination from-edn
  [arg]
  (global/strict! :gcp.genai.types/VertexMultimodalDatasetDestination
                  arg
                  :from-edn)
  (let [builder (VertexMultimodalDatasetDestination/builder)]
    (when (some? (get arg :bigqueryDestination))
      (.bigqueryDestination builder (get arg :bigqueryDestination)))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (.build builder)))

(defn to-edn
  [^VertexMultimodalDatasetDestination arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.bigqueryDestination arg))
                  (assoc :bigqueryDestination
                    (when (.isPresent (.bigqueryDestination arg))
                      (.get (.bigqueryDestination arg))))
                (.isPresent (.displayName arg))
                  (assoc :displayName
                    (when (.isPresent (.displayName arg))
                      (.get (.displayName arg)))))]
      (global/strict! :gcp.genai.types/VertexMultimodalDatasetDestination
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "This class is experimental and may change in future versions.\n\n<p>The specification for an output Vertex AI multimodal dataset.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VertexMultimodalDatasetDestination}
   [:bigqueryDestination
    {:optional true,
     :getter-doc "The BigQuery destination for the multimodal dataset.",
     :setter-doc
       "Setter for bigqueryDestination.\n\n<p>bigqueryDestination: The BigQuery destination for the multimodal dataset."}
    [:string {:min 1, :gen/max 1}]]
   [:displayName
    {:optional true,
     :getter-doc "Optional. Display name of the output dataset.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Optional. Display name of the output dataset."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.VertexMultimodalDatasetDestination"
                          {:gcp.genai.types/VertexMultimodalDatasetDestination
                             schema})