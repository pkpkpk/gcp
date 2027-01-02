;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveConnectConfig
  {:doc "Session config for the API connection."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.LiveConnectConfig"
   :gcp.dev/certification
     {:base-seed 1798842860834
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842860834 :standard 1798842860835 :stress 1798842860836}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:21.322550877Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float fn get int let mapv seq
                   simple-keyword? some? when])
  (:require
    [gcp.genai.types.AudioTranscriptionConfig :as AudioTranscriptionConfig]
    [gcp.genai.types.AvatarConfig :as AvatarConfig]
    [gcp.genai.types.Content :as Content]
    [gcp.genai.types.ContextWindowCompressionConfig :as
     ContextWindowCompressionConfig]
    [gcp.genai.types.HttpOptions :as HttpOptions]
    [gcp.genai.types.MediaResolution :as MediaResolution]
    [gcp.genai.types.Modality :as Modality]
    [gcp.genai.types.ProactivityConfig :as ProactivityConfig]
    [gcp.genai.types.RealtimeInputConfig :as RealtimeInputConfig]
    [gcp.genai.types.SafetySetting :as SafetySetting]
    [gcp.genai.types.SessionResumptionConfig :as SessionResumptionConfig]
    [gcp.genai.types.SpeechConfig :as SpeechConfig]
    [gcp.genai.types.ThinkingConfig :as ThinkingConfig]
    [gcp.genai.types.Tool :as Tool]
    [gcp.genai.types.TranslationConfig :as TranslationConfig]
    [gcp.global :as global])
  (:import [com.google.genai.types LiveConnectConfig LiveConnectConfig$Builder
            Modality$Known]))

(declare from-edn to-edn)

(defn ^LiveConnectConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveConnectConfig arg :from-edn)
  (let [builder (LiveConnectConfig/builder)]
    (when (some? (get arg :avatarConfig))
      (.avatarConfig builder (AvatarConfig/from-edn (get arg :avatarConfig))))
    (when (some? (get arg :contextWindowCompression))
      (.contextWindowCompression builder
                                 (ContextWindowCompressionConfig/from-edn
                                   (get arg :contextWindowCompression))))
    (when (some? (get arg :enableAffectiveDialog))
      (.enableAffectiveDialog builder (get arg :enableAffectiveDialog)))
    (when (some? (get arg :explicitVadSignal))
      (.explicitVadSignal builder (get arg :explicitVadSignal)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :inputAudioTranscription))
      (.inputAudioTranscription builder
                                (AudioTranscriptionConfig/from-edn
                                  (get arg :inputAudioTranscription))))
    (when (seq (get arg :labels))
      (.labels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :maxOutputTokens))
      (.maxOutputTokens builder (int (get arg :maxOutputTokens))))
    (when (some? (get arg :mediaResolution))
      (.mediaResolution builder
                        (MediaResolution/from-edn (get arg :mediaResolution))))
    (when (some? (get arg :outputAudioTranscription))
      (.outputAudioTranscription builder
                                 (AudioTranscriptionConfig/from-edn
                                   (get arg :outputAudioTranscription))))
    (when (some? (get arg :proactivity))
      (.proactivity builder
                    (ProactivityConfig/from-edn (get arg :proactivity))))
    (when (some? (get arg :realtimeInputConfig))
      (.realtimeInputConfig builder
                            (RealtimeInputConfig/from-edn
                              (get arg :realtimeInputConfig))))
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
    (when (seq (get arg :safetySettings))
      (.safetySettings builder
                       (mapv SafetySetting/from-edn (get arg :safetySettings))))
    (when (some? (get arg :seed)) (.seed builder (int (get arg :seed))))
    (when (some? (get arg :sessionResumption))
      (.sessionResumption builder
                          (SessionResumptionConfig/from-edn
                            (get arg :sessionResumption))))
    (when (some? (get arg :speechConfig))
      (.speechConfig builder (SpeechConfig/from-edn (get arg :speechConfig))))
    (when (some? (get arg :systemInstruction))
      (.systemInstruction builder
                          (Content/from-edn (get arg :systemInstruction))))
    (when (some? (get arg :temperature))
      (.temperature builder (float (get arg :temperature))))
    (when (some? (get arg :thinkingConfig))
      (.thinkingConfig builder
                       (ThinkingConfig/from-edn (get arg :thinkingConfig))))
    (when (seq (get arg :tools))
      (.tools builder (mapv Tool/from-edn (get arg :tools))))
    (when (some? (get arg :topK)) (.topK builder (float (get arg :topK))))
    (when (some? (get arg :topP)) (.topP builder (float (get arg :topP))))
    (when (some? (get arg :translationConfig))
      (.translationConfig builder
                          (TranslationConfig/from-edn
                            (get arg :translationConfig))))
    (.build builder)))

