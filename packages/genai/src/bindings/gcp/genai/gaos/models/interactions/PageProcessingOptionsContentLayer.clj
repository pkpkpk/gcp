;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.PageProcessingOptionsContentLayer
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn
     "com.google.genai.gaos.models.interactions.PageProcessingOptionsContentLayer"
   :gcp.dev/certification
     {:base-seed 1798406198378
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406198378 :standard 1798406198379 :stress 1798406198380}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:16:41.189075731Z"}}
  (:require [gcp.global :as global])
  (:import
    [com.google.genai.gaos.models.interactions PageProcessingOptionsContentLayer
     PageProcessingOptionsContentLayer$PageProcessingOptionsContentLayerEnum]))

(declare from-edn
         to-edn
         PageProcessingOptionsContentLayerEnum-from-edn
         PageProcessingOptionsContentLayerEnum-to-edn)

(def PageProcessingOptionsContentLayerEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/PageProcessingOptionsContentLayer.PageProcessingOptionsContentLayerEnum}
   "PAGE_IMAGE" "PAGE_TEXT"])

(defn ^PageProcessingOptionsContentLayer from-edn
  [arg]
  (global/strict!
    :gcp.genai.gaos.models.interactions/PageProcessingOptionsContentLayer
    arg
    :from-edn)
  (PageProcessingOptionsContentLayer/of arg))

(defn to-edn
  [^PageProcessingOptionsContentLayer arg]
  {:post
     [(global/strict!
        :gcp.genai.gaos.models.interactions/PageProcessingOptionsContentLayer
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
      :gcp.genai.gaos.models.interactions/PageProcessingOptionsContentLayer}
   "page_image" "page_text"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.PageProcessingOptionsContentLayer"
  {:gcp.genai.gaos.models.interactions/PageProcessingOptionsContentLayer schema,
   :gcp.genai.gaos.models.interactions/PageProcessingOptionsContentLayer.PageProcessingOptionsContentLayerEnum
     PageProcessingOptionsContentLayerEnum-schema})