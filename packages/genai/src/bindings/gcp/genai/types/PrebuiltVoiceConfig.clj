;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PrebuiltVoiceConfig
  {:doc "Configuration for a prebuilt voice."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.PrebuiltVoiceConfig"
   :gcp.dev/certification
     {:base-seed 1798405725397
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405725397 :standard 1798405725398 :stress 1798405725399}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:47.743880579Z"}}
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