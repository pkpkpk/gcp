;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkMapsRoute
  {:doc
     "Route information from Google Maps. This data type is not supported in Gemini API."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.GroundingChunkMapsRoute"
   :gcp.dev/certification
     {:base-seed 1798405781928
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405781928 :standard 1798405781929 :stress 1798405781930}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:09:44.176951632Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkMapsRoute
            GroundingChunkMapsRoute$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkMapsRoute from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkMapsRoute arg :from-edn)
  (let [builder (GroundingChunkMapsRoute/builder)]
    (when (some? (get arg :distanceMeters))
      (.distanceMeters builder (int (get arg :distanceMeters))))
    (when (some? (get arg :duration)) (.duration builder (get arg :duration)))
    (when (some? (get arg :encodedPolyline))
      (.encodedPolyline builder (get arg :encodedPolyline)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkMapsRoute arg]
  {:post [(global/strict! :gcp.genai.types/GroundingChunkMapsRoute % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.distanceMeters arg)) (assoc :distanceMeters
                                           (when (.isPresent (.distanceMeters
                                                               arg))
                                             (.get (.distanceMeters arg))))
      (.isPresent (.duration arg)) (assoc :duration
                                     (when (.isPresent (.duration arg))
                                       (.get (.duration arg))))
      (.isPresent (.encodedPolyline arg)) (assoc :encodedPolyline
                                            (when (.isPresent (.encodedPolyline
                                                                arg))
                                              (.get (.encodedPolyline arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Route information from Google Maps. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkMapsRoute}
   [:distanceMeters
    {:optional true,
     :getter-doc "The total distance of the route, in meters.",
     :setter-doc
       "Setter for distanceMeters.\n\n<p>distanceMeters: The total distance of the route, in meters."}
    :i32]
   [:duration
    {:optional true,
     :getter-doc "The total duration of the route.",
     :setter-doc
       "Setter for duration.\n\n<p>duration: The total duration of the route."}
    :Duration]
   [:encodedPolyline
    {:optional true,
     :getter-doc
       "An encoded polyline of the route. See\nhttps://developers.google.com/maps/documentation/utilities/polylinealgorithm",
     :setter-doc
       "Setter for encodedPolyline.\n\n<p>encodedPolyline: An encoded polyline of the route. See\nhttps://developers.google.com/maps/documentation/utilities/polylinealgorithm"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GroundingChunkMapsRoute"
                          {:gcp.genai.types/GroundingChunkMapsRoute schema})