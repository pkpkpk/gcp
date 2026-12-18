;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CachedContentUsageMetadata
  {:doc "Metadata on the usage of the cached content."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CachedContentUsageMetadata"
   :gcp.dev/certification
     {:base-seed 1797534572705
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534572705 :standard 1797534572706 :stress 1797534572707}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:09:33.647421021Z"}}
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
  {:post
     [(global/strict! :gcp.genai.types/CachedContentUsageMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.audioDurationSeconds arg))
        (assoc :audioDurationSeconds
          (when (.isPresent (.audioDurationSeconds arg))
            (.get (.audioDurationSeconds arg))))
      (.isPresent (.imageCount arg)) (assoc :imageCount
                                       (when (.isPresent (.imageCount arg))
                                         (.get (.imageCount arg))))
      (.isPresent (.textCount arg)) (assoc :textCount
                                      (when (.isPresent (.textCount arg))
                                        (.get (.textCount arg))))
      (.isPresent (.totalTokenCount arg)) (assoc :totalTokenCount
                                            (when (.isPresent (.totalTokenCount
                                                                arg))
                                              (.get (.totalTokenCount arg))))
      (.isPresent (.videoDurationSeconds arg))
        (assoc :videoDurationSeconds
          (when (.isPresent (.videoDurationSeconds arg))
            (.get (.videoDurationSeconds arg)))))))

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