;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateContentConfig
  {:doc
     "Optional model configuration parameters.\n\n<p>For more information, see `Content generation parameters\n&lt;https://cloud.google.com/vertex-ai/generative-ai/docs/multimodal/content-generation-parameters&gt;`_."
   :file-git-sha "a955c64ab69a3429e13de759fc332fb7984fd05c"
   :fqcn "com.google.genai.types.GenerateContentConfig"
   :gcp.dev/certification
     {:base-seed 1798637226496
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637226496 :standard 1798637226497 :stress 1798637226498}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:07.048399180Z"}}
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
      "Optional model configuration parameters.\n\n<p>For more information, see `Content generation parameters\n&lt;https://cloud.google.com/vertex-ai/generative-ai/docs/multimodal/content-generation-parameters&gt;`_.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateContentConfig}
   [:audioTimestamp
    {:optional true,
     :getter-doc
       "If enabled, audio timestamp will be included in the request to the model.",
     :setter-doc
       "Setter for audioTimestamp.\n\n<p>audioTimestamp: If enabled, audio timestamp will be included in the request to the model."}
    :boolean]
   [:audioTranscriptionConfig
    {:optional true,
     :getter-doc
       "Optional. Configuration for audio transcription (speech recognition).",
     :setter-doc
       "Setter for audioTranscriptionConfig.\n\n<p>audioTranscriptionConfig: Optional. Configuration for audio transcription (speech\nrecognition)."}
    :gcp.genai.types/AudioTranscriptionConfig]
   [:automaticContinuation
    {:optional true,
     :getter-doc
       "Defaults to true. When a response ends with finish reason `CONTINUATION`, the SDK sends the\nsame request again with the response's continuation token until the model finishes. Timeouts,\nretries and billing apply to each request. Set to false to turn this off.",
     :setter-doc
       "Setter for automaticContinuation.\n\n<p>automaticContinuation: Defaults to true. When a response ends with finish reason\n`CONTINUATION`, the SDK sends the same request again with the response's continuation token\nuntil the model finishes. Timeouts, retries and billing apply to each request. Set to false\nto turn this off."}
    :boolean]
   [:automaticFunctionCalling
    {:optional true,
     :getter-doc "The configuration for automatic function calling.",
     :setter-doc
       "Setter for automaticFunctionCalling.\n\n<p>automaticFunctionCalling: The configuration for automatic function calling."}
    :gcp.genai.types/AutomaticFunctionCallingConfig]
   [:cacheControl
    {:optional true,
     :getter-doc
       "Request-level prefix caching controls. When omitted, the project or platform default applies.\nCannot be combined with `cached_content` unless `mode` is `OFF`. This field is not supported in\nGemini platform.",
     :setter-doc
       "Setter for cacheControl.\n\n<p>cacheControl: Request-level prefix caching controls. When omitted, the project or platform\ndefault applies. Cannot be combined with `cached_content` unless `mode` is `OFF`. This field\nis not supported in Gemini platform."}
    :gcp.genai.types/RequestCacheControl]
   [:cachedContent
    {:optional true,
     :getter-doc
       "Resource name of a context cache that can be used in subsequent requests.",
     :setter-doc
       "Setter for cachedContent.\n\n<p>cachedContent: Resource name of a context cache that can be used in subsequent requests."}
    [:string {:min 1, :gen/max 1}]]
   [:candidateCount
    {:optional true,
     :getter-doc "Number of response variations to return.",
     :setter-doc
       "Setter for candidateCount.\n\n<p>candidateCount: Number of response variations to return."}
    :i32]
   [:continuationToken
    {:optional true,
     :getter-doc
       "An opaque continuation token used to resume generation from a previous response that stopped\nwith `finish_reason` set to `CONTINUATION`.",
     :setter-doc
       "Setter for continuationToken.\n\n<p>continuationToken: An opaque continuation token used to resume generation from a previous\nresponse that stopped with `finish_reason` set to `CONTINUATION`."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:enableEnhancedCivicAnswers
    {:optional true,
     :getter-doc
       "Enables enhanced civic answers. It may not be available for all models. This field is not\nsupported in Gemini platform.",
     :setter-doc
       "Setter for enableEnhancedCivicAnswers.\n\n<p>enableEnhancedCivicAnswers: Enables enhanced civic answers. It may not be available for\nall models. This field is not supported in Gemini platform."}
    :boolean]
   [:frequencyPenalty
    {:optional true,
     :getter-doc
       "Positive values penalize tokens that repeatedly appear in the generated text, increasing the\nprobability of generating more diverse content.",
     :setter-doc
       "Setter for frequencyPenalty.\n\n<p>frequencyPenalty: Positive values penalize tokens that repeatedly appear in the generated\ntext, increasing the probability of generating more diverse content."}
    :f32]
   [:generationOutputConfig
    {:optional true,
     :getter-doc
       "Optional. Configuration for persisting output assets to external storage.",
     :setter-doc
       "Setter for generationOutputConfig.\n\n<p>generationOutputConfig: Optional. Configuration for persisting output assets to external\nstorage."}
    :gcp.genai.types/GenerationOutputConfig]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:imageConfig
    {:optional true,
     :getter-doc "The image generation configuration.",
     :setter-doc
       "Setter for imageConfig.\n\n<p>imageConfig: The image generation configuration."}
    :gcp.genai.types/ImageConfig]
   [:labels
    {:optional true,
     :getter-doc "Labels with user-defined metadata for the request.",
     :setter-doc
       "Setter for labels.\n\n<p>labels: Labels with user-defined metadata for the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:logprobs
    {:optional true,
     :getter-doc
       "Number of top candidate tokens to return the log probabilities for at each generation step.",
     :setter-doc
       "Setter for logprobs.\n\n<p>logprobs: Number of top candidate tokens to return the log probabilities for at each\ngeneration step."}
    :i32]
   [:maxOutputTokens
    {:optional true,
     :getter-doc
       "Maximum number of tokens that can be generated in the response.",
     :setter-doc
       "Setter for maxOutputTokens.\n\n<p>maxOutputTokens: Maximum number of tokens that can be generated in the response."}
    :i32]
   [:mediaResolution
    {:optional true,
     :getter-doc "If specified, the media resolution specified will be used.",
     :setter-doc
       "Setter for mediaResolution.\n\n<p>mediaResolution: If specified, the media resolution specified will be used."}
    :gcp.genai.types/MediaResolution]
   [:modelArmorConfig
    {:optional true,
     :getter-doc
       "Settings for prompt and response sanitization using the Model Armor service. If supplied,\nsafety_settings must not be supplied.",
     :setter-doc
       "Setter for modelArmorConfig.\n\n<p>modelArmorConfig: Settings for prompt and response sanitization using the Model Armor\nservice. If supplied, safety_settings must not be supplied."}
    :gcp.genai.types/ModelArmorConfig]
   [:modelSelectionConfig
    {:optional true,
     :getter-doc "Configuration for model selection.",
     :setter-doc
       "Setter for modelSelectionConfig.\n\n<p>modelSelectionConfig: Configuration for model selection."}
    :gcp.genai.types/ModelSelectionConfig]
   [:presencePenalty
    {:optional true,
     :getter-doc
       "Positive values penalize tokens that already appear in the generated text, increasing the\nprobability of generating more diverse content.",
     :setter-doc
       "Setter for presencePenalty.\n\n<p>presencePenalty: Positive values penalize tokens that already appear in the generated\ntext, increasing the probability of generating more diverse content."}
    :f32]
   [:responseJsonSchema
    {:optional true,
     :getter-doc
       "Optional. Output schema of the generated response. This is an alternative to `response_schema`\nthat accepts [JSON Schema](https://json-schema.org/). If set, `response_schema` must be\nomitted, but `response_mime_type` is required. While the full JSON Schema may be sent, not all\nfeatures are supported. Specifically, only the following properties are supported: - `$id` -\n`$defs` - `$ref` - `$anchor` - `type` - `format` - `title` - `description` - `enum` (for\nstrings and numbers) - `items` - `prefixItems` - `minItems` - `maxItems` - `minimum` -\n`maximum` - `anyOf` - `oneOf` (interpreted the same as `anyOf`) - `properties` -\n`additionalProperties` - `required` The non-standard `propertyOrdering` property may also be\nset. Cyclic references are unrolled to a limited degree and, as such, may only be used within\nnon-required properties. (Nullable properties are not sufficient.) If `$ref` is set on a\nsub-schema, no other properties, except for than those starting as a `$`, may be set.",
     :setter-doc
       "Setter for responseJsonSchema.\n\n<p>responseJsonSchema: Optional. Output schema of the generated response. This is an\nalternative to `response_schema` that accepts [JSON Schema](https://json-schema.org/). If\nset, `response_schema` must be omitted, but `response_mime_type` is required. While the full\nJSON Schema may be sent, not all features are supported. Specifically, only the following\nproperties are supported: - `$id` - `$defs` - `$ref` - `$anchor` - `type` - `format` -\n`title` - `description` - `enum` (for strings and numbers) - `items` - `prefixItems` -\n`minItems` - `maxItems` - `minimum` - `maximum` - `anyOf` - `oneOf` (interpreted the same as\n`anyOf`) - `properties` - `additionalProperties` - `required` The non-standard\n`propertyOrdering` property may also be set. Cyclic references are unrolled to a limited\ndegree and, as such, may only be used within non-required properties. (Nullable properties\nare not sufficient.) If `$ref` is set on a sub-schema, no other properties, except for than\nthose starting as a `$`, may be set."}
    :any]
   [:responseLogprobs
    {:optional true,
     :getter-doc
       "Whether to return the log probabilities of the tokens that were chosen by the model at each\nstep.",
     :setter-doc
       "Setter for responseLogprobs.\n\n<p>responseLogprobs: Whether to return the log probabilities of the tokens that were chosen\nby the model at each step."}
    :boolean]
   [:responseMimeType
    {:optional true,
     :getter-doc
       "Output response mimetype of the generated candidate text. Supported mimetype: - `text/plain`:\n(default) Text output. - `application/json`: JSON response in the candidates. The model needs\nto be prompted to output the appropriate response type, otherwise the behavior is undefined.",
     :setter-doc
       "Setter for responseMimeType.\n\n<p>responseMimeType: Output response mimetype of the generated candidate text. Supported\nmimetype: - `text/plain`: (default) Text output. - `application/json`: JSON response in the\ncandidates. The model needs to be prompted to output the appropriate response type, otherwise\nthe behavior is undefined."}
    [:string {:min 1, :gen/max 1}]]
   [:responseModalities
    {:optional true,
     :getter-doc
       "The requested modalities of the response. Represents the set of modalities that the model can\nreturn.",
     :setter-doc
       "Setter for responseModalities.\n\n<p>responseModalities: The requested modalities of the response. Represents the set of\nmodalities that the model can return."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:responseSchema
    {:optional true,
     :getter-doc
       "The `Schema` object allows the definition of input and output data types. These types can be\nobjects, but also primitives and arrays. Represents a select subset of an [OpenAPI 3.0 schema\nobject](https://spec.openapis.org/oas/v3.0.3#schema). If set, a compatible response_mime_type\nmust also be set. Compatible mimetypes: `application/json`: Schema for JSON response.\n\n<p>If `response_schema` doesn't process your schema correctly, try using `response_json_schema`\ninstead.",
     :setter-doc
       "Setter for responseSchema.\n\n<p>responseSchema: The `Schema` object allows the definition of input and output data types.\nThese types can be objects, but also primitives and arrays. Represents a select subset of an\n[OpenAPI 3.0 schema object](https://spec.openapis.org/oas/v3.0.3#schema). If set, a\ncompatible response_mime_type must also be set. Compatible mimetypes: `application/json`:\nSchema for JSON response.\n\n<p>If `response_schema` doesn't process your schema correctly, try using\n`response_json_schema` instead."}
    :gcp.genai.types/Schema]
   [:routingConfig
    {:optional true,
     :getter-doc "Configuration for model router requests.",
     :setter-doc
       "Setter for routingConfig.\n\n<p>routingConfig: Configuration for model router requests."}
    :gcp.genai.types/GenerationConfigRoutingConfig]
   [:safetySettings
    {:optional true,
     :getter-doc
       "Safety settings in the request to block unsafe content in the response.",
     :setter-doc
       "Setter for safetySettings.\n\n<p>safetySettings: Safety settings in the request to block unsafe content in the response."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/SafetySetting]]
   [:seed
    {:optional true,
     :getter-doc
       "When ``seed`` is fixed to a specific number, the model makes a best effort to provide the same\nresponse for repeated requests. By default, a random number is used.",
     :setter-doc
       "Setter for seed.\n\n<p>seed: When ``seed`` is fixed to a specific number, the model makes a best effort to\nprovide the same response for repeated requests. By default, a random number is used."}
    :i32]
   [:serviceTier
    {:optional true,
     :getter-doc
       "The service tier to use for the request. For example, ServiceTier.FLEX.",
     :setter-doc
       "Setter for serviceTier.\n\n<p>serviceTier: The service tier to use for the request. For example, ServiceTier.FLEX."}
    :gcp.genai.types/ServiceTier]
   [:shouldReturnHttpResponse
    {:optional true,
     :getter-doc
       "If true, the raw HTTP response will be returned in the 'sdk_http_response' field.",
     :setter-doc
       "Setter for shouldReturnHttpResponse.\n\n<p>shouldReturnHttpResponse: If true, the raw HTTP response will be returned in the\n'sdk_http_response' field."}
    :boolean]
   [:speechConfig
    {:optional true,
     :getter-doc "The speech generation configuration.",
     :setter-doc
       "Setter for speechConfig.\n\n<p>speechConfig: The speech generation configuration."}
    :gcp.genai.types/SpeechConfig]
   [:stopSequences
    {:optional true,
     :getter-doc
       "List of strings that tells the model to stop generating text if one of the strings is\nencountered in the response.",
     :setter-doc
       "Setter for stopSequences.\n\n<p>stopSequences: List of strings that tells the model to stop generating text if one of the\nstrings is encountered in the response."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:store
    {:optional true,
     :getter-doc
       "Configures the logging behavior for a given request. If set, it takes precedence over the\nproject-level logging config. This field is not supported in Gemini platform.",
     :setter-doc
       "Setter for store.\n\n<p>store: Configures the logging behavior for a given request. If set, it takes precedence\nover the project-level logging config. This field is not supported in Gemini platform."}
    :boolean]
   [:systemInstruction
    {:optional true,
     :getter-doc
       "Instructions for the model to steer it toward better performance. For example, \"Answer as\nconcisely as possible\" or \"Don't use technical terms in your response\".",
     :setter-doc
       "Setter for systemInstruction.\n\n<p>systemInstruction: Instructions for the model to steer it toward better performance. For\nexample, \"Answer as concisely as possible\" or \"Don't use technical terms in your response\"."}
    :gcp.genai.types/Content]
   [:temperature
    {:optional true,
     :getter-doc
       "Value that controls the degree of randomness in token selection. Lower temperatures are good\nfor prompts that require a less open-ended or creative response, while higher temperatures can\nlead to more diverse or creative results.",
     :setter-doc
       "Setter for temperature.\n\n<p>temperature: Value that controls the degree of randomness in token selection. Lower\ntemperatures are good for prompts that require a less open-ended or creative response, while\nhigher temperatures can lead to more diverse or creative results."}
    :f32]
   [:thinkingConfig
    {:optional true,
     :getter-doc "The thinking features configuration.",
     :setter-doc
       "Setter for thinkingConfig.\n\n<p>thinkingConfig: The thinking features configuration."}
    :gcp.genai.types/ThinkingConfig]
   [:toolConfig
    {:optional true,
     :getter-doc "Associates model output to a specific function call.",
     :setter-doc
       "Setter for toolConfig.\n\n<p>toolConfig: Associates model output to a specific function call."}
    :gcp.genai.types/ToolConfig]
   [:tools
    {:optional true,
     :getter-doc
       "Code that enables the system to interact with external systems to perform an action outside of\nthe knowledge and scope of the model.",
     :setter-doc
       "Setter for tools.\n\n<p>tools: Code that enables the system to interact with external systems to perform an action\noutside of the knowledge and scope of the model."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Tool]]
   [:topK
    {:optional true,
     :getter-doc
       "For each token selection step, the ``top_k`` tokens with the highest probabilities are sampled.\nThen tokens are further filtered based on ``top_p`` with the final token selected using\ntemperature sampling. Use a lower number for less random responses and a higher number for more\nrandom responses.",
     :setter-doc
       "Setter for topK.\n\n<p>topK: For each token selection step, the ``top_k`` tokens with the highest probabilities\nare sampled. Then tokens are further filtered based on ``top_p`` with the final token\nselected using temperature sampling. Use a lower number for less random responses and a\nhigher number for more random responses."}
    :f32]
   [:topP
    {:optional true,
     :getter-doc
       "Tokens are selected from the most to least probable until the sum of their probabilities equals\nthis value. Use a lower value for less random responses and a higher value for more random\nresponses.",
     :setter-doc
       "Setter for topP.\n\n<p>topP: Tokens are selected from the most to least probable until the sum of their\nprobabilities equals this value. Use a lower value for less random responses and a higher\nvalue for more random responses."}
    :f32]])

(global/include-registry! "gcp.genai.types.GenerateContentConfig"
                          {:gcp.genai.types/GenerateContentConfig schema})