;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ExternalApiElasticSearchParams
  {:doc
     "The search parameters to use for the ELASTIC_SEARCH spec. This data type is not supported in\nGemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ExternalApiElasticSearchParams"
   :gcp.dev/certification
     {:base-seed 1798405270711
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405270711 :standard 1798405270712 :stress 1798405270713}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:12.893471910Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ExternalApiElasticSearchParams
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.index arg))
        (assoc :index (when (.isPresent (.index arg)) (.get (.index arg))))
      (.isPresent (.numHits arg)) (assoc :numHits
                                    (when (.isPresent (.numHits arg))
                                      (.get (.numHits arg))))
      (.isPresent (.searchTemplate arg)) (assoc :searchTemplate
                                           (when (.isPresent (.searchTemplate
                                                               arg))
                                             (.get (.searchTemplate arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The search parameters to use for the ELASTIC_SEARCH spec. This data type is not supported in\nGemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ExternalApiElasticSearchParams}
   [:index
    {:optional true,
     :getter-doc "The ElasticSearch index to use.",
     :setter-doc
       "Setter for index.\n\n<p>index: The ElasticSearch index to use."}
    [:string {:min 1, :gen/max 1}]]
   [:numHits
    {:optional true,
     :getter-doc
       "Optional. Number of hits (chunks) to request. When specified, it is passed to Elasticsearch as\nthe `num_hits` param.",
     :setter-doc
       "Setter for numHits.\n\n<p>numHits: Optional. Number of hits (chunks) to request. When specified, it is passed to\nElasticsearch as the `num_hits` param."}
    :i32]
   [:searchTemplate
    {:optional true,
     :getter-doc "The ElasticSearch search template to use.",
     :setter-doc
       "Setter for searchTemplate.\n\n<p>searchTemplate: The ElasticSearch search template to use."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ExternalApiElasticSearchParams"
                          {:gcp.genai.types/ExternalApiElasticSearchParams
                             schema})