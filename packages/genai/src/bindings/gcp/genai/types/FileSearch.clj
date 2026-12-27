;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileSearch
  {:doc
     "The FileSearch tool that retrieves knowledge from Semantic Retrieval corpora. Files are imported\nto Semantic Retrieval corpora using the ImportFile API. This data type is not supported in Gemini\nplatform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.FileSearch"
   :gcp.dev/certification
     {:base-seed 1798405502847
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405502847 :standard 1798405502848 :stress 1798405502849}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:05:05.019821900Z"}}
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