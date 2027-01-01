;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerMessage
  {:doc "Response message for API call."
   :file-git-sha "5ffcf2b20c95bf7cd84070700383b105e849d7a3"
   :fqcn "com.google.genai.types.LiveServerMessage"
   :gcp.dev/certification
     {:base-seed 1798637247487
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637247487 :standard 1798637247488 :stress 1798637247489}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:27.881210994Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.LiveServerContent :as LiveServerContent]
            [gcp.genai.types.LiveServerGoAway :as LiveServerGoAway]
            [gcp.genai.types.LiveServerSessionResumptionUpdate :as
             LiveServerSessionResumptionUpdate]
            [gcp.genai.types.LiveServerSetupComplete :as
             LiveServerSetupComplete]
            [gcp.genai.types.LiveServerToolCall :as LiveServerToolCall]
            [gcp.genai.types.LiveServerToolCallCancellation :as
             LiveServerToolCallCancellation]
            [gcp.genai.types.UsageMetadata :as UsageMetadata]
            [gcp.genai.types.VoiceActivity :as VoiceActivity]
            [gcp.genai.types.VoiceActivityDetectionSignal :as
             VoiceActivityDetectionSignal]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveServerMessage
            LiveServerMessage$Builder]))

(declare from-edn to-edn)

(defn ^LiveServerMessage from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveServerMessage arg :from-edn)
  (let [builder (LiveServerMessage/builder)]
    (when (some? (get arg :goAway))
      (.goAway builder (LiveServerGoAway/from-edn (get arg :goAway))))
    (when (some? (get arg :serverContent))
      (.serverContent builder
                      (LiveServerContent/from-edn (get arg :serverContent))))
    (when (some? (get arg :sessionResumptionUpdate))
      (.sessionResumptionUpdate builder
                                (LiveServerSessionResumptionUpdate/from-edn
                                  (get arg :sessionResumptionUpdate))))
    (when (some? (get arg :toolCall))
      (.toolCall builder (LiveServerToolCall/from-edn (get arg :toolCall))))
    (when (some? (get arg :toolCallCancellation))
      (.toolCallCancellation builder
                             (LiveServerToolCallCancellation/from-edn
                               (get arg :toolCallCancellation))))
    (when (some? (get arg :upComplete))
      (.setupComplete builder
                      (LiveServerSetupComplete/from-edn (get arg :upComplete))))
    (when (some? (get arg :usageMetadata))
      (.usageMetadata builder
                      (UsageMetadata/from-edn (get arg :usageMetadata))))
    (when (some? (get arg :voiceActivity))
      (.voiceActivity builder
                      (VoiceActivity/from-edn (get arg :voiceActivity))))
    (when (some? (get arg :voiceActivityDetectionSignal))
      (.voiceActivityDetectionSignal builder
                                     (VoiceActivityDetectionSignal/from-edn
                                       (get arg
                                            :voiceActivityDetectionSignal))))
    (.build builder)))

