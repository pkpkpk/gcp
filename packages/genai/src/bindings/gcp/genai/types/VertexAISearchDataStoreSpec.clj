;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexAISearchDataStoreSpec
  {:doc
     "Define data stores within engine to filter on in a search call and configurations for those data\nstores. For more information, see\nhttps://cloud.google.com/generative-ai-app-builder/docs/reference/rpc/google.cloud.discoveryengine.v1#datastorespec.\nThis data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VertexAISearchDataStoreSpec"
   :gcp.dev/certification
     {:base-seed 1797598521671
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598521671 :standard 1797598521672 :stress 1797598521673}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:22.514420476Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VertexAISearchDataStoreSpec
            VertexAISearchDataStoreSpec$Builder]))

(declare from-edn to-edn)

(defn ^VertexAISearchDataStoreSpec from-edn
  [arg]
  (global/strict! :gcp.genai.types/VertexAISearchDataStoreSpec arg :from-edn)
  (let [builder (VertexAISearchDataStoreSpec/builder)]
    (when (some? (get arg :dataStore))
      (.dataStore builder (get arg :dataStore)))
    (when (some? (get arg :filter)) (.filter builder (get arg :filter)))
    (.build builder)))

(defn to-edn
  [^VertexAISearchDataStoreSpec arg]
  {:post
     [(global/strict! :gcp.genai.types/VertexAISearchDataStoreSpec % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.dataStore arg)) (assoc :dataStore
                                      (when (.isPresent (.dataStore arg))
                                        (.get (.dataStore arg))))
      (.isPresent (.filter arg)) (assoc :filter
                                   (when (.isPresent (.filter arg))
                                     (.get (.filter arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Define data stores within engine to filter on in a search call and configurations for those data\nstores. For more information, see\nhttps://cloud.google.com/generative-ai-app-builder/docs/reference/rpc/google.cloud.discoveryengine.v1#datastorespec.\nThis data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VertexAISearchDataStoreSpec}
   [:dataStore
    {:optional true,
     :getter-doc
       "Full resource name of DataStore, such as Format:\n`projects/{project}/locations/{location}/collections/{collection}/dataStores/{dataStore}`",
     :setter-doc
       "Setter for dataStore.\n\n<p>dataStore: Full resource name of DataStore, such as Format:\n`projects/{project}/locations/{location}/collections/{collection}/dataStores/{dataStore}`"}
    [:string {:min 1, :gen/max 1}]]
   [:filter
    {:optional true,
     :getter-doc
       "Optional. Filter specification to filter documents in the data store specified by data_store\nfield. For more information on filtering, see\n[Filtering](https://cloud.google.com/generative-ai-app-builder/docs/filter-search-metadata)",
     :setter-doc
       "Setter for filter.\n\n<p>filter: Optional. Filter specification to filter documents in the data store specified by\ndata_store field. For more information on filtering, see\n[Filtering](https://cloud.google.com/generative-ai-app-builder/docs/filter-search-metadata)"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.VertexAISearchDataStoreSpec"
                          {:gcp.genai.types/VertexAISearchDataStoreSpec schema})