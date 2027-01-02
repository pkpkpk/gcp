;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.DetectContentResponse
  {:doc "Response message for PredictionService.DetectContent."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.DetectContentResponse"
   :gcp.dev/certification
     {:base-seed 1798888673222
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888673222 :standard 1798888673223 :stress 1798888673224}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:53.235195887Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.agentplatform.types.AiGeneratedLikelihood :as
             AiGeneratedLikelihood]
            [gcp.agentplatform.types.C2paResult :as C2paResult]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types DetectContentResponse
            DetectContentResponse$Builder]))

(declare from-edn to-edn)

(defn ^DetectContentResponse from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/DetectContentResponse arg :from-edn)
  (let [builder (DetectContentResponse/builder)]
    (when (some? (get arg :aiGeneratedLikelihood))
      (.aiGeneratedLikelihood builder
                              (AiGeneratedLikelihood/from-edn
                                (get arg :aiGeneratedLikelihood))))
    (when (seq (get arg :c2pa))
      (.c2pa builder (mapv C2paResult/from-edn (get arg :c2pa))))
    (when (some? (get arg :modelVersion))
      (.modelVersion builder (get arg :modelVersion)))
    (when (some? (get arg :responseId))
      (.responseId builder (get arg :responseId)))
    (.build builder)))

(defn to-edn
  [^DetectContentResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.aiGeneratedLikelihood arg))
                  (assoc :aiGeneratedLikelihood
                    (when (.isPresent (.aiGeneratedLikelihood arg))
                      (AiGeneratedLikelihood/to-edn
                        (.get (.aiGeneratedLikelihood arg)))))
                (.isPresent (.c2pa arg)) (assoc :c2pa
                                           (when (.isPresent (.c2pa arg))
                                             (mapv C2paResult/to-edn
                                               (.get (.c2pa arg)))))
                (.isPresent (.modelVersion arg))
                  (assoc :modelVersion
                    (when (.isPresent (.modelVersion arg))
                      (.get (.modelVersion arg))))
                (.isPresent (.responseId arg)) (assoc :responseId
                                                 (when (.isPresent (.responseId
                                                                     arg))
                                                   (.get (.responseId arg)))))]
      (global/strict! :gcp.agentplatform.types/DetectContentResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response message for PredictionService.DetectContent.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/DetectContentResponse}
   [:aiGeneratedLikelihood
    {:optional true,
     :doc
       "Setter for aiGeneratedLikelihood.\n\naiGeneratedLikelihood: Output only. Categorical likelihood that the content was generated\nor modified by AI."}
    :gcp.agentplatform.types/AiGeneratedLikelihood]
   [:c2pa
    {:optional true,
     :doc
       "Setter for c2pa.\n\nc2pa: Output only. C2PA Content Credentials verification results."}
    [:sequential {:min 1, :gen/max 2} :gcp.agentplatform.types/C2paResult]]
   [:modelVersion
    {:optional true,
     :doc
       "Setter for modelVersion.\n\nmodelVersion: Output only. Version of the detection pipeline that produced the verdict\n(for example, ``ai-content-detection@001``)."}
    [:string {:min 1, :gen/max 1}]]
   [:responseId
    {:optional true,
     :doc
       "Setter for responseId.\n\nresponseId: Output only. Unique identifier for the detection response."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.agentplatform.types.DetectContentResponse"
                          {:gcp.agentplatform.types/DetectContentResponse
                             schema})