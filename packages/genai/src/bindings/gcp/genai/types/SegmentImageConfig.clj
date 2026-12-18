;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SegmentImageConfig
  {:doc "Configuration for segmenting an image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SegmentImageConfig"
   :gcp.dev/certification
     {:base-seed 1797600250531
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600250531 :standard 1797600250532 :stress 1797600250533}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:11.595811953Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.SegmentMode :as SegmentMode]
            [gcp.global :as global])
  (:import [com.google.genai.types SegmentImageConfig
            SegmentImageConfig$Builder]))

(declare from-edn to-edn)

(defn ^SegmentImageConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/SegmentImageConfig arg :from-edn)
  (let [builder (SegmentImageConfig/builder)]
    (when (some? (get arg :binaryColorThreshold))
      (.binaryColorThreshold builder (float (get arg :binaryColorThreshold))))
    (when (some? (get arg :confidenceThreshold))
      (.confidenceThreshold builder (float (get arg :confidenceThreshold))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (seq (get arg :labels))
      (.labels builder
               (into {} (map (fn [[k v]] [(name k) v])) (get arg :labels))))
    (when (some? (get arg :maskDilation))
      (.maskDilation builder (float (get arg :maskDilation))))
    (when (some? (get arg :maxPredictions))
      (.maxPredictions builder (int (get arg :maxPredictions))))
    (when (some? (get arg :mode))
      (.mode builder (SegmentMode/from-edn (get arg :mode))))
    (.build builder)))

(defn to-edn
  [^SegmentImageConfig arg]
  {:post [(global/strict! :gcp.genai.types/SegmentImageConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.binaryColorThreshold arg))
        (assoc :binaryColorThreshold
          (when (.isPresent (.binaryColorThreshold arg))
            (.get (.binaryColorThreshold arg))))
      (.isPresent (.confidenceThreshold arg))
        (assoc :confidenceThreshold
          (when (.isPresent (.confidenceThreshold arg))
            (.get (.confidenceThreshold arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.labels arg))
        (assoc :labels
          (when (.isPresent (.labels arg))
            (into {} (map (fn [[k v]] [(keyword k) v])) (.get (.labels arg)))))
      (.isPresent (.maskDilation arg)) (assoc :maskDilation
                                         (when (.isPresent (.maskDilation arg))
                                           (.get (.maskDilation arg))))
      (.isPresent (.maxPredictions arg)) (assoc :maxPredictions
                                           (when (.isPresent (.maxPredictions
                                                               arg))
                                             (.get (.maxPredictions arg))))
      (.isPresent (.mode arg)) (assoc :mode
                                 (when (.isPresent (.mode arg))
                                   (SegmentMode/to-edn (.get (.mode arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for segmenting an image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SegmentImageConfig}
   [:binaryColorThreshold
    {:optional true,
     :getter-doc
       "The binary color threshold to apply to the masks. The threshold can be set to a decimal value\nbetween 0 and 255 non-inclusive. Set to -1 for no binary color thresholding.",
     :setter-doc
       "Setter for binaryColorThreshold.\n\n<p>binaryColorThreshold: The binary color threshold to apply to the masks. The threshold can\nbe set to a decimal value between 0 and 255 non-inclusive. Set to -1 for no binary color\nthresholding."}
    :f32]
   [:confidenceThreshold
    {:optional true,
     :getter-doc
       "The confidence score threshold for the detections as a decimal value. Only predictions with a\nconfidence score higher than this threshold will be returned.",
     :setter-doc
       "Setter for confidenceThreshold.\n\n<p>confidenceThreshold: The confidence score threshold for the detections as a decimal value.\nOnly predictions with a confidence score higher than this threshold will be returned."}
    :f32]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:labels
    {:optional true,
     :getter-doc "User specified labels to track billing usage.",
     :setter-doc
       "Setter for labels.\n\n<p>labels: User specified labels to track billing usage."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:maskDilation
    {:optional true,
     :getter-doc
       "A decimal value representing how much dilation to apply to the masks. 0 for no dilation. 1.0\nmeans the masked area covers the whole image.",
     :setter-doc
       "Setter for maskDilation.\n\n<p>maskDilation: A decimal value representing how much dilation to apply to the masks. 0 for\nno dilation. 1.0 means the masked area covers the whole image."}
    :f32]
   [:maxPredictions
    {:optional true,
     :getter-doc
       "The maximum number of predictions to return up to, by top confidence score.",
     :setter-doc
       "Setter for maxPredictions.\n\n<p>maxPredictions: The maximum number of predictions to return up to, by top confidence\nscore."}
    :i32]
   [:mode
    {:optional true,
     :getter-doc "The segmentation mode to use.",
     :setter-doc "Setter for mode.\n\n<p>mode: The segmentation mode to use."}
    :gcp.genai.types/SegmentMode]])

(global/include-registry! "gcp.genai.types.SegmentImageConfig"
                          {:gcp.genai.types/SegmentImageConfig schema})