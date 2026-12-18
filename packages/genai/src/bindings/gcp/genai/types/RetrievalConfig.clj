;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RetrievalConfig
  {:doc "Retrieval config."
   :file-git-sha "bf99a9215fe6035a702091263ab89bdea204f77e"
   :fqcn "com.google.genai.types.RetrievalConfig"
   :gcp.dev/certification
     {:base-seed 1797534270940
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534270940 :standard 1797534270941 :stress 1797534270942}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:31.867313577Z"}}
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
  {:post [(global/strict! :gcp.genai.types/RetrievalConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.languageCode arg)) (assoc :languageCode
                                         (when (.isPresent (.languageCode arg))
                                           (.get (.languageCode arg))))
      (.isPresent (.latLng arg)) (assoc :latLng
                                   (when (.isPresent (.latLng arg))
                                     (LatLng/to-edn (.get (.latLng arg))))))))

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