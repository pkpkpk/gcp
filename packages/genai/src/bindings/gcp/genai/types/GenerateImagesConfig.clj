;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateImagesConfig
  {:doc "The config for generating an images."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateImagesConfig"
   :gcp.dev/certification
     {:base-seed 1798637243180
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637243180 :standard 1798637243181 :stress 1798637243182}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:23.215808471Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float get int let seq
                   simple-keyword? some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.ImagePromptLanguage :as ImagePromptLanguage]
            [gcp.genai.types.PersonGeneration :as PersonGeneration]
            [gcp.genai.types.SafetyFilterLevel :as SafetyFilterLevel]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateImagesConfig
            GenerateImagesConfig$Builder]))

(declare from-edn to-edn)

(defn ^GenerateImagesConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateImagesConfig arg :from-edn)
  (let [builder (GenerateImagesConfig/builder)]
    (when (some? (get arg :aspectRatio))
      (.aspectRatio builder (get arg :aspectRatio)))
    (when (some? (get arg :enhancePrompt))
      (.enhancePrompt builder (get arg :enhancePrompt)))
    (when (some? (get arg :guidanceScale))
      (.guidanceScale builder (float (get arg :guidanceScale))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :imageSize))
      (.imageSize builder (get arg :imageSize)))
    (when (some? (get arg :includeRaiReason))
      (.includeRaiReason builder (get arg :includeRaiReason)))
    (when (some? (get arg :includeSafetyAttributes))
      (.includeSafetyAttributes builder (get arg :includeSafetyAttributes)))
    (when (seq (get arg :labels))
      (.labels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :language))
      (.language builder (ImagePromptLanguage/from-edn (get arg :language))))
    (when (some? (get arg :negativePrompt))
      (.negativePrompt builder (get arg :negativePrompt)))
    (when (some? (get arg :numberOfImages))
      (.numberOfImages builder (int (get arg :numberOfImages))))
    (when (some? (get arg :outputCompressionQuality))
      (.outputCompressionQuality builder
                                 (int (get arg :outputCompressionQuality))))
    (when (some? (get arg :outputGcsUri))
      (.outputGcsUri builder (get arg :outputGcsUri)))
    (when (some? (get arg :outputMimeType))
      (.outputMimeType builder (get arg :outputMimeType)))
    (when (some? (get arg :personGeneration))
      (.personGeneration builder
                         (PersonGeneration/from-edn (get arg
                                                         :personGeneration))))
    (when (some? (get arg :safetyFilterLevel))
      (.safetyFilterLevel builder
                          (SafetyFilterLevel/from-edn
                            (get arg :safetyFilterLevel))))
    (when (some? (get arg :seed)) (.seed builder (int (get arg :seed))))
    (.build builder)))

