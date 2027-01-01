;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AspectRatio
  {:doc "The aspect ratio for the image output."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.AspectRatio"
   :gcp.dev/certification
     {:base-seed 1798637238138
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238138 :standard 1798637238139 :stress 1798637238140}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.141165003Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/AspectRatio res :to-edn)
      res)))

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