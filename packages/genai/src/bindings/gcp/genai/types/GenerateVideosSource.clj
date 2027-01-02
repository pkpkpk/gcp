;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateVideosSource
  {:doc "A set of source input(s) for video generation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateVideosSource"
   :gcp.dev/certification
     {:base-seed 1798842867228
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842867228 :standard 1798842867229 :stress 1798842867230}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:27.261401949Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.image arg)) (assoc :image
                                            (when (.isPresent (.image arg))
                                              (Image/to-edn (.get (.image
                                                                    arg)))))
                (.isPresent (.prompt arg)) (assoc :prompt
                                             (when (.isPresent (.prompt arg))
                                               (.get (.prompt arg))))
                (.isPresent (.video arg)) (assoc :video
                                            (when (.isPresent (.video arg))
                                              (Video/to-edn (.get (.video
                                                                    arg))))))]
      (global/strict! :gcp.genai.types/GenerateVideosSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A set of source input(s) for video generation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateVideosSource}
   [:image
    {:optional true,
     :doc
       "Setter for image.\n\nimage: The input image for generating the videos. Optional if prompt is provided. Not\nallowed if video is provided."}
    :gcp.genai.types/Image]
   [:prompt
    {:optional true,
     :doc
       "Setter for prompt.\n\nprompt: The text prompt for generating the videos. Optional if image or video is provided."}
    [:string {:min 1, :gen/max 1}]]
   [:video
    {:optional true,
     :doc
       "Setter for video.\n\nvideo: The input video for video extension use cases. Optional if prompt is provided. Not\nallowed if image is provided."}
    :gcp.genai.types/Video]])

(global/include-registry! "gcp.genai.types.GenerateVideosSource"
                          {:gcp.genai.types/GenerateVideosSource schema})