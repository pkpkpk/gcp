;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ScribbleImage
  {:doc "An image mask representing a brush scribble."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ScribbleImage"
   :gcp.dev/certification
     {:base-seed 1798406428145
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406428145 :standard 1798406428146 :stress 1798406428147}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:20:31.031485685Z"}}
  (:require [gcp.genai.types.Image :as Image]
            [gcp.global :as global])
  (:import [com.google.genai.types ScribbleImage ScribbleImage$Builder]))

(declare from-edn to-edn)

(defn ^ScribbleImage from-edn
  [arg]
  (global/strict! :gcp.genai.types/ScribbleImage arg :from-edn)
  (let [builder (ScribbleImage/builder)]
    (when (some? (get arg :image))
      (.image builder (Image/from-edn (get arg :image))))
    (.build builder)))

(defn to-edn
  [^ScribbleImage arg]
  {:post [(global/strict! :gcp.genai.types/ScribbleImage % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.image arg)) (assoc :image
                                  (when (.isPresent (.image arg))
                                    (Image/to-edn (.get (.image arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "An image mask representing a brush scribble.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ScribbleImage}
   [:image
    {:optional true,
     :getter-doc
       "The brush scribble to guide segmentation. Valid for the interactive mode.",
     :setter-doc
       "Setter for image.\n\n<p>image: The brush scribble to guide segmentation. Valid for the interactive mode."}
    :gcp.genai.types/Image]])

(global/include-registry! "gcp.genai.types.ScribbleImage"
                          {:gcp.genai.types/ScribbleImage schema})