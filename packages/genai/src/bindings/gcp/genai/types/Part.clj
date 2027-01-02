;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Part
  {:doc
     "A datatype containing media content.\n\nExactly one field within a Part should be set, representing the specific type of content being\nconveyed. Using multiple fields within the same `Part` instance is considered invalid."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.Part"
   :gcp.dev/certification
     {:base-seed 1798842840306
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842840306 :standard 1798842840307 :stress 1798842840308}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:00.547867103Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn get let seq
                   simple-keyword? some? when])
  (:require [gcp.genai.types.AudioMetadata :as AudioMetadata]
            [gcp.genai.types.Blob :as Blob]
            [gcp.genai.types.CodeExecutionResult :as CodeExecutionResult]
            [gcp.genai.types.DocumentMetadata :as DocumentMetadata]
            [gcp.genai.types.ExecutableCode :as ExecutableCode]
            [gcp.genai.types.FileData :as FileData]
            [gcp.genai.types.FunctionCall :as FunctionCall]
            [gcp.genai.types.FunctionResponse :as FunctionResponse]
            [gcp.genai.types.ImageMetadata :as ImageMetadata]
            [gcp.genai.types.MediaProcessing :as MediaProcessing]
            [gcp.genai.types.PartMediaResolution :as PartMediaResolution]
            [gcp.genai.types.SpeechMetadata :as SpeechMetadata]
            [gcp.genai.types.SpreadsheetMetadata :as SpreadsheetMetadata]
            [gcp.genai.types.ToolCall :as ToolCall]
            [gcp.genai.types.ToolResponse :as ToolResponse]
            [gcp.genai.types.Transcription :as Transcription]
            [gcp.genai.types.VideoMetadata :as VideoMetadata]
            [gcp.global :as global])
  (:import [com.google.genai.types Part Part$Builder]))

(declare from-edn to-edn)

(defn ^Part from-edn
  [arg]
  (global/strict! :gcp.genai.types/Part arg :from-edn)
  (let [builder (Part/builder)]
    (when (some? (get arg :audioMetadata))
      (.audioMetadata builder
                      (AudioMetadata/from-edn (get arg :audioMetadata))))
    (when (some? (get arg :audioTranscription))
      (.audioTranscription builder
                           (Transcription/from-edn (get arg
                                                        :audioTranscription))))
    (when (some? (get arg :codeExecutionResult))
      (.codeExecutionResult builder
                            (CodeExecutionResult/from-edn
                              (get arg :codeExecutionResult))))
    (when (some? (get arg :documentMetadata))
      (.documentMetadata builder
                         (DocumentMetadata/from-edn (get arg
                                                         :documentMetadata))))
    (when (some? (get arg :executableCode))
      (.executableCode builder
                       (ExecutableCode/from-edn (get arg :executableCode))))
    (when (some? (get arg :fileData))
      (.fileData builder (FileData/from-edn (get arg :fileData))))
    (when (some? (get arg :functionCall))
      (.functionCall builder (FunctionCall/from-edn (get arg :functionCall))))
    (when (some? (get arg :functionResponse))
      (.functionResponse builder
                         (FunctionResponse/from-edn (get arg
                                                         :functionResponse))))
    (when (some? (get arg :imageMetadata))
      (.imageMetadata builder
                      (ImageMetadata/from-edn (get arg :imageMetadata))))
    (when (some? (get arg :inlineData))
      (.inlineData builder (Blob/from-edn (get arg :inlineData))))
    (when (some? (get arg :mediaProcessing))
      (.mediaProcessing builder
                        (MediaProcessing/from-edn (get arg :mediaProcessing))))
    (when (some? (get arg :mediaResolution))
      (.mediaResolution builder
                        (PartMediaResolution/from-edn (get arg
                                                           :mediaResolution))))
    (when (seq (get arg :partMetadata))
      (.partMetadata builder (global/stringify-keys (get arg :partMetadata))))
    (when (some? (get arg :speechMetadata))
      (.speechMetadata builder
                       (SpeechMetadata/from-edn (get arg :speechMetadata))))
    (when (some? (get arg :spreadsheetMetadata))
      (.spreadsheetMetadata builder
                            (SpreadsheetMetadata/from-edn
                              (get arg :spreadsheetMetadata))))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (when (some? (get arg :thought)) (.thought builder (get arg :thought)))
    (when (some? (get arg :thoughtSignature))
      (.thoughtSignature builder (byte-array (get arg :thoughtSignature))))
    (when (some? (get arg :toolCall))
      (.toolCall builder (ToolCall/from-edn (get arg :toolCall))))
    (when (some? (get arg :toolResponse))
      (.toolResponse builder (ToolResponse/from-edn (get arg :toolResponse))))
    (when (some? (get arg :videoMetadata))
      (.videoMetadata builder
                      (VideoMetadata/from-edn (get arg :videoMetadata))))
    (.build builder)))

