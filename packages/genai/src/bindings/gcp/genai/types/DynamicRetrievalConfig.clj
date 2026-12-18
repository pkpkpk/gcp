;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DynamicRetrievalConfig
  {:doc "Describes the options to customize dynamic retrieval."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DynamicRetrievalConfig"
   :gcp.dev/certification
     {:base-seed 1797599768755
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599768755 :standard 1797599768756 :stress 1797599768757}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:09.660335912Z"}}
  (:require [gcp.genai.types.DynamicRetrievalConfigMode :as
             DynamicRetrievalConfigMode]
            [gcp.global :as global])
  (:import [com.google.genai.types DynamicRetrievalConfig
            DynamicRetrievalConfig$Builder]))

(declare from-edn to-edn)

(defn ^DynamicRetrievalConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/DynamicRetrievalConfig arg :from-edn)
  (let [builder (DynamicRetrievalConfig/builder)]
    (when (some? (get arg :dynamicThreshold))
      (.dynamicThreshold builder (float (get arg :dynamicThreshold))))
    (when (some? (get arg :mode))
      (.mode builder (DynamicRetrievalConfigMode/from-edn (get arg :mode))))
    (.build builder)))

(defn to-edn
  [^DynamicRetrievalConfig arg]
  {:post [(global/strict! :gcp.genai.types/DynamicRetrievalConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.dynamicThreshold arg)) (assoc :dynamicThreshold
                                             (when (.isPresent
                                                     (.dynamicThreshold arg))
                                               (.get (.dynamicThreshold arg))))
      (.isPresent (.mode arg)) (assoc :mode
                                 (when (.isPresent (.mode arg))
                                   (DynamicRetrievalConfigMode/to-edn
                                     (.get (.mode arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Describes the options to customize dynamic retrieval.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DynamicRetrievalConfig}
   [:dynamicThreshold
    {:optional true,
     :getter-doc
       "Optional. The threshold to be used in dynamic retrieval. If not set, a system default value is\nused.",
     :setter-doc
       "Setter for dynamicThreshold.\n\n<p>dynamicThreshold: Optional. The threshold to be used in dynamic retrieval. If not set, a\nsystem default value is used."}
    :f32]
   [:mode
    {:optional true,
     :getter-doc "The mode of the predictor to be used in dynamic retrieval.",
     :setter-doc
       "Setter for mode.\n\n<p>mode: The mode of the predictor to be used in dynamic retrieval."}
    :gcp.genai.types/DynamicRetrievalConfigMode]])

(global/include-registry! "gcp.genai.types.DynamicRetrievalConfig"
                          {:gcp.genai.types/DynamicRetrievalConfig schema})