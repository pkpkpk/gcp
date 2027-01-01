;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.GroundingToolCount
  {:doc "GroundingToolCount\n\n<p>The number of grounding tool counts."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.GroundingToolCount"
   :gcp.dev/certification
     {:base-seed 1798637229506
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229506 :standard 1798637229507 :stress 1798637229508}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.509838183Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.count arg)) (assoc :count
                                            (when (.isPresent (.count arg))
                                              (.get (.count arg))))
                (.isPresent (.type arg)) (assoc :type
                                           (when (.isPresent (.type arg))
                                             (GroundingToolCountType/to-edn
                                               (.get (.type arg))))))]
      (global/strict! :gcp.genai.gaos.models.interactions/GroundingToolCount
                      res
                      :to-edn)
      res)))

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