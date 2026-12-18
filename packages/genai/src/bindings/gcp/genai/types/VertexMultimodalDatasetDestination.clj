;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexMultimodalDatasetDestination
  {:doc
     "This class is experimental and may change in future versions.\n\n<p>The specification for an output Vertex AI multimodal dataset."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.VertexMultimodalDatasetDestination"
   :gcp.dev/certification
     {:base-seed 1797600030849
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600030849 :standard 1797600030850 :stress 1797600030851}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:20:31.793004017Z"}}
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
  {:post [(global/strict! :gcp.genai.types/VertexMultimodalDatasetDestination
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.bigqueryDestination arg))
        (assoc :bigqueryDestination
          (when (.isPresent (.bigqueryDestination arg))
            (.get (.bigqueryDestination arg))))
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg)))))))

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