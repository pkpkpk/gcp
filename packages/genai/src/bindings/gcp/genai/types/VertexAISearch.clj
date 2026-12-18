;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexAISearch
  {:doc
     "Retrieve from Vertex AI Search datastore or engine for grounding. datastore and engine are\nmutually exclusive. See https://cloud.google.com/products/agent-builder. This data type is not\nsupported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VertexAISearch"
   :gcp.dev/certification
     {:base-seed 1797598524360
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598524360 :standard 1797598524361 :stress 1797598524362}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:25.196044721Z"}}
  (:require [gcp.genai.types.VertexAISearchDataStoreSpec :as
             VertexAISearchDataStoreSpec]
            [gcp.global :as global])
  (:import [com.google.genai.types VertexAISearch VertexAISearch$Builder]))

(declare from-edn to-edn)

(defn ^VertexAISearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/VertexAISearch arg :from-edn)
  (let [builder (VertexAISearch/builder)]
    (when (seq (get arg :dataStoreSpecs))
      (.dataStoreSpecs builder
                       (mapv VertexAISearchDataStoreSpec/from-edn
                         (get arg :dataStoreSpecs))))
    (when (some? (get arg :datastore))
      (.datastore builder (get arg :datastore)))
    (when (some? (get arg :engine)) (.engine builder (get arg :engine)))
    (when (some? (get arg :filter)) (.filter builder (get arg :filter)))
    (when (some? (get arg :maxResults))
      (.maxResults builder (int (get arg :maxResults))))
    (.build builder)))

(defn to-edn
  [^VertexAISearch arg]
  {:post [(global/strict! :gcp.genai.types/VertexAISearch % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.dataStoreSpecs arg))
        (assoc :dataStoreSpecs
          (when (.isPresent (.dataStoreSpecs arg))
            (mapv VertexAISearchDataStoreSpec/to-edn
              (.get (.dataStoreSpecs arg)))))
      (.isPresent (.datastore arg)) (assoc :datastore
                                      (when (.isPresent (.datastore arg))
                                        (.get (.datastore arg))))
      (.isPresent (.engine arg))
        (assoc :engine (when (.isPresent (.engine arg)) (.get (.engine arg))))
      (.isPresent (.filter arg))
        (assoc :filter (when (.isPresent (.filter arg)) (.get (.filter arg))))
      (.isPresent (.maxResults arg)) (assoc :maxResults
                                       (when (.isPresent (.maxResults arg))
                                         (.get (.maxResults arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Retrieve from Vertex AI Search datastore or engine for grounding. datastore and engine are\nmutually exclusive. See https://cloud.google.com/products/agent-builder. This data type is not\nsupported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VertexAISearch}
   [:dataStoreSpecs
    {:optional true,
     :getter-doc
       "Specifications that define the specific DataStores to be searched, along with configurations\nfor those data stores. This is only considered for Engines with multiple data stores. It should\nonly be set if engine is used.",
     :setter-doc
       "Setter for dataStoreSpecs.\n\n<p>dataStoreSpecs: Specifications that define the specific DataStores to be searched, along\nwith configurations for those data stores. This is only considered for Engines with multiple\ndata stores. It should only be set if engine is used."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/VertexAISearchDataStoreSpec]]
   [:datastore
    {:optional true,
     :getter-doc
       "Optional. Fully-qualified Vertex AI Search data store resource ID. Format:\n`projects/{project}/locations/{location}/collections/{collection}/dataStores/{dataStore}`",
     :setter-doc
       "Setter for datastore.\n\n<p>datastore: Optional. Fully-qualified Vertex AI Search data store resource ID. Format:\n`projects/{project}/locations/{location}/collections/{collection}/dataStores/{dataStore}`"}
    [:string {:min 1, :gen/max 1}]]
   [:engine
    {:optional true,
     :getter-doc
       "Optional. Fully-qualified Vertex AI Search engine resource ID. Format:\n`projects/{project}/locations/{location}/collections/{collection}/engines/{engine}`",
     :setter-doc
       "Setter for engine.\n\n<p>engine: Optional. Fully-qualified Vertex AI Search engine resource ID. Format:\n`projects/{project}/locations/{location}/collections/{collection}/engines/{engine}`"}
    [:string {:min 1, :gen/max 1}]]
   [:filter
    {:optional true,
     :getter-doc "Optional. Filter strings to be passed to the search API.",
     :setter-doc
       "Setter for filter.\n\n<p>filter: Optional. Filter strings to be passed to the search API."}
    [:string {:min 1, :gen/max 1}]]
   [:maxResults
    {:optional true,
     :getter-doc
       "Optional. Number of search results to return per query. The default value is 10. The maximumm\nallowed value is 10.",
     :setter-doc
       "Setter for maxResults.\n\n<p>maxResults: Optional. Number of search results to return per query. The default value is\n10. The maximumm allowed value is 10."}
    :i32]])

(global/include-registry! "gcp.genai.types.VertexAISearch"
                          {:gcp.genai.types/VertexAISearch schema})