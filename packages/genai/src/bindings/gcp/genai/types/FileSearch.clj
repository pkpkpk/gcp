;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileSearch
  {:doc
     "The FileSearch tool that retrieves knowledge from Semantic Retrieval corpora. Files are imported\nto Semantic Retrieval corpora using the ImportFile API. This data type is not supported in Gemini\nplatform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.FileSearch"
   :gcp.dev/certification
     {:base-seed 1797534339335
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534339335 :standard 1797534339336 :stress 1797534339337}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:40.205347595Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FileSearch FileSearch$Builder]))

(declare from-edn to-edn)

(defn ^FileSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/FileSearch arg :from-edn)
  (let [builder (FileSearch/builder)]
    (when (seq (get arg :fileSearchStoreNames))
      (.fileSearchStoreNames builder (seq (get arg :fileSearchStoreNames))))
    (when (some? (get arg :metadataFilter))
      (.metadataFilter builder (get arg :metadataFilter)))
    (when (some? (get arg :topK)) (.topK builder (int (get arg :topK))))
    (.build builder)))

(defn to-edn
  [^FileSearch arg]
  {:post [(global/strict! :gcp.genai.types/FileSearch % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.fileSearchStoreNames arg))
        (assoc :fileSearchStoreNames
          (when (.isPresent (.fileSearchStoreNames arg))
            (seq (.get (.fileSearchStoreNames arg)))))
      (.isPresent (.metadataFilter arg)) (assoc :metadataFilter
                                           (when (.isPresent (.metadataFilter
                                                               arg))
                                             (.get (.metadataFilter arg))))
      (.isPresent (.topK arg))
        (assoc :topK (when (.isPresent (.topK arg)) (.get (.topK arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The FileSearch tool that retrieves knowledge from Semantic Retrieval corpora. Files are imported\nto Semantic Retrieval corpora using the ImportFile API. This data type is not supported in Gemini\nplatform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FileSearch}
   [:fileSearchStoreNames
    {:optional true,
     :getter-doc
       "Required. The names of the file_search_stores to retrieve from. Example:\n`fileSearchStores/my-file-search-store-123`",
     :setter-doc
       "Setter for fileSearchStoreNames.\n\n<p>fileSearchStoreNames: Required. The names of the file_search_stores to retrieve from.\nExample: `fileSearchStores/my-file-search-store-123`"}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:metadataFilter
    {:optional true,
     :getter-doc
       "Optional. Metadata filter to apply to the semantic retrieval documents and chunks.",
     :setter-doc
       "Setter for metadataFilter.\n\n<p>metadataFilter: Optional. Metadata filter to apply to the semantic retrieval documents and\nchunks."}
    [:string {:min 1, :gen/max 1}]]
   [:topK
    {:optional true,
     :getter-doc
       "Optional. The number of semantic retrieval chunks to retrieve.",
     :setter-doc
       "Setter for topK.\n\n<p>topK: Optional. The number of semantic retrieval chunks to retrieve."}
    :i32]])

(global/include-registry! "gcp.genai.types.FileSearch"
                          {:gcp.genai.types/FileSearch schema})