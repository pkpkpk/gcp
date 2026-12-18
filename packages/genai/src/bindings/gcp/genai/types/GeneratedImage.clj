;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GeneratedImage
  {:doc "An output image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GeneratedImage"
   :gcp.dev/certification
     {:base-seed 1797534401790
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534401790 :standard 1797534401791 :stress 1797534401792}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:42.742103445Z"}}
  (:require [gcp.genai.types.Image :as Image]
            [gcp.genai.types.SafetyAttributes :as SafetyAttributes]
            [gcp.global :as global])
  (:import [com.google.genai.types GeneratedImage GeneratedImage$Builder]))

(declare from-edn to-edn)

(defn ^GeneratedImage from-edn
  [arg]
  (global/strict! :gcp.genai.types/GeneratedImage arg :from-edn)
  (let [builder (GeneratedImage/builder)]
    (when (some? (get arg :enhancedPrompt))
      (.enhancedPrompt builder (get arg :enhancedPrompt)))
    (when (some? (get arg :image))
      (.image builder (Image/from-edn (get arg :image))))
    (when (some? (get arg :raiFilteredReason))
      (.raiFilteredReason builder (get arg :raiFilteredReason)))
    (when (some? (get arg :safetyAttributes))
      (.safetyAttributes builder
                         (SafetyAttributes/from-edn (get arg
                                                         :safetyAttributes))))
    (.build builder)))

(defn to-edn
  [^GeneratedImage arg]
  {:post [(global/strict! :gcp.genai.types/GeneratedImage % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.enhancedPrompt arg)) (assoc :enhancedPrompt
                                           (when (.isPresent (.enhancedPrompt
                                                               arg))
                                             (.get (.enhancedPrompt arg))))
      (.isPresent (.image arg)) (assoc :image
                                  (when (.isPresent (.image arg))
                                    (Image/to-edn (.get (.image arg)))))
      (.isPresent (.raiFilteredReason arg))
        (assoc :raiFilteredReason
          (when (.isPresent (.raiFilteredReason arg))
            (.get (.raiFilteredReason arg))))
      (.isPresent (.safetyAttributes arg))
        (assoc :safetyAttributes
          (when (.isPresent (.safetyAttributes arg))
            (SafetyAttributes/to-edn (.get (.safetyAttributes arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "An output image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GeneratedImage}
   [:enhancedPrompt
    {:optional true,
     :getter-doc
       "The rewritten prompt used for the image generation if the prompt enhancer is enabled.",
     :setter-doc
       "Setter for enhancedPrompt.\n\n<p>enhancedPrompt: The rewritten prompt used for the image generation if the prompt enhancer\nis enabled."}
    [:string {:min 1, :gen/max 1}]]
   [:image
    {:optional true,
     :getter-doc "The output image data.",
     :setter-doc "Setter for image.\n\n<p>image: The output image data."}
    :gcp.genai.types/Image]
   [:raiFilteredReason
    {:optional true,
     :getter-doc
       "Responsible AI filter reason if the image is filtered out of the response.",
     :setter-doc
       "Setter for raiFilteredReason.\n\n<p>raiFilteredReason: Responsible AI filter reason if the image is filtered out of the\nresponse."}
    [:string {:min 1, :gen/max 1}]]
   [:safetyAttributes
    {:optional true,
     :getter-doc
       "Safety attributes of the image. Lists of RAI categories and their scores of each content.",
     :setter-doc
       "Setter for safetyAttributes.\n\n<p>safetyAttributes: Safety attributes of the image. Lists of RAI categories and their scores\nof each content."}
    :gcp.genai.types/SafetyAttributes]])

(global/include-registry! "gcp.genai.types.GeneratedImage"
                          {:gcp.genai.types/GeneratedImage schema})