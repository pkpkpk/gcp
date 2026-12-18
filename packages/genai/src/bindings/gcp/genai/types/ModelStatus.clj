;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelStatus
  {:doc
     "The status of the underlying model. This is used to indicate the stage of the underlying model\nand the retirement time if applicable. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ModelStatus"
   :gcp.dev/certification
     {:base-seed 1797600021547
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600021547 :standard 1797600021548 :stress 1797600021549}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:20:22.522659331Z"}}
  (:require [gcp.genai.types.ModelStage :as ModelStage]
            [gcp.global :as global])
  (:import [com.google.genai.types ModelStatus ModelStatus$Builder]))

(declare from-edn to-edn)

(defn ^ModelStatus from-edn
  [arg]
  (global/strict! :gcp.genai.types/ModelStatus arg :from-edn)
  (let [builder (ModelStatus/builder)]
    (when (some? (get arg :message)) (.message builder (get arg :message)))
    (when (some? (get arg :modelStage))
      (.modelStage builder (ModelStage/from-edn (get arg :modelStage))))
    (when (some? (get arg :retirementTime))
      (.retirementTime builder
                       (if (instance? java.time.Instant
                                      (get arg :retirementTime))
                         (get arg :retirementTime)
                         (.toInstant (get arg :retirementTime)))))
    (.build builder)))

(defn to-edn
  [^ModelStatus arg]
  {:post [(global/strict! :gcp.genai.types/ModelStatus % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.message arg)) (assoc :message
                                    (when (.isPresent (.message arg))
                                      (.get (.message arg))))
      (.isPresent (.modelStage arg)) (assoc :modelStage
                                       (when (.isPresent (.modelStage arg))
                                         (ModelStage/to-edn (.get (.modelStage
                                                                    arg)))))
      (.isPresent (.retirementTime arg)) (assoc :retirementTime
                                           (when (.isPresent (.retirementTime
                                                               arg))
                                             (.get (.retirementTime arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The status of the underlying model. This is used to indicate the stage of the underlying model\nand the retirement time if applicable. This data type is not supported in Gemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ModelStatus}
   [:message
    {:optional true,
     :getter-doc "A message explaining the model status.",
     :setter-doc
       "Setter for message.\n\n<p>message: A message explaining the model status."}
    [:string {:min 1, :gen/max 1}]]
   [:modelStage
    {:optional true,
     :getter-doc "The stage of the underlying model.",
     :setter-doc
       "Setter for modelStage.\n\n<p>modelStage: The stage of the underlying model."}
    :gcp.genai.types/ModelStage]
   [:retirementTime
    {:optional true,
     :getter-doc "The time at which the model will be retired.",
     :setter-doc
       "Setter for retirementTime.\n\n<p>retirementTime: The time at which the model will be retired."}
    :inst]])

(global/include-registry! "gcp.genai.types.ModelStatus"
                          {:gcp.genai.types/ModelStatus schema})