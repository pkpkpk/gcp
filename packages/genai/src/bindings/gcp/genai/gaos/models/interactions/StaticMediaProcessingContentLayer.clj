;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.StaticMediaProcessingContentLayer
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse `asEnum()` for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn
     "com.google.genai.gaos.models.interactions.StaticMediaProcessingContentLayer"
   :gcp.dev/certification
     {:base-seed 1798842850140
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842850140 :standard 1798842850141 :stress 1798842850142}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:10.142310631Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict!
        :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer
        res
        :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse `asEnum()` for switch expressions.",
    :gcp/category :string-enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer}
   "frames" "audio" "transcript"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.StaticMediaProcessingContentLayer"
  {:gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer schema,
   :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer.StaticMediaProcessingContentLayerEnum
     StaticMediaProcessingContentLayerEnum-schema})