;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SegmentImageSource
  {:doc "A set of source input(s) for image segmentation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SegmentImageSource"
   :gcp.dev/certification
     {:base-seed 1798637245678
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637245678 :standard 1798637245679 :stress 1798637245680}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:25.710045937Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.Image :as Image]
            [gcp.genai.types.ScribbleImage :as ScribbleImage]
            [gcp.global :as global])
  (:import [com.google.genai.types SegmentImageSource
            SegmentImageSource$Builder]))

(declare from-edn to-edn)

(defn ^SegmentImageSource from-edn
  [arg]
  (global/strict! :gcp.genai.types/SegmentImageSource arg :from-edn)
  (let [builder (SegmentImageSource/builder)]
    (when (some? (get arg :image))
      (.image builder (Image/from-edn (get arg :image))))
    (when (some? (get arg :prompt)) (.prompt builder (get arg :prompt)))
    (when (some? (get arg :scribbleImage))
      (.scribbleImage builder
                      (ScribbleImage/from-edn (get arg :scribbleImage))))
    (.build builder)))

(defn to-edn
  [^SegmentImageSource arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.image arg)) (assoc :image
                                            (when (.isPresent (.image arg))
                                              (Image/to-edn (.get (.image
                                                                    arg)))))
                (.isPresent (.prompt arg)) (assoc :prompt
                                             (when (.isPresent (.prompt arg))
                                               (.get (.prompt arg))))
                (.isPresent (.scribbleImage arg))
                  (assoc :scribbleImage
                    (when (.isPresent (.scribbleImage arg))
                      (ScribbleImage/to-edn (.get (.scribbleImage arg))))))]
      (global/strict! :gcp.genai.types/SegmentImageSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A set of source input(s) for image segmentation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SegmentImageSource}
   [:image
    {:optional true,
     :getter-doc "The image to be segmented.",
     :setter-doc "Setter for image.\n\n<p>image: The image to be segmented."}
    :gcp.genai.types/Image]
   [:prompt
    {:optional true,
     :getter-doc
       "A text prompt for guiding the model during image segmentation. Required for prompt mode and\nsemantic mode, disallowed for other modes.",
     :setter-doc
       "Setter for prompt.\n\n<p>prompt: A text prompt for guiding the model during image segmentation. Required for prompt\nmode and semantic mode, disallowed for other modes."}
    [:string {:min 1, :gen/max 1}]]
   [:scribbleImage
    {:optional true,
     :getter-doc
       "The brush scribble to guide segmentation. Required for the interactive mode, disallowed for\nother modes.",
     :setter-doc
       "Setter for scribbleImage.\n\n<p>scribbleImage: The brush scribble to guide segmentation. Required for the interactive\nmode, disallowed for other modes."}
    :gcp.genai.types/ScribbleImage]])

(global/include-registry! "gcp.genai.types.SegmentImageSource"
                          {:gcp.genai.types/SegmentImageSource schema})