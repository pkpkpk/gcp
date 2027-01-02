;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ProactivityConfig
  {:doc "Config for proactivity features."
   :file-git-sha "fee1478f73231f80a99ed0ad3a44fd144382f9dd"
   :fqcn "com.google.genai.types.ProactivityConfig"
   :gcp.dev/certification
     {:base-seed 1798842860516
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842860516 :standard 1798842860517 :stress 1798842860518}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:20.519910259Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.proactiveAudio arg))
                  (assoc :proactiveAudio
                    (when (.isPresent (.proactiveAudio arg))
                      (.get (.proactiveAudio arg))))
                (.isPresent (.proactiveVideo arg))
                  (assoc :proactiveVideo
                    (when (.isPresent (.proactiveVideo arg))
                      (.get (.proactiveVideo arg)))))]
      (global/strict! :gcp.genai.types/ProactivityConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for proactivity features.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ProactivityConfig}
   [:proactiveAudio
    {:optional true,
     :doc
       "Setter for proactiveAudio.\n\nproactiveAudio: If enabled, the model can reject responding to the last prompt. For\nexample, this allows the model to ignore out of context speech or to stay silent if the user\ndid not make a request, yet."}
    :boolean]
   [:proactiveVideo
    {:optional true,
     :doc
       "Setter for proactiveVideo.\n\nproactiveVideo: If enabled, the system might trigger a generation on each received image.\nThis requires that `proactive_audio` is enabled. The rate of generation depends on the rate\nof incoming images and can cause a significant increase in cost."}
    :boolean]])

(global/include-registry! "gcp.genai.types.ProactivityConfig"
                          {:gcp.genai.types/ProactivityConfig schema})