;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceConfig
  {:doc "The configuration for the voice to use."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.VoiceConfig"
   :gcp.dev/certification
     {:base-seed 1798637226051
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637226051 :standard 1798637226052 :stress 1798637226053}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:06.080545735Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.PrebuiltVoiceConfig :as PrebuiltVoiceConfig]
            [gcp.genai.types.ReplicatedVoiceConfig :as ReplicatedVoiceConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types VoiceConfig VoiceConfig$Builder]))

(declare from-edn to-edn)

(defn ^VoiceConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/VoiceConfig arg :from-edn)
  (let [builder (VoiceConfig/builder)]
    (when (some? (get arg :prebuiltVoiceConfig))
      (.prebuiltVoiceConfig builder
                            (PrebuiltVoiceConfig/from-edn
                              (get arg :prebuiltVoiceConfig))))
    (when (some? (get arg :replicatedVoiceConfig))
      (.replicatedVoiceConfig builder
                              (ReplicatedVoiceConfig/from-edn
                                (get arg :replicatedVoiceConfig))))
    (when (some? (get arg :voice)) (.voice builder (get arg :voice)))
    (.build builder)))

(defn to-edn
  [^VoiceConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.prebuiltVoiceConfig arg))
                  (assoc :prebuiltVoiceConfig
                    (when (.isPresent (.prebuiltVoiceConfig arg))
                      (PrebuiltVoiceConfig/to-edn (.get (.prebuiltVoiceConfig
                                                          arg)))))
                (.isPresent (.replicatedVoiceConfig arg))
                  (assoc :replicatedVoiceConfig
                    (when (.isPresent (.replicatedVoiceConfig arg))
                      (ReplicatedVoiceConfig/to-edn
                        (.get (.replicatedVoiceConfig arg)))))
                (.isPresent (.voice arg)) (assoc :voice
                                            (when (.isPresent (.voice arg))
                                              (.get (.voice arg)))))]
      (global/strict! :gcp.genai.types/VoiceConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The configuration for the voice to use.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VoiceConfig}
   [:prebuiltVoiceConfig
    {:optional true,
     :getter-doc "The configuration for a prebuilt voice.",
     :setter-doc
       "Setter for prebuiltVoiceConfig.\n\n<p>prebuiltVoiceConfig: The configuration for a prebuilt voice."}
    :gcp.genai.types/PrebuiltVoiceConfig]
   [:replicatedVoiceConfig
    {:optional true,
     :getter-doc
       "The configuration for a replicated voice, which is a clone of a user's voice that can be used\nfor speech synthesis. If this is unset, a default voice is used.",
     :setter-doc
       "Setter for replicatedVoiceConfig.\n\n<p>replicatedVoiceConfig: The configuration for a replicated voice, which is a clone of a\nuser's voice that can be used for speech synthesis. If this is unset, a default voice is\nused."}
    :gcp.genai.types/ReplicatedVoiceConfig]
   [:voice
    {:optional true,
     :getter-doc
       "Optional. The speaker identifier for synthesis. Supported formats: * Speaker name for prebuilt\nvoices (for example, `Orus` or `Kore`). * Voice ID for stored voices (for example,\n`voice_xxx`). * Voice replication key (for example, `voicekey_xxx`).",
     :setter-doc
       "Setter for voice.\n\n<p>voice: Optional. The speaker identifier for synthesis. Supported formats: * Speaker name\nfor prebuilt voices (for example, `Orus` or `Kore`). * Voice ID for stored voices (for\nexample, `voice_xxx`). * Voice replication key (for example, `voicekey_xxx`)."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.VoiceConfig"
                          {:gcp.genai.types/VoiceConfig schema})