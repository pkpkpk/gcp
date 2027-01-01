;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RecontextImageConfig
  {:doc "Configuration for recontextualizing an image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RecontextImageConfig"
   :gcp.dev/certification
     {:base-seed 1798637246470
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637246470 :standard 1798637246471 :stress 1798637246472}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:26.487713004Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let seq simple-keyword?
                   some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.PersonGeneration :as PersonGeneration]
            [gcp.genai.types.SafetyFilterLevel :as SafetyFilterLevel]
            [gcp.global :as global])
  (:import [com.google.genai.types RecontextImageConfig
            RecontextImageConfig$Builder]))

(declare from-edn to-edn)

(defn ^RecontextImageConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/RecontextImageConfig arg :from-edn)
  (let [builder (RecontextImageConfig/builder)]
    (when (some? (get arg :baseSteps))
      (.baseSteps builder (int (get arg :baseSteps))))
    (when (some? (get arg :enhancePrompt))
      (.enhancePrompt builder (get arg :enhancePrompt)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (seq (get arg :labels))
      (.labels builder (global/stringify-keys (get arg :labels))))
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
  [^RecontextImageConfig arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.baseSteps arg))
                (assoc :baseSteps
                  (when (.isPresent (.baseSteps arg)) (.get (.baseSteps arg))))
              (.isPresent (.enhancePrompt arg))
                (assoc :enhancePrompt
                  (when (.isPresent (.enhancePrompt arg))
                    (.get (.enhancePrompt arg))))
              (.isPresent (.httpOptions arg))
                (assoc :httpOptions
                  (when (.isPresent (.httpOptions arg))
                    (HttpOptions/to-edn (.get (.httpOptions arg)))))
              (.isPresent (.labels arg)) (assoc :labels
                                           (when (.isPresent (.labels arg))
                                             (global/keywordize-keys
                                               (.get (.labels arg)))))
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
      (global/strict! :gcp.genai.types/RecontextImageConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for recontextualizing an image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RecontextImageConfig}
   [:baseSteps
    {:optional true,
     :getter-doc
       "The number of sampling steps. A higher value has better image quality, while a lower value has\nbetter latency.",
     :setter-doc
       "Setter for baseSteps.\n\n<p>baseSteps: The number of sampling steps. A higher value has better image quality, while a\nlower value has better latency."}
    :i32]
   [:enhancePrompt
    {:optional true,
     :getter-doc "Whether to use the prompt rewriting logic.",
     :setter-doc
       "Setter for enhancePrompt.\n\n<p>enhancePrompt: Whether to use the prompt rewriting logic."}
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
     :getter-doc
       "Whether allow to generate person images, and restrict to specific ages.",
     :setter-doc
       "Setter for personGeneration.\n\n<p>personGeneration: Whether allow to generate person images, and restrict to specific ages."}
    :gcp.genai.types/PersonGeneration]
   [:safetyFilterLevel
    {:optional true,
     :getter-doc "Filter level for safety filtering.",
     :setter-doc
       "Setter for safetyFilterLevel.\n\n<p>safetyFilterLevel: Filter level for safety filtering."}
    :gcp.genai.types/SafetyFilterLevel]
   [:seed
    {:optional true,
     :getter-doc "Random seed for image generation.",
     :setter-doc
       "Setter for seed.\n\n<p>seed: Random seed for image generation."} :i32]])

(global/include-registry! "gcp.genai.types.RecontextImageConfig"
                          {:gcp.genai.types/RecontextImageConfig schema})