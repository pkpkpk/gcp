;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateVideosResponse
  {:doc "Response with generated videos."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateVideosResponse"
   :gcp.dev/certification
     {:base-seed 1797534605530
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534605530 :standard 1797534605531 :stress 1797534605532}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:06.490358335Z"}}
  (:require [gcp.genai.types.GeneratedVideo :as GeneratedVideo]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateVideosResponse
            GenerateVideosResponse$Builder]))

(declare from-edn to-edn)

(defn ^GenerateVideosResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateVideosResponse arg :from-edn)
  (let [builder (GenerateVideosResponse/builder)]
    (when (seq (get arg :generatedVideos))
      (.generatedVideos builder
                        (mapv GeneratedVideo/from-edn
                          (get arg :generatedVideos))))
    (when (some? (get arg :raiMediaFilteredCount))
      (.raiMediaFilteredCount builder (int (get arg :raiMediaFilteredCount))))
    (when (seq (get arg :raiMediaFilteredReasons))
      (.raiMediaFilteredReasons builder
                                (seq (get arg :raiMediaFilteredReasons))))
    (.build builder)))

(defn to-edn
  [^GenerateVideosResponse arg]
  {:post [(global/strict! :gcp.genai.types/GenerateVideosResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.generatedVideos arg))
        (assoc :generatedVideos
          (when (.isPresent (.generatedVideos arg))
            (mapv GeneratedVideo/to-edn (.get (.generatedVideos arg)))))
      (.isPresent (.raiMediaFilteredCount arg))
        (assoc :raiMediaFilteredCount
          (when (.isPresent (.raiMediaFilteredCount arg))
            (.get (.raiMediaFilteredCount arg))))
      (.isPresent (.raiMediaFilteredReasons arg))
        (assoc :raiMediaFilteredReasons
          (when (.isPresent (.raiMediaFilteredReasons arg))
            (seq (.get (.raiMediaFilteredReasons arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Response with generated videos.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateVideosResponse}
   [:generatedVideos
    {:optional true,
     :getter-doc "List of the generated videos",
     :setter-doc
       "Setter for generatedVideos.\n\n<p>generatedVideos: List of the generated videos"}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/GeneratedVideo]]
   [:raiMediaFilteredCount
    {:optional true,
     :getter-doc "Returns if any videos were filtered due to RAI policies.",
     :setter-doc
       "Setter for raiMediaFilteredCount.\n\n<p>raiMediaFilteredCount: Returns if any videos were filtered due to RAI policies."}
    :i32]
   [:raiMediaFilteredReasons
    {:optional true,
     :getter-doc "Returns rai failure reasons if any.",
     :setter-doc
       "Setter for raiMediaFilteredReasons.\n\n<p>raiMediaFilteredReasons: Returns rai failure reasons if any."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.GenerateVideosResponse"
                          {:gcp.genai.types/GenerateVideosResponse schema})