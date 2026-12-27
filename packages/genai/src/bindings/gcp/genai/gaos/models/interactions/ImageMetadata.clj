;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageMetadata
  {:doc
     "ImageMetadata\n\n<p>Metadata describing how the model uses an input image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageMetadata"
   :gcp.dev/certification
     {:base-seed 1798405203956
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405203956 :standard 1798405203957 :stress 1798405203958}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:00:06.529108127Z"}}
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