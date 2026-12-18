;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ExternalApi
  {:doc
     "Retrieve from data source powered by external API for grounding. The external API is not owned by\nGoogle, but need to follow the pre-defined API spec. This data type is not supported in Gemini\nAPI."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ExternalApi"
   :gcp.dev/certification
     {:base-seed 1797534244338
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534244338 :standard 1797534244339 :stress 1797534244340}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:05.218638131Z"}}
  (:require [gcp.genai.types.ApiAuth :as ApiAuth]
            [gcp.genai.types.ApiSpec :as ApiSpec]
            [gcp.genai.types.AuthConfig :as AuthConfig]
            [gcp.genai.types.ExternalApiElasticSearchParams :as
             ExternalApiElasticSearchParams]
            [gcp.genai.types.ExternalApiSimpleSearchParams :as
             ExternalApiSimpleSearchParams]
            [gcp.global :as global])
  (:import [com.google.genai.types ExternalApi ExternalApi$Builder]))

(declare from-edn to-edn)

(defn ^ExternalApi from-edn
  [arg]
  (global/strict! :gcp.genai.types/ExternalApi arg :from-edn)
  (let [builder (ExternalApi/builder)]
    (when (some? (get arg :apiAuth))
      (.apiAuth builder (ApiAuth/from-edn (get arg :apiAuth))))
    (when (some? (get arg :apiSpec))
      (.apiSpec builder (ApiSpec/from-edn (get arg :apiSpec))))
    (when (some? (get arg :authConfig))
      (.authConfig builder (AuthConfig/from-edn (get arg :authConfig))))
    (when (some? (get arg :elasticSearchParams))
      (.elasticSearchParams builder
                            (ExternalApiElasticSearchParams/from-edn
                              (get arg :elasticSearchParams))))
    (when (some? (get arg :endpoint)) (.endpoint builder (get arg :endpoint)))
    (when (some? (get arg :simpleSearchParams))
      (.simpleSearchParams builder
                           (ExternalApiSimpleSearchParams/from-edn
                             (get arg :simpleSearchParams))))
    (.build builder)))

(defn to-edn
  [^ExternalApi arg]
  {:post [(global/strict! :gcp.genai.types/ExternalApi % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.apiAuth arg)) (assoc :apiAuth
                                    (when (.isPresent (.apiAuth arg))
                                      (ApiAuth/to-edn (.get (.apiAuth arg)))))
      (.isPresent (.apiSpec arg)) (assoc :apiSpec
                                    (when (.isPresent (.apiSpec arg))
                                      (ApiSpec/to-edn (.get (.apiSpec arg)))))
      (.isPresent (.authConfig arg)) (assoc :authConfig
                                       (when (.isPresent (.authConfig arg))
                                         (AuthConfig/to-edn (.get (.authConfig
                                                                    arg)))))
      (.isPresent (.elasticSearchParams arg))
        (assoc :elasticSearchParams
          (when (.isPresent (.elasticSearchParams arg))
            (ExternalApiElasticSearchParams/to-edn (.get (.elasticSearchParams
                                                           arg)))))
      (.isPresent (.endpoint arg)) (assoc :endpoint
                                     (when (.isPresent (.endpoint arg))
                                       (.get (.endpoint arg))))
      (.isPresent (.simpleSearchParams arg))
        (assoc :simpleSearchParams
          (when (.isPresent (.simpleSearchParams arg))
            (ExternalApiSimpleSearchParams/to-edn (.get (.simpleSearchParams
                                                          arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Retrieve from data source powered by external API for grounding. The external API is not owned by\nGoogle, but need to follow the pre-defined API spec. This data type is not supported in Gemini\nAPI.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ExternalApi}
   [:apiAuth
    {:optional true,
     :getter-doc
       "The authentication config to access the API. Deprecated. Please use auth_config instead.",
     :setter-doc
       "Setter for apiAuth.\n\n<p>apiAuth: The authentication config to access the API. Deprecated. Please use auth_config\ninstead."}
    :gcp.genai.types/ApiAuth]
   [:apiSpec
    {:optional true,
     :getter-doc "The API spec that the external API implements.",
     :setter-doc
       "Setter for apiSpec.\n\n<p>apiSpec: The API spec that the external API implements."}
    :gcp.genai.types/ApiSpec]
   [:authConfig
    {:optional true,
     :getter-doc "The authentication config to access the API.",
     :setter-doc
       "Setter for authConfig.\n\n<p>authConfig: The authentication config to access the API."}
    :gcp.genai.types/AuthConfig]
   [:elasticSearchParams
    {:optional true,
     :getter-doc "Parameters for the elastic search API.",
     :setter-doc
       "Setter for elasticSearchParams.\n\n<p>elasticSearchParams: Parameters for the elastic search API."}
    :gcp.genai.types/ExternalApiElasticSearchParams]
   [:endpoint
    {:optional true,
     :getter-doc
       "The endpoint of the external API. The system will call the API at this endpoint to retrieve the\ndata for grounding. Example: https://acme.com:443/search",
     :setter-doc
       "Setter for endpoint.\n\n<p>endpoint: The endpoint of the external API. The system will call the API at this endpoint\nto retrieve the data for grounding. Example: https://acme.com:443/search"}
    [:string {:min 1, :gen/max 1}]]
   [:simpleSearchParams
    {:optional true,
     :getter-doc "Parameters for the simple search API.",
     :setter-doc
       "Setter for simpleSearchParams.\n\n<p>simpleSearchParams: Parameters for the simple search API."}
    :gcp.genai.types/ExternalApiSimpleSearchParams]])

(global/include-registry! "gcp.genai.types.ExternalApi"
                          {:gcp.genai.types/ExternalApi schema})