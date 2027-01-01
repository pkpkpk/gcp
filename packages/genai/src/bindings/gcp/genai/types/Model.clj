;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Model
  {:doc "A trained machine learning model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Model"
   :gcp.dev/certification
     {:base-seed 1798637241704
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241704 :standard 1798637241705 :stress 1798637241706}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.758615716Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float get int let mapv seq
                   simple-keyword? some? when])
  (:require [gcp.genai.types.Checkpoint :as Checkpoint]
            [gcp.genai.types.Endpoint :as Endpoint]
            [gcp.genai.types.TunedModelInfo :as TunedModelInfo]
            [gcp.global :as global])
  (:import [com.google.genai.types Model Model$Builder]))

(declare from-edn to-edn)

(defn ^Model from-edn
  [arg]
  (global/strict! :gcp.genai.types/Model arg :from-edn)
  (let [builder (Model/builder)]
    (when (seq (get arg :checkpoints))
      (.checkpoints builder (mapv Checkpoint/from-edn (get arg :checkpoints))))
    (when (some? (get arg :defaultCheckpointId))
      (.defaultCheckpointId builder (get arg :defaultCheckpointId)))
    (when (some? (get arg :description))
      (.description builder (get arg :description)))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (seq (get arg :endpoints))
      (.endpoints builder (mapv Endpoint/from-edn (get arg :endpoints))))
    (when (some? (get arg :inputTokenLimit))
      (.inputTokenLimit builder (int (get arg :inputTokenLimit))))
    (when (seq (get arg :labels))
      (.labels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :maxTemperature))
      (.maxTemperature builder (float (get arg :maxTemperature))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :outputTokenLimit))
      (.outputTokenLimit builder (int (get arg :outputTokenLimit))))
    (when (seq (get arg :supportedActions))
      (.supportedActions builder (seq (get arg :supportedActions))))
    (when (some? (get arg :temperature))
      (.temperature builder (float (get arg :temperature))))
    (when (some? (get arg :thinking)) (.thinking builder (get arg :thinking)))
    (when (some? (get arg :topK)) (.topK builder (int (get arg :topK))))
    (when (some? (get arg :topP)) (.topP builder (float (get arg :topP))))
    (when (some? (get arg :tunedModelInfo))
      (.tunedModelInfo builder
                       (TunedModelInfo/from-edn (get arg :tunedModelInfo))))
    (when (some? (get arg :version)) (.version builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^Model arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.checkpoints arg))
                (assoc :checkpoints
                  (when (.isPresent (.checkpoints arg))
                    (mapv Checkpoint/to-edn (.get (.checkpoints arg)))))
              (.isPresent (.defaultCheckpointId arg))
                (assoc :defaultCheckpointId
                  (when (.isPresent (.defaultCheckpointId arg))
                    (.get (.defaultCheckpointId arg))))
              (.isPresent (.description arg)) (assoc :description
                                                (when (.isPresent (.description
                                                                    arg))
                                                  (.get (.description arg))))
              (.isPresent (.displayName arg)) (assoc :displayName
                                                (when (.isPresent (.displayName
                                                                    arg))
                                                  (.get (.displayName arg))))
              (.isPresent (.endpoints arg))
                (assoc :endpoints
                  (when (.isPresent (.endpoints arg))
                    (mapv Endpoint/to-edn (.get (.endpoints arg)))))
              (.isPresent (.inputTokenLimit arg))
                (assoc :inputTokenLimit
                  (when (.isPresent (.inputTokenLimit arg))
                    (.get (.inputTokenLimit arg))))
              (.isPresent (.labels arg)) (assoc :labels
                                           (when (.isPresent (.labels arg))
                                             (global/keywordize-keys
                                               (.get (.labels arg)))))
              (.isPresent (.maxTemperature arg))
                (assoc :maxTemperature
                  (when (.isPresent (.maxTemperature arg))
                    (.get (.maxTemperature arg))))
              (.isPresent (.name arg))
                (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
              (.isPresent (.outputTokenLimit arg))
                (assoc :outputTokenLimit
                  (when (.isPresent (.outputTokenLimit arg))
                    (.get (.outputTokenLimit arg))))
              (.isPresent (.supportedActions arg))
                (assoc :supportedActions
                  (when (.isPresent (.supportedActions arg))
                    (seq (.get (.supportedActions arg)))))
              (.isPresent (.temperature arg)) (assoc :temperature
                                                (when (.isPresent (.temperature
                                                                    arg))
                                                  (.get (.temperature arg))))
              (.isPresent (.thinking arg)) (assoc :thinking
                                             (when (.isPresent (.thinking arg))
                                               (.get (.thinking arg))))
              (.isPresent (.topK arg))
                (assoc :topK (when (.isPresent (.topK arg)) (.get (.topK arg))))
              (.isPresent (.topP arg))
                (assoc :topP (when (.isPresent (.topP arg)) (.get (.topP arg))))
              (.isPresent (.tunedModelInfo arg))
                (assoc :tunedModelInfo
                  (when (.isPresent (.tunedModelInfo arg))
                    (TunedModelInfo/to-edn (.get (.tunedModelInfo arg)))))
              (.isPresent (.version arg)) (assoc :version
                                            (when (.isPresent (.version arg))
                                              (.get (.version arg)))))]
      (global/strict! :gcp.genai.types/Model res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A trained machine learning model.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Model}
   [:checkpoints
    {:optional true,
     :getter-doc "The checkpoints of the model.",
     :setter-doc
       "Setter for checkpoints.\n\n<p>checkpoints: The checkpoints of the model."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Checkpoint]]
   [:defaultCheckpointId
    {:optional true,
     :getter-doc "The default checkpoint id of a model version.",
     :setter-doc
       "Setter for defaultCheckpointId.\n\n<p>defaultCheckpointId: The default checkpoint id of a model version."}
    [:string {:min 1, :gen/max 1}]]
   [:description
    {:optional true,
     :getter-doc "Description of the model.",
     :setter-doc
       "Setter for description.\n\n<p>description: Description of the model."}
    [:string {:min 1, :gen/max 1}]]
   [:displayName
    {:optional true,
     :getter-doc "Display name of the model.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Display name of the model."}
    [:string {:min 1, :gen/max 1}]]
   [:endpoints
    {:optional true,
     :getter-doc
       "List of deployed models created from this base model. Note that a model could have been\ndeployed to endpoints in different locations.",
     :setter-doc
       "Setter for endpoints.\n\n<p>endpoints: List of deployed models created from this base model. Note that a model could\nhave been deployed to endpoints in different locations."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Endpoint]]
   [:inputTokenLimit
    {:optional true,
     :getter-doc
       "The maximum number of input tokens that the model can handle.",
     :setter-doc
       "Setter for inputTokenLimit.\n\n<p>inputTokenLimit: The maximum number of input tokens that the model can handle."}
    :i32]
   [:labels
    {:optional true,
     :getter-doc "Labels with user-defined metadata to organize your models.",
     :setter-doc
       "Setter for labels.\n\n<p>labels: Labels with user-defined metadata to organize your models."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:maxTemperature
    {:optional true,
     :getter-doc
       "The maximum temperature value used for sampling set when the dataset was saved. This value is\nused to tune the degree of randomness.",
     :setter-doc
       "Setter for maxTemperature.\n\n<p>maxTemperature: The maximum temperature value used for sampling set when the dataset was\nsaved. This value is used to tune the degree of randomness."}
    :f32]
   [:name
    {:optional true,
     :getter-doc "Resource name of the model.",
     :setter-doc "Setter for name.\n\n<p>name: Resource name of the model."}
    [:string {:min 1, :gen/max 1}]]
   [:outputTokenLimit
    {:optional true,
     :getter-doc
       "The maximum number of output tokens that the model can generate.",
     :setter-doc
       "Setter for outputTokenLimit.\n\n<p>outputTokenLimit: The maximum number of output tokens that the model can generate."}
    :i32]
   [:supportedActions
    {:optional true,
     :getter-doc "List of actions that are supported by the model.",
     :setter-doc
       "Setter for supportedActions.\n\n<p>supportedActions: List of actions that are supported by the model."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:temperature
    {:optional true,
     :getter-doc
       "Temperature value used for sampling set when the dataset was saved. This value is used to tune\nthe degree of randomness.",
     :setter-doc
       "Setter for temperature.\n\n<p>temperature: Temperature value used for sampling set when the dataset was saved. This\nvalue is used to tune the degree of randomness."}
    :f32]
   [:thinking
    {:optional true,
     :getter-doc
       "Whether the model supports thinking features. If true, thoughts are returned only if the model\nsupports thought and thoughts are available.",
     :setter-doc
       "Setter for thinking.\n\n<p>thinking: Whether the model supports thinking features. If true, thoughts are returned\nonly if the model supports thought and thoughts are available."}
    :boolean]
   [:topK
    {:optional true,
     :getter-doc
       "Optional. Specifies the top-k sampling threshold. The model considers only the top k most\nprobable tokens for the next token. This can be useful for generating more coherent and less\nrandom text. For example, a `top_k` of 40 means the model will choose the next word from the 40\nmost likely words.",
     :setter-doc
       "Setter for topK.\n\n<p>topK: Optional. Specifies the top-k sampling threshold. The model considers only the top k\nmost probable tokens for the next token. This can be useful for generating more coherent and\nless random text. For example, a `top_k` of 40 means the model will choose the next word from\nthe 40 most likely words."}
    :i32]
   [:topP
    {:optional true,
     :getter-doc
       "Optional. Specifies the nucleus sampling threshold. The model considers only the smallest set\nof tokens whose cumulative probability is at least `top_p`. This helps generate more diverse\nand less repetitive responses. For example, a `top_p` of 0.9 means the model considers tokens\nuntil the cumulative probability of the tokens to select from reaches 0.9. It's recommended to\nadjust either temperature or `top_p`, but not both.",
     :setter-doc
       "Setter for topP.\n\n<p>topP: Optional. Specifies the nucleus sampling threshold. The model considers only the\nsmallest set of tokens whose cumulative probability is at least `top_p`. This helps generate\nmore diverse and less repetitive responses. For example, a `top_p` of 0.9 means the model\nconsiders tokens until the cumulative probability of the tokens to select from reaches 0.9.\nIt's recommended to adjust either temperature or `top_p`, but not both."}
    :f32]
   [:tunedModelInfo
    {:optional true,
     :getter-doc "Information about the tuned model from the base model.",
     :setter-doc
       "Setter for tunedModelInfo.\n\n<p>tunedModelInfo: Information about the tuned model from the base model."}
    :gcp.genai.types/TunedModelInfo]
   [:version
    {:optional true,
     :getter-doc
       "Version ID of the model. A new version is committed when a new model version is uploaded or\ntrained under an existing model ID. The version ID is an auto-incrementing decimal number in\nstring representation.",
     :setter-doc
       "Setter for version.\n\n<p>version: Version ID of the model. A new version is committed when a new model version is\nuploaded or trained under an existing model ID. The version ID is an auto-incrementing\ndecimal number in string representation."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Model"
                          {:gcp.genai.types/Model schema})