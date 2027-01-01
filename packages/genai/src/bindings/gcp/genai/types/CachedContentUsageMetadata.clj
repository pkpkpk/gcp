;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CachedContentUsageMetadata
  {:doc "Metadata on the usage of the cached content."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CachedContentUsageMetadata"
   :gcp.dev/certification
     {:base-seed 1798637236238
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637236238 :standard 1798637236239 :stress 1798637236240}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:16.243404273Z"}}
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
     :getter-doc
       "Duration of audio in seconds. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for audioDurationSeconds.\n\n<p>audioDurationSeconds: Duration of audio in seconds. This field is not supported in Gemini\nAPI."}
    :i32]
   [:imageCount
    {:optional true,
     :getter-doc "Number of images. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for imageCount.\n\n<p>imageCount: Number of images. This field is not supported in Gemini API."}
    :i32]
   [:textCount
    {:optional true,
     :getter-doc
       "Number of text characters. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for textCount.\n\n<p>textCount: Number of text characters. This field is not supported in Gemini API."}
    :i32]
   [:totalTokenCount
    {:optional true,
     :getter-doc "Total number of tokens that the cached content consumes.",
     :setter-doc
       "Setter for totalTokenCount.\n\n<p>totalTokenCount: Total number of tokens that the cached content consumes."}
    :i32]
   [:videoDurationSeconds
    {:optional true,
     :getter-doc
       "Duration of video in seconds. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for videoDurationSeconds.\n\n<p>videoDurationSeconds: Duration of video in seconds. This field is not supported in Gemini\nAPI."}
    :i32]])

(global/include-registry! "gcp.genai.types.CachedContentUsageMetadata"
                          {:gcp.genai.types/CachedContentUsageMetadata schema})