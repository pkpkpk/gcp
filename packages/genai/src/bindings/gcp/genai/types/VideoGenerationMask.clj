;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationMask
  {:doc "A mask for video generation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationMask"
   :gcp.dev/certification
     {:base-seed 1798637242987
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637242987 :standard 1798637242988 :stress 1798637242989}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:23.006993735Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.Image :as Image]
            [gcp.genai.types.VideoGenerationMaskMode :as
             VideoGenerationMaskMode]
            [gcp.global :as global])
  (:import [com.google.genai.types VideoGenerationMask
            VideoGenerationMask$Builder]))

(declare from-edn to-edn)

(defn ^VideoGenerationMask from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoGenerationMask arg :from-edn)
  (let [builder (VideoGenerationMask/builder)]
    (when (some? (get arg :image))
      (.image builder (Image/from-edn (get arg :image))))
    (when (some? (get arg :maskMode))
      (.maskMode builder
                 (VideoGenerationMaskMode/from-edn (get arg :maskMode))))
    (.build builder)))

(defn to-edn
  [^VideoGenerationMask arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.image arg)) (assoc :image
                                          (when (.isPresent (.image arg))
                                            (Image/to-edn (.get (.image arg)))))
              (.isPresent (.maskMode arg)) (assoc :maskMode
                                             (when (.isPresent (.maskMode arg))
                                               (VideoGenerationMaskMode/to-edn
                                                 (.get (.maskMode arg))))))]
      (global/strict! :gcp.genai.types/VideoGenerationMask res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A mask for video generation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VideoGenerationMask}
   [:image
    {:optional true,
     :getter-doc "The image mask to use for generating videos.",
     :setter-doc
       "Setter for image.\n\n<p>image: The image mask to use for generating videos."}
    :gcp.genai.types/Image]
   [:maskMode
    {:optional true,
     :getter-doc
       "Describes how the mask will be used. Inpainting masks must match the aspect ratio of the input\nvideo. Outpainting masks can be either 9:16 or 16:9.",
     :setter-doc
       "Setter for maskMode.\n\n<p>maskMode: Describes how the mask will be used. Inpainting masks must match the aspect\nratio of the input video. Outpainting masks can be either 9:16 or 16:9."}
    :gcp.genai.types/VideoGenerationMaskMode]])

(global/include-registry! "gcp.genai.types.VideoGenerationMask"
                          {:gcp.genai.types/VideoGenerationMask schema})