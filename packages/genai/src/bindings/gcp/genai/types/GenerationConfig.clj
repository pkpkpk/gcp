;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationConfig
  {:doc "Generation config."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GenerationConfig"
   :gcp.dev/certification
     {:base-seed 1798637242509
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637242509 :standard 1798637242510 :stress 1798637242511}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:22.704724823Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float fn get int let mapv seq some?
                   when])
  (:require [gcp.genai.types.AudioTranscriptionConfig :as
             AudioTranscriptionConfig]
            [gcp.genai.types.GenerationConfigRoutingConfig :as
             GenerationConfigRoutingConfig]
            [gcp.genai.types.MediaResolution :as MediaResolution]
            [gcp.genai.types.Modality :as Modality]
            [gcp.genai.types.ModelSelectionConfig :as ModelSelectionConfig]
            [gcp.genai.types.ResponseFormat :as ResponseFormat]
            [gcp.genai.types.Schema :as Schema]
            [gcp.genai.types.SpeechConfig :as SpeechConfig]
            [gcp.genai.types.ThinkingConfig :as ThinkingConfig]
            [gcp.genai.types.TranslationConfig :as TranslationConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerationConfig GenerationConfig$Builder
            Modality$Known]))

(declare from-edn to-edn)

(defn ^GenerationConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerationConfig arg :from-edn)
  (let [builder (GenerationConfig/builder)]
    (when (some? (get arg :audioTimestamp))
      (.audioTimestamp builder (get arg :audioTimestamp)))
    (when (some? (get arg :audioTranscriptionConfig))
      (.audioTranscriptionConfig builder
                                 (AudioTranscriptionConfig/from-edn
                                   (get arg :audioTranscriptionConfig))))
    (when (some? (get arg :candidateCount))
      (.candidateCount builder (int (get arg :candidateCount))))
    (when (some? (get arg :enableAffectiveDialog))
      (.enableAffectiveDialog builder (get arg :enableAffectiveDialog)))
    (when (some? (get arg :enableEnhancedCivicAnswers))
      (.enableEnhancedCivicAnswers builder
                                   (get arg :enableEnhancedCivicAnswers)))
    (when (some? (get arg :frequencyPenalty))
      (.frequencyPenalty builder (float (get arg :frequencyPenalty))))
    (when (some? (get arg :logprobs))
      (.logprobs builder (int (get arg :logprobs))))
    (when (some? (get arg :maxOutputTokens))
      (.maxOutputTokens builder (int (get arg :maxOutputTokens))))
    (when (some? (get arg :mediaResolution))
      (.mediaResolution builder
                        (MediaResolution/from-edn (get arg :mediaResolution))))
    (when (some? (get arg :modelSelectionConfig))
      (.modelSelectionConfig builder
                             (ModelSelectionConfig/from-edn
                               (get arg :modelSelectionConfig))))
    (when (some? (get arg :presencePenalty))
      (.presencePenalty builder (float (get arg :presencePenalty))))
    (when (seq (get arg :responseFormat))
      (.responseFormat builder
                       (mapv ResponseFormat/from-edn
                         (get arg :responseFormat))))
    (when (some? (get arg :responseJsonSchema))
      (.responseJsonSchema builder (get arg :responseJsonSchema)))
    (when (some? (get arg :responseLogprobs))
      (.responseLogprobs builder (get arg :responseLogprobs)))
    (when (some? (get arg :responseMimeType))
      (.responseMimeType builder (get arg :responseMimeType)))
    (when (seq (get arg :responseModalities))
      (.responseModalities builder
                           (mapv Modality/from-edn
                             (get arg :responseModalities))))
    (when (seq (get arg :responseModalitiesFromKnown))
      (.responseModalitiesFromKnown builder
                                    (mapv Modality$Known/valueOf
                                      (get arg :responseModalitiesFromKnown))))
    (when (seq (get arg :responseModalitiesFromString))
      (.responseModalitiesFromString builder
                                     (seq (get arg
                                               :responseModalitiesFromString))))
    (when (some? (get arg :responseSchema))
      (.responseSchema builder (Schema/from-edn (get arg :responseSchema))))
    (when (some? (get arg :routingConfig))
      (.routingConfig builder
                      (GenerationConfigRoutingConfig/from-edn
                        (get arg :routingConfig))))
    (when (some? (get arg :seed)) (.seed builder (int (get arg :seed))))
    (when (some? (get arg :speechConfig))
      (.speechConfig builder (SpeechConfig/from-edn (get arg :speechConfig))))
    (when (seq (get arg :stopSequences))
      (.stopSequences builder (seq (get arg :stopSequences))))
    (when (some? (get arg :temperature))
      (.temperature builder (float (get arg :temperature))))
    (when (some? (get arg :thinkingConfig))
      (.thinkingConfig builder
                       (ThinkingConfig/from-edn (get arg :thinkingConfig))))
    (when (some? (get arg :topK)) (.topK builder (float (get arg :topK))))
    (when (some? (get arg :topP)) (.topP builder (float (get arg :topP))))
    (when (some? (get arg :translationConfig))
      (.translationConfig builder
                          (TranslationConfig/from-edn
                            (get arg :translationConfig))))
    (.build builder)))

