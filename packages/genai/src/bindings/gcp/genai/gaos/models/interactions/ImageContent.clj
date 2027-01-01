;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageContent
  {:doc "ImageContent\n\n<p>An image content block."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageContent"
   :gcp.dev/certification
     {:base-seed 1798637239040
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637239040 :standard 1798637239041 :stress 1798637239042}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.051797309Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require
    [gcp.genai.gaos.models.interactions.ImageAnnotation :as ImageAnnotation]
    [gcp.genai.gaos.models.interactions.ImageContentMimeType :as
     ImageContentMimeType]
    [gcp.genai.gaos.models.interactions.MediaResolution :as MediaResolution]
    [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ImageContent
            ImageContent$Builder]))

(declare from-edn to-edn)

(defn ^ImageContent from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ImageContent
                  arg
                  :from-edn)
  (let [builder (ImageContent/builder)]
    (when (seq (get arg :annotations))
      (.annotations builder
                    (mapv ImageAnnotation/from-edn (get arg :annotations))))
    (when (some? (get arg :data)) (.data builder (get arg :data)))
    (when (some? (get arg :mimeType))
      (.mimeType builder (ImageContentMimeType/from-edn (get arg :mimeType))))
    (when (some? (get arg :resolution))
      (.resolution builder (MediaResolution/from-edn (get arg :resolution))))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^ImageContent arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.annotations arg))
                (assoc :annotations
                  (when (.isPresent (.annotations arg))
                    (mapv ImageAnnotation/to-edn (.get (.annotations arg)))))
              (.isPresent (.data arg))
                (assoc :data (when (.isPresent (.data arg)) (.get (.data arg))))
              (.isPresent (.mimeType arg)) (assoc :mimeType
                                             (when (.isPresent (.mimeType arg))
                                               (ImageContentMimeType/to-edn
                                                 (.get (.mimeType arg)))))
              (.isPresent (.resolution arg))
                (assoc :resolution
                  (when (.isPresent (.resolution arg))
                    (MediaResolution/to-edn (.get (.resolution arg)))))
              (some->> (.type arg)
                       (not= ""))
                (assoc :type (.type arg))
              (.isPresent (.uri arg))
                (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))]
      (global/strict! :gcp.genai.gaos.models.interactions/ImageContent
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "ImageContent\n\n<p>An image content block.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/ImageContent}
   [:annotations
    {:optional true,
     :getter-doc "Metadata and annotations for this image.",
     :setter-doc "Metadata and annotations for this image."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/ImageAnnotation]]
   [:data
    {:optional true,
     :getter-doc "The image content.",
     :setter-doc "The image content."} [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :getter-doc "The mime type of the image.",
     :setter-doc "The mime type of the image."}
    :gcp.genai.gaos.models.interactions/ImageContentMimeType]
   [:resolution {:optional true, :setter-doc nil}
    :gcp.genai.gaos.models.interactions/MediaResolution]
   [:type {:read-only? true} [:= "image"]]
   [:uri
    {:optional true,
     :getter-doc "The URI of the image.",
     :setter-doc "The URI of the image."} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.ImageContent"
                          {:gcp.genai.gaos.models.interactions/ImageContent
                             schema})