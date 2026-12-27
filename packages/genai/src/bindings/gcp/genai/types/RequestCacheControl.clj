;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RequestCacheControl
  {:doc
     "Request-level prefix caching controls. This data type is not supported in Gemini platform."
   :file-git-sha "ea37441dd1c3c9480288cc6af232c50967cc29e0"
   :fqcn "com.google.genai.types.RequestCacheControl"
   :gcp.dev/certification
     {:base-seed 1798405708391
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405708391 :standard 1798405708392 :stress 1798405708393}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:31.099224996Z"}}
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
  {:post [(global/strict! :gcp.genai.types/RequestCacheControl % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.mode arg)) (assoc :mode
                                 (when (.isPresent (.mode arg))
                                   (RequestCacheControlMode/to-edn
                                     (.get (.mode arg))))))))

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