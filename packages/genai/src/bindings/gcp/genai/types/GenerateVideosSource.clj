;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateVideosSource
  {:doc "A set of source input(s) for video generation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateVideosSource"
   :gcp.dev/certification
     {:base-seed 1797600246624
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600246624 :standard 1797600246625 :stress 1797600246626}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:07.631673757Z"}}
  (:require [gcp.genai.types.Image :as Image]
            [gcp.genai.types.Video :as Video]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateVideosSource
            GenerateVideosSource$Builder]))

(declare from-edn to-edn)

(defn ^GenerateVideosSource from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateVideosSource arg :from-edn)
  (let [builder (GenerateVideosSource/builder)]
    (when (some? (get arg :image))
      (.image builder (Image/from-edn (get arg :image))))
    (when (some? (get arg :prompt)) (.prompt builder (get arg :prompt)))
    (when (some? (get arg :video))
      (.video builder (Video/from-edn (get arg :video))))
    (.build builder)))

(defn to-edn
  [^GenerateVideosSource arg]
  {:post [(global/strict! :gcp.genai.types/GenerateVideosSource % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.image arg)) (assoc :image
                                  (when (.isPresent (.image arg))
                                    (Image/to-edn (.get (.image arg)))))
      (.isPresent (.prompt arg))
        (assoc :prompt (when (.isPresent (.prompt arg)) (.get (.prompt arg))))
      (.isPresent (.video arg)) (assoc :video
                                  (when (.isPresent (.video arg))
                                    (Video/to-edn (.get (.video arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "A set of source input(s) for video generation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateVideosSource}
   [:image
    {:optional true,
     :getter-doc
       "The input image for generating the videos. Optional if prompt is provided. Not allowed if video\nis provided.",
     :setter-doc
       "Setter for image.\n\n<p>image: The input image for generating the videos. Optional if prompt is provided. Not\nallowed if video is provided."}
    :gcp.genai.types/Image]
   [:prompt
    {:optional true,
     :getter-doc
       "The text prompt for generating the videos. Optional if image or video is provided.",
     :setter-doc
       "Setter for prompt.\n\n<p>prompt: The text prompt for generating the videos. Optional if image or video is provided."}
    [:string {:min 1, :gen/max 1}]]
   [:video
    {:optional true,
     :getter-doc
       "The input video for video extension use cases. Optional if prompt is provided. Not allowed if\nimage is provided.",
     :setter-doc
       "Setter for video.\n\n<p>video: The input video for video extension use cases. Optional if prompt is provided. Not\nallowed if image is provided."}
    :gcp.genai.types/Video]])

(global/include-registry! "gcp.genai.types.GenerateVideosSource"
                          {:gcp.genai.types/GenerateVideosSource schema})