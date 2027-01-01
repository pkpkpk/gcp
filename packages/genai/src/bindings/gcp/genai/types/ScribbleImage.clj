;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ScribbleImage
  {:doc "An image mask representing a brush scribble."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ScribbleImage"
   :gcp.dev/certification
     {:base-seed 1798637242413
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637242413 :standard 1798637242414 :stress 1798637242415}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:22.429642719Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.image arg)) (assoc :image
                                            (when (.isPresent (.image arg))
                                              (Image/to-edn (.get (.image
                                                                    arg))))))]
      (global/strict! :gcp.genai.types/ScribbleImage res :to-edn)
      res)))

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