;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AudioResponseFormat
  {:doc "Configuration for audio-specific output formatting."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.AudioResponseFormat"
   :gcp.dev/certification
     {:base-seed 1798637238118
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238118 :standard 1798637238119 :stress 1798637238120}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.122501280Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.bitRate arg)) (assoc :bitRate
                                              (when (.isPresent (.bitRate arg))
                                                (.get (.bitRate arg))))
                (.isPresent (.delivery arg))
                  (assoc :delivery
                    (when (.isPresent (.delivery arg))
                      (Delivery/to-edn (.get (.delivery arg)))))
                (.isPresent (.mimeType arg))
                  (assoc :mimeType
                    (when (.isPresent (.mimeType arg)) (.get (.mimeType arg))))
                (.isPresent (.sampleRate arg)) (assoc :sampleRate
                                                 (when (.isPresent (.sampleRate
                                                                     arg))
                                                   (.get (.sampleRate arg)))))]
      (global/strict! :gcp.genai.types/AudioResponseFormat res :to-edn)
      res)))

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