;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageMetadata
  {:doc "Metadata describing how the model uses an input image."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageMetadata"
   :gcp.dev/certification
     {:base-seed 1798405443533
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405443533 :standard 1798405443534 :stress 1798405443535}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:04:05.730510533Z"}}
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