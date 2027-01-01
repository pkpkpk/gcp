;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerSetupComplete
  {:doc
     "Sent in response to a `LiveGenerateContentSetup` message from the client."
   :file-git-sha "abcf4bb55883c6a7cb26c488c6a737c22aa40a71"
   :fqcn "com.google.genai.types.LiveServerSetupComplete"
   :gcp.dev/certification
     {:base-seed 1798637240737
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637240737 :standard 1798637240738 :stress 1798637240739}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:20.741457890Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.VoiceConsentSignature :as VoiceConsentSignature]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveServerSetupComplete
            LiveServerSetupComplete$Builder]))

(declare from-edn to-edn)

(defn ^LiveServerSetupComplete from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveServerSetupComplete arg :from-edn)
  (let [builder (LiveServerSetupComplete/builder)]
    (when (some? (get arg :sessionId))
      (.sessionId builder (get arg :sessionId)))
    (when (some? (get arg :voiceConsentSignature))
      (.voiceConsentSignature builder
                              (VoiceConsentSignature/from-edn
                                (get arg :voiceConsentSignature))))
    (.build builder)))

(defn to-edn
  [^LiveServerSetupComplete arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.sessionId arg)) (assoc :sessionId
                                                (when (.isPresent (.sessionId
                                                                    arg))
                                                  (.get (.sessionId arg))))
                (.isPresent (.voiceConsentSignature arg))
                  (assoc :voiceConsentSignature
                    (when (.isPresent (.voiceConsentSignature arg))
                      (VoiceConsentSignature/to-edn
                        (.get (.voiceConsentSignature arg))))))]
      (global/strict! :gcp.genai.types/LiveServerSetupComplete res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Sent in response to a `LiveGenerateContentSetup` message from the client.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveServerSetupComplete}
   [:sessionId
    {:optional true,
     :getter-doc "The session id of the live session.",
     :setter-doc
       "Setter for sessionId.\n\n<p>sessionId: The session id of the live session."}
    [:string {:min 1, :gen/max 1}]]
   [:voiceConsentSignature
    {:optional true,
     :getter-doc
       "Signature of the verified consent audio. This is populated when the request has a\nReplicatedVoiceConfig with consent_audio set, if the consent verification was successful. This\nmay be used in a subsequent request instead of the consent_audio to verify the same consent.",
     :setter-doc
       "Setter for voiceConsentSignature.\n\n<p>voiceConsentSignature: Signature of the verified consent audio. This is populated when the\nrequest has a ReplicatedVoiceConfig with consent_audio set, if the consent verification was\nsuccessful. This may be used in a subsequent request instead of the consent_audio to verify\nthe same consent."}
    :gcp.genai.types/VoiceConsentSignature]])

(global/include-registry! "gcp.genai.types.LiveServerSetupComplete"
                          {:gcp.genai.types/LiveServerSetupComplete schema})