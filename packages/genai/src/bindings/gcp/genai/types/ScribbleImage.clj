;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ScribbleImage
  {:doc "An image mask representing a brush scribble."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ScribbleImage"
   :gcp.dev/certification
     {:base-seed 1797600206860
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600206860 :standard 1797600206861 :stress 1797600206862}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:23:27.832127659Z"}}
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