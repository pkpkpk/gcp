;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioContent
  {:doc "AudioContent\n\n<p>An audio content block."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.AudioContent"
   :gcp.dev/certification
     {:base-seed 1797598539499
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598539499 :standard 1797598539500 :stress 1797598539501}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:40.403430674Z"}}
  (:require [gcp.genai.gaos.models.interactions.AudioContentMimeType :as
             AudioContentMimeType]
            [gcp.genai.gaos.models.interactions.AudioProcessing :as
             AudioProcessing]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions AudioContent
            AudioContent$Builder]))

(declare from-edn to-edn)

(defn ^AudioContent from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/AudioContent
                  arg
                  :from-edn)
  (let [builder (AudioContent/builder)]
    (when (some? (get arg :channels))
      (.channels builder (int (get arg :channels))))
    (when (some? (get arg :data)) (.data builder (get arg :data)))
    (when (some? (get arg :mimeType))
      (.mimeType builder (AudioContentMimeType/from-edn (get arg :mimeType))))
    (when (some? (get arg :processing))
      (.processing builder (AudioProcessing/from-edn (get arg :processing))))
    (when (some? (get arg :sampleRate))
      (.sampleRate builder (int (get arg :sampleRate))))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^AudioContent arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/AudioContent
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.channels arg)) (assoc :channels
                                     (when (.isPresent (.channels arg))
                                       (.get (.channels arg))))
      (.isPresent (.data arg))
        (assoc :data (when (.isPresent (.data arg)) (.get (.data arg))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (AudioContentMimeType/to-edn
                                         (.get (.mimeType arg)))))
      (.isPresent (.processing arg)) (assoc :processing
                                       (when (.isPresent (.processing arg))
                                         (AudioProcessing/to-edn
                                           (.get (.processing arg)))))
      (.isPresent (.sampleRate arg)) (assoc :sampleRate
                                       (when (.isPresent (.sampleRate arg))
                                         (.get (.sampleRate arg))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg))
      (.isPresent (.uri arg))
        (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "AudioContent\n\n<p>An audio content block.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/AudioContent}
   [:channels
    {:optional true,
     :getter-doc "The number of audio channels.",
     :setter-doc "The number of audio channels."} :i32]
   [:data
    {:optional true,
     :getter-doc "The audio content.",
     :setter-doc "The audio content."} [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :getter-doc "The mime type of the audio.",
     :setter-doc "The mime type of the audio."}
    :gcp.genai.gaos.models.interactions/AudioContentMimeType]
   [:processing
    {:optional true,
     :getter-doc "How the model processes this audio for understanding.",
     :setter-doc "How the model processes this audio for understanding."}
    :gcp.genai.gaos.models.interactions/AudioProcessing]
   [:sampleRate
    {:optional true,
     :getter-doc "The sample rate of the audio.",
     :setter-doc "The sample rate of the audio."} :i32]
   [:type {:read-only? true} [:= "audio"]]
   [:uri
    {:optional true,
     :getter-doc "The URI of the audio.",
     :setter-doc "The URI of the audio."} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.AudioContent"
                          {:gcp.genai.gaos.models.interactions/AudioContent
                             schema})