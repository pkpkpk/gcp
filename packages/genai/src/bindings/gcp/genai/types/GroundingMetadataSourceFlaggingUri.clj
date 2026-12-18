;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingMetadataSourceFlaggingUri
  {:doc
     "A URI that can be used to flag a place or review for inappropriate content. This is populated\nonly when the grounding source is Google Maps. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GroundingMetadataSourceFlaggingUri"
   :gcp.dev/certification
     {:base-seed 1797599936490
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599936490 :standard 1797599936491 :stress 1797599936492}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:18:57.402838356Z"}}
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
  {:post [(global/strict! :gcp.genai.types/GroundingMetadataSourceFlaggingUri
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.flagContentUri arg)) (assoc :flagContentUri
                                           (when (.isPresent (.flagContentUri
                                                               arg))
                                             (.get (.flagContentUri arg))))
      (.isPresent (.sourceId arg)) (assoc :sourceId
                                     (when (.isPresent (.sourceId arg))
                                       (.get (.sourceId arg)))))))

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