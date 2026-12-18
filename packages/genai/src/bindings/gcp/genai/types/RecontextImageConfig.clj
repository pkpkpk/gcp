;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RecontextImageConfig
  {:doc "Configuration for recontextualizing an image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RecontextImageConfig"
   :gcp.dev/certification
     {:base-seed 1797600289039
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600289039 :standard 1797600289040 :stress 1797600289041}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:50.030223848Z"}}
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
      (.labels builder
               (into {} (map (fn [[k v]] [(name k) v])) (get arg :labels))))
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
  {:post [(global/strict! :gcp.genai.types/RecontextImageConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.baseSteps arg)) (assoc :baseSteps
                                      (when (.isPresent (.baseSteps arg))
                                        (.get (.baseSteps arg))))
      (.isPresent (.enhancePrompt arg))
        (assoc :enhancePrompt
          (when (.isPresent (.enhancePrompt arg)) (.get (.enhancePrompt arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.labels arg))
        (assoc :labels
          (when (.isPresent (.labels arg))
            (into {} (map (fn [[k v]] [(keyword k) v])) (.get (.labels arg)))))
      (.isPresent (.numberOfImages arg)) (assoc :numberOfImages
                                           (when (.isPresent (.numberOfImages
                                                               arg))
                                             (.get (.numberOfImages arg))))
      (.isPresent (.outputCompressionQuality arg))
        (assoc :outputCompressionQuality
          (when (.isPresent (.outputCompressionQuality arg))
            (.get (.outputCompressionQuality arg))))
      (.isPresent (.outputGcsUri arg)) (assoc :outputGcsUri
                                         (when (.isPresent (.outputGcsUri arg))
                                           (.get (.outputGcsUri arg))))
      (.isPresent (.outputMimeType arg)) (assoc :outputMimeType
                                           (when (.isPresent (.outputMimeType
                                                               arg))
                                             (.get (.outputMimeType arg))))
      (.isPresent (.personGeneration arg))
        (assoc :personGeneration
          (when (.isPresent (.personGeneration arg))
            (PersonGeneration/to-edn (.get (.personGeneration arg)))))
      (.isPresent (.safetyFilterLevel arg))
        (assoc :safetyFilterLevel
          (when (.isPresent (.safetyFilterLevel arg))
            (SafetyFilterLevel/to-edn (.get (.safetyFilterLevel arg)))))
      (.isPresent (.seed arg))
        (assoc :seed (when (.isPresent (.seed arg)) (.get (.seed arg)))))))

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