;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageMetadata
  {:doc
     "ImageMetadata\n\n<p>Metadata describing how the model uses an input image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageMetadata"
   :gcp.dev/certification
     {:base-seed 1797598440766
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598440766 :standard 1797598440767 :stress 1797598440768}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:01.641688529Z"}}
  (:require [gcp.genai.gaos.models.interactions.ImageReferenceType :as
             ImageReferenceType]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ImageMetadata
            ImageMetadata$Builder]))

(declare from-edn to-edn)

(defn ^ImageMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ImageMetadata
                  arg
                  :from-edn)
  (let [builder (ImageMetadata/builder)]
    (when (some? (get arg :referenceType))
      (.referenceType builder
                      (ImageReferenceType/from-edn (get arg :referenceType))))
    (.build builder)))

(defn to-edn
  [^ImageMetadata arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ImageMetadata
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.referenceType arg))
        (assoc :referenceType
          (when (.isPresent (.referenceType arg))
            (ImageReferenceType/to-edn (.get (.referenceType arg)))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "ImageMetadata\n\n<p>Metadata describing how the model uses an input image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/ImageMetadata}
   [:referenceType
    {:optional true,
     :getter-doc "How the model uses this image.",
     :setter-doc "How the model uses this image."}
    :gcp.genai.gaos.models.interactions/ImageReferenceType]
   [:type {:read-only? true} [:= "image_metadata"]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.ImageMetadata"
                          {:gcp.genai.gaos.models.interactions/ImageMetadata
                             schema})