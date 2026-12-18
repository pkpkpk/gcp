;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CancelTuningJobConfig
  {:doc "Optional parameters for tunings.cancel method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CancelTuningJobConfig"
   :gcp.dev/certification
     {:base-seed 1797534686742
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534686742 :standard 1797534686743 :stress 1797534686744}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:27.683905274Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types CancelTuningJobConfig
            CancelTuningJobConfig$Builder]))

(declare from-edn to-edn)

(defn ^CancelTuningJobConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/CancelTuningJobConfig arg :from-edn)
  (let [builder (CancelTuningJobConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^CancelTuningJobConfig arg]
  {:post [(global/strict! :gcp.genai.types/CancelTuningJobConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for tunings.cancel method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CancelTuningJobConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.CancelTuningJobConfig"
                          {:gcp.genai.types/CancelTuningJobConfig schema})