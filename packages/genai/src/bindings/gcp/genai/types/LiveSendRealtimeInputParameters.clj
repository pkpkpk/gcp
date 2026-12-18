;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveSendRealtimeInputParameters
  {:doc "Parameters for sending realtime input to the live API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveSendRealtimeInputParameters"
   :gcp.dev/certification
     {:base-seed 1797600134821
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600134821 :standard 1797600134822 :stress 1797600134823}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:15.897352509Z"}}
  (:require [gcp.genai.types.ActivityEnd :as ActivityEnd]
            [gcp.genai.types.ActivityStart :as ActivityStart]
            [gcp.genai.types.Blob :as Blob]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveSendRealtimeInputParameters
            LiveSendRealtimeInputParameters$Builder]))

(declare from-edn to-edn)

(defn ^LiveSendRealtimeInputParameters from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveSendRealtimeInputParameters
                  arg
                  :from-edn)
  (let [builder (LiveSendRealtimeInputParameters/builder)]
    (when (some? (get arg :activityEnd))
      (.activityEnd builder (ActivityEnd/from-edn (get arg :activityEnd))))
    (when (some? (get arg :activityStart))
      (.activityStart builder
                      (ActivityStart/from-edn (get arg :activityStart))))
    (when (some? (get arg :audio))
      (.audio builder (Blob/from-edn (get arg :audio))))
    (when (some? (get arg :audioStreamEnd))
      (.audioStreamEnd builder (get arg :audioStreamEnd)))
    (when (some? (get arg :media))
      (.media builder (Blob/from-edn (get arg :media))))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (when (some? (get arg :video))
      (.video builder (Blob/from-edn (get arg :video))))
    (.build builder)))

(defn to-edn
  [^LiveSendRealtimeInputParameters arg]
  {:post [(global/strict! :gcp.genai.types/LiveSendRealtimeInputParameters
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.activityEnd arg)) (assoc :activityEnd
                                        (when (.isPresent (.activityEnd arg))
                                          (ActivityEnd/to-edn
                                            (.get (.activityEnd arg)))))
      (.isPresent (.activityStart arg))
        (assoc :activityStart
          (when (.isPresent (.activityStart arg))
            (ActivityStart/to-edn (.get (.activityStart arg)))))
      (.isPresent (.audio arg)) (assoc :audio
                                  (when (.isPresent (.audio arg))
                                    (Blob/to-edn (.get (.audio arg)))))
      (.isPresent (.audioStreamEnd arg)) (assoc :audioStreamEnd
                                           (when (.isPresent (.audioStreamEnd
                                                               arg))
                                             (.get (.audioStreamEnd arg))))
      (.isPresent (.media arg)) (assoc :media
                                  (when (.isPresent (.media arg))
                                    (Blob/to-edn (.get (.media arg)))))
      (.isPresent (.text arg))
        (assoc :text (when (.isPresent (.text arg)) (.get (.text arg))))
      (.isPresent (.video arg)) (assoc :video
                                  (when (.isPresent (.video arg))
                                    (Blob/to-edn (.get (.video arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Parameters for sending realtime input to the live API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveSendRealtimeInputParameters}
   [:activityEnd
    {:optional true,
     :getter-doc "Marks the end of user activity.",
     :setter-doc
       "Setter for activityEnd.\n\n<p>activityEnd: Marks the end of user activity."}
    :gcp.genai.types/ActivityEnd]
   [:activityStart
    {:optional true,
     :getter-doc "Marks the start of user activity.",
     :setter-doc
       "Setter for activityStart.\n\n<p>activityStart: Marks the start of user activity."}
    :gcp.genai.types/ActivityStart]
   [:audio
    {:optional true,
     :getter-doc "The realtime audio input stream.",
     :setter-doc
       "Setter for audio.\n\n<p>audio: The realtime audio input stream."}
    :gcp.genai.types/Blob]
   [:audioStreamEnd
    {:optional true,
     :getter-doc
       "Indicates that the audio stream has ended, e.g. because the microphone was turned off.\n\n<p>This should only be sent when automatic activity detection is enabled (which is the\ndefault).\n\n<p>The client can reopen the stream by sending an audio message.",
     :setter-doc
       "Setter for audioStreamEnd.\n\n<p>audioStreamEnd: Indicates that the audio stream has ended, e.g. because the microphone was\nturned off.\n\n<p>This should only be sent when automatic activity detection is enabled (which is the\ndefault).\n\n<p>The client can reopen the stream by sending an audio message."}
    :boolean]
   [:media
    {:optional true,
     :getter-doc "Realtime input to send to the session.",
     :setter-doc
       "Setter for media.\n\n<p>media: Realtime input to send to the session."}
    :gcp.genai.types/Blob]
   [:text
    {:optional true,
     :getter-doc "The realtime text input stream.",
     :setter-doc "Setter for text.\n\n<p>text: The realtime text input stream."}
    [:string {:min 1, :gen/max 1}]]
   [:video
    {:optional true,
     :getter-doc "The realtime video input stream.",
     :setter-doc
       "Setter for video.\n\n<p>video: The realtime video input stream."}
    :gcp.genai.types/Blob]])

(global/include-registry! "gcp.genai.types.LiveSendRealtimeInputParameters"
                          {:gcp.genai.types/LiveSendRealtimeInputParameters
                             schema})