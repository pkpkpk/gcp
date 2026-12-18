;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Checkpoint
  {:doc
     "Describes the machine learning model version checkpoint. This data type is not supported in\nGemini API."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.Checkpoint"
   :gcp.dev/certification
     {:base-seed 1797534670746
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534670746 :standard 1797534670747 :stress 1797534670748}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:11.698313116Z"}}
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
  {:post [(global/strict! :gcp.genai.types/Checkpoint % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.checkpointId arg)) (assoc :checkpointId
                                         (when (.isPresent (.checkpointId arg))
                                           (.get (.checkpointId arg))))
      (.isPresent (.epoch arg))
        (assoc :epoch (when (.isPresent (.epoch arg)) (.get (.epoch arg))))
      (.isPresent (.step arg))
        (assoc :step (when (.isPresent (.step arg)) (.get (.step arg)))))))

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