(defn to-edn
  [^Part arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.audioMetadata arg))
                (assoc :audioMetadata
                  (when (.isPresent (.audioMetadata arg))
                    (AudioMetadata/to-edn (.get (.audioMetadata arg)))))
              (.isPresent (.audioTranscription arg))
                (assoc :audioTranscription
                  (when (.isPresent (.audioTranscription arg))
                    (Transcription/to-edn (.get (.audioTranscription arg)))))
              (.isPresent (.codeExecutionResult arg))
                (assoc :codeExecutionResult
                  (when (.isPresent (.codeExecutionResult arg))
                    (CodeExecutionResult/to-edn (.get (.codeExecutionResult
                                                        arg)))))
              (.isPresent (.documentMetadata arg))
                (assoc :documentMetadata
                  (when (.isPresent (.documentMetadata arg))
                    (DocumentMetadata/to-edn (.get (.documentMetadata arg)))))
              (.isPresent (.executableCode arg))
                (assoc :executableCode
                  (when (.isPresent (.executableCode arg))
                    (ExecutableCode/to-edn (.get (.executableCode arg)))))
              (.isPresent (.fileData arg)) (assoc :fileData
                                             (when (.isPresent (.fileData arg))
                                               (FileData/to-edn (.get (.fileData
                                                                        arg)))))
              (.isPresent (.functionCall arg))
                (assoc :functionCall
                  (when (.isPresent (.functionCall arg))
                    (FunctionCall/to-edn (.get (.functionCall arg)))))
              (.isPresent (.functionResponse arg))
                (assoc :functionResponse
                  (when (.isPresent (.functionResponse arg))
                    (FunctionResponse/to-edn (.get (.functionResponse arg)))))
              (.isPresent (.imageMetadata arg))
                (assoc :imageMetadata
                  (when (.isPresent (.imageMetadata arg))
                    (ImageMetadata/to-edn (.get (.imageMetadata arg)))))
              (.isPresent (.inlineData arg))
                (assoc :inlineData
                  (when (.isPresent (.inlineData arg))
                    (Blob/to-edn (.get (.inlineData arg)))))
              (.isPresent (.mediaProcessing arg))
                (assoc :mediaProcessing
                  (when (.isPresent (.mediaProcessing arg))
                    (MediaProcessing/to-edn (.get (.mediaProcessing arg)))))
              (.isPresent (.mediaResolution arg))
                (assoc :mediaResolution
                  (when (.isPresent (.mediaResolution arg))
                    (PartMediaResolution/to-edn (.get (.mediaResolution arg)))))
              (.isPresent (.partMetadata arg))
                (assoc :partMetadata
                  (when (.isPresent (.partMetadata arg))
                    (global/keywordize-keys (.get (.partMetadata arg)))))
              (.isPresent (.speechMetadata arg))
                (assoc :speechMetadata
                  (when (.isPresent (.speechMetadata arg))
                    (SpeechMetadata/to-edn (.get (.speechMetadata arg)))))
              (.isPresent (.spreadsheetMetadata arg))
                (assoc :spreadsheetMetadata
                  (when (.isPresent (.spreadsheetMetadata arg))
                    (SpreadsheetMetadata/to-edn (.get (.spreadsheetMetadata
                                                        arg)))))
              (.isPresent (.text arg))
                (assoc :text (when (.isPresent (.text arg)) (.get (.text arg))))
              (.isPresent (.thought arg)) (assoc :thought
                                            (when (.isPresent (.thought arg))
                                              (.get (.thought arg))))
              (.isPresent (.thoughtSignature arg))
                (assoc :thoughtSignature
                  (when (.isPresent (.thoughtSignature arg))
                    (seq (.get (.thoughtSignature arg)))))
              (.isPresent (.toolCall arg)) (assoc :toolCall
                                             (when (.isPresent (.toolCall arg))
                                               (ToolCall/to-edn (.get (.toolCall
                                                                        arg)))))
              (.isPresent (.toolResponse arg))
                (assoc :toolResponse
                  (when (.isPresent (.toolResponse arg))
                    (ToolResponse/to-edn (.get (.toolResponse arg)))))
              (.isPresent (.videoMetadata arg))
                (assoc :videoMetadata
                  (when (.isPresent (.videoMetadata arg))
                    (VideoMetadata/to-edn (.get (.videoMetadata arg))))))]
      (global/strict! :gcp.genai.types/Part res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A datatype containing media content.\n\nExactly one field within a Part should be set, representing the specific type of content being\nconveyed. Using multiple fields within the same `Part` instance is considered invalid.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Part}
   [:audioMetadata
    {:optional true,
     :doc
       "Setter for audioMetadata.\n\naudioMetadata: Optional. Audio metadata. The metadata should only be specified while the\naudio data is presented in inline_data or file_data."}
    :gcp.genai.types/AudioMetadata]
   [:audioTranscription
    {:optional true,
     :doc
       "Setter for audioTranscription.\n\naudioTranscription: Output only. The transcription of the audio part."}
    :gcp.genai.types/Transcription]
   [:codeExecutionResult
    {:optional true,
     :doc
       "Setter for codeExecutionResult.\n\ncodeExecutionResult: Optional. The result of executing the ExecutableCode."}
    :gcp.genai.types/CodeExecutionResult]
   [:documentMetadata
    {:optional true,
     :doc
       "Setter for documentMetadata.\n\ndocumentMetadata: Optional. Document metadata. The metadata should only be specified while\nthe document data is presented in inline_data or file_data."}
    :gcp.genai.types/DocumentMetadata]
   [:executableCode
    {:optional true,
     :doc
       "Setter for executableCode.\n\nexecutableCode: Optional. Code generated by the model that is intended to be executed."}
    :gcp.genai.types/ExecutableCode]
   [:fileData
    {:optional true,
     :doc
       "Setter for fileData.\n\nfileData: Optional. The URI-based data of the part. This can be used to include files from\nGoogle Cloud Storage."}
    :gcp.genai.types/FileData]
   [:functionCall
    {:optional true,
     :doc
       "Setter for functionCall.\n\nfunctionCall: Optional. A predicted function call returned from the model. This contains\nthe name of the function to call and the arguments to pass to the function."}
    :gcp.genai.types/FunctionCall]
   [:functionResponse
    {:optional true,
     :doc
       "Setter for functionResponse.\n\nfunctionResponse: Optional. The result of a function call. This is used to provide the\nmodel with the result of a function call that it predicted."}
    :gcp.genai.types/FunctionResponse]
   [:imageMetadata
    {:optional true,
     :doc
       "Setter for imageMetadata.\n\nimageMetadata: Optional. Metadata describing how the model uses an input image. Only valid\non parts that contain an image."}
    :gcp.genai.types/ImageMetadata]
   [:inlineData
    {:optional true,
     :doc
       "Setter for inlineData.\n\ninlineData: Optional. The inline data content of the part. This can be used to include\nimages, audio, or video in a request."}
    :gcp.genai.types/Blob]
   [:mediaProcessing
    {:optional true,
     :doc
       "Setter for mediaProcessing.\n\nmediaProcessing: Optional. The strategy used by the model to process this part's media.\nThis field is only meaningful for video parts (`inline_data` or `file_data` with a video MIME\ntype). Non-video parts ignore this field."}
    :gcp.genai.types/MediaProcessing]
   [:mediaResolution
    {:optional true,
     :doc
       "Setter for mediaResolution.\n\nmediaResolution: Media resolution for the input media."}
    :gcp.genai.types/PartMediaResolution]
   [:partMetadata
    {:optional true,
     :doc
       "Setter for partMetadata.\n\npartMetadata: Custom metadata associated with the Part. Agents using genai.Part as content\nrepresentation may need to keep track of the additional information. For example it can be\nname of a file/source from which the Part originates or a way to multiplex multiple Part\nstreams. This field is not supported in Gemini platform."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:speechMetadata
    {:optional true,
     :doc
       "Setter for speechMetadata.\n\nspeechMetadata: Optional. Turn-level metadata for speech generation, such as speaker and\nstyle. May be set alongside `text` to attach speaker and style information to a text part."}
    :gcp.genai.types/SpeechMetadata]
   [:spreadsheetMetadata
    {:optional true,
     :doc
       "Setter for spreadsheetMetadata.\n\nspreadsheetMetadata: Optional. Spreadsheet metadata. The metadata should only be specified\nwhile the spreadsheet data is presented in inline_data or file_data."}
    :gcp.genai.types/SpreadsheetMetadata]
   [:text
    {:optional true,
     :doc
       "Setter for text.\n\ntext: Optional. The text content of the part. When sent from the VSCode Gemini Code Assist\nextension, references to @mentioned items will be converted to markdown boldface text. For\nexample `@my-repo` will be converted to and sent as `**my-repo**` by the IDE agent."}
    [:string {:min 1, :gen/max 1}]]
   [:thought
    {:optional true,
     :doc
       "Setter for thought.\n\nthought: Optional. Indicates whether the `part` represents the model's thought process or\nreasoning."}
    :boolean]
   [:thoughtSignature
    {:optional true,
     :doc
       "Setter for thoughtSignature.\n\nthoughtSignature: Optional. An opaque signature for the thought so it can be reused in\nsubsequent requests."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:toolCall
    {:optional true,
     :doc
       "Setter for toolCall.\n\ntoolCall: Optional. Server-side tool call. This field is populated when the model predicts\na tool invocation that should be executed on the server. The client is expected to echo this\nmessage back to the API."}
    :gcp.genai.types/ToolCall]
   [:toolResponse
    {:optional true,
     :doc
       "Setter for toolResponse.\n\ntoolResponse: Optional. The output from a server-side `ToolCall` execution. This field is\npopulated by the client with the results of executing the corresponding `ToolCall`."}
    :gcp.genai.types/ToolResponse]
   [:videoMetadata
    {:optional true,
     :doc
       "Setter for videoMetadata.\n\nvideoMetadata: Optional. Video metadata. The metadata should only be specified while the\nvideo data is presented in inline_data or file_data."}
    :gcp.genai.types/VideoMetadata]])

(global/include-registry! "gcp.genai.types.Part" {:gcp.genai.types/Part schema})