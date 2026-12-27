;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.GroundingToolCount
  {:doc "GroundingToolCount\n\n<p>The number of grounding tool counts."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.GroundingToolCount"
   :gcp.dev/certification
     {:base-seed 1798405871131
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405871131 :standard 1798405871132 :stress 1798405871133}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:13.335485414Z"}}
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