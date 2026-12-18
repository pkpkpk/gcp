;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageConfigImageOutputOptions
  {:doc
     "The image output format for generated images. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.ImageConfigImageOutputOptions"
   :gcp.dev/certification
     {:base-seed 1797534418509
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534418509 :standard 1797534418510 :stress 1797534418511}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:59.375189002Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageConfigImageOutputOptions
            ImageConfigImageOutputOptions$Builder]))

(declare from-edn to-edn)

(defn ^ImageConfigImageOutputOptions from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageConfigImageOutputOptions arg :from-edn)
  (let [builder (ImageConfigImageOutputOptions/builder)]
    (when (some? (get arg :compressionQuality))
      (.compressionQuality builder (int (get arg :compressionQuality))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^ImageConfigImageOutputOptions arg]
  {:post [(global/strict! :gcp.genai.types/ImageConfigImageOutputOptions
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.compressionQuality arg))
        (assoc :compressionQuality
          (when (.isPresent (.compressionQuality arg))
            (.get (.compressionQuality arg))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The image output format for generated images. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImageConfigImageOutputOptions}
   [:compressionQuality
    {:optional true,
     :getter-doc "Optional. The compression quality of the output image.",
     :setter-doc
       "Setter for compressionQuality.\n\n<p>compressionQuality: Optional. The compression quality of the output image."}
    :i32]
   [:mimeType
    {:optional true,
     :getter-doc
       "Optional. The image format that the output should be saved as.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Optional. The image format that the output should be saved as."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ImageConfigImageOutputOptions"
                          {:gcp.genai.types/ImageConfigImageOutputOptions
                             schema})