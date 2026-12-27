;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioStaticMediaProcessing
  {:doc nil
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.AudioStaticMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798405596118
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405596118 :standard 1798405596119 :stress 1798405596120}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:06:38.295363517Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions AudioStaticMediaProcessing
            AudioStaticMediaProcessing$Builder]))

(declare from-edn to-edn)

(defn ^AudioStaticMediaProcessing from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/AudioStaticMediaProcessing
                  arg
                  :from-edn)
  (let [builder (AudioStaticMediaProcessing/builder)]
    (when (some? (get arg :endOffset))
      (.endOffset builder (get arg :endOffset)))
    (when (some? (get arg :startOffset))
      (.startOffset builder (get arg :startOffset)))
    (.build builder)))

(defn to-edn
  [^AudioStaticMediaProcessing arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/AudioStaticMediaProcessing
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endOffset arg)) (assoc :endOffset
                                      (when (.isPresent (.endOffset arg))
                                        (.get (.endOffset arg))))
      (.isPresent (.startOffset arg)) (assoc :startOffset
                                        (when (.isPresent (.startOffset arg))
                                          (.get (.startOffset arg))))
      (.isPresent (.type arg))
        (assoc :type (when (.isPresent (.type arg)) (.get (.type arg)))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/AudioStaticMediaProcessing}
   [:endOffset
    {:optional true,
     :getter-doc
       "Optional. Segment end time, relative to the start of the audio stream. Specified\nas a decimal number of seconds followed by an 's' suffix, e.g., \"30s\".\nMust be positive and greater than `start_offset` if `start_offset` is\nset.",
     :setter-doc
       "Optional. Segment end time, relative to the start of the audio stream. Specified\nas a decimal number of seconds followed by an 's' suffix, e.g., \"30s\".\nMust be positive and greater than `start_offset` if `start_offset` is\nset."}
    [:string {:min 1, :gen/max 1}]]
   [:startOffset
    {:optional true,
     :getter-doc
       "Optional. Segment start time, relative to the start of the audio stream. Specified\nas a decimal number of seconds followed by an 's' suffix, e.g., \"10.5s\".\nMust be non-negative.",
     :setter-doc
       "Optional. Segment start time, relative to the start of the audio stream. Specified\nas a decimal number of seconds followed by an 's' suffix, e.g., \"10.5s\".\nMust be non-negative."}
    [:string {:min 1, :gen/max 1}]]
   [:type {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.AudioStaticMediaProcessing"
  {:gcp.genai.gaos.models.interactions/AudioStaticMediaProcessing schema})