;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SegmentImageResponse
  {:doc "The output images response."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SegmentImageResponse"
   :gcp.dev/certification
     {:base-seed 1797600309611
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600309611 :standard 1797600309612 :stress 1797600309613}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:25:10.633836269Z"}}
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
  {:post [(global/strict! :gcp.genai.types/SegmentImageResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.generatedMasks arg))
        (assoc :generatedMasks
          (when (.isPresent (.generatedMasks arg))
            (mapv GeneratedImageMask/to-edn (.get (.generatedMasks arg))))))))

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