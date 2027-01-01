;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponsePart
  {:doc
     "A datatype containing media that is part of a `FunctionResponse` message.\n\n<p>A `FunctionResponsePart` consists of data which has an associated datatype. A\n`FunctionResponsePart` can only contain one of the accepted types in `FunctionResponsePart.data`.\nA `FunctionResponsePart` must have a fixed IANA MIME type identifying the type and subtype of the\nmedia if the `inline_data` field is filled with raw bytes."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.FunctionResponsePart"
   :gcp.dev/certification
     {:base-seed 1798637221369
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637221369 :standard 1798637221370 :stress 1798637221371}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:01.438421822Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.AudioMetadata :as AudioMetadata]
            [gcp.genai.types.DocumentMetadata :as DocumentMetadata]
            [gcp.genai.types.FunctionResponseBlob :as FunctionResponseBlob]
            [gcp.genai.types.FunctionResponseFileData :as
             FunctionResponseFileData]
            [gcp.genai.types.MediaProcessing :as MediaProcessing]
            [gcp.genai.types.PartMediaResolution :as PartMediaResolution]
            [gcp.genai.types.SpreadsheetMetadata :as SpreadsheetMetadata]
            [gcp.genai.types.VideoMetadata :as VideoMetadata]
            [gcp.global :as global])
  (:import [com.google.genai.types FunctionResponsePart
            FunctionResponsePart$Builder]))

(declare from-edn to-edn)

(defn ^FunctionResponsePart from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionResponsePart arg :from-edn)
  (let [builder (FunctionResponsePart/builder)]
    (when (some? (get arg :audioMetadata))
      (.audioMetadata builder
                      (AudioMetadata/from-edn (get arg :audioMetadata))))
    (when (some? (get arg :documentMetadata))
      (.documentMetadata builder
                         (DocumentMetadata/from-edn (get arg
                                                         :documentMetadata))))
    (when (some? (get arg :fileData))
      (.fileData builder
                 (FunctionResponseFileData/from-edn (get arg :fileData))))
    (when (some? (get arg :inlineData))
      (.inlineData builder
                   (FunctionResponseBlob/from-edn (get arg :inlineData))))
    (when (some? (get arg :mediaProcessing))
      (.mediaProcessing builder
                        (MediaProcessing/from-edn (get arg :mediaProcessing))))
    (when (some? (get arg :mediaResolution))
      (.mediaResolution builder
                        (PartMediaResolution/from-edn (get arg
                                                           :mediaResolution))))
    (when (some? (get arg :spreadsheetMetadata))
      (.spreadsheetMetadata builder
                            (SpreadsheetMetadata/from-edn
                              (get arg :spreadsheetMetadata))))
    (when (some? (get arg :videoMetadata))
      (.videoMetadata builder
                      (VideoMetadata/from-edn (get arg :videoMetadata))))
    (.build builder)))

