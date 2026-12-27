;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GetCachedContentConfig
  {:doc "Optional parameters for caches.get method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GetCachedContentConfig"
   :gcp.dev/certification
     {:base-seed 1798406172511
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406172511 :standard 1798406172512 :stress 1798406172513}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:16:14.902768828Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types GetCachedContentConfig
            GetCachedContentConfig$Builder]))

(declare from-edn to-edn)

(defn ^GetCachedContentConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GetCachedContentConfig arg :from-edn)
  (let [builder (GetCachedContentConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^GetCachedContentConfig arg]
  {:post [(global/strict! :gcp.genai.types/GetCachedContentConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for caches.get method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GetCachedContentConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.GetCachedContentConfig"
                          {:gcp.genai.types/GetCachedContentConfig schema})