;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateVideosConfig
  {:doc "Configuration for generating videos."
   :file-git-sha "e089fcb3d99a03cc1ecb7786b8ef58966c25ac4d"
   :fqcn "com.google.genai.types.GenerateVideosConfig"
   :gcp.dev/certification
     {:base-seed 1798637247234
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637247234 :standard 1798637247235 :stress 1798637247236}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:27.306002209Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq
                   simple-keyword? some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.Image :as Image]
            [gcp.genai.types.ImageResizeMode :as ImageResizeMode]
            [gcp.genai.types.VideoCompressionQuality :as
             VideoCompressionQuality]
            [gcp.genai.types.VideoGenerationMask :as VideoGenerationMask]
            [gcp.genai.types.VideoGenerationReferenceImage :as
             VideoGenerationReferenceImage]
            [gcp.genai.types.WebhookConfig :as WebhookConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateVideosConfig
            GenerateVideosConfig$Builder]))

(declare from-edn to-edn)

(defn ^GenerateVideosConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateVideosConfig arg :from-edn)
  (let [builder (GenerateVideosConfig/builder)]
    (when (some? (get arg :aspectRatio))
      (.aspectRatio builder (get arg :aspectRatio)))
    (when (some? (get arg :compressionQuality))
      (.compressionQuality builder
                           (VideoCompressionQuality/from-edn
                             (get arg :compressionQuality))))
    (when (some? (get arg :durationSeconds))
      (.durationSeconds builder (int (get arg :durationSeconds))))
    (when (some? (get arg :enhancePrompt))
      (.enhancePrompt builder (get arg :enhancePrompt)))
    (when (some? (get arg :fps)) (.fps builder (int (get arg :fps))))
    (when (some? (get arg :generateAudio))
      (.generateAudio builder (get arg :generateAudio)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (seq (get arg :labels))
      (.labels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :lastFrame))
      (.lastFrame builder (Image/from-edn (get arg :lastFrame))))
    (when (some? (get arg :mask))
      (.mask builder (VideoGenerationMask/from-edn (get arg :mask))))
    (when (some? (get arg :negativePrompt))
      (.negativePrompt builder (get arg :negativePrompt)))
    (when (some? (get arg :numberOfVideos))
      (.numberOfVideos builder (int (get arg :numberOfVideos))))
    (when (some? (get arg :outputGcsUri))
      (.outputGcsUri builder (get arg :outputGcsUri)))
    (when (some? (get arg :personGeneration))
      (.personGeneration builder (get arg :personGeneration)))
    (when (some? (get arg :pubsubTopic))
      (.pubsubTopic builder (get arg :pubsubTopic)))
    (when (seq (get arg :referenceImages))
      (.referenceImages builder
                        (mapv VideoGenerationReferenceImage/from-edn
                          (get arg :referenceImages))))
    (when (some? (get arg :resizeMode))
      (.resizeMode builder (ImageResizeMode/from-edn (get arg :resizeMode))))
    (when (some? (get arg :resolution))
      (.resolution builder (get arg :resolution)))
    (when (some? (get arg :seed)) (.seed builder (int (get arg :seed))))
    (when (some? (get arg :webhookConfig))
      (.webhookConfig builder
                      (WebhookConfig/from-edn (get arg :webhookConfig))))
    (.build builder)))

