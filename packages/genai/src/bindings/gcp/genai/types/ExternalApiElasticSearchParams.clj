;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ExternalApiElasticSearchParams
  {:doc
     "The search parameters to use for the ELASTIC_SEARCH spec. This data type is not supported in\nGemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ExternalApiElasticSearchParams"
   :gcp.dev/certification
     {:base-seed 1798842837237
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842837237 :standard 1798842837238 :stress 1798842837239}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:57.242323925Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ExternalApiElasticSearchParams
            ExternalApiElasticSearchParams$Builder]))

(declare from-edn to-edn)

(defn ^ExternalApiElasticSearchParams from-edn
  [arg]
  (global/strict! :gcp.genai.types/ExternalApiElasticSearchParams arg :from-edn)
  (let [builder (ExternalApiElasticSearchParams/builder)]
    (when (some? (get arg :index)) (.index builder (get arg :index)))
    (when (some? (get arg :numHits))
      (.numHits builder (int (get arg :numHits))))
    (when (some? (get arg :searchTemplate))
      (.searchTemplate builder (get arg :searchTemplate)))
    (.build builder)))

(defn to-edn
  [^ExternalApiElasticSearchParams arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.index arg)) (assoc :index
                                            (when (.isPresent (.index arg))
                                              (.get (.index arg))))
                (.isPresent (.numHits arg)) (assoc :numHits
                                              (when (.isPresent (.numHits arg))
                                                (.get (.numHits arg))))
                (.isPresent (.searchTemplate arg))
                  (assoc :searchTemplate
                    (when (.isPresent (.searchTemplate arg))
                      (.get (.searchTemplate arg)))))]
      (global/strict! :gcp.genai.types/ExternalApiElasticSearchParams
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The search parameters to use for the ELASTIC_SEARCH spec. This data type is not supported in\nGemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ExternalApiElasticSearchParams}
   [:index
    {:optional true,
     :doc "Setter for index.\n\nindex: The ElasticSearch index to use."}
    [:string {:min 1, :gen/max 1}]]
   [:numHits
    {:optional true,
     :doc
       "Setter for numHits.\n\nnumHits: Optional. Number of hits (chunks) to request. When specified, it is passed to\nElasticsearch as the `num_hits` param."}
    :i32]
   [:searchTemplate
    {:optional true,
     :doc
       "Setter for searchTemplate.\n\nsearchTemplate: The ElasticSearch search template to use."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ExternalApiElasticSearchParams"
                          {:gcp.genai.types/ExternalApiElasticSearchParams
                             schema})