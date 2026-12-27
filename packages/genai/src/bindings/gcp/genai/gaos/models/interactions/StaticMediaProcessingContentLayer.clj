;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.StaticMediaProcessingContentLayer
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn
     "com.google.genai.gaos.models.interactions.StaticMediaProcessingContentLayer"
   :gcp.dev/certification
     {:base-seed 1798405908190
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405908190 :standard 1798405908191 :stress 1798405908192}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:50.830402142Z"}}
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