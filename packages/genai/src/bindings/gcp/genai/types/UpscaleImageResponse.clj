;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UpscaleImageResponse
  {:doc ""
   :file-git-sha "55a92c6e817e7b63911fca009580922a0888d4de"
   :fqcn "com.google.genai.types.UpscaleImageResponse"
   :gcp.dev/certification
     {:base-seed 1797600291018
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600291018 :standard 1797600291019 :stress 1797600291020}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:52.064828428Z"}}
  (:require [gcp.genai.types.GeneratedImage :as GeneratedImage]
            [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types UpscaleImageResponse
            UpscaleImageResponse$Builder]))

(declare from-edn to-edn)

(defn ^UpscaleImageResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/UpscaleImageResponse arg :from-edn)
  (let [builder (UpscaleImageResponse/builder)]
    (when (seq (get arg :generatedImages))
      (.generatedImages builder
                        (mapv GeneratedImage/from-edn
                          (get arg :generatedImages))))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^UpscaleImageResponse arg]
  {:post [(global/strict! :gcp.genai.types/UpscaleImageResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.generatedImages arg))
        (assoc :generatedImages
          (when (.isPresent (.generatedImages arg))
            (mapv GeneratedImage/to-edn (.get (.generatedImages arg)))))
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UpscaleImageResponse}
   [:generatedImages
    {:optional true,
     :getter-doc "Generated images.",
     :setter-doc
       "Setter for generatedImages.\n\n<p>generatedImages: Generated images."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/GeneratedImage]]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.UpscaleImageResponse"
                          {:gcp.genai.types/UpscaleImageResponse schema})