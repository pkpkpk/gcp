;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteCachedContentResponse
  {:doc "Empty response for caches.delete method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteCachedContentResponse"
   :gcp.dev/certification
     {:base-seed 1797534383375
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534383375 :standard 1797534383376 :stress 1797534383377}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:24.315130628Z"}}
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteCachedContentResponse
            DeleteCachedContentResponse$Builder]))

(declare from-edn to-edn)

(defn ^DeleteCachedContentResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteCachedContentResponse arg :from-edn)
  (let [builder (DeleteCachedContentResponse/builder)]
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^DeleteCachedContentResponse arg]
  {:post
     [(global/strict! :gcp.genai.types/DeleteCachedContentResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Empty response for caches.delete method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteCachedContentResponse}
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.DeleteCachedContentResponse"
                          {:gcp.genai.types/DeleteCachedContentResponse schema})