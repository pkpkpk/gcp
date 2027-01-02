;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.SearchDocumentChunksResponse
  {:doc
     "Response message for\n[DeveloperKnowledge.SearchDocumentChunks][google.developers.knowledge.v1.DeveloperKnowledge.SearchDocumentChunks].\n\nProtobuf type `google.developers.knowledge.v1.SearchDocumentChunksResponse`"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.developers.knowledge.v1.SearchDocumentChunksResponse"
   :gcp.dev/certification
     {:base-seed 1798842836187
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798842836187 :standard 1798842836188 :stress 1798842836189}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.196917294Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getResultsList arg)) (assoc :results
                                              (mapv DocumentChunk/to-edn
                                                (.getResultsList arg))))]
      (global/strict! :gcp.developer-knowledge.v1/SearchDocumentChunksResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for\n[DeveloperKnowledge.SearchDocumentChunks][google.developers.knowledge.v1.DeveloperKnowledge.SearchDocumentChunks].\n\nProtobuf type `google.developers.knowledge.v1.SearchDocumentChunksResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/SearchDocumentChunksResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "Provides a token that can be sent as `page_token` to retrieve the next\npage.\nIf this field is omitted, there are no subsequent pages.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:results
    {:optional true,
     :doc
       "Contains the search results for the given query. Each\n[DocumentChunk][google.developers.knowledge.v1.DocumentChunk] in this list\ncontains a snippet of content relevant to the search query. Use the\n[DocumentChunk.parent][google.developers.knowledge.v1.DocumentChunk.parent]\nfield of each result with\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\nor\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments]\nto retrieve the full document content.\n\n`repeated .google.developers.knowledge.v1.DocumentChunk results = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.developer-knowledge.v1/DocumentChunk]]])

(global/include-registry!
  "gcp.developer-knowledge.v1.SearchDocumentChunksResponse"
  {:gcp.developer-knowledge.v1/SearchDocumentChunksResponse schema})