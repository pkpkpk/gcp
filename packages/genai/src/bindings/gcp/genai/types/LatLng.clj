;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LatLng
  {:doc
     "An object that represents a latitude/longitude pair. This is expressed as a pair of doubles to\nrepresent degrees latitude and degrees longitude. Unless specified otherwise, this object must\nconform to the WGS84 standard. Values must be within normalized ranges."
   :file-git-sha "bf99a9215fe6035a702091263ab89bdea204f77e"
   :fqcn "com.google.genai.types.LatLng"
   :gcp.dev/certification
     {:base-seed 1797534269528
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534269528 :standard 1797534269529 :stress 1797534269530}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:30.382214137Z"}}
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
  {:post [(global/strict! :gcp.genai.types/LatLng % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.latitude arg)) (assoc :latitude
                                     (when (.isPresent (.latitude arg))
                                       (.get (.latitude arg))))
      (.isPresent (.longitude arg)) (assoc :longitude
                                      (when (.isPresent (.longitude arg))
                                        (.get (.longitude arg)))))))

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