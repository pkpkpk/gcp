;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageMetadata
  {:doc
     "ImageMetadata\n\n<p>Metadata describing how the model uses an input image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageMetadata"
   :gcp.dev/certification
     {:base-seed 1798637219032
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219032 :standard 1798637219033 :stress 1798637219034}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.046143479Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.referenceType arg))
                  (assoc :referenceType
                    (when (.isPresent (.referenceType arg))
                      (ImageReferenceType/to-edn (.get (.referenceType arg)))))
                (some->> (.type arg)
                         (not= ""))
                  (assoc :type (.type arg)))]
      (global/strict! :gcp.genai.gaos.models.interactions/ImageMetadata
                      res
                      :to-edn)
      res)))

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