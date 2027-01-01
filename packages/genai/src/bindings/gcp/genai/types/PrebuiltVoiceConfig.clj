;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PrebuiltVoiceConfig
  {:doc "Configuration for a prebuilt voice."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.PrebuiltVoiceConfig"
   :gcp.dev/certification
     {:base-seed 1798637225927
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225927 :standard 1798637225928 :stress 1798637225929}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.930458024Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.voiceName arg)) (assoc :voiceName
                                                (when (.isPresent (.voiceName
                                                                    arg))
                                                  (.get (.voiceName arg)))))]
      (global/strict! :gcp.genai.types/PrebuiltVoiceConfig res :to-edn)
      res)))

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