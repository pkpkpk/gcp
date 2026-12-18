;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageMetadata
  {:doc "Metadata describing how the model uses an input image."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageMetadata"
   :gcp.dev/certification
     {:base-seed 1797599541780
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599541780 :standard 1797599541781 :stress 1797599541782}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:22.682895529Z"}}
  (:require [gcp.genai.types.ImageReferenceType :as ImageReferenceType]
            [gcp.global :as global])
  (:import [com.google.genai.types ImageMetadata ImageMetadata$Builder]))

(declare from-edn to-edn)

(defn ^ImageMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageMetadata arg :from-edn)
  (let [builder (ImageMetadata/builder)]
    (when (some? (get arg :referenceType))
      (.referenceType builder
                      (ImageReferenceType/from-edn (get arg :referenceType))))
    (.build builder)))

(defn to-edn
  [^ImageMetadata arg]
  {:post [(global/strict! :gcp.genai.types/ImageMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.referenceType arg))
        (assoc :referenceType
          (when (.isPresent (.referenceType arg))
            (ImageReferenceType/to-edn (.get (.referenceType arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Metadata describing how the model uses an input image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImageMetadata}
   [:referenceType
    {:optional true,
     :getter-doc "Optional. How the model uses this image.",
     :setter-doc
       "Setter for referenceType.\n\n<p>referenceType: Optional. How the model uses this image."}
    :gcp.genai.types/ImageReferenceType]])

(global/include-registry! "gcp.genai.types.ImageMetadata"
                          {:gcp.genai.types/ImageMetadata schema})