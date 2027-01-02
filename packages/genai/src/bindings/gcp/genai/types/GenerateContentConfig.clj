;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateContentConfig
  {:doc
     "Optional model configuration parameters.\n\nFor more information, see `Content generation parameters\n<https://cloud.google.com/vertex-ai/generative-ai/docs/multimodal/content-generation-parameters>`_."
   :file-git-sha "a955c64ab69a3429e13de759fc332fb7984fd05c"
   :fqcn "com.google.genai.types.GenerateContentConfig"
   :gcp.dev/certification
     {:base-seed 1798842846062
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842846062 :standard 1798842846063 :stress 1798842846064}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:06.698509390Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn float get int let mapv
                   seq simple-keyword? some? when])
  (:require [gcp.genai.types.AudioTranscriptionConfig :as
             AudioTranscriptionConfig]
            [gcp.genai.types.AutomaticFunctionCallingConfig :as
             AutomaticFunctionCallingConfig]
            [gcp.genai.types.Content :as Content]
            [gcp.genai.types.GenerationConfigRoutingConfig :as
             GenerationConfigRoutingConfig]
            [gcp.genai.types.GenerationOutputConfig :as GenerationOutputConfig]
            [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.ImageConfig :as ImageConfig]
            [gcp.genai.types.MediaResolution :as MediaResolution]
            [gcp.genai.types.ModelArmorConfig :as ModelArmorConfig]
            [gcp.genai.types.ModelSelectionConfig :as ModelSelectionConfig]
            [gcp.genai.types.RequestCacheControl :as RequestCacheControl]
            [gcp.genai.types.SafetySetting :as SafetySetting]
            [gcp.genai.types.Schema :as Schema]
            [gcp.genai.types.ServiceTier :as ServiceTier]
            [gcp.genai.types.SpeechConfig :as SpeechConfig]
            [gcp.genai.types.ThinkingConfig :as ThinkingConfig]
            [gcp.genai.types.Tool :as Tool]
            [gcp.genai.types.ToolConfig :as ToolConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateContentConfig
            GenerateContentConfig$Builder]))

(declare from-edn to-edn)

