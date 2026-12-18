;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GeneratedVideo
  {:doc "A generated video."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GeneratedVideo"
   :gcp.dev/certification
     {:base-seed 1797534603898
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534603898 :standard 1797534603899 :stress 1797534603900}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:04.925282467Z"}}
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
  {:post [(global/strict! :gcp.genai.types/GeneratedVideo % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.video arg)) (assoc :video
                                  (when (.isPresent (.video arg))
                                    (Video/to-edn (.get (.video arg))))))))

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