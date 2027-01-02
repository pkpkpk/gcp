;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageConfig
  {:doc "The image generation configuration to be used in GenerateContentConfig."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageConfig"
   :gcp.dev/certification
     {:base-seed 1798842845001
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842845001 :standard 1798842845002 :stress 1798842845003}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:05.010567353Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.Background :as Background]
            [gcp.genai.types.ImageConfigImageOutputOptions :as
             ImageConfigImageOutputOptions]
            [gcp.genai.types.ImageTask :as ImageTask]
            [gcp.genai.types.ProminentPeople :as ProminentPeople]
            [gcp.global :as global])
  (:import [com.google.genai.types ImageConfig ImageConfig$Builder]))

(declare from-edn to-edn)

(defn ^ImageConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageConfig arg :from-edn)
  (let [builder (ImageConfig/builder)]
    (when (some? (get arg :aspectRatio))
      (.aspectRatio builder (get arg :aspectRatio)))
    (when (some? (get arg :background))
      (.background builder (Background/from-edn (get arg :background))))
    (when (some? (get arg :imageOutputOptions))
      (.imageOutputOptions builder
                           (ImageConfigImageOutputOptions/from-edn
                             (get arg :imageOutputOptions))))
    (when (some? (get arg :imageSize))
      (.imageSize builder (get arg :imageSize)))
    (when (some? (get arg :outputCompressionQuality))
      (.outputCompressionQuality builder
                                 (int (get arg :outputCompressionQuality))))
    (when (some? (get arg :outputMimeType))
      (.outputMimeType builder (get arg :outputMimeType)))
    (when (some? (get arg :personGeneration))
      (.personGeneration builder (get arg :personGeneration)))
    (when (some? (get arg :prominentPeople))
      (.prominentPeople builder
                        (ProminentPeople/from-edn (get arg :prominentPeople))))
    (when (some? (get arg :task))
      (.task builder (ImageTask/from-edn (get arg :task))))
    (.build builder)))

(defn to-edn
  [^ImageConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.aspectRatio arg)) (assoc :aspectRatio
                                                  (when (.isPresent
                                                          (.aspectRatio arg))
                                                    (.get (.aspectRatio arg))))
                (.isPresent (.background arg))
                  (assoc :background
                    (when (.isPresent (.background arg))
                      (Background/to-edn (.get (.background arg)))))
                (.isPresent (.imageOutputOptions arg))
                  (assoc :imageOutputOptions
                    (when (.isPresent (.imageOutputOptions arg))
                      (ImageConfigImageOutputOptions/to-edn
                        (.get (.imageOutputOptions arg)))))
                (.isPresent (.imageSize arg)) (assoc :imageSize
                                                (when (.isPresent (.imageSize
                                                                    arg))
                                                  (.get (.imageSize arg))))
                (.isPresent (.outputCompressionQuality arg))
                  (assoc :outputCompressionQuality
                    (when (.isPresent (.outputCompressionQuality arg))
                      (.get (.outputCompressionQuality arg))))
                (.isPresent (.outputMimeType arg))
                  (assoc :outputMimeType
                    (when (.isPresent (.outputMimeType arg))
                      (.get (.outputMimeType arg))))
                (.isPresent (.personGeneration arg))
                  (assoc :personGeneration
                    (when (.isPresent (.personGeneration arg))
                      (.get (.personGeneration arg))))
                (.isPresent (.prominentPeople arg))
                  (assoc :prominentPeople
                    (when (.isPresent (.prominentPeople arg))
                      (ProminentPeople/to-edn (.get (.prominentPeople arg)))))
                (.isPresent (.task arg)) (assoc :task
                                           (when (.isPresent (.task arg))
                                             (ImageTask/to-edn
                                               (.get (.task arg))))))]
      (global/strict! :gcp.genai.types/ImageConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The image generation configuration to be used in GenerateContentConfig.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImageConfig}
   [:aspectRatio
    {:optional true,
     :doc
       "Setter for aspectRatio.\n\naspectRatio: Aspect ratio of the generated images. Supported values depend on the model\nand include \"1:1\", \"1:4\", \"4:1\", \"1:8\", \"8:1\", \"2:3\", \"3:2\", \"3:4\", \"4:3\", \"4:5\", \"5:4\",\n\"9:16\", \"16:9\", and \"21:9\". Cannot be specified when `image_size` is set to custom pixel\ndimensions."}
    [:string {:min 1, :gen/max 1}]]
   [:background
    {:optional true,
     :doc
       "Setter for background.\n\nbackground: Optional. Background transparency mode for generated images."}
    :gcp.genai.types/Background]
   [:imageOutputOptions
    {:optional true,
     :doc
       "Setter for imageOutputOptions.\n\nimageOutputOptions: Optional. The image output format for generated images. This field is\nnot supported in Gemini API."}
    :gcp.genai.types/ImageConfigImageOutputOptions]
   [:imageSize
    {:optional true,
     :doc
       "Setter for imageSize.\n\nimageSize: Optional. Specifies the size of generated images. Supported values depend on\nthe model and include `512`, `1K`, `2K`, `4K`, `8K`, or custom pixel dimensions in\n`<width>x<height>` format (for example, `1024x1024`). Custom pixel dimensions\ncannot be combined with `aspect_ratio`. If not specified, the model uses its default size."}
    [:string {:min 1, :gen/max 1}]]
   [:outputCompressionQuality
    {:optional true,
     :doc
       "Setter for outputCompressionQuality.\n\noutputCompressionQuality: Compression quality of the generated image (for ``image/jpeg``\nonly). This field is not supported in Gemini API."}
    :i32]
   [:outputMimeType
    {:optional true,
     :doc
       "Setter for outputMimeType.\n\noutputMimeType: MIME type of the generated image. This field is not supported in Gemini\nAPI."}
    [:string {:min 1, :gen/max 1}]]
   [:personGeneration
    {:optional true,
     :doc
       "Setter for personGeneration.\n\npersonGeneration: Controls the generation of people. Supported values are: ALLOW_ALL,\nALLOW_ADULT, ALLOW_NONE."}
    [:string {:min 1, :gen/max 1}]]
   [:prominentPeople
    {:optional true,
     :doc
       "Setter for prominentPeople.\n\nprominentPeople: Optional. Controls whether prominent people (celebrities) generation is\nallowed. If used with personGeneration, personGeneration enum would take precedence. For\ninstance, if ALLOW_NONE is set, all person generation would be blocked. If this field is\nunspecified, the default behavior is to allow prominent people. This field is not supported\nin Gemini API."}
    :gcp.genai.types/ProminentPeople]
   [:task
    {:optional true,
     :doc
       "Setter for task.\n\ntask: Optional. Optional image task. If not set, the model decides what to do from the\nprompt and input images."}
    :gcp.genai.types/ImageTask]])

(global/include-registry! "gcp.genai.types.ImageConfig"
                          {:gcp.genai.types/ImageConfig schema})