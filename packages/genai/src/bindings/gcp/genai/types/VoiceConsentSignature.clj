;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceConsentSignature
  {:doc "The signature of the voice consent check."
   :file-git-sha "abcf4bb55883c6a7cb26c488c6a737c22aa40a71"
   :fqcn "com.google.genai.types.VoiceConsentSignature"
   :gcp.dev/certification
     {:base-seed 1798637225951
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225951 :standard 1798637225952 :stress 1798637225953}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.954780567Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.signature arg)) (assoc :signature
                                                (when (.isPresent (.signature
                                                                    arg))
                                                  (.get (.signature arg)))))]
      (global/strict! :gcp.genai.types/VoiceConsentSignature res :to-edn)
      res)))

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