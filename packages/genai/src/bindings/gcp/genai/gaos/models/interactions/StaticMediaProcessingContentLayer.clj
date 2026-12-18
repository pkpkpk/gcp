;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.StaticMediaProcessingContentLayer
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn
     "com.google.genai.gaos.models.interactions.StaticMediaProcessingContentLayer"
   :gcp.dev/certification
     {:base-seed 1797598477653
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598477653 :standard 1797598477654 :stress 1797598477655}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:38.470627727Z"}}
  (:require [gcp.global :as global])
  (:import
    [com.google.genai.gaos.models.interactions StaticMediaProcessingContentLayer
     StaticMediaProcessingContentLayer$StaticMediaProcessingContentLayerEnum]))

(declare from-edn
         to-edn
         StaticMediaProcessingContentLayerEnum-from-edn
         StaticMediaProcessingContentLayerEnum-to-edn)

(def StaticMediaProcessingContentLayerEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer.StaticMediaProcessingContentLayerEnum}
   "FRAMES" "AUDIO" "TRANSCRIPT"])

(defn ^StaticMediaProcessingContentLayer from-edn
  [arg]
  (global/strict!
    :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer
    arg
    :from-edn)
  (StaticMediaProcessingContentLayer/of arg))

(defn to-edn
  [^StaticMediaProcessingContentLayer arg]
  {:post
     [(global/strict!
        :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer
        %
        :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions.",
    :gcp/category :string-enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer}
   "frames" "audio" "transcript"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.StaticMediaProcessingContentLayer"
  {:gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer schema,
   :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer.StaticMediaProcessingContentLayerEnum
     StaticMediaProcessingContentLayerEnum-schema})