;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageResponseFormat
  {:doc "Configuration for image-specific output formatting."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ImageResponseFormat"
   :gcp.dev/certification
     {:base-seed 1798637238188
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238188 :standard 1798637238189 :stress 1798637238190}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.194624138Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.AspectRatio :as AspectRatio]
            [gcp.genai.types.Delivery :as Delivery]
            [gcp.genai.types.ImageSize :as ImageSize]
            [gcp.global :as global])
  (:import [com.google.genai.types ImageResponseFormat
            ImageResponseFormat$Builder]))

(declare from-edn to-edn)

(defn ^ImageResponseFormat from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageResponseFormat arg :from-edn)
  (let [builder (ImageResponseFormat/builder)]
    (when (some? (get arg :aspectRatio))
      (.aspectRatio builder (AspectRatio/from-edn (get arg :aspectRatio))))
    (when (some? (get arg :delivery))
      (.delivery builder (Delivery/from-edn (get arg :delivery))))
    (when (some? (get arg :imageSize))
      (.imageSize builder (ImageSize/from-edn (get arg :imageSize))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^ImageResponseFormat arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.aspectRatio arg))
                  (assoc :aspectRatio
                    (when (.isPresent (.aspectRatio arg))
                      (AspectRatio/to-edn (.get (.aspectRatio arg)))))
                (.isPresent (.delivery arg))
                  (assoc :delivery
                    (when (.isPresent (.delivery arg))
                      (Delivery/to-edn (.get (.delivery arg)))))
                (.isPresent (.imageSize arg))
                  (assoc :imageSize
                    (when (.isPresent (.imageSize arg))
                      (ImageSize/to-edn (.get (.imageSize arg)))))
                (.isPresent (.mimeType arg)) (assoc :mimeType
                                               (when (.isPresent (.mimeType
                                                                   arg))
                                                 (.get (.mimeType arg)))))]
      (global/strict! :gcp.genai.types/ImageResponseFormat res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for image-specific output formatting.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImageResponseFormat}
   [:aspectRatio
    {:optional true,
     :getter-doc "Optional. The aspect ratio for the image output.",
     :setter-doc
       "Setter for aspectRatio.\n\n<p>aspectRatio: Optional. The aspect ratio for the image output."}
    :gcp.genai.types/AspectRatio]
   [:delivery
    {:optional true,
     :getter-doc "Optional. Delivery mode for the generated content.",
     :setter-doc
       "Setter for delivery.\n\n<p>delivery: Optional. Delivery mode for the generated content."}
    :gcp.genai.types/Delivery]
   [:imageSize
    {:optional true,
     :getter-doc "Optional. The size of the image output.",
     :setter-doc
       "Setter for imageSize.\n\n<p>imageSize: Optional. The size of the image output."}
    :gcp.genai.types/ImageSize]
   [:mimeType
    {:optional true,
     :getter-doc "Optional. The MIME type of the image output.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Optional. The MIME type of the image output."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ImageResponseFormat"
                          {:gcp.genai.types/ImageResponseFormat schema})