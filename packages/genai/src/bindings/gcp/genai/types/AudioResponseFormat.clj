;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AudioResponseFormat
  {:doc "Configuration for audio-specific output formatting."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.AudioResponseFormat"
   :gcp.dev/certification
     {:base-seed 1797600075200
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600075200 :standard 1797600075201 :stress 1797600075202}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:16.121058399Z"}}
  (:require [gcp.genai.types.Delivery :as Delivery]
            [gcp.global :as global])
  (:import [com.google.genai.types AudioResponseFormat
            AudioResponseFormat$Builder]))

(declare from-edn to-edn)

(defn ^AudioResponseFormat from-edn
  [arg]
  (global/strict! :gcp.genai.types/AudioResponseFormat arg :from-edn)
  (let [builder (AudioResponseFormat/builder)]
    (when (some? (get arg :bitRate))
      (.bitRate builder (int (get arg :bitRate))))
    (when (some? (get arg :delivery))
      (.delivery builder (Delivery/from-edn (get arg :delivery))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (when (some? (get arg :sampleRate))
      (.sampleRate builder (int (get arg :sampleRate))))
    (.build builder)))

(defn to-edn
  [^AudioResponseFormat arg]
  {:post [(global/strict! :gcp.genai.types/AudioResponseFormat % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.bitRate arg)) (assoc :bitRate
                                    (when (.isPresent (.bitRate arg))
                                      (.get (.bitRate arg))))
      (.isPresent (.delivery arg)) (assoc :delivery
                                     (when (.isPresent (.delivery arg))
                                       (Delivery/to-edn (.get (.delivery
                                                                arg)))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg))))
      (.isPresent (.sampleRate arg)) (assoc :sampleRate
                                       (when (.isPresent (.sampleRate arg))
                                         (.get (.sampleRate arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for audio-specific output formatting.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AudioResponseFormat}
   [:bitRate
    {:optional true,
     :getter-doc
       "Optional. Bit rate in bits per second (bps). Only applicable for compressed formats (MP3,\nOpus).",
     :setter-doc
       "Setter for bitRate.\n\n<p>bitRate: Optional. Bit rate in bits per second (bps). Only applicable for compressed\nformats (MP3, Opus)."}
    :i32]
   [:delivery
    {:optional true,
     :getter-doc "Optional. Delivery mode for the generated content.",
     :setter-doc
       "Setter for delivery.\n\n<p>delivery: Optional. Delivery mode for the generated content."}
    :gcp.genai.types/Delivery]
   [:mimeType
    {:optional true,
     :getter-doc "Optional. The MIME type of the audio output.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Optional. The MIME type of the audio output."}
    [:string {:min 1, :gen/max 1}]]
   [:sampleRate
    {:optional true,
     :getter-doc "Optional. Sample rate for the generated audio in Hertz.",
     :setter-doc
       "Setter for sampleRate.\n\n<p>sampleRate: Optional. Sample rate for the generated audio in Hertz."}
    :i32]])

(global/include-registry! "gcp.genai.types.AudioResponseFormat"
                          {:gcp.genai.types/AudioResponseFormat schema})