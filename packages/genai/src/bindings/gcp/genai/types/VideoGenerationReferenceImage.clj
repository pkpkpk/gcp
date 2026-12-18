;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationReferenceImage
  {:doc "A reference image for video generation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationReferenceImage"
   :gcp.dev/certification
     {:base-seed 1797600138758
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600138758 :standard 1797600138759 :stress 1797600138760}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:19.743640135Z"}}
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
  {:post [(global/strict! :gcp.genai.types/VideoGenerationReferenceImage
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.image arg)) (assoc :image
                                  (when (.isPresent (.image arg))
                                    (Image/to-edn (.get (.image arg)))))
      (.isPresent (.referenceType arg)) (assoc :referenceType
                                          (when (.isPresent (.referenceType
                                                              arg))
                                            (VideoGenerationReferenceType/to-edn
                                              (.get (.referenceType arg))))))))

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