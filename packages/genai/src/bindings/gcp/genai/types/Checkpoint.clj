;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Checkpoint
  {:doc
     "Describes the machine learning model version checkpoint. This data type is not supported in\nGemini API."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.Checkpoint"
   :gcp.dev/certification
     {:base-seed 1798637241593
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241593 :standard 1798637241594 :stress 1798637241595}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.597619596Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Checkpoint Checkpoint$Builder]))

(declare from-edn to-edn)

(defn ^Checkpoint from-edn
  [arg]
  (global/strict! :gcp.genai.types/Checkpoint arg :from-edn)
  (let [builder (Checkpoint/builder)]
    (when (some? (get arg :checkpointId))
      (.checkpointId builder (get arg :checkpointId)))
    (when (some? (get arg :epoch)) (.epoch builder (long (get arg :epoch))))
    (when (some? (get arg :step)) (.step builder (long (get arg :step))))
    (.build builder)))

(defn to-edn
  [^Checkpoint arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.checkpointId arg))
                  (assoc :checkpointId
                    (when (.isPresent (.checkpointId arg))
                      (.get (.checkpointId arg))))
                (.isPresent (.epoch arg)) (assoc :epoch
                                            (when (.isPresent (.epoch arg))
                                              (.get (.epoch arg))))
                (.isPresent (.step arg)) (assoc :step
                                           (when (.isPresent (.step arg))
                                             (.get (.step arg)))))]
      (global/strict! :gcp.genai.types/Checkpoint res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Describes the machine learning model version checkpoint. This data type is not supported in\nGemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Checkpoint}
   [:checkpointId
    {:optional true,
     :getter-doc "The ID of the checkpoint.",
     :setter-doc
       "Setter for checkpointId.\n\n<p>checkpointId: The ID of the checkpoint."}
    [:string {:min 1, :gen/max 1}]]
   [:epoch
    {:optional true,
     :getter-doc "The epoch of the checkpoint.",
     :setter-doc "Setter for epoch.\n\n<p>epoch: The epoch of the checkpoint."}
    :i64]
   [:step
    {:optional true,
     :getter-doc "The step of the checkpoint.",
     :setter-doc "Setter for step.\n\n<p>step: The step of the checkpoint."}
    :i64]])

(global/include-registry! "gcp.genai.types.Checkpoint"
                          {:gcp.genai.types/Checkpoint schema})