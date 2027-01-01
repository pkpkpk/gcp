;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationConfigRoutingConfig
  {:doc
     "The configuration for routing the request to a specific model. This can be used to control which\nmodel is used for the generation, either automatically or by specifying a model name. This data\ntype is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GenerationConfigRoutingConfig"
   :gcp.dev/certification
     {:base-seed 1798637225515
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225515 :standard 1798637225516 :stress 1798637225517}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.520787686Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.autoMode arg))
                  (assoc :autoMode
                    (when (.isPresent (.autoMode arg))
                      (GenerationConfigRoutingConfigAutoRoutingMode/to-edn
                        (.get (.autoMode arg)))))
                (.isPresent (.manualMode arg))
                  (assoc :manualMode
                    (when (.isPresent (.manualMode arg))
                      (GenerationConfigRoutingConfigManualRoutingMode/to-edn
                        (.get (.manualMode arg))))))]
      (global/strict! :gcp.genai.types/GenerationConfigRoutingConfig
                      res
                      :to-edn)
      res)))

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