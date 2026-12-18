;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RequestCacheControl
  {:doc
     "Request-level prefix caching controls.\n\n<p>This data type is not supported in Gemini platform."
   :file-git-sha "a955c64ab69a3429e13de759fc332fb7984fd05c"
   :fqcn "com.google.genai.types.RequestCacheControl"
   :gcp.dev/certification
     {:base-seed 1797534432002
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534432002 :standard 1797534432003 :stress 1797534432004}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:12.869779583Z"}}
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
      "Request-level prefix caching controls.\n\n<p>This data type is not supported in Gemini platform.",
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