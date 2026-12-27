;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceConsentSignature
  {:doc "The signature of the voice consent check."
   :file-git-sha "abcf4bb55883c6a7cb26c488c6a737c22aa40a71"
   :fqcn "com.google.genai.types.VoiceConsentSignature"
   :gcp.dev/certification
     {:base-seed 1798405728765
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405728765 :standard 1798405728766 :stress 1798405728767}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:51.043558725Z"}}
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