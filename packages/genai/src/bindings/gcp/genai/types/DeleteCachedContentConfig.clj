;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteCachedContentConfig
  {:doc "Optional parameters for caches.delete method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteCachedContentConfig"
   :gcp.dev/certification
     {:base-seed 1797534700083
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534700083 :standard 1797534700084 :stress 1797534700085}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:41.050714071Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteCachedContentConfig
            DeleteCachedContentConfig$Builder]))

(declare from-edn to-edn)

(defn ^DeleteCachedContentConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteCachedContentConfig arg :from-edn)
  (let [builder (DeleteCachedContentConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^DeleteCachedContentConfig arg]
  {:post
     [(global/strict! :gcp.genai.types/DeleteCachedContentConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for caches.delete method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteCachedContentConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.DeleteCachedContentConfig"
                          {:gcp.genai.types/DeleteCachedContentConfig schema})