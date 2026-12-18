;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoMetadata
  {:doc
     "Provides metadata for a video, including the start and end offsets for clipping and the frame\nrate."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.VideoMetadata"
   :gcp.dev/certification
     {:base-seed 1797534303472
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534303472 :standard 1797534303473 :stress 1797534303474}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:04.391165463Z"}}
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
  {:post [(global/strict! :gcp.genai.types/VideoMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.contentLayers arg))
        (assoc :contentLayers
          (when (.isPresent (.contentLayers arg))
            (mapv VideoMetadataContentLayer/to-edn
              (.get (.contentLayers arg)))))
      (.isPresent (.endOffset arg)) (assoc :endOffset
                                      (when (.isPresent (.endOffset arg))
                                        (.get (.endOffset arg))))
      (.isPresent (.fps arg))
        (assoc :fps (when (.isPresent (.fps arg)) (.get (.fps arg))))
      (.isPresent (.startOffset arg)) (assoc :startOffset
                                        (when (.isPresent (.startOffset arg))
                                          (.get (.startOffset arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Provides metadata for a video, including the start and end offsets for clipping and the frame\nrate.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VideoMetadata}
   [:contentLayers
    {:optional true,
     :getter-doc
       "Optional. Content layers to return. If empty, defaults to [FRAMES, AUDIO].",
     :setter-doc
       "Setter for contentLayers.\n\n<p>contentLayers: Optional. Content layers to return. If empty, defaults to [FRAMES, AUDIO]."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/VideoMetadataContentLayer]]
   [:endOffset
    {:optional true,
     :getter-doc "Optional. The end offset of the video.",
     :setter-doc
       "Setter for endOffset.\n\n<p>endOffset: Optional. The end offset of the video."}
    :Duration]
   [:fps
    {:optional true,
     :getter-doc
       "Optional. The frame rate of the video sent to the model. If not specified, the default value is\n1.0. The valid range is (0.0, 24.0].",
     :setter-doc
       "Setter for fps.\n\n<p>fps: Optional. The frame rate of the video sent to the model. If not specified, the\ndefault value is 1.0. The valid range is (0.0, 24.0]."}
    :f64]
   [:startOffset
    {:optional true,
     :getter-doc "Optional. The start offset of the video.",
     :setter-doc
       "Setter for startOffset.\n\n<p>startOffset: Optional. The start offset of the video."}
    :Duration]])

(global/include-registry! "gcp.genai.types.VideoMetadata"
                          {:gcp.genai.types/VideoMetadata schema})