(defn to-edn
  [^LiveServerMessage arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.goAway arg)) (assoc :goAway
                                             (when (.isPresent (.goAway arg))
                                               (LiveServerGoAway/to-edn
                                                 (.get (.goAway arg)))))
                (.isPresent (.serverContent arg))
                  (assoc :serverContent
                    (when (.isPresent (.serverContent arg))
                      (LiveServerContent/to-edn (.get (.serverContent arg)))))
                (.isPresent (.sessionResumptionUpdate arg))
                  (assoc :sessionResumptionUpdate
                    (when (.isPresent (.sessionResumptionUpdate arg))
                      (LiveServerSessionResumptionUpdate/to-edn
                        (.get (.sessionResumptionUpdate arg)))))
                (.isPresent (.toolCall arg))
                  (assoc :toolCall
                    (when (.isPresent (.toolCall arg))
                      (LiveServerToolCall/to-edn (.get (.toolCall arg)))))
                (.isPresent (.toolCallCancellation arg))
                  (assoc :toolCallCancellation
                    (when (.isPresent (.toolCallCancellation arg))
                      (LiveServerToolCallCancellation/to-edn
                        (.get (.toolCallCancellation arg)))))
                (.isPresent (.setupComplete arg))
                  (assoc :upComplete
                    (when (.isPresent (.setupComplete arg))
                      (LiveServerSetupComplete/to-edn (.get (.setupComplete
                                                              arg)))))
                (.isPresent (.usageMetadata arg))
                  (assoc :usageMetadata
                    (when (.isPresent (.usageMetadata arg))
                      (UsageMetadata/to-edn (.get (.usageMetadata arg)))))
                (.isPresent (.voiceActivity arg))
                  (assoc :voiceActivity
                    (when (.isPresent (.voiceActivity arg))
                      (VoiceActivity/to-edn (.get (.voiceActivity arg)))))
                (.isPresent (.voiceActivityDetectionSignal arg))
                  (assoc :voiceActivityDetectionSignal
                    (when (.isPresent (.voiceActivityDetectionSignal arg))
                      (VoiceActivityDetectionSignal/to-edn
                        (.get (.voiceActivityDetectionSignal arg))))))]
      (global/strict! :gcp.genai.types/LiveServerMessage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response message for API call.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveServerMessage}
   [:goAway
    {:optional true,
     :getter-doc "Server will disconnect soon.",
     :setter-doc
       "Setter for goAway.\n\n<p>goAway: Server will disconnect soon."}
    :gcp.genai.types/LiveServerGoAway]
   [:serverContent
    {:optional true,
     :getter-doc
       "Content generated by the model in response to client messages.",
     :setter-doc
       "Setter for serverContent.\n\n<p>serverContent: Content generated by the model in response to client messages."}
    :gcp.genai.types/LiveServerContent]
   [:sessionResumptionUpdate
    {:optional true,
     :getter-doc "Update of the session resumption state.",
     :setter-doc
       "Setter for sessionResumptionUpdate.\n\n<p>sessionResumptionUpdate: Update of the session resumption state."}
    :gcp.genai.types/LiveServerSessionResumptionUpdate]
   [:toolCall
    {:optional true,
     :getter-doc
       "Request for the client to execute the `function_calls` and return the responses with the\nmatching `id`s.",
     :setter-doc
       "Setter for toolCall.\n\n<p>toolCall: Request for the client to execute the `function_calls` and return the responses\nwith the matching `id`s."}
    :gcp.genai.types/LiveServerToolCall]
   [:toolCallCancellation
    {:optional true,
     :getter-doc
       "Notification for the client that a previously issued `ToolCallMessage` with the specified `id`s\nshould have been not executed and should be cancelled.",
     :setter-doc
       "Setter for toolCallCancellation.\n\n<p>toolCallCancellation: Notification for the client that a previously issued\n`ToolCallMessage` with the specified `id`s should have been not executed and should be\ncancelled."}
    :gcp.genai.types/LiveServerToolCallCancellation]
   [:upComplete
    {:optional true,
     :getter-doc
       "Sent in response to a `LiveClientSetup` message from the client.",
     :setter-doc
       "Setter for setupComplete.\n\n<p>setupComplete: Sent in response to a `LiveClientSetup` message from the client."}
    :gcp.genai.types/LiveServerSetupComplete]
   [:usageMetadata
    {:optional true,
     :getter-doc "Usage metadata about model response(s).",
     :setter-doc
       "Setter for usageMetadata.\n\n<p>usageMetadata: Usage metadata about model response(s)."}
    :gcp.genai.types/UsageMetadata]
   [:voiceActivity
    {:optional true,
     :getter-doc "Voice activity signal.",
     :setter-doc
       "Setter for voiceActivity.\n\n<p>voiceActivity: Voice activity signal."}
    :gcp.genai.types/VoiceActivity]
   [:voiceActivityDetectionSignal
    {:optional true,
     :getter-doc "Voice activity detection signal. Allowlisted only.",
     :setter-doc
       "Setter for voiceActivityDetectionSignal.\n\n<p>voiceActivityDetectionSignal: Voice activity detection signal. Allowlisted only."}
    :gcp.genai.types/VoiceActivityDetectionSignal]])

(global/include-registry! "gcp.genai.types.LiveServerMessage"
                          {:gcp.genai.types/LiveServerMessage schema})