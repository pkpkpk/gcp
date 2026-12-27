;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteModelResponse
  {:doc ""
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.DeleteModelResponse"
   :gcp.dev/certification
     {:base-seed 1798406417104
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406417104 :standard 1798406417105 :stress 1798406417106}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:20:19.498488113Z"}}
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteModelResponse
            DeleteModelResponse$Builder]))

(declare from-edn to-edn)

(defn ^DeleteModelResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteModelResponse arg :from-edn)
  (let [builder (DeleteModelResponse/builder)]
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^DeleteModelResponse arg]
  {:post [(global/strict! :gcp.genai.types/DeleteModelResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteModelResponse}
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.DeleteModelResponse"
                          {:gcp.genai.types/DeleteModelResponse schema})