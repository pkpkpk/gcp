;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LatLng
  {:doc
     "An object that represents a latitude/longitude pair. This is expressed as a pair of doubles to\nrepresent degrees latitude and degrees longitude. Unless specified otherwise, this object must\nconform to the WGS84 standard. Values must be within normalized ranges."
   :file-git-sha "bf99a9215fe6035a702091263ab89bdea204f77e"
   :fqcn "com.google.genai.types.LatLng"
   :gcp.dev/certification
     {:base-seed 1798637220351
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220351 :standard 1798637220352 :stress 1798637220353}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.354447279Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types LatLng LatLng$Builder]))

(declare from-edn to-edn)

(defn ^LatLng from-edn
  [arg]
  (global/strict! :gcp.genai.types/LatLng arg :from-edn)
  (let [builder (LatLng/builder)]
    (when (some? (get arg :latitude))
      (.latitude builder (double (get arg :latitude))))
    (when (some? (get arg :longitude))
      (.longitude builder (double (get arg :longitude))))
    (.build builder)))

(defn to-edn
  [^LatLng arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.latitude arg))
                  (assoc :latitude
                    (when (.isPresent (.latitude arg)) (.get (.latitude arg))))
                (.isPresent (.longitude arg)) (assoc :longitude
                                                (when (.isPresent (.longitude
                                                                    arg))
                                                  (.get (.longitude arg)))))]
      (global/strict! :gcp.genai.types/LatLng res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "An object that represents a latitude/longitude pair. This is expressed as a pair of doubles to\nrepresent degrees latitude and degrees longitude. Unless specified otherwise, this object must\nconform to the WGS84 standard. Values must be within normalized ranges.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LatLng}
   [:latitude
    {:optional true,
     :getter-doc
       "The latitude in degrees. It must be in the range [-90.0, +90.0].",
     :setter-doc
       "Setter for latitude.\n\n<p>latitude: The latitude in degrees. It must be in the range [-90.0, +90.0]."}
    :f64]
   [:longitude
    {:optional true,
     :getter-doc
       "The longitude in degrees. It must be in the range [-180.0, +180.0].",
     :setter-doc
       "Setter for longitude.\n\n<p>longitude: The longitude in degrees. It must be in the range [-180.0, +180.0]."}
    :f64]])

(global/include-registry! "gcp.genai.types.LatLng"
                          {:gcp.genai.types/LatLng schema})