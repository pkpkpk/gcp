;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ProactivityConfig
  {:doc "Config for proactivity features."
   :file-git-sha "fee1478f73231f80a99ed0ad3a44fd144382f9dd"
   :fqcn "com.google.genai.types.ProactivityConfig"
   :gcp.dev/certification
     {:base-seed 1797534614908
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534614908 :standard 1797534614909 :stress 1797534614910}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:15.896231146Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ProactivityConfig
            ProactivityConfig$Builder]))

(declare from-edn to-edn)

(defn ^ProactivityConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ProactivityConfig arg :from-edn)
  (let [builder (ProactivityConfig/builder)]
    (when (some? (get arg :proactiveAudio))
      (.proactiveAudio builder (get arg :proactiveAudio)))
    (when (some? (get arg :proactiveVideo))
      (.proactiveVideo builder (get arg :proactiveVideo)))
    (.build builder)))

(defn to-edn
  [^ProactivityConfig arg]
  {:post [(global/strict! :gcp.genai.types/ProactivityConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.proactiveAudio arg)) (assoc :proactiveAudio
                                           (when (.isPresent (.proactiveAudio
                                                               arg))
                                             (.get (.proactiveAudio arg))))
      (.isPresent (.proactiveVideo arg)) (assoc :proactiveVideo
                                           (when (.isPresent (.proactiveVideo
                                                               arg))
                                             (.get (.proactiveVideo arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for proactivity features.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ProactivityConfig}
   [:proactiveAudio
    {:optional true,
     :getter-doc
       "If enabled, the model can reject responding to the last prompt. For example, this allows the\nmodel to ignore out of context speech or to stay silent if the user did not make a request,\nyet.",
     :setter-doc
       "Setter for proactiveAudio.\n\n<p>proactiveAudio: If enabled, the model can reject responding to the last prompt. For\nexample, this allows the model to ignore out of context speech or to stay silent if the user\ndid not make a request, yet."}
    :boolean]
   [:proactiveVideo
    {:optional true,
     :getter-doc
       "If enabled, the system might trigger a generation on each received image. This requires that\n`proactive_audio` is enabled. The rate of generation depends on the rate of incoming images and\ncan cause a significant increase in cost.",
     :setter-doc
       "Setter for proactiveVideo.\n\n<p>proactiveVideo: If enabled, the system might trigger a generation on each received image.\nThis requires that `proactive_audio` is enabled. The rate of generation depends on the rate\nof incoming images and can cause a significant increase in cost."}
    :boolean]])

(global/include-registry! "gcp.genai.types.ProactivityConfig"
                          {:gcp.genai.types/ProactivityConfig schema})