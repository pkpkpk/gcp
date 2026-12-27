;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ResponseFormat
  {:doc
     "Configuration for the model to configure output formatting and delivery. This data type is not\nsupported in Gemini API."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ResponseFormat"
   :gcp.dev/certification
     {:base-seed 1798406150746
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406150746 :standard 1798406150747 :stress 1798406150748}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:15:53.160870428Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ResponseFormat % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.audio arg)) (assoc :audio
                                  (when (.isPresent (.audio arg))
                                    (AudioResponseFormat/to-edn (.get (.audio
                                                                        arg)))))
      (.isPresent (.image arg)) (assoc :image
                                  (when (.isPresent (.image arg))
                                    (ImageResponseFormat/to-edn (.get (.image
                                                                        arg)))))
      (.isPresent (.text arg)) (assoc :text
                                 (when (.isPresent (.text arg))
                                   (TextResponseFormat/to-edn (.get (.text
                                                                      arg)))))
      (.isPresent (.video arg)) (assoc :video
                                  (when (.isPresent (.video arg))
                                    (VideoResponseFormat/to-edn
                                      (.get (.video arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for the model to configure output formatting and delivery. This data type is not\nsupported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ResponseFormat}
   [:audio
    {:optional true,
     :getter-doc "Audio output format.",
     :setter-doc "Setter for audio.\n\n<p>audio: Audio output format."}
    :gcp.genai.types/AudioResponseFormat]
   [:image
    {:optional true,
     :getter-doc "Image output format.",
     :setter-doc "Setter for image.\n\n<p>image: Image output format."}
    :gcp.genai.types/ImageResponseFormat]
   [:text
    {:optional true,
     :getter-doc "Text output format.",
     :setter-doc "Setter for text.\n\n<p>text: Text output format."}
    :gcp.genai.types/TextResponseFormat]
   [:video
    {:optional true,
     :getter-doc "Video output format.",
     :setter-doc "Setter for video.\n\n<p>video: Video output format."}
    :gcp.genai.types/VideoResponseFormat]])

(global/include-registry! "gcp.genai.types.ResponseFormat"
                          {:gcp.genai.types/ResponseFormat schema})