(defn to-edn
  [^GenerateImagesConfig arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.aspectRatio arg)) (assoc :aspectRatio
                                                (when (.isPresent (.aspectRatio
                                                                    arg))
                                                  (.get (.aspectRatio arg))))
              (.isPresent (.enhancePrompt arg))
                (assoc :enhancePrompt
                  (when (.isPresent (.enhancePrompt arg))
                    (.get (.enhancePrompt arg))))
              (.isPresent (.guidanceScale arg))
                (assoc :guidanceScale
                  (when (.isPresent (.guidanceScale arg))
                    (.get (.guidanceScale arg))))
              (.isPresent (.httpOptions arg))
                (assoc :httpOptions
                  (when (.isPresent (.httpOptions arg))
                    (HttpOptions/to-edn (.get (.httpOptions arg)))))
              (.isPresent (.imageSize arg))
                (assoc :imageSize
                  (when (.isPresent (.imageSize arg)) (.get (.imageSize arg))))
              (.isPresent (.includeRaiReason arg))
                (assoc :includeRaiReason
                  (when (.isPresent (.includeRaiReason arg))
                    (.get (.includeRaiReason arg))))
              (.isPresent (.includeSafetyAttributes arg))
                (assoc :includeSafetyAttributes
                  (when (.isPresent (.includeSafetyAttributes arg))
                    (.get (.includeSafetyAttributes arg))))
              (.isPresent (.labels arg)) (assoc :labels
                                           (when (.isPresent (.labels arg))
                                             (global/keywordize-keys
                                               (.get (.labels arg)))))
              (.isPresent (.language arg)) (assoc :language
                                             (when (.isPresent (.language arg))
                                               (ImagePromptLanguage/to-edn
                                                 (.get (.language arg)))))
              (.isPresent (.negativePrompt arg))
                (assoc :negativePrompt
                  (when (.isPresent (.negativePrompt arg))
                    (.get (.negativePrompt arg))))
              (.isPresent (.numberOfImages arg))
                (assoc :numberOfImages
                  (when (.isPresent (.numberOfImages arg))
                    (.get (.numberOfImages arg))))
              (.isPresent (.outputCompressionQuality arg))
                (assoc :outputCompressionQuality
                  (when (.isPresent (.outputCompressionQuality arg))
                    (.get (.outputCompressionQuality arg))))
              (.isPresent (.outputGcsUri arg)) (assoc :outputGcsUri
                                                 (when (.isPresent
                                                         (.outputGcsUri arg))
                                                   (.get (.outputGcsUri arg))))
              (.isPresent (.outputMimeType arg))
                (assoc :outputMimeType
                  (when (.isPresent (.outputMimeType arg))
                    (.get (.outputMimeType arg))))
              (.isPresent (.personGeneration arg))
                (assoc :personGeneration
                  (when (.isPresent (.personGeneration arg))
                    (PersonGeneration/to-edn (.get (.personGeneration arg)))))
              (.isPresent (.safetyFilterLevel arg))
                (assoc :safetyFilterLevel
                  (when (.isPresent (.safetyFilterLevel arg))
                    (SafetyFilterLevel/to-edn (.get (.safetyFilterLevel arg)))))
              (.isPresent (.seed arg)) (assoc :seed
                                         (when (.isPresent (.seed arg))
                                           (.get (.seed arg)))))]
      (global/strict! :gcp.genai.types/GenerateImagesConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The config for generating an images.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateImagesConfig}
   [:aspectRatio
    {:optional true,
     :getter-doc
       "Aspect ratio of the generated images. Supported values are \"1:1\", \"3:4\", \"4:3\", \"9:16\", and\n\"16:9\".",
     :setter-doc
       "Setter for aspectRatio.\n\n<p>aspectRatio: Aspect ratio of the generated images. Supported values are \"1:1\", \"3:4\",\n\"4:3\", \"9:16\", and \"16:9\"."}
    [:string {:min 1, :gen/max 1}]]
   [:enhancePrompt
    {:optional true,
     :getter-doc "Whether to use the prompt rewriting logic.",
     :setter-doc
       "Setter for enhancePrompt.\n\n<p>enhancePrompt: Whether to use the prompt rewriting logic."}
    :boolean]
   [:guidanceScale
    {:optional true,
     :getter-doc
       "Controls how much the model adheres to the text prompt. Large values increase output and prompt\nalignment, but may compromise image quality.",
     :setter-doc
       "Setter for guidanceScale.\n\n<p>guidanceScale: Controls how much the model adheres to the text prompt. Large values\nincrease output and prompt alignment, but may compromise image quality."}
    :f32]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:imageSize
    {:optional true,
     :getter-doc
       "The size of the largest dimension of the generated image. Supported sizes are 1K and 2K (not\nsupported for Imagen 3 models).",
     :setter-doc
       "Setter for imageSize.\n\n<p>imageSize: The size of the largest dimension of the generated image. Supported sizes are\n1K and 2K (not supported for Imagen 3 models)."}
    [:string {:min 1, :gen/max 1}]]
   [:includeRaiReason
    {:optional true,
     :getter-doc
       "Whether to include the Responsible AI filter reason if the image is filtered out of the\nresponse.",
     :setter-doc
       "Setter for includeRaiReason.\n\n<p>includeRaiReason: Whether to include the Responsible AI filter reason if the image is\nfiltered out of the response."}
    :boolean]
   [:includeSafetyAttributes
    {:optional true,
     :getter-doc
       "Whether to report the safety scores of each generated image and the positive prompt in the\nresponse.",
     :setter-doc
       "Setter for includeSafetyAttributes.\n\n<p>includeSafetyAttributes: Whether to report the safety scores of each generated image and\nthe positive prompt in the response."}
    :boolean]
   [:labels
    {:optional true,
     :getter-doc "User specified labels to track billing usage.",
     :setter-doc
       "Setter for labels.\n\n<p>labels: User specified labels to track billing usage."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:language
    {:optional true,
     :getter-doc "Language of the text in the prompt.",
     :setter-doc
       "Setter for language.\n\n<p>language: Language of the text in the prompt."}
    :gcp.genai.types/ImagePromptLanguage]
   [:negativePrompt
    {:optional true,
     :getter-doc "Description of what to discourage in the generated images.",
     :setter-doc
       "Setter for negativePrompt.\n\n<p>negativePrompt: Description of what to discourage in the generated images."}
    [:string {:min 1, :gen/max 1}]]
   [:numberOfImages
    {:optional true,
     :getter-doc "Number of images to generate.",
     :setter-doc
       "Setter for numberOfImages.\n\n<p>numberOfImages: Number of images to generate."}
    :i32]
   [:outputCompressionQuality
    {:optional true,
     :getter-doc
       "Compression quality of the generated image (for ``image/jpeg`` only).",
     :setter-doc
       "Setter for outputCompressionQuality.\n\n<p>outputCompressionQuality: Compression quality of the generated image (for ``image/jpeg``\nonly)."}
    :i32]
   [:outputGcsUri
    {:optional true,
     :getter-doc "Cloud Storage URI used to store the generated images.",
     :setter-doc
       "Setter for outputGcsUri.\n\n<p>outputGcsUri: Cloud Storage URI used to store the generated images."}
    [:string {:min 1, :gen/max 1}]]
   [:outputMimeType
    {:optional true,
     :getter-doc "MIME type of the generated image.",
     :setter-doc
       "Setter for outputMimeType.\n\n<p>outputMimeType: MIME type of the generated image."}
    [:string {:min 1, :gen/max 1}]]
   [:personGeneration
    {:optional true,
     :getter-doc "Allows generation of people by the model.",
     :setter-doc
       "Setter for personGeneration.\n\n<p>personGeneration: Allows generation of people by the model."}
    :gcp.genai.types/PersonGeneration]
   [:safetyFilterLevel
    {:optional true,
     :getter-doc "Filter level for safety filtering.",
     :setter-doc
       "Setter for safetyFilterLevel.\n\n<p>safetyFilterLevel: Filter level for safety filtering."}
    :gcp.genai.types/SafetyFilterLevel]
   [:seed
    {:optional true,
     :getter-doc
       "Random seed for image generation. This is not available when ``add_watermark`` is set to true.",
     :setter-doc
       "Setter for seed.\n\n<p>seed: Random seed for image generation. This is not available when ``add_watermark`` is\nset to true."}
    :i32]])

(global/include-registry! "gcp.genai.types.GenerateImagesConfig"
                          {:gcp.genai.types/GenerateImagesConfig schema})