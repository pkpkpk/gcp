;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SegmentImageConfig
  {:doc "Configuration for segmenting an image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SegmentImageConfig"
   :gcp.dev/certification
     {:base-seed 1798842867335
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842867335 :standard 1798842867336 :stress 1798842867337}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:27.391435007Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float get int let seq
                   simple-keyword? some? when])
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
      (.labels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :maskDilation))
      (.maskDilation builder (float (get arg :maskDilation))))
    (when (some? (get arg :maxPredictions))
      (.maxPredictions builder (int (get arg :maxPredictions))))
    (when (some? (get arg :mode))
      (.mode builder (SegmentMode/from-edn (get arg :mode))))
    (.build builder)))

(defn to-edn
  [^SegmentImageConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.binaryColorThreshold arg))
                  (assoc :binaryColorThreshold
                    (when (.isPresent (.binaryColorThreshold arg))
                      (.get (.binaryColorThreshold arg))))
                (.isPresent (.confidenceThreshold arg))
                  (assoc :confidenceThreshold
                    (when (.isPresent (.confidenceThreshold arg))
                      (.get (.confidenceThreshold arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.labels arg)) (assoc :labels
                                             (when (.isPresent (.labels arg))
                                               (global/keywordize-keys
                                                 (.get (.labels arg)))))
                (.isPresent (.maskDilation arg))
                  (assoc :maskDilation
                    (when (.isPresent (.maskDilation arg))
                      (.get (.maskDilation arg))))
                (.isPresent (.maxPredictions arg))
                  (assoc :maxPredictions
                    (when (.isPresent (.maxPredictions arg))
                      (.get (.maxPredictions arg))))
                (.isPresent (.mode arg)) (assoc :mode
                                           (when (.isPresent (.mode arg))
                                             (SegmentMode/to-edn
                                               (.get (.mode arg))))))]
      (global/strict! :gcp.genai.types/SegmentImageConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for segmenting an image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SegmentImageConfig}
   [:binaryColorThreshold
    {:optional true,
     :doc
       "Setter for binaryColorThreshold.\n\nbinaryColorThreshold: The binary color threshold to apply to the masks. The threshold can\nbe set to a decimal value between 0 and 255 non-inclusive. Set to -1 for no binary color\nthresholding."}
    :f32]
   [:confidenceThreshold
    {:optional true,
     :doc
       "Setter for confidenceThreshold.\n\nconfidenceThreshold: The confidence score threshold for the detections as a decimal value.\nOnly predictions with a confidence score higher than this threshold will be returned."}
    :f32]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:labels
    {:optional true,
     :doc
       "Setter for labels.\n\nlabels: User specified labels to track billing usage."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:maskDilation
    {:optional true,
     :doc
       "Setter for maskDilation.\n\nmaskDilation: A decimal value representing how much dilation to apply to the masks. 0 for\nno dilation. 1.0 means the masked area covers the whole image."}
    :f32]
   [:maxPredictions
    {:optional true,
     :doc
       "Setter for maxPredictions.\n\nmaxPredictions: The maximum number of predictions to return up to, by top confidence\nscore."}
    :i32]
   [:mode
    {:optional true,
     :doc "Setter for mode.\n\nmode: The segmentation mode to use."}
    :gcp.genai.types/SegmentMode]])

(global/include-registry! "gcp.genai.types.SegmentImageConfig"
                          {:gcp.genai.types/SegmentImageConfig schema})