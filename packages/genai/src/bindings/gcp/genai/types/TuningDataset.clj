;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TuningDataset
  {:doc "Supervised fine-tuning training dataset."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.TuningDataset"
   :gcp.dev/certification
     {:base-seed 1798637241861
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241861 :standard 1798637241862 :stress 1798637241863}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.866865412Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.TuningExample :as TuningExample]
            [gcp.global :as global])
  (:import [com.google.genai.types TuningDataset TuningDataset$Builder]))

(declare from-edn to-edn)

(defn ^TuningDataset from-edn
  [arg]
  (global/strict! :gcp.genai.types/TuningDataset arg :from-edn)
  (let [builder (TuningDataset/builder)]
    (when (seq (get arg :examples))
      (.examples builder (mapv TuningExample/from-edn (get arg :examples))))
    (when (some? (get arg :gcsUri)) (.gcsUri builder (get arg :gcsUri)))
    (when (some? (get arg :vertexDatasetResource))
      (.vertexDatasetResource builder (get arg :vertexDatasetResource)))
    (.build builder)))

(defn to-edn
  [^TuningDataset arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.examples arg))
                  (assoc :examples
                    (when (.isPresent (.examples arg))
                      (mapv TuningExample/to-edn (.get (.examples arg)))))
                (.isPresent (.gcsUri arg)) (assoc :gcsUri
                                             (when (.isPresent (.gcsUri arg))
                                               (.get (.gcsUri arg))))
                (.isPresent (.vertexDatasetResource arg))
                  (assoc :vertexDatasetResource
                    (when (.isPresent (.vertexDatasetResource arg))
                      (.get (.vertexDatasetResource arg)))))]
      (global/strict! :gcp.genai.types/TuningDataset res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Supervised fine-tuning training dataset.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/TuningDataset}
   [:examples
    {:optional true,
     :getter-doc "Inline examples with simple input/output text.",
     :setter-doc
       "Setter for examples.\n\n<p>examples: Inline examples with simple input/output text."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/TuningExample]]
   [:gcsUri
    {:optional true,
     :getter-doc
       "GCS URI of the file containing training dataset in JSONL format.",
     :setter-doc
       "Setter for gcsUri.\n\n<p>gcsUri: GCS URI of the file containing training dataset in JSONL format."}
    [:string {:min 1, :gen/max 1}]]
   [:vertexDatasetResource
    {:optional true,
     :getter-doc
       "The resource name of the Gemini platform (previously known as Vertex AI) Multimodal Dataset\nthat is used as training dataset. Example:\n'projects/my-project-id-or-number/locations/my-location/datasets/my-dataset-id'.",
     :setter-doc
       "Setter for vertexDatasetResource.\n\n<p>vertexDatasetResource: The resource name of the Gemini platform (previously known as\nVertex AI) Multimodal Dataset that is used as training dataset. Example:\n'projects/my-project-id-or-number/locations/my-location/datasets/my-dataset-id'."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.TuningDataset"
                          {:gcp.genai.types/TuningDataset schema})