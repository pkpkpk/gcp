;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EditImageConfig
  {:doc "Configuration for editing an image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.EditImageConfig"
   :gcp.dev/certification
     {:base-seed 1798842867145
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842867145 :standard 1798842867146 :stress 1798842867147}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:27.184828446Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float get int let seq
                   simple-keyword? some? when])
  (:require [gcp.genai.types.EditMode :as EditMode]
            [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.ImagePromptLanguage :as ImagePromptLanguage]
            [gcp.genai.types.PersonGeneration :as PersonGeneration]
            [gcp.genai.types.SafetyFilterLevel :as SafetyFilterLevel]
            [gcp.global :as global])
  (:import [com.google.genai.types EditImageConfig EditImageConfig$Builder]))

(declare from-edn to-edn)

(defn ^EditImageConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/EditImageConfig arg :from-edn)
  (let [builder (EditImageConfig/builder)]
    (when (some? (get arg :aspectRatio))
      (.aspectRatio builder (get arg :aspectRatio)))
    (when (some? (get arg :baseSteps))
      (.baseSteps builder (int (get arg :baseSteps))))
    (when (some? (get arg :editMode))
      (.editMode builder (EditMode/from-edn (get arg :editMode))))
    (when (some? (get arg :guidanceScale))
      (.guidanceScale builder (float (get arg :guidanceScale))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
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
  [^EditImageConfig arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.aspectRatio arg)) (assoc :aspectRatio
                                                (when (.isPresent (.aspectRatio
                                                                    arg))
                                                  (.get (.aspectRatio arg))))
              (.isPresent (.baseSteps arg))
                (assoc :baseSteps
                  (when (.isPresent (.baseSteps arg)) (.get (.baseSteps arg))))
              (.isPresent (.editMode arg)) (assoc :editMode
                                             (when (.isPresent (.editMode arg))
                                               (EditMode/to-edn (.get (.editMode
                                                                        arg)))))
              (.isPresent (.guidanceScale arg))
                (assoc :guidanceScale
                  (when (.isPresent (.guidanceScale arg))
                    (.get (.guidanceScale arg))))
              (.isPresent (.httpOptions arg))
                (assoc :httpOptions
                  (when (.isPresent (.httpOptions arg))
                    (HttpOptions/to-edn (.get (.httpOptions arg)))))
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
      (global/strict! :gcp.genai.types/EditImageConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for editing an image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EditImageConfig}
   [:aspectRatio
    {:optional true,
     :doc
       "Setter for aspectRatio.\n\naspectRatio: Aspect ratio of the generated images. Supported values are \"1:1\", \"3:4\",\n\"4:3\", \"9:16\", and \"16:9\"."}
    [:string {:min 1, :gen/max 1}]]
   [:baseSteps
    {:optional true,
     :doc
       "Setter for baseSteps.\n\nbaseSteps: The number of sampling steps. A higher value has better image quality, while a\nlower value has better latency."}
    :i32]
   [:editMode
    {:optional true,
     :doc
       "Setter for editMode.\n\neditMode: Describes the editing mode for the request."}
    :gcp.genai.types/EditMode]
   [:guidanceScale
    {:optional true,
     :doc
       "Setter for guidanceScale.\n\nguidanceScale: Controls how much the model adheres to the text prompt. Large values\nincrease output and prompt alignment, but may compromise image quality."}
    :f32]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:includeRaiReason
    {:optional true,
     :doc
       "Setter for includeRaiReason.\n\nincludeRaiReason: Whether to include the Responsible AI filter reason if the image is\nfiltered out of the response."}
    :boolean]
   [:includeSafetyAttributes
    {:optional true,
     :doc
       "Setter for includeSafetyAttributes.\n\nincludeSafetyAttributes: Whether to report the safety scores of each generated image and\nthe positive prompt in the response."}
    :boolean]
   [:labels
    {:optional true,
     :doc
       "Setter for labels.\n\nlabels: User specified labels to track billing usage."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:language
    {:optional true,
     :doc
       "Setter for language.\n\nlanguage: Language of the text in the prompt."}
    :gcp.genai.types/ImagePromptLanguage]
   [:negativePrompt
    {:optional true,
     :doc
       "Setter for negativePrompt.\n\nnegativePrompt: Description of what to discourage in the generated images."}
    [:string {:min 1, :gen/max 1}]]
   [:numberOfImages
    {:optional true,
     :doc
       "Setter for numberOfImages.\n\nnumberOfImages: Number of images to generate."}
    :i32]
   [:outputCompressionQuality
    {:optional true,
     :doc
       "Setter for outputCompressionQuality.\n\noutputCompressionQuality: Compression quality of the generated image (for ``image/jpeg``\nonly)."}
    :i32]
   [:outputGcsUri
    {:optional true,
     :doc
       "Setter for outputGcsUri.\n\noutputGcsUri: Cloud Storage URI used to store the generated images."}
    [:string {:min 1, :gen/max 1}]]
   [:outputMimeType
    {:optional true,
     :doc
       "Setter for outputMimeType.\n\noutputMimeType: MIME type of the generated image."}
    [:string {:min 1, :gen/max 1}]]
   [:personGeneration
    {:optional true,
     :doc
       "Setter for personGeneration.\n\npersonGeneration: Allows generation of people by the model."}
    :gcp.genai.types/PersonGeneration]
   [:safetyFilterLevel
    {:optional true,
     :doc
       "Setter for safetyFilterLevel.\n\nsafetyFilterLevel: Filter level for safety filtering."}
    :gcp.genai.types/SafetyFilterLevel]
   [:seed
    {:optional true,
     :doc
       "Setter for seed.\n\nseed: Random seed for image generation. This is not available when ``add_watermark`` is\nset to true."}
    :i32]])

(global/include-registry! "gcp.genai.types.EditImageConfig"
                          {:gcp.genai.types/EditImageConfig schema})