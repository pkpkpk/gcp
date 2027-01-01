;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GeneratedImage
  {:doc "An output image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GeneratedImage"
   :gcp.dev/certification
     {:base-seed 1798637225249
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225249 :standard 1798637225250 :stress 1798637225251}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.279429487Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.enhancedPrompt arg))
                (assoc :enhancedPrompt
                  (when (.isPresent (.enhancedPrompt arg))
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
                    (SafetyAttributes/to-edn (.get (.safetyAttributes arg))))))]
      (global/strict! :gcp.genai.types/GeneratedImage res :to-edn)
      res)))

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