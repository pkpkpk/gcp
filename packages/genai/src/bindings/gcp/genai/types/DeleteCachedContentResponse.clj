;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteCachedContentResponse
  {:doc "Empty response for caches.delete method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteCachedContentResponse"
   :gcp.dev/certification
     {:base-seed 1798637224726
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637224726 :standard 1798637224727 :stress 1798637224728}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:04.731399673Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))]
      (global/strict! :gcp.genai.types/DeleteCachedContentResponse res :to-edn)
      res)))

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