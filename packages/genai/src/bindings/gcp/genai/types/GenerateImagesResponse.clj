;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateImagesResponse
  {:doc "The output images response."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateImagesResponse"
   :gcp.dev/certification
     {:base-seed 1797534632598
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534632598 :standard 1797534632599 :stress 1797534632600}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:33.681728787Z"}}
  (:require [gcp.genai.types.GeneratedImage :as GeneratedImage]
            [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.genai.types.Image :as Image]
            [gcp.genai.types.SafetyAttributes :as SafetyAttributes]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateImagesResponse
            GenerateImagesResponse$Builder]))

(declare from-edn to-edn)

(defn ^GenerateImagesResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateImagesResponse arg :from-edn)
  (let [builder (GenerateImagesResponse/builder)]
    (when (seq (get arg :generatedImages))
      (.generatedImages builder
                        (mapv GeneratedImage/from-edn
                          (get arg :generatedImages))))
    (when (some? (get arg :positivePromptSafetyAttributes))
      (.positivePromptSafetyAttributes
        builder
        (SafetyAttributes/from-edn (get arg :positivePromptSafetyAttributes))))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^GenerateImagesResponse arg]
  {:post [(global/strict! :gcp.genai.types/GenerateImagesResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.generatedImages arg))
        (assoc :generatedImages
          (when (.isPresent (.generatedImages arg))
            (mapv GeneratedImage/to-edn (.get (.generatedImages arg)))))
      (seq (.images arg)) (assoc :images (mapv Image/to-edn (.images arg)))
      (.isPresent (.positivePromptSafetyAttributes arg))
        (assoc :positivePromptSafetyAttributes
          (when (.isPresent (.positivePromptSafetyAttributes arg))
            (SafetyAttributes/to-edn (.get (.positivePromptSafetyAttributes
                                             arg)))))
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "The output images response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateImagesResponse}
   [:generatedImages
    {:optional true,
     :getter-doc "List of generated images.",
     :setter-doc
       "Setter for generatedImages.\n\n<p>generatedImages: List of generated images."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/GeneratedImage]]
   [:images
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the list of images from the response.\n\n<p>Returns null if there are no generated images in the response."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Image]]
   [:positivePromptSafetyAttributes
    {:optional true,
     :getter-doc
       "Safety attributes of the positive prompt. Only populated if ``include_safety_attributes`` is\nset to True.",
     :setter-doc
       "Setter for positivePromptSafetyAttributes.\n\n<p>positivePromptSafetyAttributes: Safety attributes of the positive prompt. Only populated\nif ``include_safety_attributes`` is set to True."}
    :gcp.genai.types/SafetyAttributes]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.GenerateImagesResponse"
                          {:gcp.genai.types/GenerateImagesResponse schema})