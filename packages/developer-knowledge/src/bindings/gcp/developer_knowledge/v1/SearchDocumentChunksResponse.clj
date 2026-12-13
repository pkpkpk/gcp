;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.SearchDocumentChunksResponse
  {:doc
     "<pre>\nResponse message for\n[DeveloperKnowledge.SearchDocumentChunks][google.developers.knowledge.v1.DeveloperKnowledge.SearchDocumentChunks].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.SearchDocumentChunksResponse}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.developers.knowledge.v1.SearchDocumentChunksResponse"
   :gcp.dev/certification
     {:base-seed 1797169758709
      :manifest "3e3b1b62-a116-5a3d-a366-d47cf5a317c4"
      :passed-stages
        {:smoke 1797169758709 :standard 1797169758710 :stress 1797169758711}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T13:49:19.503287031Z"}}
  (:require [gcp.developer-knowledge.v1.DocumentChunk :as DocumentChunk]
            [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 SearchDocumentChunksResponse
            SearchDocumentChunksResponse$Builder]))

(declare from-edn to-edn)

(defn ^SearchDocumentChunksResponse from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/SearchDocumentChunksResponse
                  arg
                  :from-edn)
  (let [builder (SearchDocumentChunksResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :results))
      (.addAllResults builder (mapv DocumentChunk/from-edn (get arg :results))))
    (.build builder)))

(defn to-edn
  [^SearchDocumentChunksResponse arg]
  {:post [(global/strict!
            :gcp.developer-knowledge.v1/SearchDocumentChunksResponse
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getResultsList arg))
        (assoc :results (mapv DocumentChunk/to-edn (.getResultsList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for\n[DeveloperKnowledge.SearchDocumentChunks][google.developers.knowledge.v1.DeveloperKnowledge.SearchDocumentChunks].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.SearchDocumentChunksResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/SearchDocumentChunksResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nProvides a token that can be sent as `page_token` to retrieve the next\npage.\nIf this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nProvides a token that can be sent as `page_token` to retrieve the next\npage.\nIf this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:results
    {:optional true,
     :getter-doc
       "<pre>\nContains the search results for the given query. Each\n[DocumentChunk][google.developers.knowledge.v1.DocumentChunk] in this list\ncontains a snippet of content relevant to the search query. Use the\n[DocumentChunk.parent][google.developers.knowledge.v1.DocumentChunk.parent]\nfield of each result with\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\nor\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments]\nto retrieve the full document content.\n</pre>\n\n<code>repeated .google.developers.knowledge.v1.DocumentChunk results = 1;</code>",
     :setter-doc
       "<pre>\nContains the search results for the given query. Each\n[DocumentChunk][google.developers.knowledge.v1.DocumentChunk] in this list\ncontains a snippet of content relevant to the search query. Use the\n[DocumentChunk.parent][google.developers.knowledge.v1.DocumentChunk.parent]\nfield of each result with\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\nor\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments]\nto retrieve the full document content.\n</pre>\n\n<code>repeated .google.developers.knowledge.v1.DocumentChunk results = 1;</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.developer-knowledge.v1/DocumentChunk]]])

(global/include-registry!
  "gcp.developer-knowledge.v1.SearchDocumentChunksResponse"
  {:gcp.developer-knowledge.v1/SearchDocumentChunksResponse schema})