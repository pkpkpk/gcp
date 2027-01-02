;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ResponseFormat
  {:doc
     "Configuration for the model to configure output formatting and delivery. This data type is not\nsupported in Gemini API."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ResponseFormat"
   :gcp.dev/certification
     {:base-seed 1798842859357
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842859357 :standard 1798842859358 :stress 1798842859359}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:19.384334947Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.AudioResponseFormat :as AudioResponseFormat]
            [gcp.genai.types.ImageResponseFormat :as ImageResponseFormat]
            [gcp.genai.types.TextResponseFormat :as TextResponseFormat]
            [gcp.genai.types.VideoResponseFormat :as VideoResponseFormat]
            [gcp.global :as global])
  (:import [com.google.genai.types ResponseFormat ResponseFormat$Builder]))

(declare from-edn to-edn)

(defn ^ResponseFormat from-edn
  [arg]
  (global/strict! :gcp.genai.types/ResponseFormat arg :from-edn)
  (let [builder (ResponseFormat/builder)]
    (when (some? (get arg :audio))
      (.audio builder (AudioResponseFormat/from-edn (get arg :audio))))
    (when (some? (get arg :image))
      (.image builder (ImageResponseFormat/from-edn (get arg :image))))
    (when (some? (get arg :text))
      (.text builder (TextResponseFormat/from-edn (get arg :text))))
    (when (some? (get arg :video))
      (.video builder (VideoResponseFormat/from-edn (get arg :video))))
    (.build builder)))

(defn to-edn
  [^ResponseFormat arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.audio arg)) (assoc :audio
                                            (when (.isPresent (.audio arg))
                                              (AudioResponseFormat/to-edn
                                                (.get (.audio arg)))))
                (.isPresent (.image arg)) (assoc :image
                                            (when (.isPresent (.image arg))
                                              (ImageResponseFormat/to-edn
                                                (.get (.image arg)))))
                (.isPresent (.text arg)) (assoc :text
                                           (when (.isPresent (.text arg))
                                             (TextResponseFormat/to-edn
                                               (.get (.text arg)))))
                (.isPresent (.video arg)) (assoc :video
                                            (when (.isPresent (.video arg))
                                              (VideoResponseFormat/to-edn
                                                (.get (.video arg))))))]
      (global/strict! :gcp.genai.types/ResponseFormat res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for the model to configure output formatting and delivery. This data type is not\nsupported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ResponseFormat}
   [:audio
    {:optional true, :doc "Setter for audio.\n\naudio: Audio output format."}
    :gcp.genai.types/AudioResponseFormat]
   [:image
    {:optional true, :doc "Setter for image.\n\nimage: Image output format."}
    :gcp.genai.types/ImageResponseFormat]
   [:text {:optional true, :doc "Setter for text.\n\ntext: Text output format."}
    :gcp.genai.types/TextResponseFormat]
   [:video
    {:optional true, :doc "Setter for video.\n\nvideo: Video output format."}
    :gcp.genai.types/VideoResponseFormat]])

(global/include-registry! "gcp.genai.types.ResponseFormat"
                          {:gcp.genai.types/ResponseFormat schema})