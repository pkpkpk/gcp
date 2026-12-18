;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationConfigRoutingConfig
  {:doc
     "The configuration for routing the request to a specific model. This can be used to control which\nmodel is used for the generation, either automatically or by specifying a model name. This data\ntype is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GenerationConfigRoutingConfig"
   :gcp.dev/certification
     {:base-seed 1797534414008
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534414008 :standard 1797534414009 :stress 1797534414010}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:54.919429995Z"}}
  (:require [gcp.genai.types.GenerationConfigRoutingConfigAutoRoutingMode :as
             GenerationConfigRoutingConfigAutoRoutingMode]
            [gcp.genai.types.GenerationConfigRoutingConfigManualRoutingMode :as
             GenerationConfigRoutingConfigManualRoutingMode]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerationConfigRoutingConfig
            GenerationConfigRoutingConfig$Builder]))

(declare from-edn to-edn)

(defn ^GenerationConfigRoutingConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerationConfigRoutingConfig arg :from-edn)
  (let [builder (GenerationConfigRoutingConfig/builder)]
    (when (some? (get arg :autoMode))
      (.autoMode builder
                 (GenerationConfigRoutingConfigAutoRoutingMode/from-edn
                   (get arg :autoMode))))
    (when (some? (get arg :manualMode))
      (.manualMode builder
                   (GenerationConfigRoutingConfigManualRoutingMode/from-edn
                     (get arg :manualMode))))
    (.build builder)))

(defn to-edn
  [^GenerationConfigRoutingConfig arg]
  {:post [(global/strict! :gcp.genai.types/GenerationConfigRoutingConfig
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.autoMode arg))
        (assoc :autoMode
          (when (.isPresent (.autoMode arg))
            (GenerationConfigRoutingConfigAutoRoutingMode/to-edn
              (.get (.autoMode arg)))))
      (.isPresent (.manualMode arg))
        (assoc :manualMode
          (when (.isPresent (.manualMode arg))
            (GenerationConfigRoutingConfigManualRoutingMode/to-edn
              (.get (.manualMode arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The configuration for routing the request to a specific model. This can be used to control which\nmodel is used for the generation, either automatically or by specifying a model name. This data\ntype is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerationConfigRoutingConfig}
   [:autoMode
    {:optional true,
     :getter-doc
       "In this mode, the model is selected automatically based on the content of the request.",
     :setter-doc
       "Setter for autoMode.\n\n<p>autoMode: In this mode, the model is selected automatically based on the content of the\nrequest."}
    :gcp.genai.types/GenerationConfigRoutingConfigAutoRoutingMode]
   [:manualMode
    {:optional true,
     :getter-doc "In this mode, the model is specified manually.",
     :setter-doc
       "Setter for manualMode.\n\n<p>manualMode: In this mode, the model is specified manually."}
    :gcp.genai.types/GenerationConfigRoutingConfigManualRoutingMode]])

(global/include-registry! "gcp.genai.types.GenerationConfigRoutingConfig"
                          {:gcp.genai.types/GenerationConfigRoutingConfig
                             schema})