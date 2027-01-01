;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioContent
  {:doc "AudioContent\n\n<p>An audio content block."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.AudioContent"
   :gcp.dev/certification
     {:base-seed 1798637238702
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238702 :standard 1798637238703 :stress 1798637238704}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.713621289Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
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
  (when arg
    (let [res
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
              (.isPresent (.processing arg))
                (assoc :processing
                  (when (.isPresent (.processing arg))
                    (AudioProcessing/to-edn (.get (.processing arg)))))
              (.isPresent (.sampleRate arg)) (assoc :sampleRate
                                               (when (.isPresent (.sampleRate
                                                                   arg))
                                                 (.get (.sampleRate arg))))
              (some->> (.type arg)
                       (not= ""))
                (assoc :type (.type arg))
              (.isPresent (.uri arg))
                (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))]
      (global/strict! :gcp.genai.gaos.models.interactions/AudioContent
                      res
                      :to-edn)
      res)))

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