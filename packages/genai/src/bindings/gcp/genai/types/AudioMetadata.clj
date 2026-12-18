;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AudioMetadata
  {:doc
     "Metadata describes the input audio content. Set this in `Part.audio_metadata` or\n`FunctionResponsePart.audio_metadata` when `inline_data` or `file_data` contains audio to\nconfigure static audio preprocessing."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.AudioMetadata"
   :gcp.dev/certification
     {:base-seed 1797534276763
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534276763 :standard 1797534276764 :stress 1797534276765}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:37.716043388Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AudioMetadata AudioMetadata$Builder]))

(declare from-edn to-edn)

(defn ^AudioMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/AudioMetadata arg :from-edn)
  (let [builder (AudioMetadata/builder)]
    (when (some? (get arg :endOffset))
      (.endOffset builder (get arg :endOffset)))
    (when (some? (get arg :startOffset))
      (.startOffset builder (get arg :startOffset)))
    (.build builder)))

(defn to-edn
  [^AudioMetadata arg]
  {:post [(global/strict! :gcp.genai.types/AudioMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endOffset arg)) (assoc :endOffset
                                      (when (.isPresent (.endOffset arg))
                                        (.get (.endOffset arg))))
      (.isPresent (.startOffset arg)) (assoc :startOffset
                                        (when (.isPresent (.startOffset arg))
                                          (.get (.startOffset arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata describes the input audio content. Set this in `Part.audio_metadata` or\n`FunctionResponsePart.audio_metadata` when `inline_data` or `file_data` contains audio to\nconfigure static audio preprocessing.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AudioMetadata}
   [:endOffset
    {:optional true,
     :getter-doc
       "Optional. The end offset of the audio, relative to the start of the audio stream.",
     :setter-doc
       "Setter for endOffset.\n\n<p>endOffset: Optional. The end offset of the audio, relative to the start of the audio\nstream."}
    :Duration]
   [:startOffset
    {:optional true,
     :getter-doc
       "Optional. The start offset of the audio, relative to the start of the audio stream.",
     :setter-doc
       "Setter for startOffset.\n\n<p>startOffset: Optional. The start offset of the audio, relative to the start of the audio\nstream."}
    :Duration]])

(global/include-registry! "gcp.genai.types.AudioMetadata"
                          {:gcp.genai.types/AudioMetadata schema})