;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CancelTuningJobResponse
  {:doc "Empty response for tunings.cancel method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CancelTuningJobResponse"
   :gcp.dev/certification
     {:base-seed 1797598473793
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598473793 :standard 1797598473794 :stress 1797598473795}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:34.669444759Z"}}
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types CancelTuningJobResponse
            CancelTuningJobResponse$Builder]))

(declare from-edn to-edn)

(defn ^CancelTuningJobResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/CancelTuningJobResponse arg :from-edn)
  (let [builder (CancelTuningJobResponse/builder)]
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^CancelTuningJobResponse arg]
  {:post [(global/strict! :gcp.genai.types/CancelTuningJobResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Empty response for tunings.cancel method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CancelTuningJobResponse}
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.CancelTuningJobResponse"
                          {:gcp.genai.types/CancelTuningJobResponse schema})