;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageMetadata
  {:doc "Metadata describing how the model uses an input image."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageMetadata"
   :gcp.dev/certification
     {:base-seed 1798842839911
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839911 :standard 1798842839912 :stress 1798842839913}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.915040054Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.referenceType arg))
                  (assoc :referenceType
                    (when (.isPresent (.referenceType arg))
                      (ImageReferenceType/to-edn (.get (.referenceType
                                                         arg))))))]
      (global/strict! :gcp.genai.types/ImageMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Metadata describing how the model uses an input image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImageMetadata}
   [:referenceType
    {:optional true,
     :doc
       "Setter for referenceType.\n\nreferenceType: Optional. How the model uses this image."}
    :gcp.genai.types/ImageReferenceType]])

(global/include-registry! "gcp.genai.types.ImageMetadata"
                          {:gcp.genai.types/ImageMetadata schema})