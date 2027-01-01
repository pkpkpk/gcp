;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationConfigRoutingConfigManualRoutingMode
  {:doc
     "The configuration for manual routing. When manual routing is specified, the model will be\nselected based on the model name provided. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GenerationConfigRoutingConfigManualRoutingMode"
   :gcp.dev/certification
     {:base-seed 1798637225484
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225484 :standard 1798637225485 :stress 1798637225486}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.487276838Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types
            GenerationConfigRoutingConfigManualRoutingMode
            GenerationConfigRoutingConfigManualRoutingMode$Builder]))

(declare from-edn to-edn)

(defn ^GenerationConfigRoutingConfigManualRoutingMode from-edn
  [arg]
  (global/strict!
    :gcp.genai.types/GenerationConfigRoutingConfigManualRoutingMode
    arg
    :from-edn)
  (let [builder (GenerationConfigRoutingConfigManualRoutingMode/builder)]
    (when (some? (get arg :modelName))
      (.modelName builder (get arg :modelName)))
    (.build builder)))

(defn to-edn
  [^GenerationConfigRoutingConfigManualRoutingMode arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.modelName arg)) (assoc :modelName
                                                (when (.isPresent (.modelName
                                                                    arg))
                                                  (.get (.modelName arg)))))]
      (global/strict!
        :gcp.genai.types/GenerationConfigRoutingConfigManualRoutingMode
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The configuration for manual routing. When manual routing is specified, the model will be\nselected based on the model name provided. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerationConfigRoutingConfigManualRoutingMode}
   [:modelName
    {:optional true,
     :getter-doc
       "The name of the model to use. Only public LLM models are accepted.",
     :setter-doc
       "Setter for modelName.\n\n<p>modelName: The name of the model to use. Only public LLM models are accepted."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.genai.types.GenerationConfigRoutingConfigManualRoutingMode"
  {:gcp.genai.types/GenerationConfigRoutingConfigManualRoutingMode schema})