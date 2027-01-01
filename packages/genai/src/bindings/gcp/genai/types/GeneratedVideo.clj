;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GeneratedVideo
  {:doc "A generated video."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GeneratedVideo"
   :gcp.dev/certification
     {:base-seed 1798637238391
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238391 :standard 1798637238392 :stress 1798637238393}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.407852167Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.Video :as Video]
            [gcp.global :as global])
  (:import [com.google.genai.types GeneratedVideo GeneratedVideo$Builder]))

(declare from-edn to-edn)

(defn ^GeneratedVideo from-edn
  [arg]
  (global/strict! :gcp.genai.types/GeneratedVideo arg :from-edn)
  (let [builder (GeneratedVideo/builder)]
    (when (some? (get arg :video))
      (.video builder (Video/from-edn (get arg :video))))
    (.build builder)))

(defn to-edn
  [^GeneratedVideo arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.video arg)) (assoc :video
                                            (when (.isPresent (.video arg))
                                              (Video/to-edn (.get (.video
                                                                    arg))))))]
      (global/strict! :gcp.genai.types/GeneratedVideo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A generated video.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GeneratedVideo}
   [:video
    {:optional true,
     :getter-doc "The output video",
     :setter-doc "Setter for video.\n\n<p>video: The output video"}
    :gcp.genai.types/Video]])

(global/include-registry! "gcp.genai.types.GeneratedVideo"
                          {:gcp.genai.types/GeneratedVideo schema})