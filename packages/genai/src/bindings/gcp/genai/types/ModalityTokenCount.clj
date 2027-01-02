;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModalityTokenCount
  {:doc
     "Represents a breakdown of token usage by modality. This message is used in CountTokensResponse\nand GenerateContentResponse.UsageMetadata to provide a detailed view of how many tokens are used\nby each modality (e.g., text, image, video) in a request. This is particularly useful for\nmultimodal models, allowing you to track and manage token consumption for billing and quota\npurposes."
   :file-git-sha "df1288b41fb885186781caa62321085034cac6eb"
   :fqcn "com.google.genai.types.ModalityTokenCount"
   :gcp.dev/certification
     {:base-seed 1798842837991
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842837991 :standard 1798842837992 :stress 1798842837993}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:57.996244435Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.MediaModality :as MediaModality]
            [gcp.global :as global])
  (:import [com.google.genai.types ModalityTokenCount
            ModalityTokenCount$Builder]))

(declare from-edn to-edn)

(defn ^ModalityTokenCount from-edn
  [arg]
  (global/strict! :gcp.genai.types/ModalityTokenCount arg :from-edn)
  (let [builder (ModalityTokenCount/builder)]
    (when (some? (get arg :modality))
      (.modality builder (MediaModality/from-edn (get arg :modality))))
    (when (some? (get arg :tokenCount))
      (.tokenCount builder (int (get arg :tokenCount))))
    (.build builder)))

(defn to-edn
  [^ModalityTokenCount arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.modality arg))
                  (assoc :modality
                    (when (.isPresent (.modality arg))
                      (MediaModality/to-edn (.get (.modality arg)))))
                (.isPresent (.tokenCount arg)) (assoc :tokenCount
                                                 (when (.isPresent (.tokenCount
                                                                     arg))
                                                   (.get (.tokenCount arg)))))]
      (global/strict! :gcp.genai.types/ModalityTokenCount res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a breakdown of token usage by modality. This message is used in CountTokensResponse\nand GenerateContentResponse.UsageMetadata to provide a detailed view of how many tokens are used\nby each modality (e.g., text, image, video) in a request. This is particularly useful for\nmultimodal models, allowing you to track and manage token consumption for billing and quota\npurposes.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ModalityTokenCount}
   [:modality
    {:optional true,
     :doc
       "Setter for modality.\n\nmodality: The modality that this token count applies to."}
    :gcp.genai.types/MediaModality]
   [:tokenCount
    {:optional true,
     :doc
       "Setter for tokenCount.\n\ntokenCount: The number of tokens counted for this modality."}
    :i32]])

(global/include-registry! "gcp.genai.types.ModalityTokenCount"
                          {:gcp.genai.types/ModalityTokenCount schema})