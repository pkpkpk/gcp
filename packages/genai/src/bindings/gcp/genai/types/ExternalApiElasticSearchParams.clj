;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ExternalApiElasticSearchParams
  {:doc
     "The search parameters to use for the ELASTIC_SEARCH spec. This data type is not supported in\nGemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ExternalApiElasticSearchParams"
   :gcp.dev/certification
     {:base-seed 1797534241262
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534241262 :standard 1797534241263 :stress 1797534241264}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:02.140902179Z"}}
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