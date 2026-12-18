;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PrebuiltVoiceConfig
  {:doc "Configuration for a prebuilt voice."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.PrebuiltVoiceConfig"
   :gcp.dev/certification
     {:base-seed 1797534439620
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534439620 :standard 1797534439621 :stress 1797534439622}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:20.518742354Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types PrebuiltVoiceConfig
            PrebuiltVoiceConfig$Builder]))

(declare from-edn to-edn)

(defn ^PrebuiltVoiceConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/PrebuiltVoiceConfig arg :from-edn)
  (let [builder (PrebuiltVoiceConfig/builder)]
    (when (some? (get arg :voiceName))
      (.voiceName builder (get arg :voiceName)))
    (.build builder)))

(defn to-edn
  [^PrebuiltVoiceConfig arg]
  {:post [(global/strict! :gcp.genai.types/PrebuiltVoiceConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.voiceName arg)) (assoc :voiceName
                                      (when (.isPresent (.voiceName arg))
                                        (.get (.voiceName arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for a prebuilt voice.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/PrebuiltVoiceConfig}
   [:voiceName
    {:optional true,
     :getter-doc "The name of the prebuilt voice to use.",
     :setter-doc
       "Setter for voiceName.\n\n<p>voiceName: The name of the prebuilt voice to use."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.PrebuiltVoiceConfig"
                          {:gcp.genai.types/PrebuiltVoiceConfig schema})