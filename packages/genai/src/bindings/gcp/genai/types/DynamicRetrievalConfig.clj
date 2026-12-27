;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DynamicRetrievalConfig
  {:doc "Describes the options to customize dynamic retrieval."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DynamicRetrievalConfig"
   :gcp.dev/certification
     {:base-seed 1798405552080
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405552080 :standard 1798405552081 :stress 1798405552082}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:05:54.290225782Z"}}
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