;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoResponseFormat
  {:doc
     "Configuration for video-specific output formatting. This data type is not supported in Gemini\nAPI."
   :file-git-sha "7af0777878476d8b84442583446c65d4c4ab1b57"
   :fqcn "com.google.genai.types.VideoResponseFormat"
   :gcp.dev/certification
     {:base-seed 1798637238251
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238251 :standard 1798637238252 :stress 1798637238253}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.269552244Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.AspectRatio :as AspectRatio]
            [gcp.genai.types.Delivery :as Delivery]
            [gcp.global :as global])
  (:import [com.google.genai.types VideoResponseFormat
            VideoResponseFormat$Builder]))

(declare from-edn to-edn)

(defn ^VideoResponseFormat from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoResponseFormat arg :from-edn)
  (let [builder (VideoResponseFormat/builder)]
    (when (some? (get arg :aspectRatio))
      (.aspectRatio builder (AspectRatio/from-edn (get arg :aspectRatio))))
    (when (some? (get arg :delivery))
      (.delivery builder (Delivery/from-edn (get arg :delivery))))
    (when (some? (get arg :duration)) (.duration builder (get arg :duration)))
    (when (some? (get arg :gcsUri)) (.gcsUri builder (get arg :gcsUri)))
    (when (some? (get arg :resolution))
      (.resolution builder (get arg :resolution)))
    (.build builder)))

(defn to-edn
  [^VideoResponseFormat arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.aspectRatio arg))
                  (assoc :aspectRatio
                    (when (.isPresent (.aspectRatio arg))
                      (AspectRatio/to-edn (.get (.aspectRatio arg)))))
                (.isPresent (.delivery arg))
                  (assoc :delivery
                    (when (.isPresent (.delivery arg))
                      (Delivery/to-edn (.get (.delivery arg)))))
                (.isPresent (.duration arg))
                  (assoc :duration
                    (when (.isPresent (.duration arg)) (.get (.duration arg))))
                (.isPresent (.gcsUri arg)) (assoc :gcsUri
                                             (when (.isPresent (.gcsUri arg))
                                               (.get (.gcsUri arg))))
                (.isPresent (.resolution arg)) (assoc :resolution
                                                 (when (.isPresent (.resolution
                                                                     arg))
                                                   (.get (.resolution arg)))))]
      (global/strict! :gcp.genai.types/VideoResponseFormat res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for video-specific output formatting. This data type is not supported in Gemini\nAPI.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VideoResponseFormat}
   [:aspectRatio
    {:optional true,
     :getter-doc "The aspect ratio for the video output.",
     :setter-doc
       "Setter for aspectRatio.\n\n<p>aspectRatio: The aspect ratio for the video output."}
    :gcp.genai.types/AspectRatio]
   [:delivery
    {:optional true,
     :getter-doc "Optional. Delivery mode for the generated content.",
     :setter-doc
       "Setter for delivery.\n\n<p>delivery: Optional. Delivery mode for the generated content."}
    :gcp.genai.types/Delivery]
   [:duration
    {:optional true,
     :getter-doc "Optional. The duration for the video output.",
     :setter-doc
       "Setter for duration.\n\n<p>duration: Optional. The duration for the video output."}
    :Duration]
   [:gcsUri
    {:optional true,
     :getter-doc
       "Optional. The Google Cloud Storage URI to store the video output. Required for Vertex if\ndelivery is URI.",
     :setter-doc
       "Setter for gcsUri.\n\n<p>gcsUri: Optional. The Google Cloud Storage URI to store the video output. Required for\nVertex if delivery is URI."}
    [:string {:min 1, :gen/max 1}]]
   [:resolution
    {:optional true,
     :getter-doc
       "Optional. The video output resolution. Supported values: \"360p\", \"720p\", \"1080p\", \"4k\".",
     :setter-doc
       "Setter for resolution.\n\n<p>resolution: Optional. The video output resolution. Supported values: \"360p\", \"720p\",\n\"1080p\", \"4k\"."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.VideoResponseFormat"
                          {:gcp.genai.types/VideoResponseFormat schema})