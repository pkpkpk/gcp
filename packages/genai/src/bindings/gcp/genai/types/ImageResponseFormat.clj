;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageResponseFormat
  {:doc "Configuration for image-specific output formatting."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ImageResponseFormat"
   :gcp.dev/certification
     {:base-seed 1797600080874
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600080874 :standard 1797600080875 :stress 1797600080876}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:21.820230257Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ImageResponseFormat % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.aspectRatio arg)) (assoc :aspectRatio
                                        (when (.isPresent (.aspectRatio arg))
                                          (AspectRatio/to-edn
                                            (.get (.aspectRatio arg)))))
      (.isPresent (.delivery arg)) (assoc :delivery
                                     (when (.isPresent (.delivery arg))
                                       (Delivery/to-edn (.get (.delivery
                                                                arg)))))
      (.isPresent (.imageSize arg)) (assoc :imageSize
                                      (when (.isPresent (.imageSize arg))
                                        (ImageSize/to-edn (.get (.imageSize
                                                                  arg)))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg)))))))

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