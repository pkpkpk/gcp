;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RetrievalConfig
  {:doc "Retrieval config."
   :file-git-sha "bf99a9215fe6035a702091263ab89bdea204f77e"
   :fqcn "com.google.genai.types.RetrievalConfig"
   :gcp.dev/certification
     {:base-seed 1798637220382
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220382 :standard 1798637220383 :stress 1798637220384}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.386449870Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.LatLng :as LatLng]
            [gcp.global :as global])
  (:import [com.google.genai.types RetrievalConfig RetrievalConfig$Builder]))

(declare from-edn to-edn)

(defn ^RetrievalConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/RetrievalConfig arg :from-edn)
  (let [builder (RetrievalConfig/builder)]
    (when (some? (get arg :languageCode))
      (.languageCode builder (get arg :languageCode)))
    (when (some? (get arg :latLng))
      (.latLng builder (LatLng/from-edn (get arg :latLng))))
    (.build builder)))

(defn to-edn
  [^RetrievalConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.languageCode arg))
                  (assoc :languageCode
                    (when (.isPresent (.languageCode arg))
                      (.get (.languageCode arg))))
                (.isPresent (.latLng arg)) (assoc :latLng
                                             (when (.isPresent (.latLng arg))
                                               (LatLng/to-edn (.get (.latLng
                                                                      arg))))))]
      (global/strict! :gcp.genai.types/RetrievalConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Retrieval config.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RetrievalConfig}
   [:languageCode
    {:optional true,
     :getter-doc "The language code of the user.",
     :setter-doc
       "Setter for languageCode.\n\n<p>languageCode: The language code of the user."}
    [:string {:min 1, :gen/max 1}]]
   [:latLng
    {:optional true,
     :getter-doc "The location of the user.",
     :setter-doc "Setter for latLng.\n\n<p>latLng: The location of the user."}
    :gcp.genai.types/LatLng]])

(global/include-registry! "gcp.genai.types.RetrievalConfig"
                          {:gcp.genai.types/RetrievalConfig schema})