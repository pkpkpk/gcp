;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelStatus
  {:doc
     "The status of the underlying model. This is used to indicate the stage of the underlying model\nand the retirement time if applicable. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ModelStatus"
   :gcp.dev/certification
     {:base-seed 1798637231332
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637231332 :standard 1798637231333 :stress 1798637231334}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:11.337399524Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.message arg)) (assoc :message
                                              (when (.isPresent (.message arg))
                                                (.get (.message arg))))
                (.isPresent (.modelStage arg))
                  (assoc :modelStage
                    (when (.isPresent (.modelStage arg))
                      (ModelStage/to-edn (.get (.modelStage arg)))))
                (.isPresent (.retirementTime arg))
                  (assoc :retirementTime
                    (when (.isPresent (.retirementTime arg))
                      (.get (.retirementTime arg)))))]
      (global/strict! :gcp.genai.types/ModelStatus res :to-edn)
      res)))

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