(defn ^GenerateContentConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateContentConfig arg :from-edn)
  (let [builder (GenerateContentConfig/builder)]
    (when (some? (get arg :audioTimestamp))
      (.audioTimestamp builder (get arg :audioTimestamp)))
    (when (some? (get arg :audioTranscriptionConfig))
      (.audioTranscriptionConfig builder
                                 (AudioTranscriptionConfig/from-edn
                                   (get arg :audioTranscriptionConfig))))
    (when (some? (get arg :automaticContinuation))
      (.automaticContinuation builder (get arg :automaticContinuation)))
    (when (some? (get arg :automaticFunctionCalling))
      (.automaticFunctionCalling builder
                                 (AutomaticFunctionCallingConfig/from-edn
                                   (get arg :automaticFunctionCalling))))
    (when (some? (get arg :cacheControl))
      (.cacheControl builder
                     (RequestCacheControl/from-edn (get arg :cacheControl))))
    (when (some? (get arg :cachedContent))
      (.cachedContent builder (get arg :cachedContent)))
    (when (some? (get arg :candidateCount))
      (.candidateCount builder (int (get arg :candidateCount))))
    (when (some? (get arg :continuationToken))
      (.continuationToken builder (byte-array (get arg :continuationToken))))
    (when (some? (get arg :enableEnhancedCivicAnswers))
      (.enableEnhancedCivicAnswers builder
                                   (get arg :enableEnhancedCivicAnswers)))
    (when (some? (get arg :frequencyPenalty))
      (.frequencyPenalty builder (float (get arg :frequencyPenalty))))
    (when (some? (get arg :generationOutputConfig))
      (.generationOutputConfig builder
                               (GenerationOutputConfig/from-edn
                                 (get arg :generationOutputConfig))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :imageConfig))
      (.imageConfig builder (ImageConfig/from-edn (get arg :imageConfig))))
    (when (seq (get arg :labels))
      (.labels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :logprobs))
      (.logprobs builder (int (get arg :logprobs))))
    (when (some? (get arg :maxOutputTokens))
      (.maxOutputTokens builder (int (get arg :maxOutputTokens))))
    (when (some? (get arg :mediaResolution))
      (.mediaResolution builder
                        (MediaResolution/from-edn (get arg :mediaResolution))))
    (when (some? (get arg :modelArmorConfig))
      (.modelArmorConfig builder
                         (ModelArmorConfig/from-edn (get arg
                                                         :modelArmorConfig))))
    (when (some? (get arg :modelSelectionConfig))
      (.modelSelectionConfig builder
                             (ModelSelectionConfig/from-edn
                               (get arg :modelSelectionConfig))))
    (when (some? (get arg :presencePenalty))
      (.presencePenalty builder (float (get arg :presencePenalty))))
    (when (some? (get arg :responseJsonSchema))
      (.responseJsonSchema builder (get arg :responseJsonSchema)))
    (when (some? (get arg :responseLogprobs))
      (.responseLogprobs builder (get arg :responseLogprobs)))
    (when (some? (get arg :responseMimeType))
      (.responseMimeType builder (get arg :responseMimeType)))
    (when (seq (get arg :responseModalities))
      (.responseModalities builder (seq (get arg :responseModalities))))
    (when (some? (get arg :responseSchema))
      (.responseSchema builder (Schema/from-edn (get arg :responseSchema))))
    (when (some? (get arg :routingConfig))
      (.routingConfig builder
                      (GenerationConfigRoutingConfig/from-edn
                        (get arg :routingConfig))))
    (when (seq (get arg :safetySettings))
      (.safetySettings builder
                       (mapv SafetySetting/from-edn (get arg :safetySettings))))
    (when (some? (get arg :seed)) (.seed builder (int (get arg :seed))))
    (when (some? (get arg :serviceTier))
      (.serviceTier builder (ServiceTier/from-edn (get arg :serviceTier))))
    (when (some? (get arg :shouldReturnHttpResponse))
      (.shouldReturnHttpResponse builder (get arg :shouldReturnHttpResponse)))
    (when (some? (get arg :speechConfig))
      (.speechConfig builder (SpeechConfig/from-edn (get arg :speechConfig))))
    (when (seq (get arg :stopSequences))
      (.stopSequences builder (seq (get arg :stopSequences))))
    (when (some? (get arg :store)) (.store builder (get arg :store)))
    (when (some? (get arg :systemInstruction))
      (.systemInstruction builder
                          (Content/from-edn (get arg :systemInstruction))))
    (when (some? (get arg :temperature))
      (.temperature builder (float (get arg :temperature))))
    (when (some? (get arg :thinkingConfig))
      (.thinkingConfig builder
                       (ThinkingConfig/from-edn (get arg :thinkingConfig))))
    (when (some? (get arg :toolConfig))
      (.toolConfig builder (ToolConfig/from-edn (get arg :toolConfig))))
    (when (seq (get arg :tools))
      (.tools builder (mapv Tool/from-edn (get arg :tools))))
    (when (some? (get arg :topK)) (.topK builder (float (get arg :topK))))
    (when (some? (get arg :topP)) (.topP builder (float (get arg :topP))))
    (.build builder)))

