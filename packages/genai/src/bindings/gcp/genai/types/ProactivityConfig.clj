;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ProactivityConfig
  {:doc "Config for proactivity features."
   :file-git-sha "fee1478f73231f80a99ed0ad3a44fd144382f9dd"
   :fqcn "com.google.genai.types.ProactivityConfig"
   :gcp.dev/certification
     {:base-seed 1798406243180
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406243180 :standard 1798406243181 :stress 1798406243182}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:17:25.712671172Z"}}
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