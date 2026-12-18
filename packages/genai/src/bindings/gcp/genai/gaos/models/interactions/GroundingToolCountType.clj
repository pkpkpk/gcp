;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.GroundingToolCountType
  {:doc
     "GroundingToolCountType\n\n<p>The grounding tool type associated with the count."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.GroundingToolCountType"
   :gcp.dev/certification
     {:base-seed 1797598462654
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598462654 :standard 1797598462655 :stress 1797598462656}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:23.473223661Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions GroundingToolCountType
            GroundingToolCountType$GroundingToolCountTypeEnum]))

(declare from-edn
         to-edn
         GroundingToolCountTypeEnum-from-edn
         GroundingToolCountTypeEnum-to-edn)

(def GroundingToolCountTypeEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/GroundingToolCountType.GroundingToolCountTypeEnum}
   "GOOGLE_SEARCH" "GOOGLE_MAPS" "RETRIEVAL"])

(defn ^GroundingToolCountType from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/GroundingToolCountType
                  arg
                  :from-edn)
  (GroundingToolCountType/of arg))

(defn to-edn
  [^GroundingToolCountType arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/GroundingToolCountType
            %
            :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "GroundingToolCountType\n\n<p>The grounding tool type associated with the count.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/GroundingToolCountType}
   "google_search" "google_maps" "retrieval"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.GroundingToolCountType"
  {:gcp.genai.gaos.models.interactions/GroundingToolCountType schema,
   :gcp.genai.gaos.models.interactions/GroundingToolCountType.GroundingToolCountTypeEnum
     GroundingToolCountTypeEnum-schema})