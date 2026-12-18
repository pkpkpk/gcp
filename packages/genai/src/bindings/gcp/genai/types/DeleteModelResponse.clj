;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteModelResponse
  {:doc ""
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.DeleteModelResponse"
   :gcp.dev/certification
     {:base-seed 1797600196420
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600196420 :standard 1797600196421 :stress 1797600196422}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:23:17.367611639Z"}}
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteModelResponse
            DeleteModelResponse$Builder]))

(declare from-edn to-edn)

(defn ^DeleteModelResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteModelResponse arg :from-edn)
  (let [builder (DeleteModelResponse/builder)]
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^DeleteModelResponse arg]
  {:post [(global/strict! :gcp.genai.types/DeleteModelResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteModelResponse}
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.DeleteModelResponse"
                          {:gcp.genai.types/DeleteModelResponse schema})