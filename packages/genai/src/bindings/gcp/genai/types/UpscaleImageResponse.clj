;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UpscaleImageResponse
  {:doc ""
   :file-git-sha "55a92c6e817e7b63911fca009580922a0888d4de"
   :fqcn "com.google.genai.types.UpscaleImageResponse"
   :gcp.dev/certification
     {:base-seed 1798637246524
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637246524 :standard 1798637246525 :stress 1798637246526}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:26.560086034Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.generatedImages arg))
                  (assoc :generatedImages
                    (when (.isPresent (.generatedImages arg))
                      (mapv GeneratedImage/to-edn
                        (.get (.generatedImages arg)))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))]
      (global/strict! :gcp.genai.types/UpscaleImageResponse res :to-edn)
      res)))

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