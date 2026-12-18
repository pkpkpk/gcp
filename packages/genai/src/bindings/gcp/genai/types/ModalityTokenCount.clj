;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModalityTokenCount
  {:doc
     "Represents a breakdown of token usage by modality. This message is used in CountTokensResponse\nand GenerateContentResponse.UsageMetadata to provide a detailed view of how many tokens are used\nby each modality (e.g., text, image, video) in a request. This is particularly useful for\nmultimodal models, allowing you to track and manage token consumption for billing and quota\npurposes."
   :file-git-sha "df1288b41fb885186781caa62321085034cac6eb"
   :fqcn "com.google.genai.types.ModalityTokenCount"
   :gcp.dev/certification
     {:base-seed 1797534263561
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534263561 :standard 1797534263562 :stress 1797534263563}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:24.423905508Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ModalityTokenCount % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.modality arg)) (assoc :modality
                                     (when (.isPresent (.modality arg))
                                       (MediaModality/to-edn (.get (.modality
                                                                     arg)))))
      (.isPresent (.tokenCount arg)) (assoc :tokenCount
                                       (when (.isPresent (.tokenCount arg))
                                         (.get (.tokenCount arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a breakdown of token usage by modality. This message is used in CountTokensResponse\nand GenerateContentResponse.UsageMetadata to provide a detailed view of how many tokens are used\nby each modality (e.g., text, image, video) in a request. This is particularly useful for\nmultimodal models, allowing you to track and manage token consumption for billing and quota\npurposes.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ModalityTokenCount}
   [:modality
    {:optional true,
     :getter-doc "The modality that this token count applies to.",
     :setter-doc
       "Setter for modality.\n\n<p>modality: The modality that this token count applies to."}
    :gcp.genai.types/MediaModality]
   [:tokenCount
    {:optional true,
     :getter-doc "The number of tokens counted for this modality.",
     :setter-doc
       "Setter for tokenCount.\n\n<p>tokenCount: The number of tokens counted for this modality."}
    :i32]])

(global/include-registry! "gcp.genai.types.ModalityTokenCount"
                          {:gcp.genai.types/ModalityTokenCount schema})