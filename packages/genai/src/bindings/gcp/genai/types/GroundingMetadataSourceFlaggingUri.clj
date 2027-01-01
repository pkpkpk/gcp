;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingMetadataSourceFlaggingUri
  {:doc
     "A URI that can be used to flag a place or review for inappropriate content. This is populated\nonly when the grounding source is Google Maps. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GroundingMetadataSourceFlaggingUri"
   :gcp.dev/certification
     {:base-seed 1798637228411
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228411 :standard 1798637228412 :stress 1798637228413}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.415306390Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GroundingMetadataSourceFlaggingUri
            GroundingMetadataSourceFlaggingUri$Builder]))

(declare from-edn to-edn)

(defn ^GroundingMetadataSourceFlaggingUri from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingMetadataSourceFlaggingUri
                  arg
                  :from-edn)
  (let [builder (GroundingMetadataSourceFlaggingUri/builder)]
    (when (some? (get arg :flagContentUri))
      (.flagContentUri builder (get arg :flagContentUri)))
    (when (some? (get arg :sourceId)) (.sourceId builder (get arg :sourceId)))
    (.build builder)))

(defn to-edn
  [^GroundingMetadataSourceFlaggingUri arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.flagContentUri arg))
                  (assoc :flagContentUri
                    (when (.isPresent (.flagContentUri arg))
                      (.get (.flagContentUri arg))))
                (.isPresent (.sourceId arg)) (assoc :sourceId
                                               (when (.isPresent (.sourceId
                                                                   arg))
                                                 (.get (.sourceId arg)))))]
      (global/strict! :gcp.genai.types/GroundingMetadataSourceFlaggingUri
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A URI that can be used to flag a place or review for inappropriate content. This is populated\nonly when the grounding source is Google Maps. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingMetadataSourceFlaggingUri}
   [:flagContentUri
    {:optional true,
     :getter-doc "The URI that can be used to flag the content.",
     :setter-doc
       "Setter for flagContentUri.\n\n<p>flagContentUri: The URI that can be used to flag the content."}
    [:string {:min 1, :gen/max 1}]]
   [:sourceId
    {:optional true,
     :getter-doc "The ID of the place or review.",
     :setter-doc
       "Setter for sourceId.\n\n<p>sourceId: The ID of the place or review."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GroundingMetadataSourceFlaggingUri"
                          {:gcp.genai.types/GroundingMetadataSourceFlaggingUri
                             schema})