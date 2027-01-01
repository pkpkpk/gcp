;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageSize
  {:doc "The size of the image output."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ImageSize"
   :gcp.dev/certification
     {:base-seed 1798637238156
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238156 :standard 1798637238157 :stress 1798637238158}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.159145206Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageSize ImageSize$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ImageSize.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ImageSize.Known} "IMAGE_SIZE_UNSPECIFIED"
   "IMAGE_SIZE_FIVE_TWELVE" "IMAGE_SIZE_ONE_K" "IMAGE_SIZE_TWO_K"
   "IMAGE_SIZE_FOUR_K"])

(defn ^ImageSize from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageSize arg :from-edn)
  (ImageSize. arg))

(defn to-edn
  [^ImageSize arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ImageSize res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The size of the image output.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ImageSize} "IMAGE_SIZE_UNSPECIFIED"
   "IMAGE_SIZE_FIVE_TWELVE" "IMAGE_SIZE_ONE_K" "IMAGE_SIZE_TWO_K"
   "IMAGE_SIZE_FOUR_K"])

(global/include-registry! "gcp.genai.types.ImageSize"
                          {:gcp.genai.types/ImageSize schema,
                           :gcp.genai.types/ImageSize.Known Known-schema})