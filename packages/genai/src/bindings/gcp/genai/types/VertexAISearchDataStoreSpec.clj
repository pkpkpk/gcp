;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexAISearchDataStoreSpec
  {:doc
     "Define data stores within engine to filter on in a search call and configurations for those data\nstores. For more information, see\nhttps://cloud.google.com/generative-ai-app-builder/docs/reference/rpc/google.cloud.discoveryengine.v1#datastorespec.\nThis data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VertexAISearchDataStoreSpec"
   :gcp.dev/certification
     {:base-seed 1798842837360
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842837360 :standard 1798842837361 :stress 1798842837362}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:57.364765615Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.dataStore arg)) (assoc :dataStore
                                                (when (.isPresent (.dataStore
                                                                    arg))
                                                  (.get (.dataStore arg))))
                (.isPresent (.filter arg)) (assoc :filter
                                             (when (.isPresent (.filter arg))
                                               (.get (.filter arg)))))]
      (global/strict! :gcp.genai.types/VertexAISearchDataStoreSpec res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Define data stores within engine to filter on in a search call and configurations for those data\nstores. For more information, see\nhttps://cloud.google.com/generative-ai-app-builder/docs/reference/rpc/google.cloud.discoveryengine.v1#datastorespec.\nThis data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VertexAISearchDataStoreSpec}
   [:dataStore
    {:optional true,
     :doc
       "Setter for dataStore.\n\ndataStore: Full resource name of DataStore, such as Format:\n`projects/{project}/locations/{location}/collections/{collection}/dataStores/{dataStore}`"}
    [:string {:min 1, :gen/max 1}]]
   [:filter
    {:optional true,
     :doc
       "Setter for filter.\n\nfilter: Optional. Filter specification to filter documents in the data store specified by\ndata_store field. For more information on filtering, see\n[Filtering](https://cloud.google.com/generative-ai-app-builder/docs/filter-search-metadata)"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.VertexAISearchDataStoreSpec"
                          {:gcp.genai.types/VertexAISearchDataStoreSpec schema})