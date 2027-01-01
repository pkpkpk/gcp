;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RequestCacheControl
  {:doc
     "Request-level prefix caching controls. This data type is not supported in Gemini platform."
   :file-git-sha "ea37441dd1c3c9480288cc6af232c50967cc29e0"
   :fqcn "com.google.genai.types.RequestCacheControl"
   :gcp.dev/certification
     {:base-seed 1798637225814
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225814 :standard 1798637225815 :stress 1798637225816}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.817439699Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.RequestCacheControlMode :as
             RequestCacheControlMode]
            [gcp.global :as global])
  (:import [com.google.genai.types RequestCacheControl
            RequestCacheControl$Builder]))

(declare from-edn to-edn)

(defn ^RequestCacheControl from-edn
  [arg]
  (global/strict! :gcp.genai.types/RequestCacheControl arg :from-edn)
  (let [builder (RequestCacheControl/builder)]
    (when (some? (get arg :mode))
      (.mode builder (RequestCacheControlMode/from-edn (get arg :mode))))
    (.build builder)))

(defn to-edn
  [^RequestCacheControl arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.mode arg)) (assoc :mode
                                           (when (.isPresent (.mode arg))
                                             (RequestCacheControlMode/to-edn
                                               (.get (.mode arg))))))]
      (global/strict! :gcp.genai.types/RequestCacheControl res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request-level prefix caching controls. This data type is not supported in Gemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RequestCacheControl}
   [:mode
    {:optional true,
     :getter-doc
       "Required. Request-level prefix caching mode. Omitting `cache_control` applies the project or\nplatform default.",
     :setter-doc
       "Setter for mode.\n\n<p>mode: Required. Request-level prefix caching mode. Omitting `cache_control` applies the\nproject or platform default."}
    :gcp.genai.types/RequestCacheControlMode]])

(global/include-registry! "gcp.genai.types.RequestCacheControl"
                          {:gcp.genai.types/RequestCacheControl schema})