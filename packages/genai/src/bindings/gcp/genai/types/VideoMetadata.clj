;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoMetadata
  {:doc
     "Provides metadata for a video, including the start and end offsets for clipping and the frame\nrate."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.VideoMetadata"
   :gcp.dev/certification
     {:base-seed 1798842839520
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839520 :standard 1798842839521 :stress 1798842839522}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.549882157Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double fn get let mapv seq some?
                   when])
  (:require [gcp.genai.types.VideoMetadataContentLayer :as
             VideoMetadataContentLayer]
            [gcp.global :as global])
  (:import [com.google.genai.types VideoMetadata VideoMetadata$Builder
            VideoMetadataContentLayer$Known]))

(declare from-edn to-edn)

(defn ^VideoMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoMetadata arg :from-edn)
  (let [builder (VideoMetadata/builder)]
    (when (seq (get arg :contentLayers))
      (.contentLayers builder
                      (mapv VideoMetadataContentLayer/from-edn
                        (get arg :contentLayers))))
    (when (seq (get arg :contentLayersFromKnown))
      (.contentLayersFromKnown builder
                               (mapv VideoMetadataContentLayer$Known/valueOf
                                 (get arg :contentLayersFromKnown))))
    (when (seq (get arg :contentLayersFromString))
      (.contentLayersFromString builder
                                (seq (get arg :contentLayersFromString))))
    (when (some? (get arg :endOffset))
      (.endOffset builder (get arg :endOffset)))
    (when (some? (get arg :fps)) (.fps builder (double (get arg :fps))))
    (when (some? (get arg :startOffset))
      (.startOffset builder (get arg :startOffset)))
    (.build builder)))

(defn to-edn
  [^VideoMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.contentLayers arg))
                  (assoc :contentLayers
                    (when (.isPresent (.contentLayers arg))
                      (mapv VideoMetadataContentLayer/to-edn
                        (.get (.contentLayers arg)))))
                (.isPresent (.endOffset arg)) (assoc :endOffset
                                                (when (.isPresent (.endOffset
                                                                    arg))
                                                  (.get (.endOffset arg))))
                (.isPresent (.fps arg))
                  (assoc :fps (when (.isPresent (.fps arg)) (.get (.fps arg))))
                (.isPresent (.startOffset arg))
                  (assoc :startOffset
                    (when (.isPresent (.startOffset arg))
                      (.get (.startOffset arg)))))]
      (global/strict! :gcp.genai.types/VideoMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Provides metadata for a video, including the start and end offsets for clipping and the frame\nrate.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VideoMetadata}
   [:contentLayers
    {:optional true,
     :doc
       "Setter for contentLayers.\n\ncontentLayers: Optional. Content layers to return. If empty, defaults to [FRAMES, AUDIO]."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/VideoMetadataContentLayer]]
   [:endOffset
    {:optional true,
     :doc
       "Setter for endOffset.\n\nendOffset: Optional. The end offset of the video."}
    :Duration]
   [:fps
    {:optional true,
     :doc
       "Setter for fps.\n\nfps: Optional. The frame rate of the video sent to the model. If not specified, the\ndefault value is 1.0. The valid range is (0.0, 24.0]."}
    :f64]
   [:startOffset
    {:optional true,
     :doc
       "Setter for startOffset.\n\nstartOffset: Optional. The start offset of the video."}
    :Duration]])

(global/include-registry! "gcp.genai.types.VideoMetadata"
                          {:gcp.genai.types/VideoMetadata schema})