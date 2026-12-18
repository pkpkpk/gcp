;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerSetupComplete
  {:doc
     "Sent in response to a `LiveGenerateContentSetup` message from the client."
   :file-git-sha "abcf4bb55883c6a7cb26c488c6a737c22aa40a71"
   :fqcn "com.google.genai.types.LiveServerSetupComplete"
   :gcp.dev/certification
     {:base-seed 1797534643802
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534643802 :standard 1797534643803 :stress 1797534643804}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:44.757223812Z"}}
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
  {:post [(global/strict! :gcp.genai.types/LiveServerSetupComplete % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.sessionId arg)) (assoc :sessionId
                                      (when (.isPresent (.sessionId arg))
                                        (.get (.sessionId arg))))
      (.isPresent (.voiceConsentSignature arg))
        (assoc :voiceConsentSignature
          (when (.isPresent (.voiceConsentSignature arg))
            (VoiceConsentSignature/to-edn (.get (.voiceConsentSignature
                                                  arg))))))))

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