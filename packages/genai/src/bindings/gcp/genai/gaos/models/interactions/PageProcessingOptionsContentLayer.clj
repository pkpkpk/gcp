;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.PageProcessingOptionsContentLayer
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn
     "com.google.genai.gaos.models.interactions.PageProcessingOptionsContentLayer"
   :gcp.dev/certification
     {:base-seed 1797598544962
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598544962 :standard 1797598544963 :stress 1797598544964}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:45.827702902Z"}}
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