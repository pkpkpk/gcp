;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AspectRatio
  {:doc "The aspect ratio for the image output."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.AspectRatio"
   :gcp.dev/certification
     {:base-seed 1797600077081
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600077081 :standard 1797600077082 :stress 1797600077083}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:18.006230838Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AspectRatio AspectRatio$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for AspectRatio.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/AspectRatio.Known} "ASPECT_RATIO_UNSPECIFIED"
   "ASPECT_RATIO_ONE_BY_ONE" "ASPECT_RATIO_TWO_BY_THREE"
   "ASPECT_RATIO_THREE_BY_TWO" "ASPECT_RATIO_THREE_BY_FOUR"
   "ASPECT_RATIO_FOUR_BY_THREE" "ASPECT_RATIO_FOUR_BY_FIVE"
   "ASPECT_RATIO_FIVE_BY_FOUR" "ASPECT_RATIO_NINE_BY_SIXTEEN"
   "ASPECT_RATIO_SIXTEEN_BY_NINE" "ASPECT_RATIO_TWENTY_ONE_BY_NINE"
   "ASPECT_RATIO_ONE_BY_EIGHT" "ASPECT_RATIO_EIGHT_BY_ONE"
   "ASPECT_RATIO_ONE_BY_FOUR" "ASPECT_RATIO_FOUR_BY_ONE"])

(defn ^AspectRatio from-edn
  [arg]
  (global/strict! :gcp.genai.types/AspectRatio arg :from-edn)
  (AspectRatio. arg))

(defn to-edn
  [^AspectRatio arg]
  {:post [(global/strict! :gcp.genai.types/AspectRatio % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The aspect ratio for the image output.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/AspectRatio} "ASPECT_RATIO_UNSPECIFIED"
   "ASPECT_RATIO_ONE_BY_ONE" "ASPECT_RATIO_TWO_BY_THREE"
   "ASPECT_RATIO_THREE_BY_TWO" "ASPECT_RATIO_THREE_BY_FOUR"
   "ASPECT_RATIO_FOUR_BY_THREE" "ASPECT_RATIO_FOUR_BY_FIVE"
   "ASPECT_RATIO_FIVE_BY_FOUR" "ASPECT_RATIO_NINE_BY_SIXTEEN"
   "ASPECT_RATIO_SIXTEEN_BY_NINE" "ASPECT_RATIO_TWENTY_ONE_BY_NINE"
   "ASPECT_RATIO_ONE_BY_EIGHT" "ASPECT_RATIO_EIGHT_BY_ONE"
   "ASPECT_RATIO_ONE_BY_FOUR" "ASPECT_RATIO_FOUR_BY_ONE"])

(global/include-registry! "gcp.genai.types.AspectRatio"
                          {:gcp.genai.types/AspectRatio schema,
                           :gcp.genai.types/AspectRatio.Known Known-schema})