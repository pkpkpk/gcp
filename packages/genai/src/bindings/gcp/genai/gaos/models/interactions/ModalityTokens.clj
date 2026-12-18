;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ModalityTokens
  {:doc "ModalityTokens\n\n<p>The token count for a single response modality."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.ModalityTokens"
   :gcp.dev/certification
     {:base-seed 1797598469591
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598469591 :standard 1797598469592 :stress 1797598469593}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:30.428855344Z"}}
  (:require [gcp.genai.gaos.models.interactions.ResponseModality :as
             ResponseModality]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ModalityTokens
            ModalityTokens$Builder]))

(declare from-edn to-edn)

(defn ^ModalityTokens from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ModalityTokens
                  arg
                  :from-edn)
  (let [builder (ModalityTokens/builder)]
    (when (some? (get arg :modality))
      (.modality builder (ResponseModality/from-edn (get arg :modality))))
    (when (some? (get arg :tokens)) (.tokens builder (int (get arg :tokens))))
    (.build builder)))

(defn to-edn
  [^ModalityTokens arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ModalityTokens
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.modality arg)) (assoc :modality
                                     (when (.isPresent (.modality arg))
                                       (ResponseModality/to-edn (.get (.modality
                                                                        arg)))))
      (.isPresent (.tokens arg)) (assoc :tokens
                                   (when (.isPresent (.tokens arg))
                                     (.get (.tokens arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "ModalityTokens\n\n<p>The token count for a single response modality.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/ModalityTokens}
   [:modality {:optional true, :setter-doc nil}
    :gcp.genai.gaos.models.interactions/ResponseModality]
   [:tokens
    {:optional true,
     :getter-doc "Number of tokens for the modality.",
     :setter-doc "Number of tokens for the modality."} :i32]])

(global/include-registry! "gcp.genai.gaos.models.interactions.ModalityTokens"
                          {:gcp.genai.gaos.models.interactions/ModalityTokens
                             schema})