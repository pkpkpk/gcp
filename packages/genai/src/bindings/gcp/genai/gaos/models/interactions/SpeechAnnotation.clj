;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.SpeechAnnotation
  {:doc "SpeechAnnotation\n\n<p>Speech annotation for text content."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.SpeechAnnotation"
   :gcp.dev/certification
     {:base-seed 1798637220541
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220541 :standard 1798637220542 :stress 1798637220543}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.546864262Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions SpeechAnnotation
            SpeechAnnotation$Builder]))

(declare from-edn to-edn)

(defn ^SpeechAnnotation from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/SpeechAnnotation
                  arg
                  :from-edn)
  (let [builder (SpeechAnnotation/builder)]
    (when (some? (get arg :endIndex))
      (.endIndex builder (int (get arg :endIndex))))
    (when (some? (get arg :speaker)) (.speaker builder (get arg :speaker)))
    (when (some? (get arg :startIndex))
      (.startIndex builder (int (get arg :startIndex))))
    (when (some? (get arg :style)) (.style builder (get arg :style)))
    (.build builder)))

(defn to-edn
  [^SpeechAnnotation arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.endIndex arg))
                  (assoc :endIndex
                    (when (.isPresent (.endIndex arg)) (.get (.endIndex arg))))
                (.isPresent (.speaker arg)) (assoc :speaker
                                              (when (.isPresent (.speaker arg))
                                                (.get (.speaker arg))))
                (.isPresent (.startIndex arg)) (assoc :startIndex
                                                 (when (.isPresent (.startIndex
                                                                     arg))
                                                   (.get (.startIndex arg))))
                (.isPresent (.style arg)) (assoc :style
                                            (when (.isPresent (.style arg))
                                              (.get (.style arg))))
                (some->> (.type arg)
                         (not= ""))
                  (assoc :type (.type arg)))]
      (global/strict! :gcp.genai.gaos.models.interactions/SpeechAnnotation
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "SpeechAnnotation\n\n<p>Speech annotation for text content.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/SpeechAnnotation}
   [:endIndex
    {:optional true,
     :getter-doc "End of the attributed segment, exclusive.",
     :setter-doc "End of the attributed segment, exclusive."} :i32]
   [:speaker
    {:optional true,
     :getter-doc "The speaker to associate with this turn.",
     :setter-doc "The speaker to associate with this turn."}
    [:string {:min 1, :gen/max 1}]]
   [:startIndex
    {:optional true,
     :getter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes.",
     :setter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes."}
    :i32]
   [:style
    {:optional true,
     :getter-doc "Style instruction for the speech synthesis.",
     :setter-doc "Style instruction for the speech synthesis."}
    [:string {:min 1, :gen/max 1}]]
   [:type {:read-only? true} [:= "speech_metadata"]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.SpeechAnnotation"
                          {:gcp.genai.gaos.models.interactions/SpeechAnnotation
                             schema})