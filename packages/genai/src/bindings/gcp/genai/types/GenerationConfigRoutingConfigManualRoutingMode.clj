;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationConfigRoutingConfigManualRoutingMode
  {:doc
     "The configuration for manual routing. When manual routing is specified, the model will be\nselected based on the model name provided. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GenerationConfigRoutingConfigManualRoutingMode"
   :gcp.dev/certification
     {:base-seed 1797599828154
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599828154 :standard 1797599828155 :stress 1797599828156}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:09.044067178Z"}}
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
  {:post [(global/strict!
            :gcp.genai.types/GenerationConfigRoutingConfigManualRoutingMode
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.modelName arg)) (assoc :modelName
                                      (when (.isPresent (.modelName arg))
                                        (.get (.modelName arg)))))))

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