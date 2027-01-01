;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RealtimeInputConfig
  {:doc
     "Marks the end of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled."
   :file-git-sha "2347e267945652b473a9c04e3935000944a630b1"
   :fqcn "com.google.genai.types.RealtimeInputConfig"
   :gcp.dev/certification
     {:base-seed 1798637239320
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637239320 :standard 1798637239321 :stress 1798637239322}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.328488928Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.ActivityHandling :as ActivityHandling]
            [gcp.genai.types.AutomaticActivityDetection :as
             AutomaticActivityDetection]
            [gcp.genai.types.TurnCoverage :as TurnCoverage]
            [gcp.global :as global])
  (:import [com.google.genai.types RealtimeInputConfig
            RealtimeInputConfig$Builder]))

(declare from-edn to-edn)

(defn ^RealtimeInputConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/RealtimeInputConfig arg :from-edn)
  (let [builder (RealtimeInputConfig/builder)]
    (when (some? (get arg :activityHandling))
      (.activityHandling builder
                         (ActivityHandling/from-edn (get arg
                                                         :activityHandling))))
    (when (some? (get arg :automaticActivityDetection))
      (.automaticActivityDetection builder
                                   (AutomaticActivityDetection/from-edn
                                     (get arg :automaticActivityDetection))))
    (when (some? (get arg :interimTranscriptTimestampEnabled))
      (.interimTranscriptTimestampEnabled
        builder
        (get arg :interimTranscriptTimestampEnabled)))
    (when (some? (get arg :turnCoverage))
      (.turnCoverage builder (TurnCoverage/from-edn (get arg :turnCoverage))))
    (.build builder)))

(defn to-edn
  [^RealtimeInputConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.activityHandling arg))
                  (assoc :activityHandling
                    (when (.isPresent (.activityHandling arg))
                      (ActivityHandling/to-edn (.get (.activityHandling arg)))))
                (.isPresent (.automaticActivityDetection arg))
                  (assoc :automaticActivityDetection
                    (when (.isPresent (.automaticActivityDetection arg))
                      (AutomaticActivityDetection/to-edn
                        (.get (.automaticActivityDetection arg)))))
                (.isPresent (.interimTranscriptTimestampEnabled arg))
                  (assoc :interimTranscriptTimestampEnabled
                    (when (.isPresent (.interimTranscriptTimestampEnabled arg))
                      (.get (.interimTranscriptTimestampEnabled arg))))
                (.isPresent (.turnCoverage arg))
                  (assoc :turnCoverage
                    (when (.isPresent (.turnCoverage arg))
                      (TurnCoverage/to-edn (.get (.turnCoverage arg))))))]
      (global/strict! :gcp.genai.types/RealtimeInputConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Marks the end of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RealtimeInputConfig}
   [:activityHandling
    {:optional true,
     :getter-doc "Defines what effect activity has.",
     :setter-doc
       "Setter for activityHandling.\n\n<p>activityHandling: Defines what effect activity has."}
    :gcp.genai.types/ActivityHandling]
   [:automaticActivityDetection
    {:optional true,
     :getter-doc
       "If not set, automatic activity detection is enabled by default. If automatic voice detection is\ndisabled, the client must send activity signals.",
     :setter-doc
       "Setter for automaticActivityDetection.\n\n<p>automaticActivityDetection: If not set, automatic activity detection is enabled by\ndefault. If automatic voice detection is disabled, the client must send activity signals."}
    :gcp.genai.types/AutomaticActivityDetection]
   [:interimTranscriptTimestampEnabled
    {:optional true,
     :getter-doc "If true, enables interim transcript timestamps.",
     :setter-doc
       "Setter for interimTranscriptTimestampEnabled.\n\n<p>interimTranscriptTimestampEnabled: If true, enables interim transcript timestamps."}
    :boolean]
   [:turnCoverage
    {:optional true,
     :getter-doc "Defines which input is included in the user's turn.",
     :setter-doc
       "Setter for turnCoverage.\n\n<p>turnCoverage: Defines which input is included in the user's turn."}
    :gcp.genai.types/TurnCoverage]])

(global/include-registry! "gcp.genai.types.RealtimeInputConfig"
                          {:gcp.genai.types/RealtimeInputConfig schema})