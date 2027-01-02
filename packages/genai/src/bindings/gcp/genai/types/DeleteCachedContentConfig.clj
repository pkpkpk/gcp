;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteCachedContentConfig
  {:doc "Optional parameters for caches.delete method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteCachedContentConfig"
   :gcp.dev/certification
     {:base-seed 1798842864973
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842864973 :standard 1798842864974 :stress 1798842864975}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:24.983942970Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/DeleteCachedContentConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for caches.delete method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteCachedContentConfig}
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.DeleteCachedContentConfig"
                          {:gcp.genai.types/DeleteCachedContentConfig schema})