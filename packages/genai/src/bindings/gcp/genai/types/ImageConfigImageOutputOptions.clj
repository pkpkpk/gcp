;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageConfigImageOutputOptions
  {:doc
     "The image output format for generated images. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.ImageConfigImageOutputOptions"
   :gcp.dev/certification
     {:base-seed 1798637225590
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225590 :standard 1798637225591 :stress 1798637225592}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.594305581Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.compressionQuality arg))
                  (assoc :compressionQuality
                    (when (.isPresent (.compressionQuality arg))
                      (.get (.compressionQuality arg))))
                (.isPresent (.mimeType arg)) (assoc :mimeType
                                               (when (.isPresent (.mimeType
                                                                   arg))
                                                 (.get (.mimeType arg)))))]
      (global/strict! :gcp.genai.types/ImageConfigImageOutputOptions
                      res
                      :to-edn)
      res)))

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