(defn to-edn
  [^FunctionResponsePart arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.audioMetadata arg))
                  (assoc :audioMetadata
                    (when (.isPresent (.audioMetadata arg))
                      (AudioMetadata/to-edn (.get (.audioMetadata arg)))))
                (.isPresent (.documentMetadata arg))
                  (assoc :documentMetadata
                    (when (.isPresent (.documentMetadata arg))
                      (DocumentMetadata/to-edn (.get (.documentMetadata arg)))))
                (.isPresent (.fileData arg))
                  (assoc :fileData
                    (when (.isPresent (.fileData arg))
                      (FunctionResponseFileData/to-edn (.get (.fileData arg)))))
                (.isPresent (.inlineData arg))
                  (assoc :inlineData
                    (when (.isPresent (.inlineData arg))
                      (FunctionResponseBlob/to-edn (.get (.inlineData arg)))))
                (.isPresent (.mediaProcessing arg))
                  (assoc :mediaProcessing
                    (when (.isPresent (.mediaProcessing arg))
                      (MediaProcessing/to-edn (.get (.mediaProcessing arg)))))
                (.isPresent (.mediaResolution arg))
                  (assoc :mediaResolution
                    (when (.isPresent (.mediaResolution arg))
                      (PartMediaResolution/to-edn (.get (.mediaResolution
                                                          arg)))))
                (.isPresent (.spreadsheetMetadata arg))
                  (assoc :spreadsheetMetadata
                    (when (.isPresent (.spreadsheetMetadata arg))
                      (SpreadsheetMetadata/to-edn (.get (.spreadsheetMetadata
                                                          arg)))))
                (.isPresent (.videoMetadata arg))
                  (assoc :videoMetadata
                    (when (.isPresent (.videoMetadata arg))
                      (VideoMetadata/to-edn (.get (.videoMetadata arg))))))]
      (global/strict! :gcp.genai.types/FunctionResponsePart res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A datatype containing media that is part of a `FunctionResponse` message.\n\n<p>A `FunctionResponsePart` consists of data which has an associated datatype. A\n`FunctionResponsePart` can only contain one of the accepted types in `FunctionResponsePart.data`.\nA `FunctionResponsePart` must have a fixed IANA MIME type identifying the type and subtype of the\nmedia if the `inline_data` field is filled with raw bytes.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FunctionResponsePart}
   [:audioMetadata
    {:optional true,
     :getter-doc
       "Optional. Audio metadata. The metadata should only be specified while the audio data is\npresented in inline_data or file_data.",
     :setter-doc
       "Setter for audioMetadata.\n\n<p>audioMetadata: Optional. Audio metadata. The metadata should only be specified while the\naudio data is presented in inline_data or file_data."}
    :gcp.genai.types/AudioMetadata]
   [:documentMetadata
    {:optional true,
     :getter-doc
       "Optional. Document metadata. The metadata should only be specified while the document data is\npresented in inline_data or file_data.",
     :setter-doc
       "Setter for documentMetadata.\n\n<p>documentMetadata: Optional. Document metadata. The metadata should only be specified while\nthe document data is presented in inline_data or file_data."}
    :gcp.genai.types/DocumentMetadata]
   [:fileData
    {:optional true,
     :getter-doc "URI based data.",
     :setter-doc "Setter for fileData.\n\n<p>fileData: URI based data."}
    :gcp.genai.types/FunctionResponseFileData]
   [:inlineData
    {:optional true,
     :getter-doc "Inline media bytes.",
     :setter-doc "Setter for inlineData.\n\n<p>inlineData: Inline media bytes."}
    :gcp.genai.types/FunctionResponseBlob]
   [:mediaProcessing
    {:optional true,
     :getter-doc
       "Optional. The strategy used by the model to process this part's media. This field is only\nmeaningful for video parts (`inline_data` or `file_data` with a video MIME type). Non-video\nparts ignore this field.",
     :setter-doc
       "Setter for mediaProcessing.\n\n<p>mediaProcessing: Optional. The strategy used by the model to process this part's media.\nThis field is only meaningful for video parts (`inline_data` or `file_data` with a video MIME\ntype). Non-video parts ignore this field."}
    :gcp.genai.types/MediaProcessing]
   [:mediaResolution
    {:optional true,
     :getter-doc "Media resolution for the input media.",
     :setter-doc
       "Setter for mediaResolution.\n\n<p>mediaResolution: Media resolution for the input media."}
    :gcp.genai.types/PartMediaResolution]
   [:spreadsheetMetadata
    {:optional true,
     :getter-doc
       "Optional. Spreadsheet metadata. The metadata should only be specified while the spreadsheet\ndata is presented in inline_data or file_data.",
     :setter-doc
       "Setter for spreadsheetMetadata.\n\n<p>spreadsheetMetadata: Optional. Spreadsheet metadata. The metadata should only be specified\nwhile the spreadsheet data is presented in inline_data or file_data."}
    :gcp.genai.types/SpreadsheetMetadata]
   [:videoMetadata
    {:optional true,
     :getter-doc
       "Optional. Video metadata. The metadata should only be specified while the video data is\npresented in inline_data or file_data.",
     :setter-doc
       "Setter for videoMetadata.\n\n<p>videoMetadata: Optional. Video metadata. The metadata should only be specified while the\nvideo data is presented in inline_data or file_data."}
    :gcp.genai.types/VideoMetadata]])

(global/include-registry! "gcp.genai.types.FunctionResponsePart"
                          {:gcp.genai.types/FunctionResponsePart schema})