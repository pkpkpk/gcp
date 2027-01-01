;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SegmentImageResponse
  {:doc "The output images response."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SegmentImageResponse"
   :gcp.dev/certification
     {:base-seed 1798637247392
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637247392 :standard 1798637247393 :stress 1798637247394}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:27.423267854Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.genai.types.GeneratedImageMask :as GeneratedImageMask]
            [gcp.global :as global])
  (:import [com.google.genai.types SegmentImageResponse
            SegmentImageResponse$Builder]))

(declare from-edn to-edn)

(defn ^SegmentImageResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/SegmentImageResponse arg :from-edn)
  (let [builder (SegmentImageResponse/builder)]
    (when (seq (get arg :generatedMasks))
      (.generatedMasks builder
                       (mapv GeneratedImageMask/from-edn
                         (get arg :generatedMasks))))
    (.build builder)))

(defn to-edn
  [^SegmentImageResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.generatedMasks arg))
                  (assoc :generatedMasks
                    (when (.isPresent (.generatedMasks arg))
                      (mapv GeneratedImageMask/to-edn
                        (.get (.generatedMasks arg))))))]
      (global/strict! :gcp.genai.types/SegmentImageResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The output images response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SegmentImageResponse}
   [:generatedMasks
    {:optional true,
     :getter-doc "List of generated image masks.",
     :setter-doc
       "Setter for generatedMasks.\n\n<p>generatedMasks: List of generated image masks."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/GeneratedImageMask]]])

(global/include-registry! "gcp.genai.types.SegmentImageResponse"
                          {:gcp.genai.types/SegmentImageResponse schema})