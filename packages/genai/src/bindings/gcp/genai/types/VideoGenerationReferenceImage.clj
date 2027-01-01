;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationReferenceImage
  {:doc "A reference image for video generation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationReferenceImage"
   :gcp.dev/certification
     {:base-seed 1798637240639
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637240639 :standard 1798637240640 :stress 1798637240641}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:20.657610219Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.Image :as Image]
            [gcp.genai.types.VideoGenerationReferenceType :as
             VideoGenerationReferenceType]
            [gcp.global :as global])
  (:import [com.google.genai.types VideoGenerationReferenceImage
            VideoGenerationReferenceImage$Builder]))

(declare from-edn to-edn)

(defn ^VideoGenerationReferenceImage from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoGenerationReferenceImage arg :from-edn)
  (let [builder (VideoGenerationReferenceImage/builder)]
    (when (some? (get arg :image))
      (.image builder (Image/from-edn (get arg :image))))
    (when (some? (get arg :referenceType))
      (.referenceType builder
                      (VideoGenerationReferenceType/from-edn
                        (get arg :referenceType))))
    (.build builder)))

(defn to-edn
  [^VideoGenerationReferenceImage arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.image arg)) (assoc :image
                                            (when (.isPresent (.image arg))
                                              (Image/to-edn (.get (.image
                                                                    arg)))))
                (.isPresent (.referenceType arg))
                  (assoc :referenceType
                    (when (.isPresent (.referenceType arg))
                      (VideoGenerationReferenceType/to-edn (.get (.referenceType
                                                                   arg))))))]
      (global/strict! :gcp.genai.types/VideoGenerationReferenceImage
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A reference image for video generation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VideoGenerationReferenceImage}
   [:image
    {:optional true,
     :getter-doc "The reference image.",
     :setter-doc "Setter for image.\n\n<p>image: The reference image."}
    :gcp.genai.types/Image]
   [:referenceType
    {:optional true,
     :getter-doc
       "The type of the reference image, which defines how the reference image will be used to generate\nthe video.",
     :setter-doc
       "Setter for referenceType.\n\n<p>referenceType: The type of the reference image, which defines how the reference image will\nbe used to generate the video."}
    :gcp.genai.types/VideoGenerationReferenceType]])

(global/include-registry! "gcp.genai.types.VideoGenerationReferenceImage"
                          {:gcp.genai.types/VideoGenerationReferenceImage
                             schema})