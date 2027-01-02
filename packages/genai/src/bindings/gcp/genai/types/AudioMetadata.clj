;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AudioMetadata
  {:doc
     "Metadata describes the input audio content. Set this in `Part.audio_metadata` or\n`FunctionResponsePart.audio_metadata` when `inline_data` or `file_data` contains audio to\nconfigure static audio preprocessing."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.AudioMetadata"
   :gcp.dev/certification
     {:base-seed 1798842838755
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842838755 :standard 1798842838756 :stress 1798842838757}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:58.782827236Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.endOffset arg)) (assoc :endOffset
                                                (when (.isPresent (.endOffset
                                                                    arg))
                                                  (.get (.endOffset arg))))
                (.isPresent (.startOffset arg))
                  (assoc :startOffset
                    (when (.isPresent (.startOffset arg))
                      (.get (.startOffset arg)))))]
      (global/strict! :gcp.genai.types/AudioMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata describes the input audio content. Set this in `Part.audio_metadata` or\n`FunctionResponsePart.audio_metadata` when `inline_data` or `file_data` contains audio to\nconfigure static audio preprocessing.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AudioMetadata}
   [:endOffset
    {:optional true,
     :doc
       "Setter for endOffset.\n\nendOffset: Optional. The end offset of the audio, relative to the start of the audio\nstream."}
    :Duration]
   [:startOffset
    {:optional true,
     :doc
       "Setter for startOffset.\n\nstartOffset: Optional. The start offset of the audio, relative to the start of the audio\nstream."}
    :Duration]])

(global/include-registry! "gcp.genai.types.AudioMetadata"
                          {:gcp.genai.types/AudioMetadata schema})