(defn to-edn
  [^GenerateVideosConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.aspectRatio arg)) (assoc :aspectRatio
                                                  (when (.isPresent
                                                          (.aspectRatio arg))
                                                    (.get (.aspectRatio arg))))
                (.isPresent (.compressionQuality arg))
                  (assoc :compressionQuality
                    (when (.isPresent (.compressionQuality arg))
                      (VideoCompressionQuality/to-edn (.get (.compressionQuality
                                                              arg)))))
                (.isPresent (.durationSeconds arg))
                  (assoc :durationSeconds
                    (when (.isPresent (.durationSeconds arg))
                      (.get (.durationSeconds arg))))
                (.isPresent (.enhancePrompt arg))
                  (assoc :enhancePrompt
                    (when (.isPresent (.enhancePrompt arg))
                      (.get (.enhancePrompt arg))))
                (.isPresent (.fps arg))
                  (assoc :fps (when (.isPresent (.fps arg)) (.get (.fps arg))))
                (.isPresent (.generateAudio arg))
                  (assoc :generateAudio
                    (when (.isPresent (.generateAudio arg))
                      (.get (.generateAudio arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.labels arg)) (assoc :labels
                                             (when (.isPresent (.labels arg))
                                               (global/keywordize-keys
                                                 (.get (.labels arg)))))
                (.isPresent (.lastFrame arg))
                  (assoc :lastFrame
                    (when (.isPresent (.lastFrame arg))
                      (Image/to-edn (.get (.lastFrame arg)))))
                (.isPresent (.mask arg)) (assoc :mask
                                           (when (.isPresent (.mask arg))
                                             (VideoGenerationMask/to-edn
                                               (.get (.mask arg)))))
                (.isPresent (.negativePrompt arg))
                  (assoc :negativePrompt
                    (when (.isPresent (.negativePrompt arg))
                      (.get (.negativePrompt arg))))
                (.isPresent (.numberOfVideos arg))
                  (assoc :numberOfVideos
                    (when (.isPresent (.numberOfVideos arg))
                      (.get (.numberOfVideos arg))))
                (.isPresent (.outputGcsUri arg))
                  (assoc :outputGcsUri
                    (when (.isPresent (.outputGcsUri arg))
                      (.get (.outputGcsUri arg))))
                (.isPresent (.personGeneration arg))
                  (assoc :personGeneration
                    (when (.isPresent (.personGeneration arg))
                      (.get (.personGeneration arg))))
                (.isPresent (.pubsubTopic arg)) (assoc :pubsubTopic
                                                  (when (.isPresent
                                                          (.pubsubTopic arg))
                                                    (.get (.pubsubTopic arg))))
                (.isPresent (.referenceImages arg))
                  (assoc :referenceImages
                    (when (.isPresent (.referenceImages arg))
                      (mapv VideoGenerationReferenceImage/to-edn
                        (.get (.referenceImages arg)))))
                (.isPresent (.resizeMode arg))
                  (assoc :resizeMode
                    (when (.isPresent (.resizeMode arg))
                      (ImageResizeMode/to-edn (.get (.resizeMode arg)))))
                (.isPresent (.resolution arg)) (assoc :resolution
                                                 (when (.isPresent (.resolution
                                                                     arg))
                                                   (.get (.resolution arg))))
                (.isPresent (.seed arg)) (assoc :seed
                                           (when (.isPresent (.seed arg))
                                             (.get (.seed arg))))
                (.isPresent (.webhookConfig arg))
                  (assoc :webhookConfig
                    (when (.isPresent (.webhookConfig arg))
                      (WebhookConfig/to-edn (.get (.webhookConfig arg))))))]
      (global/strict! :gcp.genai.types/GenerateVideosConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for generating videos.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateVideosConfig}
   [:aspectRatio
    {:optional true,
     :getter-doc
       "The aspect ratio for the generated video. 16:9 (landscape) and 9:16 (portrait) are supported.",
     :setter-doc
       "Setter for aspectRatio.\n\n<p>aspectRatio: The aspect ratio for the generated video. 16:9 (landscape) and 9:16\n(portrait) are supported."}
    [:string {:min 1, :gen/max 1}]]
   [:compressionQuality
    {:optional true,
     :getter-doc "Compression quality of the generated videos.",
     :setter-doc
       "Setter for compressionQuality.\n\n<p>compressionQuality: Compression quality of the generated videos."}
    :gcp.genai.types/VideoCompressionQuality]
   [:durationSeconds
    {:optional true,
     :getter-doc "Duration of the clip for video generation in seconds.",
     :setter-doc
       "Setter for durationSeconds.\n\n<p>durationSeconds: Duration of the clip for video generation in seconds."}
    :i32]
   [:enhancePrompt
    {:optional true,
     :getter-doc "Whether to use the prompt rewriting logic.",
     :setter-doc
       "Setter for enhancePrompt.\n\n<p>enhancePrompt: Whether to use the prompt rewriting logic."}
    :boolean]
   [:fps
    {:optional true,
     :getter-doc "Frames per second for video generation.",
     :setter-doc
       "Setter for fps.\n\n<p>fps: Frames per second for video generation."}
    :i32]
   [:generateAudio
    {:optional true,
     :getter-doc "Whether to generate audio along with the video.",
     :setter-doc
       "Setter for generateAudio.\n\n<p>generateAudio: Whether to generate audio along with the video."}
    :boolean]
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
   [:lastFrame
    {:optional true,
     :getter-doc
       "Image to use as the last frame of generated videos. Only supported for image to video use\ncases.",
     :setter-doc
       "Setter for lastFrame.\n\n<p>lastFrame: Image to use as the last frame of generated videos. Only supported for image to\nvideo use cases."}
    :gcp.genai.types/Image]
   [:mask
    {:optional true,
     :getter-doc "The mask to use for generating videos.",
     :setter-doc
       "Setter for mask.\n\n<p>mask: The mask to use for generating videos."}
    :gcp.genai.types/VideoGenerationMask]
   [:negativePrompt
    {:optional true,
     :getter-doc
       "Explicitly state what should not be included in the generated videos.",
     :setter-doc
       "Setter for negativePrompt.\n\n<p>negativePrompt: Explicitly state what should not be included in the generated videos."}
    [:string {:min 1, :gen/max 1}]]
   [:numberOfVideos
    {:optional true,
     :getter-doc "Number of output videos.",
     :setter-doc
       "Setter for numberOfVideos.\n\n<p>numberOfVideos: Number of output videos."}
    :i32]
   [:outputGcsUri
    {:optional true,
     :getter-doc "The gcs bucket where to save the generated videos.",
     :setter-doc
       "Setter for outputGcsUri.\n\n<p>outputGcsUri: The gcs bucket where to save the generated videos."}
    [:string {:min 1, :gen/max 1}]]
   [:personGeneration
    {:optional true,
     :getter-doc
       "Whether allow to generate person videos, and restrict to specific ages. Supported values are:\ndont_allow, allow_adult.",
     :setter-doc
       "Setter for personGeneration.\n\n<p>personGeneration: Whether allow to generate person videos, and restrict to specific ages.\nSupported values are: dont_allow, allow_adult."}
    [:string {:min 1, :gen/max 1}]]
   [:pubsubTopic
    {:optional true,
     :getter-doc
       "The pubsub topic where to publish the video generation progress.",
     :setter-doc
       "Setter for pubsubTopic.\n\n<p>pubsubTopic: The pubsub topic where to publish the video generation progress."}
    [:string {:min 1, :gen/max 1}]]
   [:referenceImages
    {:optional true,
     :getter-doc
       "The images to use as the references to generate the videos. If this field is provided, the text\nprompt field must also be provided. The image, video, or last_frame field are not supported.\nEach image must be associated with a type. Veo 2 supports up to 3 asset images *or* 1 style\nimage.",
     :setter-doc
       "Setter for referenceImages.\n\n<p>referenceImages: The images to use as the references to generate the videos. If this field\nis provided, the text prompt field must also be provided. The image, video, or last_frame\nfield are not supported. Each image must be associated with a type. Veo 2 supports up to 3\nasset images *or* 1 style image."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/VideoGenerationReferenceImage]]
   [:resizeMode
    {:optional true,
     :getter-doc "Resize mode of the image input for video generation.",
     :setter-doc
       "Setter for resizeMode.\n\n<p>resizeMode: Resize mode of the image input for video generation."}
    :gcp.genai.types/ImageResizeMode]
   [:resolution
    {:optional true,
     :getter-doc
       "The resolution for the generated video. 720p and 1080p are supported.",
     :setter-doc
       "Setter for resolution.\n\n<p>resolution: The resolution for the generated video. 720p and 1080p are supported."}
    [:string {:min 1, :gen/max 1}]]
   [:seed
    {:optional true,
     :getter-doc
       "The RNG seed. If RNG seed is exactly same for each request with unchanged inputs, the\nprediction results will be consistent. Otherwise, a random RNG seed will be used each time to\nproduce a different result.",
     :setter-doc
       "Setter for seed.\n\n<p>seed: The RNG seed. If RNG seed is exactly same for each request with unchanged inputs,\nthe prediction results will be consistent. Otherwise, a random RNG seed will be used each\ntime to produce a different result."}
    :i32]
   [:webhookConfig
    {:optional true,
     :getter-doc
       "Webhook configuration for receiving notifications when the video generation operation\ncompletes.",
     :setter-doc
       "Setter for webhookConfig.\n\n<p>webhookConfig: Webhook configuration for receiving notifications when the video generation\noperation completes."}
    :gcp.genai.types/WebhookConfig]])

(global/include-registry! "gcp.genai.types.GenerateVideosConfig"
                          {:gcp.genai.types/GenerateVideosConfig schema})