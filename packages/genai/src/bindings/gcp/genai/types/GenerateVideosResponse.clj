;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateVideosResponse
  {:doc "Response with generated videos."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateVideosResponse"
   :gcp.dev/certification
     {:base-seed 1798637238440
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238440 :standard 1798637238441 :stress 1798637238442}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.460336133Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.generatedVideos arg))
                  (assoc :generatedVideos
                    (when (.isPresent (.generatedVideos arg))
                      (mapv GeneratedVideo/to-edn
                        (.get (.generatedVideos arg)))))
                (.isPresent (.raiMediaFilteredCount arg))
                  (assoc :raiMediaFilteredCount
                    (when (.isPresent (.raiMediaFilteredCount arg))
                      (.get (.raiMediaFilteredCount arg))))
                (.isPresent (.raiMediaFilteredReasons arg))
                  (assoc :raiMediaFilteredReasons
                    (when (.isPresent (.raiMediaFilteredReasons arg))
                      (seq (.get (.raiMediaFilteredReasons arg))))))]
      (global/strict! :gcp.genai.types/GenerateVideosResponse res :to-edn)
      res)))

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