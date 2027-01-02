;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GeneratedImage
  {:doc "An output image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GeneratedImage"
   :gcp.dev/certification
     {:base-seed 1798842844431
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842844431 :standard 1798842844432 :stress 1798842844433}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:04.461400949Z"}}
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
     :doc
       "Setter for enhancedPrompt.\n\nenhancedPrompt: The rewritten prompt used for the image generation if the prompt enhancer\nis enabled."}
    [:string {:min 1, :gen/max 1}]]
   [:image
    {:optional true, :doc "Setter for image.\n\nimage: The output image data."}
    :gcp.genai.types/Image]
   [:raiFilteredReason
    {:optional true,
     :doc
       "Setter for raiFilteredReason.\n\nraiFilteredReason: Responsible AI filter reason if the image is filtered out of the\nresponse."}
    [:string {:min 1, :gen/max 1}]]
   [:safetyAttributes
    {:optional true,
     :doc
       "Setter for safetyAttributes.\n\nsafetyAttributes: Safety attributes of the image. Lists of RAI categories and their scores\nof each content."}
    :gcp.genai.types/SafetyAttributes]])

(global/include-registry! "gcp.genai.types.GeneratedImage"
                          {:gcp.genai.types/GeneratedImage schema})