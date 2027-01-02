;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationReferenceType
  {:doc "Enum for the reference type of a video generation reference image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationReferenceType"
   :gcp.dev/certification
     {:base-seed 1798842862150
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842862150 :standard 1798842862151 :stress 1798842862152}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:22.152529986Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VideoGenerationReferenceType
            VideoGenerationReferenceType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VideoGenerationReferenceType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VideoGenerationReferenceType.Known} "ASSET"
   "STYLE" "VIDEO_GENERATION_REFERENCE_TYPE_UNSPECIFIED"])

(defn ^VideoGenerationReferenceType from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoGenerationReferenceType arg :from-edn)
  (VideoGenerationReferenceType. arg))

(defn to-edn
  [^VideoGenerationReferenceType arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/VideoGenerationReferenceType res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum for the reference type of a video generation reference image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VideoGenerationReferenceType} "ASSET" "STYLE"
   "VIDEO_GENERATION_REFERENCE_TYPE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.VideoGenerationReferenceType"
                          {:gcp.genai.types/VideoGenerationReferenceType schema,
                           :gcp.genai.types/VideoGenerationReferenceType.Known
                             Known-schema})