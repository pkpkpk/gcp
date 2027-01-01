;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ModalityTokens
  {:doc "ModalityTokens\n\n<p>The token count for a single response modality."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.ModalityTokens"
   :gcp.dev/certification
     {:base-seed 1798637229556
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229556 :standard 1798637229557 :stress 1798637229558}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.559295714Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.modality arg))
                  (assoc :modality
                    (when (.isPresent (.modality arg))
                      (ResponseModality/to-edn (.get (.modality arg)))))
                (.isPresent (.tokens arg)) (assoc :tokens
                                             (when (.isPresent (.tokens arg))
                                               (.get (.tokens arg)))))]
      (global/strict! :gcp.genai.gaos.models.interactions/ModalityTokens
                      res
                      :to-edn)
      res)))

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