(defn to-edn
  [^LiveConnectConfig arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.avatarConfig arg))
                (assoc :avatarConfig
                  (when (.isPresent (.avatarConfig arg))
                    (AvatarConfig/to-edn (.get (.avatarConfig arg)))))
              (.isPresent (.contextWindowCompression arg))
                (assoc :contextWindowCompression
                  (when (.isPresent (.contextWindowCompression arg))
                    (ContextWindowCompressionConfig/to-edn
                      (.get (.contextWindowCompression arg)))))
              (.isPresent (.enableAffectiveDialog arg))
                (assoc :enableAffectiveDialog
                  (when (.isPresent (.enableAffectiveDialog arg))
                    (.get (.enableAffectiveDialog arg))))
              (.isPresent (.explicitVadSignal arg))
                (assoc :explicitVadSignal
                  (when (.isPresent (.explicitVadSignal arg))
                    (.get (.explicitVadSignal arg))))
              (.isPresent (.httpOptions arg))
                (assoc :httpOptions
                  (when (.isPresent (.httpOptions arg))
                    (HttpOptions/to-edn (.get (.httpOptions arg)))))
              (.isPresent (.inputAudioTranscription arg))
                (assoc :inputAudioTranscription
                  (when (.isPresent (.inputAudioTranscription arg))
                    (AudioTranscriptionConfig/to-edn
                      (.get (.inputAudioTranscription arg)))))
              (.isPresent (.labels arg)) (assoc :labels
                                           (when (.isPresent (.labels arg))
                                             (global/keywordize-keys
                                               (.get (.labels arg)))))
              (.isPresent (.maxOutputTokens arg))
                (assoc :maxOutputTokens
                  (when (.isPresent (.maxOutputTokens arg))
                    (.get (.maxOutputTokens arg))))
              (.isPresent (.mediaResolution arg))
                (assoc :mediaResolution
                  (when (.isPresent (.mediaResolution arg))
                    (MediaResolution/to-edn (.get (.mediaResolution arg)))))
              (.isPresent (.outputAudioTranscription arg))
                (assoc :outputAudioTranscription
                  (when (.isPresent (.outputAudioTranscription arg))
                    (AudioTranscriptionConfig/to-edn
                      (.get (.outputAudioTranscription arg)))))
              (.isPresent (.proactivity arg))
                (assoc :proactivity
                  (when (.isPresent (.proactivity arg))
                    (ProactivityConfig/to-edn (.get (.proactivity arg)))))
              (.isPresent (.realtimeInputConfig arg))
                (assoc :realtimeInputConfig
                  (when (.isPresent (.realtimeInputConfig arg))
                    (RealtimeInputConfig/to-edn (.get (.realtimeInputConfig
                                                        arg)))))
              (.isPresent (.responseModalities arg))
                (assoc :responseModalities
                  (when (.isPresent (.responseModalities arg))
                    (mapv Modality/to-edn (.get (.responseModalities arg)))))
              (.isPresent (.safetySettings arg))
                (assoc :safetySettings
                  (when (.isPresent (.safetySettings arg))
                    (mapv SafetySetting/to-edn (.get (.safetySettings arg)))))
              (.isPresent (.seed arg))
                (assoc :seed (when (.isPresent (.seed arg)) (.get (.seed arg))))
              (.isPresent (.sessionResumption arg))
                (assoc :sessionResumption
                  (when (.isPresent (.sessionResumption arg))
                    (SessionResumptionConfig/to-edn (.get (.sessionResumption
                                                            arg)))))
              (.isPresent (.speechConfig arg))
                (assoc :speechConfig
                  (when (.isPresent (.speechConfig arg))
                    (SpeechConfig/to-edn (.get (.speechConfig arg)))))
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
              (.isPresent (.tools arg)) (assoc :tools
                                          (when (.isPresent (.tools arg))
                                            (mapv Tool/to-edn
                                              (.get (.tools arg)))))
              (.isPresent (.topK arg))
                (assoc :topK (when (.isPresent (.topK arg)) (.get (.topK arg))))
              (.isPresent (.topP arg))
                (assoc :topP (when (.isPresent (.topP arg)) (.get (.topP arg))))
              (.isPresent (.translationConfig arg))
                (assoc :translationConfig
                  (when (.isPresent (.translationConfig arg))
                    (TranslationConfig/to-edn (.get (.translationConfig
                                                      arg))))))]
      (global/strict! :gcp.genai.types/LiveConnectConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Session config for the API connection.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveConnectConfig}
   [:avatarConfig
    {:optional true,
     :doc
       "Setter for avatarConfig.\n\navatarConfig: Configures the avatar model behavior."}
    :gcp.genai.types/AvatarConfig]
   [:contextWindowCompression
    {:optional true,
     :doc
       "Setter for contextWindowCompression.\n\ncontextWindowCompression: Configures context window compression mechanism.\n\nIf included, server will compress context window to fit into given length."}
    :gcp.genai.types/ContextWindowCompressionConfig]
   [:enableAffectiveDialog
    {:optional true,
     :doc
       "Setter for enableAffectiveDialog.\n\nenableAffectiveDialog: If enabled, the model will detect emotions and adapt its responses\naccordingly."}
    :boolean]
   [:explicitVadSignal
    {:optional true,
     :doc
       "Setter for explicitVadSignal.\n\nexplicitVadSignal: Configures the explicit VAD signal. If enabled, the client will send\nvad_signal to indicate the start and end of speech. This allows the server to process the\naudio more efficiently."}
    :boolean]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:inputAudioTranscription
    {:optional true,
     :doc
       "Setter for inputAudioTranscription.\n\ninputAudioTranscription: The transcription of the input aligns with the input audio\nlanguage."}
    :gcp.genai.types/AudioTranscriptionConfig]
   [:labels
    {:optional true,
     :doc
       "Setter for labels.\n\nlabels: Labels with user-defined metadata for the session. In Gemini platform, they are\nused for billing and reporting."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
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
   [:outputAudioTranscription
    {:optional true,
     :doc
       "Setter for outputAudioTranscription.\n\noutputAudioTranscription: The transcription of the output aligns with the language code\nspecified for the output audio."}
    :gcp.genai.types/AudioTranscriptionConfig]
   [:proactivity
    {:optional true,
     :doc
       "Setter for proactivity.\n\nproactivity: Configures the proactivity of the model. This allows the model to respond\nproactively to the input and to ignore irrelevant input."}
    :gcp.genai.types/ProactivityConfig]
   [:realtimeInputConfig
    {:optional true,
     :doc
       "Setter for realtimeInputConfig.\n\nrealtimeInputConfig: Configures the realtime input behavior in BidiGenerateContent."}
    :gcp.genai.types/RealtimeInputConfig]
   [:responseModalities
    {:optional true,
     :doc
       "Setter for responseModalities.\n\nresponseModalities: The requested modalities of the response. Represents the set of\nmodalities that the model can return. Defaults to AUDIO if not specified."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Modality]]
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
   [:sessionResumption
    {:optional true,
     :doc
       "Setter for sessionResumption.\n\nsessionResumption: Configures session resumption mechanism.\n\nIf included the server will send SessionResumptionUpdate messages."}
    :gcp.genai.types/SessionResumptionConfig]
   [:speechConfig
    {:optional true,
     :doc
       "Setter for speechConfig.\n\nspeechConfig: The speech generation configuration."}
    :gcp.genai.types/SpeechConfig]
   [:systemInstruction
    {:optional true,
     :doc
       "Setter for systemInstruction.\n\nsystemInstruction: The user provided system instructions for the model. Note: only text\nshould be used in parts and content in each part will be in a separate paragraph."}
    :gcp.genai.types/Content]
   [:temperature
    {:optional true,
     :doc
       "Setter for temperature.\n\ntemperature: Value that controls the degree of randomness in token selection. Lower\ntemperatures are good for prompts that require a less open-ended or creative response, while\nhigher temperatures can lead to more diverse or creative results."}
    :f32]
   [:thinkingConfig
    {:optional true,
     :doc
       "Setter for thinkingConfig.\n\nthinkingConfig: Config for thinking features. An error will be returned if this field is\nset for models that don't support thinking."}
    :gcp.genai.types/ThinkingConfig]
   [:tools
    {:optional true,
     :doc
       "Setter for tools.\n\ntools: A list of `Tools` the model may use to generate the next response.\n\nA `Tool` is a piece of code that enables the system to interact with external systems to\nperform an action, or set of actions, outside of knowledge and scope of the model."}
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
    :f32]
   [:translationConfig
    {:optional true,
     :doc
       "Setter for translationConfig.\n\ntranslationConfig: Config for translation."}
    :gcp.genai.types/TranslationConfig]])

(global/include-registry! "gcp.genai.types.LiveConnectConfig"
                          {:gcp.genai.types/LiveConnectConfig schema})