(defn to-edn
  [^GenerationConfig arg]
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
              (.isPresent (.candidateCount arg))
                (assoc :candidateCount
                  (when (.isPresent (.candidateCount arg))
                    (.get (.candidateCount arg))))
              (.isPresent (.enableAffectiveDialog arg))
                (assoc :enableAffectiveDialog
                  (when (.isPresent (.enableAffectiveDialog arg))
                    (.get (.enableAffectiveDialog arg))))
              (.isPresent (.enableEnhancedCivicAnswers arg))
                (assoc :enableEnhancedCivicAnswers
                  (when (.isPresent (.enableEnhancedCivicAnswers arg))
                    (.get (.enableEnhancedCivicAnswers arg))))
              (.isPresent (.frequencyPenalty arg))
                (assoc :frequencyPenalty
                  (when (.isPresent (.frequencyPenalty arg))
                    (.get (.frequencyPenalty arg))))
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
              (.isPresent (.modelSelectionConfig arg))
                (assoc :modelSelectionConfig
                  (when (.isPresent (.modelSelectionConfig arg))
                    (ModelSelectionConfig/to-edn (.get (.modelSelectionConfig
                                                         arg)))))
              (.isPresent (.presencePenalty arg))
                (assoc :presencePenalty
                  (when (.isPresent (.presencePenalty arg))
                    (.get (.presencePenalty arg))))
              (.isPresent (.responseFormat arg))
                (assoc :responseFormat
                  (when (.isPresent (.responseFormat arg))
                    (mapv ResponseFormat/to-edn (.get (.responseFormat arg)))))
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
                    (mapv Modality/to-edn (.get (.responseModalities arg)))))
              (.isPresent (.responseSchema arg))
                (assoc :responseSchema
                  (when (.isPresent (.responseSchema arg))
                    (Schema/to-edn (.get (.responseSchema arg)))))
              (.isPresent (.routingConfig arg))
                (assoc :routingConfig
                  (when (.isPresent (.routingConfig arg))
                    (GenerationConfigRoutingConfig/to-edn (.get (.routingConfig
                                                                  arg)))))
              (.isPresent (.seed arg))
                (assoc :seed (when (.isPresent (.seed arg)) (.get (.seed arg))))
              (.isPresent (.speechConfig arg))
                (assoc :speechConfig
                  (when (.isPresent (.speechConfig arg))
                    (SpeechConfig/to-edn (.get (.speechConfig arg)))))
              (.isPresent (.stopSequences arg))
                (assoc :stopSequences
                  (when (.isPresent (.stopSequences arg))
                    (seq (.get (.stopSequences arg)))))
              (.isPresent (.temperature arg)) (assoc :temperature
                                                (when (.isPresent (.temperature
                                                                    arg))
                                                  (.get (.temperature arg))))
              (.isPresent (.thinkingConfig arg))
                (assoc :thinkingConfig
                  (when (.isPresent (.thinkingConfig arg))
                    (ThinkingConfig/to-edn (.get (.thinkingConfig arg)))))
              (.isPresent (.topK arg))
                (assoc :topK (when (.isPresent (.topK arg)) (.get (.topK arg))))
              (.isPresent (.topP arg))
                (assoc :topP (when (.isPresent (.topP arg)) (.get (.topP arg))))
              (.isPresent (.translationConfig arg))
                (assoc :translationConfig
                  (when (.isPresent (.translationConfig arg))
                    (TranslationConfig/to-edn (.get (.translationConfig
                                                      arg))))))]
      (global/strict! :gcp.genai.types/GenerationConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Generation config.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerationConfig}
   [:audioTimestamp
    {:optional true,
     :getter-doc
       "Optional. If enabled, audio timestamps will be included in the request to the model. This can\nbe useful for synchronizing audio with other modalities in the response. This field is not\nsupported in Gemini API.",
     :setter-doc
       "Setter for audioTimestamp.\n\n<p>audioTimestamp: Optional. If enabled, audio timestamps will be included in the request to\nthe model. This can be useful for synchronizing audio with other modalities in the response.\nThis field is not supported in Gemini API."}
    :boolean]
   [:audioTranscriptionConfig
    {:optional true,
     :getter-doc
       "Optional. Configuration for audio transcription (speech recognition).",
     :setter-doc
       "Setter for audioTranscriptionConfig.\n\n<p>audioTranscriptionConfig: Optional. Configuration for audio transcription (speech\nrecognition)."}
    :gcp.genai.types/AudioTranscriptionConfig]
   [:candidateCount
    {:optional true,
     :getter-doc
       "Optional. The number of candidate responses to generate. A higher `candidate_count` can provide\nmore options to choose from, but it also consumes more resources. This can be useful for\ngenerating a variety of responses and selecting the best one.",
     :setter-doc
       "Setter for candidateCount.\n\n<p>candidateCount: Optional. The number of candidate responses to generate. A higher\n`candidate_count` can provide more options to choose from, but it also consumes more\nresources. This can be useful for generating a variety of responses and selecting the best\none."}
    :i32]
   [:enableAffectiveDialog
    {:optional true,
     :getter-doc
       "Optional. If enabled, the model will detect emotions and adapt its responses accordingly. For\nexample, if the model detects that the user is frustrated, it may provide a more empathetic\nresponse.",
     :setter-doc
       "Setter for enableAffectiveDialog.\n\n<p>enableAffectiveDialog: Optional. If enabled, the model will detect emotions and adapt its\nresponses accordingly. For example, if the model detects that the user is frustrated, it may\nprovide a more empathetic response."}
    :boolean]
   [:enableEnhancedCivicAnswers
    {:optional true,
     :getter-doc
       "Optional. Enables enhanced civic answers. It may not be available for all models. This field is\nnot supported in Gemini platform.",
     :setter-doc
       "Setter for enableEnhancedCivicAnswers.\n\n<p>enableEnhancedCivicAnswers: Optional. Enables enhanced civic answers. It may not be\navailable for all models. This field is not supported in Gemini platform."}
    :boolean]
   [:frequencyPenalty
    {:optional true,
     :getter-doc
       "Optional. Penalizes tokens based on their frequency in the generated text. A positive value\nhelps to reduce the repetition of words and phrases. Valid values can range from [-2.0, 2.0].",
     :setter-doc
       "Setter for frequencyPenalty.\n\n<p>frequencyPenalty: Optional. Penalizes tokens based on their frequency in the generated\ntext. A positive value helps to reduce the repetition of words and phrases. Valid values can\nrange from [-2.0, 2.0]."}
    :f32]
   [:logprobs
    {:optional true,
     :getter-doc
       "Optional. The number of top log probabilities to return for each token. This can be used to see\nwhich other tokens were considered likely candidates for a given position. A higher value will\nreturn more options, but it will also increase the size of the response.",
     :setter-doc
       "Setter for logprobs.\n\n<p>logprobs: Optional. The number of top log probabilities to return for each token. This can\nbe used to see which other tokens were considered likely candidates for a given position. A\nhigher value will return more options, but it will also increase the size of the response."}
    :i32]
   [:maxOutputTokens
    {:optional true,
     :getter-doc
       "Optional. The maximum number of tokens to generate in the response. A token is approximately\nfour characters. The default value varies by model. This parameter can be used to control the\nlength of the generated text and prevent overly long responses.",
     :setter-doc
       "Setter for maxOutputTokens.\n\n<p>maxOutputTokens: Optional. The maximum number of tokens to generate in the response. A\ntoken is approximately four characters. The default value varies by model. This parameter can\nbe used to control the length of the generated text and prevent overly long responses."}
    :i32]
   [:mediaResolution
    {:optional true,
     :getter-doc
       "Optional. The token resolution at which input media content is sampled. This is used to control\nthe trade-off between the quality of the response and the number of tokens used to represent\nthe media. A higher resolution allows the model to perceive more detail, which can lead to a\nmore nuanced response, but it will also use more tokens. This does not affect the image\ndimensions sent to the model.",
     :setter-doc
       "Setter for mediaResolution.\n\n<p>mediaResolution: Optional. The token resolution at which input media content is sampled.\nThis is used to control the trade-off between the quality of the response and the number of\ntokens used to represent the media. A higher resolution allows the model to perceive more\ndetail, which can lead to a more nuanced response, but it will also use more tokens. This\ndoes not affect the image dimensions sent to the model."}
    :gcp.genai.types/MediaResolution]
   [:modelSelectionConfig
    {:optional true,
     :getter-doc "Optional. Config for model selection.",
     :setter-doc
       "Setter for modelSelectionConfig.\n\n<p>modelSelectionConfig: Optional. Config for model selection."}
    :gcp.genai.types/ModelSelectionConfig]
   [:presencePenalty
    {:optional true,
     :getter-doc
       "Optional. Penalizes tokens that have already appeared in the generated text. A positive value\nencourages the model to generate more diverse and less repetitive text. Valid values can range\nfrom [-2.0, 2.0].",
     :setter-doc
       "Setter for presencePenalty.\n\n<p>presencePenalty: Optional. Penalizes tokens that have already appeared in the generated\ntext. A positive value encourages the model to generate more diverse and less repetitive\ntext. Valid values can range from [-2.0, 2.0]."}
    :f32]
   [:responseFormat
    {:optional true,
     :getter-doc
       "Optional. New response format field for the model to configure output formatting and delivery.",
     :setter-doc
       "Setter for responseFormat.\n\n<p>responseFormat: Optional. New response format field for the model to configure output\nformatting and delivery."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ResponseFormat]]
   [:responseJsonSchema
    {:optional true,
     :getter-doc
       "Output schema of the generated response. This is an alternative to `response_schema` that\naccepts [JSON Schema](https://json-schema.org/).",
     :setter-doc
       "Setter for responseJsonSchema.\n\n<p>responseJsonSchema: Output schema of the generated response. This is an alternative to\n`response_schema` that accepts [JSON Schema](https://json-schema.org/)."}
    :any]
   [:responseLogprobs
    {:optional true,
     :getter-doc
       "Optional. If set to true, the log probabilities of the output tokens are returned. Log\nprobabilities are the logarithm of the probability of a token appearing in the output. A higher\nlog probability means the token is more likely to be generated. This can be useful for\nanalyzing the model's confidence in its own output and for debugging.",
     :setter-doc
       "Setter for responseLogprobs.\n\n<p>responseLogprobs: Optional. If set to true, the log probabilities of the output tokens are\nreturned. Log probabilities are the logarithm of the probability of a token appearing in the\noutput. A higher log probability means the token is more likely to be generated. This can be\nuseful for analyzing the model's confidence in its own output and for debugging."}
    :boolean]
   [:responseMimeType
    {:optional true,
     :getter-doc
       "Optional. The IANA standard MIME type of the response. The model will generate output that\nconforms to this MIME type. Supported values include 'text/plain' (default) and\n'application/json'. The model needs to be prompted to output the appropriate response type,\notherwise the behavior is undefined. Deprecated: Use `response_format` instead.",
     :setter-doc
       "Setter for responseMimeType.\n\n<p>responseMimeType: Optional. The IANA standard MIME type of the response. The model will\ngenerate output that conforms to this MIME type. Supported values include 'text/plain'\n(default) and 'application/json'. The model needs to be prompted to output the appropriate\nresponse type, otherwise the behavior is undefined. Deprecated: Use `response_format`\ninstead."}
    [:string {:min 1, :gen/max 1}]]
   [:responseModalities
    {:optional true,
     :getter-doc
       "Optional. The modalities of the response. The model will generate a response that includes all\nthe specified modalities. For example, if this is set to `[TEXT, IMAGE]`, the response will\ninclude both text and an image.",
     :setter-doc
       "Setter for responseModalities.\n\n<p>responseModalities: Optional. The modalities of the response. The model will generate a\nresponse that includes all the specified modalities. For example, if this is set to `[TEXT,\nIMAGE]`, the response will include both text and an image."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Modality]]
   [:responseSchema
    {:optional true,
     :getter-doc
       "Optional. Lets you to specify a schema for the model's response, ensuring that the output\nconforms to a particular structure. This is useful for generating structured data such as JSON.\nThe schema is a subset of the [OpenAPI 3.0 schema\nobject](https://spec.openapis.org/oas/v3.0.3#schema) object. When this field is set, you must\nalso set the `response_mime_type` to `application/json`. Deprecated: Use `response_format`\ninstead.",
     :setter-doc
       "Setter for responseSchema.\n\n<p>responseSchema: Optional. Lets you to specify a schema for the model's response, ensuring\nthat the output conforms to a particular structure. This is useful for generating structured\ndata such as JSON. The schema is a subset of the [OpenAPI 3.0 schema\nobject](https://spec.openapis.org/oas/v3.0.3#schema) object. When this field is set, you must\nalso set the `response_mime_type` to `application/json`. Deprecated: Use `response_format`\ninstead."}
    :gcp.genai.types/Schema]
   [:routingConfig
    {:optional true,
     :getter-doc
       "Optional. Routing configuration. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for routingConfig.\n\n<p>routingConfig: Optional. Routing configuration. This field is not supported in Gemini API."}
    :gcp.genai.types/GenerationConfigRoutingConfig]
   [:seed
    {:optional true,
     :getter-doc
       "Optional. A seed for the random number generator. By setting a seed, you can make the model's\noutput mostly deterministic. For a given prompt and parameters (like temperature, top_p, etc.),\nthe model will produce the same response every time. However, it's not a guaranteed absolute\ndeterministic behavior. This is different from parameters like `temperature`, which control the\n*level* of randomness. `seed` ensures that the \"random\" choices the model makes are the same on\nevery run, making it essential for testing and ensuring reproducible results.",
     :setter-doc
       "Setter for seed.\n\n<p>seed: Optional. A seed for the random number generator. By setting a seed, you can make\nthe model's output mostly deterministic. For a given prompt and parameters (like temperature,\ntop_p, etc.), the model will produce the same response every time. However, it's not a\nguaranteed absolute deterministic behavior. This is different from parameters like\n`temperature`, which control the *level* of randomness. `seed` ensures that the \"random\"\nchoices the model makes are the same on every run, making it essential for testing and\nensuring reproducible results."}
    :i32]
   [:speechConfig
    {:optional true,
     :getter-doc "Optional. The speech generation config.",
     :setter-doc
       "Setter for speechConfig.\n\n<p>speechConfig: Optional. The speech generation config."}
    :gcp.genai.types/SpeechConfig]
   [:stopSequences
    {:optional true,
     :getter-doc
       "Optional. A list of character sequences that will stop the model from generating further\ntokens. If a stop sequence is generated, the output will end at that point. This is useful for\ncontrolling the length and structure of the output. For example, you can use [\"\\n\", \"###\"] to\nstop generation at a new line or a specific marker.",
     :setter-doc
       "Setter for stopSequences.\n\n<p>stopSequences: Optional. A list of character sequences that will stop the model from\ngenerating further tokens. If a stop sequence is generated, the output will end at that\npoint. This is useful for controlling the length and structure of the output. For example,\nyou can use [\"\\n\", \"###\"] to stop generation at a new line or a specific marker."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:temperature
    {:optional true,
     :getter-doc
       "Optional. Controls the randomness of the output. A higher temperature results in more creative\nand diverse responses, while a lower temperature makes the output more predictable and focused.\nThe valid range is (0.0, 2.0].",
     :setter-doc
       "Setter for temperature.\n\n<p>temperature: Optional. Controls the randomness of the output. A higher temperature results\nin more creative and diverse responses, while a lower temperature makes the output more\npredictable and focused. The valid range is (0.0, 2.0]."}
    :f32]
   [:thinkingConfig
    {:optional true,
     :getter-doc
       "Optional. Configuration for thinking features. An error will be returned if this field is set\nfor models that don't support thinking.",
     :setter-doc
       "Setter for thinkingConfig.\n\n<p>thinkingConfig: Optional. Configuration for thinking features. An error will be returned\nif this field is set for models that don't support thinking."}
    :gcp.genai.types/ThinkingConfig]
   [:topK
    {:optional true,
     :getter-doc
       "Optional. Specifies the top-k sampling threshold. The model considers only the top k most\nprobable tokens for the next token. This can be useful for generating more coherent and less\nrandom text. For example, a `top_k` of 40 means the model will choose the next word from the 40\nmost likely words.",
     :setter-doc
       "Setter for topK.\n\n<p>topK: Optional. Specifies the top-k sampling threshold. The model considers only the top k\nmost probable tokens for the next token. This can be useful for generating more coherent and\nless random text. For example, a `top_k` of 40 means the model will choose the next word from\nthe 40 most likely words."}
    :f32]
   [:topP
    {:optional true,
     :getter-doc
       "Optional. Specifies the nucleus sampling threshold. The model considers only the smallest set\nof tokens whose cumulative probability is at least `top_p`. This helps generate more diverse\nand less repetitive responses. For example, a `top_p` of 0.9 means the model considers tokens\nuntil the cumulative probability of the tokens to select from reaches 0.9. It's recommended to\nadjust either temperature or `top_p`, but not both.",
     :setter-doc
       "Setter for topP.\n\n<p>topP: Optional. Specifies the nucleus sampling threshold. The model considers only the\nsmallest set of tokens whose cumulative probability is at least `top_p`. This helps generate\nmore diverse and less repetitive responses. For example, a `top_p` of 0.9 means the model\nconsiders tokens until the cumulative probability of the tokens to select from reaches 0.9.\nIt's recommended to adjust either temperature or `top_p`, but not both."}
    :f32]
   [:translationConfig
    {:optional true,
     :getter-doc "Optional. Config for translation.",
     :setter-doc
       "Setter for translationConfig.\n\n<p>translationConfig: Optional. Config for translation."}
    :gcp.genai.types/TranslationConfig]])

(global/include-registry! "gcp.genai.types.GenerationConfig"
                          {:gcp.genai.types/GenerationConfig schema})