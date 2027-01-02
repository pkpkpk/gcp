;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CachedContentUsageMetadata
  {:doc "Metadata on the usage of the cached content."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CachedContentUsageMetadata"
   :gcp.dev/certification
     {:base-seed 1798842856951
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842856951 :standard 1798842856952 :stress 1798842856953}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:16.956800838Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types CachedContentUsageMetadata
            CachedContentUsageMetadata$Builder]))

(declare from-edn to-edn)

(defn ^CachedContentUsageMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/CachedContentUsageMetadata arg :from-edn)
  (let [builder (CachedContentUsageMetadata/builder)]
    (when (some? (get arg :audioDurationSeconds))
      (.audioDurationSeconds builder (int (get arg :audioDurationSeconds))))
    (when (some? (get arg :imageCount))
      (.imageCount builder (int (get arg :imageCount))))
    (when (some? (get arg :textCount))
      (.textCount builder (int (get arg :textCount))))
    (when (some? (get arg :totalTokenCount))
      (.totalTokenCount builder (int (get arg :totalTokenCount))))
    (when (some? (get arg :videoDurationSeconds))
      (.videoDurationSeconds builder (int (get arg :videoDurationSeconds))))
    (.build builder)))

(defn to-edn
  [^CachedContentUsageMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.audioDurationSeconds arg))
                  (assoc :audioDurationSeconds
                    (when (.isPresent (.audioDurationSeconds arg))
                      (.get (.audioDurationSeconds arg))))
                (.isPresent (.imageCount arg)) (assoc :imageCount
                                                 (when (.isPresent (.imageCount
                                                                     arg))
                                                   (.get (.imageCount arg))))
                (.isPresent (.textCount arg)) (assoc :textCount
                                                (when (.isPresent (.textCount
                                                                    arg))
                                                  (.get (.textCount arg))))
                (.isPresent (.totalTokenCount arg))
                  (assoc :totalTokenCount
                    (when (.isPresent (.totalTokenCount arg))
                      (.get (.totalTokenCount arg))))
                (.isPresent (.videoDurationSeconds arg))
                  (assoc :videoDurationSeconds
                    (when (.isPresent (.videoDurationSeconds arg))
                      (.get (.videoDurationSeconds arg)))))]
      (global/strict! :gcp.genai.types/CachedContentUsageMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Metadata on the usage of the cached content.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CachedContentUsageMetadata}
   [:audioDurationSeconds
    {:optional true,
     :doc
       "Setter for audioDurationSeconds.\n\naudioDurationSeconds: Duration of audio in seconds. This field is not supported in Gemini\nAPI."}
    :i32]
   [:imageCount
    {:optional true,
     :doc
       "Setter for imageCount.\n\nimageCount: Number of images. This field is not supported in Gemini API."}
    :i32]
   [:textCount
    {:optional true,
     :doc
       "Setter for textCount.\n\ntextCount: Number of text characters. This field is not supported in Gemini API."}
    :i32]
   [:totalTokenCount
    {:optional true,
     :doc
       "Setter for totalTokenCount.\n\ntotalTokenCount: Total number of tokens that the cached content consumes."}
    :i32]
   [:videoDurationSeconds
    {:optional true,
     :doc
       "Setter for videoDurationSeconds.\n\nvideoDurationSeconds: Duration of video in seconds. This field is not supported in Gemini\nAPI."}
    :i32]])

(global/include-registry! "gcp.genai.types.CachedContentUsageMetadata"
                          {:gcp.genai.types/CachedContentUsageMetadata schema})