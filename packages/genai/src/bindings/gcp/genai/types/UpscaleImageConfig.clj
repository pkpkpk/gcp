;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UpscaleImageConfig
  {:doc
     "Configuration for upscaling an image.\n\nFor more information on this configuration, refer to the `Imagen API reference documentation\n<https://cloud.google.com/vertex-ai/generative-ai/docs/model-reference/imagen-api>`_."
   :file-git-sha "55a92c6e817e7b63911fca009580922a0888d4de"
   :fqcn "com.google.genai.types.UpscaleImageConfig"
   :gcp.dev/certification
     {:base-seed 1798842843912
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842843912 :standard 1798842843913 :stress 1798842843914}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:03.950457993Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float get int let seq
                   simple-keyword? some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.PersonGeneration :as PersonGeneration]
            [gcp.genai.types.SafetyFilterLevel :as SafetyFilterLevel]
            [gcp.global :as global])
  (:import [com.google.genai.types UpscaleImageConfig
            UpscaleImageConfig$Builder]))

(declare from-edn to-edn)

(defn ^UpscaleImageConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/UpscaleImageConfig arg :from-edn)
  (let [builder (UpscaleImageConfig/builder)]
    (when (some? (get arg :enhanceInputImage))
      (.enhanceInputImage builder (get arg :enhanceInputImage)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :imagePreservationFactor))
      (.imagePreservationFactor builder
                                (float (get arg :imagePreservationFactor))))
    (when (some? (get arg :includeRaiReason))
      (.includeRaiReason builder (get arg :includeRaiReason)))
    (when (seq (get arg :labels))
      (.labels builder (global/stringify-keys (get arg :labels))))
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
    (.build builder)))

(defn to-edn
  [^UpscaleImageConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.enhanceInputImage arg))
                  (assoc :enhanceInputImage
                    (when (.isPresent (.enhanceInputImage arg))
                      (.get (.enhanceInputImage arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.imagePreservationFactor arg))
                  (assoc :imagePreservationFactor
                    (when (.isPresent (.imagePreservationFactor arg))
                      (.get (.imagePreservationFactor arg))))
                (.isPresent (.includeRaiReason arg))
                  (assoc :includeRaiReason
                    (when (.isPresent (.includeRaiReason arg))
                      (.get (.includeRaiReason arg))))
                (.isPresent (.labels arg)) (assoc :labels
                                             (when (.isPresent (.labels arg))
                                               (global/keywordize-keys
                                                 (.get (.labels arg)))))
                (.isPresent (.outputCompressionQuality arg))
                  (assoc :outputCompressionQuality
                    (when (.isPresent (.outputCompressionQuality arg))
                      (.get (.outputCompressionQuality arg))))
                (.isPresent (.outputGcsUri arg))
                  (assoc :outputGcsUri
                    (when (.isPresent (.outputGcsUri arg))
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
                      (SafetyFilterLevel/to-edn (.get (.safetyFilterLevel
                                                        arg))))))]
      (global/strict! :gcp.genai.types/UpscaleImageConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for upscaling an image.\n\nFor more information on this configuration, refer to the `Imagen API reference documentation\n<https://cloud.google.com/vertex-ai/generative-ai/docs/model-reference/imagen-api>`_.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UpscaleImageConfig}
   [:enhanceInputImage
    {:optional true,
     :doc
       "Setter for enhanceInputImage.\n\nenhanceInputImage: Whether to add an image enhancing step before upscaling. It is expected\nto suppress the noise and JPEG compression artifacts from the input image."}
    :boolean]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:imagePreservationFactor
    {:optional true,
     :doc
       "Setter for imagePreservationFactor.\n\nimagePreservationFactor: With a higher image preservation factor, the original image\npixels are more respected. With a lower image preservation factor, the output image will have\nbe more different from the input image, but with finer details and less noise."}
    :f32]
   [:includeRaiReason
    {:optional true,
     :doc
       "Setter for includeRaiReason.\n\nincludeRaiReason: Whether to include a reason for filtered-out images in the response."}
    :boolean]
   [:labels
    {:optional true,
     :doc
       "Setter for labels.\n\nlabels: User specified labels to track billing usage."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:outputCompressionQuality
    {:optional true,
     :doc
       "Setter for outputCompressionQuality.\n\noutputCompressionQuality: The level of compression. Only applicable if the\n``output_mime_type`` is ``image/jpeg``."}
    :i32]
   [:outputGcsUri
    {:optional true,
     :doc
       "Setter for outputGcsUri.\n\noutputGcsUri: Cloud Storage URI used to store the generated images."}
    [:string {:min 1, :gen/max 1}]]
   [:outputMimeType
    {:optional true,
     :doc
       "Setter for outputMimeType.\n\noutputMimeType: The image format that the output should be saved as."}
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
    :gcp.genai.types/SafetyFilterLevel]])

(global/include-registry! "gcp.genai.types.UpscaleImageConfig"
                          {:gcp.genai.types/UpscaleImageConfig schema})