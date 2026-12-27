;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ModalityTokens
  {:doc "ModalityTokens\n\n<p>The token count for a single response modality."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.ModalityTokens"
   :gcp.dev/certification
     {:base-seed 1798405877643
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405877643 :standard 1798405877644 :stress 1798405877645}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:20.252212615Z"}}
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