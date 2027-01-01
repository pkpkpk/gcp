;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.GroundingToolCountType
  {:doc
     "GroundingToolCountType\n\n<p>The grounding tool type associated with the count."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.GroundingToolCountType"
   :gcp.dev/certification
     {:base-seed 1798637229479
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229479 :standard 1798637229480 :stress 1798637229481}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.481293487Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.interactions/GroundingToolCountType
                      res
                      :to-edn)
      res)))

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