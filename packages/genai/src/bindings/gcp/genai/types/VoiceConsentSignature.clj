;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceConsentSignature
  {:doc "The signature of the voice consent check."
   :file-git-sha "abcf4bb55883c6a7cb26c488c6a737c22aa40a71"
   :fqcn "com.google.genai.types.VoiceConsentSignature"
   :gcp.dev/certification
     {:base-seed 1797534441087
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534441087 :standard 1797534441088 :stress 1797534441089}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:21.968046234Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VoiceConsentSignature
            VoiceConsentSignature$Builder]))

(declare from-edn to-edn)

(defn ^VoiceConsentSignature from-edn
  [arg]
  (global/strict! :gcp.genai.types/VoiceConsentSignature arg :from-edn)
  (let [builder (VoiceConsentSignature/builder)]
    (when (some? (get arg :signature))
      (.signature builder (get arg :signature)))
    (.build builder)))

(defn to-edn
  [^VoiceConsentSignature arg]
  {:post [(global/strict! :gcp.genai.types/VoiceConsentSignature % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.signature arg)) (assoc :signature
                                      (when (.isPresent (.signature arg))
                                        (.get (.signature arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "The signature of the voice consent check.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VoiceConsentSignature}
   [:signature
    {:optional true,
     :getter-doc "The signature string.",
     :setter-doc "Setter for signature.\n\n<p>signature: The signature string."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.VoiceConsentSignature"
                          {:gcp.genai.types/VoiceConsentSignature schema})