(defn to-edn
  [^GenerateContentConfig arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.audioTimestamp arg))
                (assoc :audioTimestamp
                  (when (.isPresent (.audioTimestamp arg))
                    (.get (.audioTimestamp arg))))
              (.isPresent (.audioTranscriptionConfig arg))
                (assoc :audioTranscriptionConfig
                  (when (.isPresent (.audioTranscriptionConfig arg))
                    (AudioTranscriptionConfig/to-edn
                      (.get (.audioTranscriptionConfig arg)))))
              (.isPresent (.automaticContinuation arg))
                (assoc :automaticContinuation
                  (when (.isPresent (.automaticContinuation arg))
                    (.get (.automaticContinuation arg))))
              (.isPresent (.automaticFunctionCalling arg))
                (assoc :automaticFunctionCalling
                  (when (.isPresent (.automaticFunctionCalling arg))
                    (AutomaticFunctionCallingConfig/to-edn
                      (.get (.automaticFunctionCalling arg)))))
              (.isPresent (.cacheControl arg))
                (assoc :cacheControl
                  (when (.isPresent (.cacheControl arg))
                    (RequestCacheControl/to-edn (.get (.cacheControl arg)))))
              (.isPresent (.cachedContent arg))
                (assoc :cachedContent
                  (when (.isPresent (.cachedContent arg))
                    (.get (.cachedContent arg))))
              (.isPresent (.candidateCount arg))
                (assoc :candidateCount
                  (when (.isPresent (.candidateCount arg))
                    (.get (.candidateCount arg))))
              (.isPresent (.continuationToken arg))
                (assoc :continuationToken
                  (when (.isPresent (.continuationToken arg))
                    (seq (.get (.continuationToken arg)))))
              (.isPresent (.enableEnhancedCivicAnswers arg))
                (assoc :enableEnhancedCivicAnswers
                  (when (.isPresent (.enableEnhancedCivicAnswers arg))
                    (.get (.enableEnhancedCivicAnswers arg))))
              (.isPresent (.frequencyPenalty arg))
                (assoc :frequencyPenalty
                  (when (.isPresent (.frequencyPenalty arg))
                    (.get (.frequencyPenalty arg))))
              (.isPresent (.generationOutputConfig arg))
                (assoc :generationOutputConfig
                  (when (.isPresent (.generationOutputConfig arg))
                    (GenerationOutputConfig/to-edn
                      (.get (.generationOutputConfig arg)))))
              (.isPresent (.httpOptions arg))
                (assoc :httpOptions
                  (when (.isPresent (.httpOptions arg))
                    (HttpOptions/to-edn (.get (.httpOptions arg)))))
              (.isPresent (.imageConfig arg))
                (assoc :imageConfig
                  (when (.isPresent (.imageConfig arg))
                    (ImageConfig/to-edn (.get (.imageConfig arg)))))
              (.isPresent (.labels arg)) (assoc :labels
                                           (when (.isPresent (.labels arg))
                                             (global/keywordize-keys
                                               (.get (.labels arg)))))
              (.isPresent (.logprobs arg)) (assoc :logprobs
                                             (when (.isPresent (.logprobs arg))
                                               (.get (.logprobs arg))))
              (.isPresent (.maxOutputTokens arg))
                (assoc :maxOutputTokens
                  (when (.isPresent (.maxOutputTokens arg))
                    (.get (.maxOutputTokens arg))))
              (.isPresent (.mediaResolution arg))
                (assoc :mediaResolution
                  (when (.isPresent (.mediaResolution arg))
                    (MediaResolution/to-edn (.get (.mediaResolution arg)))))
              (.isPresent (.modelArmorConfig arg))
                (assoc :modelArmorConfig
                  (when (.isPresent (.modelArmorConfig arg))
                    (ModelArmorConfig/to-edn (.get (.modelArmorConfig arg)))))
              (.isPresent (.modelSelectionConfig arg))
                (assoc :modelSelectionConfig
                  (when (.isPresent (.modelSelectionConfig arg))
                    (ModelSelectionConfig/to-edn (.get (.modelSelectionConfig
                                                         arg)))))
              (.isPresent (.presencePenalty arg))
                (assoc :presencePenalty
                  (when (.isPresent (.presencePenalty arg))
                    (.get (.presencePenalty arg))))
              (.isPresent (.responseJsonSchema arg))
                (assoc :responseJsonSchema
                  (when (.isPresent (.responseJsonSchema arg))
                    (.get (.responseJsonSchema arg))))
              (.isPresent (.responseLogprobs arg))
                (assoc :responseLogprobs
                  (when (.isPresent (.responseLogprobs arg))
                    (.get (.responseLogprobs arg))))
              (.isPresent (.responseMimeType arg))
                (assoc :responseMimeType
                  (when (.isPresent (.responseMimeType arg))
                    (.get (.responseMimeType arg))))
              (.isPresent (.responseModalities arg))
                (assoc :responseModalities
                  (when (.isPresent (.responseModalities arg))
                    (seq (.get (.responseModalities arg)))))
              (.isPresent (.responseSchema arg))
                (assoc :responseSchema
                  (when (.isPresent (.responseSchema arg))
                    (Schema/to-edn (.get (.responseSchema arg)))))
              (.isPresent (.routingConfig arg))
                (assoc :routingConfig
                  (when (.isPresent (.routingConfig arg))
                    (GenerationConfigRoutingConfig/to-edn (.get (.routingConfig
                                                                  arg)))))
              (.isPresent (.safetySettings arg))
                (assoc :safetySettings
                  (when (.isPresent (.safetySettings arg))
                    (mapv SafetySetting/to-edn (.get (.safetySettings arg)))))
              (.isPresent (.seed arg))
                (assoc :seed (when (.isPresent (.seed arg)) (.get (.seed arg))))
              (.isPresent (.serviceTier arg))
                (assoc :serviceTier
                  (when (.isPresent (.serviceTier arg))
                    (ServiceTier/to-edn (.get (.serviceTier arg)))))
              (.isPresent (.shouldReturnHttpResponse arg))
                (assoc :shouldReturnHttpResponse
                  (when (.isPresent (.shouldReturnHttpResponse arg))
                    (.get (.shouldReturnHttpResponse arg))))
              (.isPresent (.speechConfig arg))
                (assoc :speechConfig
                  (when (.isPresent (.speechConfig arg))
                    (SpeechConfig/to-edn (.get (.speechConfig arg)))))
              (.isPresent (.stopSequences arg))
                (assoc :stopSequences
                  (when (.isPresent (.stopSequences arg))
                    (seq (.get (.stopSequences arg)))))
              (.isPresent (.store arg)) (assoc :store
                                          (when (.isPresent (.store arg))
                                            (.get (.store arg))))
              (.isPresent (.systemInstruction arg))
                (assoc :systemInstruction
                  (when (.isPresent (.systemInstruction arg))
                    (Content/to-edn (.get (.systemInstruction arg)))))
              (.isPresent (.temperature arg)) (assoc :temperature
                                                (when (.isPresent (.temperature
                                                                    arg))
                                                  (.get (.temperature arg))))
              (.isPresent (.thinkingConfig arg))
                (assoc :thinkingConfig
                  (when (.isPresent (.thinkingConfig arg))
                    (ThinkingConfig/to-edn (.get (.thinkingConfig arg)))))
              (.isPresent (.toolConfig arg))
                (assoc :toolConfig
                  (when (.isPresent (.toolConfig arg))
                    (ToolConfig/to-edn (.get (.toolConfig arg)))))
              (.isPresent (.tools arg)) (assoc :tools
                                          (when (.isPresent (.tools arg))
                                            (mapv Tool/to-edn
                                              (.get (.tools arg)))))
              (.isPresent (.topK arg))
                (assoc :topK (when (.isPresent (.topK arg)) (.get (.topK arg))))
              (.isPresent (.topP arg)) (assoc :topP
                                         (when (.isPresent (.topP arg))
                                           (.get (.topP arg)))))]
      (global/strict! :gcp.genai.types/GenerateContentConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Optional model configuration parameters.\n\nFor more information, see `Content generation parameters\n<https://cloud.google.com/vertex-ai/generative-ai/docs/multimodal/content-generation-parameters>`_.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateContentConfig}
   [:audioTimestamp
    {:optional true,
     :doc
       "Setter for audioTimestamp.\n\naudioTimestamp: If enabled, audio timestamp will be included in the request to the model."}
    :boolean]
   [:audioTranscriptionConfig
    {:optional true,
     :doc
       "Setter for audioTranscriptionConfig.\n\naudioTranscriptionConfig: Optional. Configuration for audio transcription (speech\nrecognition)."}
    :gcp.genai.types/AudioTranscriptionConfig]
   [:automaticContinuation
    {:optional true,
     :doc
       "Setter for automaticContinuation.\n\nautomaticContinuation: Defaults to true. When a response ends with finish reason\n`CONTINUATION`, the SDK sends the same request again with the response's continuation token\nuntil the model finishes. Timeouts, retries and billing apply to each request. Set to false\nto turn this off."}
    :boolean]
   [:automaticFunctionCalling
    {:optional true,
     :doc
       "Setter for automaticFunctionCalling.\n\nautomaticFunctionCalling: The configuration for automatic function calling."}
    :gcp.genai.types/AutomaticFunctionCallingConfig]
   [:cacheControl
    {:optional true,
     :doc
       "Setter for cacheControl.\n\ncacheControl: Request-level prefix caching controls. When omitted, the project or platform\ndefault applies. Cannot be combined with `cached_content` unless `mode` is `OFF`. This field\nis not supported in Gemini platform."}
    :gcp.genai.types/RequestCacheControl]
   [:cachedContent
    {:optional true,
     :doc
       "Setter for cachedContent.\n\ncachedContent: Resource name of a context cache that can be used in subsequent requests."}
    [:string {:min 1, :gen/max 1}]]
   [:candidateCount
    {:optional true,
     :doc
       "Setter for candidateCount.\n\ncandidateCount: Number of response variations to return."}
    :i32]
   [:continuationToken
    {:optional true,
     :doc
       "Setter for continuationToken.\n\ncontinuationToken: An opaque continuation token used to resume generation from a previous\nresponse that stopped with `finish_reason` set to `CONTINUATION`."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:enableEnhancedCivicAnswers
    {:optional true,
     :doc
       "Setter for enableEnhancedCivicAnswers.\n\nenableEnhancedCivicAnswers: Enables enhanced civic answers. It may not be available for\nall models. This field is not supported in Gemini platform."}
    :boolean]
   [:frequencyPenalty
    {:optional true,
     :doc
       "Setter for frequencyPenalty.\n\nfrequencyPenalty: Positive values penalize tokens that repeatedly appear in the generated\ntext, increasing the probability of generating more diverse content."}
    :f32]
   [:generationOutputConfig
    {:optional true,
     :doc
       "Setter for generationOutputConfig.\n\ngenerationOutputConfig: Optional. Configuration for persisting output assets to external\nstorage."}
    :gcp.genai.types/GenerationOutputConfig]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:imageConfig
    {:optional true,
     :doc
       "Setter for imageConfig.\n\nimageConfig: The image generation configuration."}
    :gcp.genai.types/ImageConfig]
   [:labels
    {:optional true,
     :doc
       "Setter for labels.\n\nlabels: Labels with user-defined metadata for the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:logprobs
    {:optional true,
     :doc
       "Setter for logprobs.\n\nlogprobs: Number of top candidate tokens to return the log probabilities for at each\ngeneration step."}
    :i32]
   [:maxOutputTokens
    {:optional true,
     :doc
       "Setter for maxOutputTokens.\n\nmaxOutputTokens: Maximum number of tokens that can be generated in the response."}
    :i32]
   [:mediaResolution
    {:optional true,
     :doc
       "Setter for mediaResolution.\n\nmediaResolution: If specified, the media resolution specified will be used."}
    :gcp.genai.types/MediaResolution]
   [:modelArmorConfig
    {:optional true,
     :doc
       "Setter for modelArmorConfig.\n\nmodelArmorConfig: Settings for prompt and response sanitization using the Model Armor\nservice. If supplied, safety_settings must not be supplied."}
    :gcp.genai.types/ModelArmorConfig]
   [:modelSelectionConfig
    {:optional true,
     :doc
       "Setter for modelSelectionConfig.\n\nmodelSelectionConfig: Configuration for model selection."}
    :gcp.genai.types/ModelSelectionConfig]
   [:presencePenalty
    {:optional true,
     :doc
       "Setter for presencePenalty.\n\npresencePenalty: Positive values penalize tokens that already appear in the generated\ntext, increasing the probability of generating more diverse content."}
    :f32]
   [:responseJsonSchema
    {:optional true,
     :doc
       "Setter for responseJsonSchema.\n\nresponseJsonSchema: Optional. Output schema of the generated response. This is an\nalternative to `response_schema` that accepts [JSON Schema](https://json-schema.org/). If\nset, `response_schema` must be omitted, but `response_mime_type` is required. While the full\nJSON Schema may be sent, not all features are supported. Specifically, only the following\nproperties are supported: - `$id` - `$defs` - `$ref` - `$anchor` - `type` - `format` -\n`title` - `description` - `enum` (for strings and numbers) - `items` - `prefixItems` -\n`minItems` - `maxItems` - `minimum` - `maximum` - `anyOf` - `oneOf` (interpreted the same as\n`anyOf`) - `properties` - `additionalProperties` - `required` The non-standard\n`propertyOrdering` property may also be set. Cyclic references are unrolled to a limited\ndegree and, as such, may only be used within non-required properties. (Nullable properties\nare not sufficient.) If `$ref` is set on a sub-schema, no other properties, except for than\nthose starting as a `$`, may be set."}
    :any]
   [:responseLogprobs
    {:optional true,
     :doc
       "Setter for responseLogprobs.\n\nresponseLogprobs: Whether to return the log probabilities of the tokens that were chosen\nby the model at each step."}
    :boolean]
   [:responseMimeType
    {:optional true,
     :doc
       "Setter for responseMimeType.\n\nresponseMimeType: Output response mimetype of the generated candidate text. Supported\nmimetype: - `text/plain`: (default) Text output. - `application/json`: JSON response in the\ncandidates. The model needs to be prompted to output the appropriate response type, otherwise\nthe behavior is undefined."}
    [:string {:min 1, :gen/max 1}]]
   [:responseModalities
    {:optional true,
     :doc
       "Setter for responseModalities.\n\nresponseModalities: The requested modalities of the response. Represents the set of\nmodalities that the model can return."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:responseSchema
    {:optional true,
     :doc
       "Setter for responseSchema.\n\nresponseSchema: The `Schema` object allows the definition of input and output data types.\nThese types can be objects, but also primitives and arrays. Represents a select subset of an\n[OpenAPI 3.0 schema object](https://spec.openapis.org/oas/v3.0.3#schema). If set, a\ncompatible response_mime_type must also be set. Compatible mimetypes: `application/json`:\nSchema for JSON response.\n\nIf `response_schema` doesn't process your schema correctly, try using\n`response_json_schema` instead."}
    :gcp.genai.types/Schema]
   [:routingConfig
    {:optional true,
     :doc
       "Setter for routingConfig.\n\nroutingConfig: Configuration for model router requests."}
    :gcp.genai.types/GenerationConfigRoutingConfig]
   [:safetySettings
    {:optional true,
     :doc
       "Setter for safetySettings.\n\nsafetySettings: Safety settings in the request to block unsafe content in the response."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/SafetySetting]]
   [:seed
    {:optional true,
     :doc
       "Setter for seed.\n\nseed: When ``seed`` is fixed to a specific number, the model makes a best effort to\nprovide the same response for repeated requests. By default, a random number is used."}
    :i32]
   [:serviceTier
    {:optional true,
     :doc
       "Setter for serviceTier.\n\nserviceTier: The service tier to use for the request. For example, ServiceTier.FLEX."}
    :gcp.genai.types/ServiceTier]
   [:shouldReturnHttpResponse
    {:optional true,
     :doc
       "Setter for shouldReturnHttpResponse.\n\nshouldReturnHttpResponse: If true, the raw HTTP response will be returned in the\n'sdk_http_response' field."}
    :boolean]
   [:speechConfig
    {:optional true,
     :doc
       "Setter for speechConfig.\n\nspeechConfig: The speech generation configuration."}
    :gcp.genai.types/SpeechConfig]
   [:stopSequences
    {:optional true,
     :doc
       "Setter for stopSequences.\n\nstopSequences: List of strings that tells the model to stop generating text if one of the\nstrings is encountered in the response."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:store
    {:optional true,
     :doc
       "Setter for store.\n\nstore: Configures the logging behavior for a given request. If set, it takes precedence\nover the project-level logging config. This field is not supported in Gemini platform."}
    :boolean]
   [:systemInstruction
    {:optional true,
     :doc
       "Setter for systemInstruction.\n\nsystemInstruction: Instructions for the model to steer it toward better performance. For\nexample, \"Answer as concisely as possible\" or \"Don't use technical terms in your response\"."}
    :gcp.genai.types/Content]
   [:temperature
    {:optional true,
     :doc
       "Setter for temperature.\n\ntemperature: Value that controls the degree of randomness in token selection. Lower\ntemperatures are good for prompts that require a less open-ended or creative response, while\nhigher temperatures can lead to more diverse or creative results."}
    :f32]
   [:thinkingConfig
    {:optional true,
     :doc
       "Setter for thinkingConfig.\n\nthinkingConfig: The thinking features configuration."}
    :gcp.genai.types/ThinkingConfig]
   [:toolConfig
    {:optional true,
     :doc
       "Setter for toolConfig.\n\ntoolConfig: Associates model output to a specific function call."}
    :gcp.genai.types/ToolConfig]
   [:tools
    {:optional true,
     :doc
       "Setter for tools.\n\ntools: Code that enables the system to interact with external systems to perform an action\noutside of the knowledge and scope of the model."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Tool]]
   [:topK
    {:optional true,
     :doc
       "Setter for topK.\n\ntopK: For each token selection step, the ``top_k`` tokens with the highest probabilities\nare sampled. Then tokens are further filtered based on ``top_p`` with the final token\nselected using temperature sampling. Use a lower number for less random responses and a\nhigher number for more random responses."}
    :f32]
   [:topP
    {:optional true,
     :doc
       "Setter for topP.\n\ntopP: Tokens are selected from the most to least probable until the sum of their\nprobabilities equals this value. Use a lower value for less random responses and a higher\nvalue for more random responses."}
    :f32]])

(global/include-registry! "gcp.genai.types.GenerateContentConfig"
                          {:gcp.genai.types/GenerateContentConfig schema})