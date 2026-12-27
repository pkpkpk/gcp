;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexAISearchDataStoreSpec
  {:doc
     "Define data stores within engine to filter on in a search call and configurations for those data\nstores. For more information, see\nhttps://cloud.google.com/generative-ai-app-builder/docs/reference/rpc/google.cloud.discoveryengine.v1#datastorespec.\nThis data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VertexAISearchDataStoreSpec"
   :gcp.dev/certification
     {:base-seed 1798405279825
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405279825 :standard 1798405279826 :stress 1798405279827}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:22.295523883Z"}}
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