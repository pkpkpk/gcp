;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.GroundingToolCount
  {:doc "GroundingToolCount\n\n<p>The number of grounding tool counts."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.GroundingToolCount"
   :gcp.dev/certification
     {:base-seed 1797598464432
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598464432 :standard 1797598464433 :stress 1797598464434}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:25.260813705Z"}}
  (:require [gcp.genai.gaos.models.interactions.GroundingToolCountType :as
             GroundingToolCountType]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions GroundingToolCount
            GroundingToolCount$Builder]))

(declare from-edn to-edn)

(defn ^GroundingToolCount from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/GroundingToolCount
                  arg
                  :from-edn)
  (let [builder (GroundingToolCount/builder)]
    (when (some? (get arg :count)) (.count builder (int (get arg :count))))
    (when (some? (get arg :type))
      (.type builder (GroundingToolCountType/from-edn (get arg :type))))
    (.build builder)))

(defn to-edn
  [^GroundingToolCount arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/GroundingToolCount
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.count arg))
        (assoc :count (when (.isPresent (.count arg)) (.get (.count arg))))
      (.isPresent (.type arg)) (assoc :type
                                 (when (.isPresent (.type arg))
                                   (GroundingToolCountType/to-edn
                                     (.get (.type arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "GroundingToolCount\n\n<p>The number of grounding tool counts.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/GroundingToolCount}
   [:count
    {:optional true,
     :getter-doc "The number of grounding tool counts.",
     :setter-doc "The number of grounding tool counts."} :i32]
   [:type
    {:optional true,
     :getter-doc "The grounding tool type associated with the count.",
     :setter-doc "The grounding tool type associated with the count."}
    :gcp.genai.gaos.models.interactions/GroundingToolCountType]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.GroundingToolCount"
  {:gcp.genai.gaos.models.interactions/GroundingToolCount schema})