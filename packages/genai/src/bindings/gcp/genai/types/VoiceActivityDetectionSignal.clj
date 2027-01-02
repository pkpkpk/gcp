;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceActivityDetectionSignal
  {:file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.VoiceActivityDetectionSignal"
   :gcp.dev/certification
     {:base-seed 1798842857059
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842857059 :standard 1798842857060 :stress 1798842857061}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:17.063382635Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.VadSignalType :as VadSignalType]
            [gcp.global :as global])
  (:import [com.google.genai.types VoiceActivityDetectionSignal
            VoiceActivityDetectionSignal$Builder]))

(declare from-edn to-edn)

(defn ^VoiceActivityDetectionSignal from-edn
  [arg]
  (global/strict! :gcp.genai.types/VoiceActivityDetectionSignal arg :from-edn)
  (let [builder (VoiceActivityDetectionSignal/builder)]
    (when (some? (get arg :vadSignalType))
      (.vadSignalType builder
                      (VadSignalType/from-edn (get arg :vadSignalType))))
    (.build builder)))

(defn to-edn
  [^VoiceActivityDetectionSignal arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.vadSignalType arg))
                  (assoc :vadSignalType
                    (when (.isPresent (.vadSignalType arg))
                      (VadSignalType/to-edn (.get (.vadSignalType arg))))))]
      (global/strict! :gcp.genai.types/VoiceActivityDetectionSignal res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VoiceActivityDetectionSignal}
   [:vadSignalType
    {:optional true,
     :doc
       "Setter for vadSignalType.\n\nvadSignalType: The type of the VAD signal."}
    :gcp.genai.types/VadSignalType]])

(global/include-registry! "gcp.genai.types.VoiceActivityDetectionSignal"
                          {:gcp.genai.types/VoiceActivityDetectionSignal
                             schema})