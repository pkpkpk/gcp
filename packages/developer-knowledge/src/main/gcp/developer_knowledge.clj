;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge
  {:gcp.dev/facade-hash "3c50f582-a20a-56b0-8985-795208adeaef"}
  (:require
   [gcp.developer-knowledge.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.developer-knowledge."
  ([] (discovery/discover 'gcp.developer-knowledge))
  ([action & args] (apply discovery/discover 'gcp.developer-knowledge action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.developer-knowledge."
  []
  (manifest/build-info 'gcp.developer-knowledge))

#!----------------------------------------------------------------------------------------------------------------------
#! QUERY https://developers.google.com/knowledge/reference/rest/v1/TopLevel/answerQuery

(defn answer-query
  "Answers a developer question grounded in indexed Google developer documentation.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.developer-knowledge/answer-query \"How do BigQuery partitioned tables work?\")
  (gcp.developer-knowledge/answer-query {:request {:query \"How do BigQuery partitioned tables work?\" :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"}})

Pitfalls:
  - Query must not exceed 2,000 Unicode characters.
  - Filter uses AIP-160 syntax and must not exceed 500 characters.
  - Map keys are camelCase (:query, :filter), not kebab-case.

Arities:
  1 arg:
    (gcp.developer-knowledge/answer-query <cmd>)
    (gcp.developer-knowledge/answer-query <request>)
    (gcp.developer-knowledge/answer-query <query>)
  2 args:
    (gcp.developer-knowledge/answer-query <client> <request>)
    (gcp.developer-knowledge/answer-query <client> <query>)

Parameters:
  <client>  :gcp.developer-knowledge.core/client — A DeveloperKnowledgeClient instance, DeveloperKnowledgeSettings map/instance, or nil for the default client.
  <cmd>     :gcp.developer-knowledge.core/AnswerQuery — {:client :gcp.developer-knowledge.core/client (opt), :op {:= :gcp.developer-knowledge.core/AnswerQuery} (opt), :request :gcp.developer-knowledge.v1/AnswerQueryRequest (req)}
  <query>   :string
  <request> :gcp.developer-knowledge.v1/AnswerQueryRequest — Request message for [DeveloperKnowledge.AnswerQuery][google.developers.knowledge.v1.DeveloperKnowledge.AnswerQuery].

Returns:
  :gcp.developer-knowledge.v1/AnswerQueryResponse.

Examples:
  ;; Answer a developer query with an optional search filter
  (gcp.developer-knowledge/answer-query {:query \"How do I query tables?\" :filter \"data_source = \\\"docs.cloud.google.com\\\"\"})

See Also:
  Validate:     (gcp.developer-knowledge/discover :validate 'answer-query [...])
  Schemas:      (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.core/AnswerQuery {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.core/client {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/AnswerQueryRequest {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/AnswerQueryResponse {:depth 2})
                (gcp.global/get-schema :gcp.developer-knowledge.core/AnswerQuery)
                (gcp.global/explain :gcp.developer-knowledge.core/AnswerQuery <args>)
  Related ops:  search-document-chunks, get-document, batch-get-documents
  Keywords:     \"Developer Knowledge answerQuery\", \"AIP-160 filter\"
  Docs:         https://developers.google.com/knowledge/reference/rest/v1/TopLevel/answerQuery"
  {:gcp/cmd :gcp.developer-knowledge.core/AnswerQuery}
  ([cmd]
   (g/check-return! (:returns core/AnswerQuery-command)
                    (core/execute! (core/->AnswerQuery [cmd]))))
  ([client request]
   (g/check-return! (:returns core/AnswerQuery-command)
                    (core/execute! (core/->AnswerQuery [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! SEARCH https://developers.google.com/knowledge/reference/rest/v1/TopLevel/searchDocumentChunks

(defn search-document-chunks
  "Searches indexed Google developer documentation and returns a lazy sequence of matching chunks.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.developer-knowledge/search-document-chunks \"BigQuery table metadata fields\")
  (gcp.developer-knowledge/search-document-chunks {:request {:query \"BigQuery table metadata fields\" :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"}})

Pitfalls:
  - Filter uses AIP-160 syntax (not regex) and must not exceed 500 characters.
  - Returns a lazy sequence over paginated responses; use (take n ...) to bound consumption.
  - Map keys are camelCase (:query, :filter, :pageSize, :pageToken).

Arities:
  1 arg:
    (gcp.developer-knowledge/search-document-chunks <cmd>)
    (gcp.developer-knowledge/search-document-chunks <request>)
    (gcp.developer-knowledge/search-document-chunks <query>)
  2 args:
    (gcp.developer-knowledge/search-document-chunks <client> <request>)
    (gcp.developer-knowledge/search-document-chunks <client> <query>)

Parameters:
  <client>  :gcp.developer-knowledge.core/client — A DeveloperKnowledgeClient instance, DeveloperKnowledgeSettings map/instance, or nil for the default client.
  <cmd>     :gcp.developer-knowledge.core/SearchDocumentChunks — {:client :gcp.developer-knowledge.core/client (opt), :op {:= :gcp.developer-knowledge.core/SearchDocumentChunks} (opt), :request :gcp.developer-knowledge.v1/SearchDocumentChunksRequest (req)}
  <query>   :string
  <request> :gcp.developer-knowledge.v1/SearchDocumentChunksRequest — Request message for [DeveloperKnowledge.SearchDocumentChunks][google.developers.knowledge.v1.DeveloperKnowledge.SearchDocumentChunks].

Returns:
  lazy-seq of :gcp.developer-knowledge.v1/DocumentChunk.

Examples:
  ;; Search document chunks using a simple query string
  (gcp.developer-knowledge/search-document-chunks \"bigquery architecture\")
  ;; Search document chunks with a request map specifying page size
  (gcp.developer-knowledge/search-document-chunks {:request {:query \"bigquery\" :pageSize 5}})

See Also:
  Validate:     (gcp.developer-knowledge/discover :validate 'search-document-chunks [...])
  Schemas:      (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.core/SearchDocumentChunks {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.core/client {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/DocumentChunk {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/SearchDocumentChunksRequest {:depth 2})
                (gcp.global/get-schema :gcp.developer-knowledge.core/SearchDocumentChunks)
                (gcp.global/explain :gcp.developer-knowledge.core/SearchDocumentChunks <args>)
  Related ops:  answer-query, get-document, batch-get-documents
  Keywords:     \"Developer Knowledge searchDocumentChunks\", \"AIP-160 uri filter\"
  Docs:         https://developers.google.com/knowledge/reference/rest/v1/TopLevel/searchDocumentChunks
                https://google.aip.dev/160"
  {:gcp/cmd :gcp.developer-knowledge.core/SearchDocumentChunks}
  ([cmd]
   (g/check-return! (:returns core/SearchDocumentChunks-command)
                    (core/execute! (core/->SearchDocumentChunks [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SearchDocumentChunks-command)
                    (core/execute! (core/->SearchDocumentChunks [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! DOCUMENTS https://developers.google.com/knowledge/reference/rest/v1/documents/get

(defn batch-get-documents
  "Retrieves up to 20 developer documentation pages in a single request.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.developer-knowledge/batch-get-documents [\"documents/docs.cloud.google.com/bigquery/docs/tables\"])
  (gcp.developer-knowledge/batch-get-documents {:request {:names [\"documents/docs.cloud.google.com/bigquery/docs/tables\"]}})

Pitfalls:
  - Each name must follow documents/{uri_without_scheme}.
  - Accepts a sequence of strings directly or a {:request {:names [...]}} command map.

Arities:
  1 arg:
    (gcp.developer-knowledge/batch-get-documents <cmd>)
    (gcp.developer-knowledge/batch-get-documents <request>)
    (gcp.developer-knowledge/batch-get-documents <names>)
  2 args:
    (gcp.developer-knowledge/batch-get-documents <client> <request>)
    (gcp.developer-knowledge/batch-get-documents <client> <names>)

Parameters:
  <client>  :gcp.developer-knowledge.core/client — A DeveloperKnowledgeClient instance, DeveloperKnowledgeSettings map/instance, or nil for the default client.
  <cmd>     :gcp.developer-knowledge.core/BatchGetDocuments — {:client :gcp.developer-knowledge.core/client (opt), :op {:= :gcp.developer-knowledge.core/BatchGetDocuments} (opt), :request :gcp.developer-knowledge.v1/BatchGetDocumentsRequest (req)}
  <names>   [:string ...]
  <request> :gcp.developer-knowledge.v1/BatchGetDocumentsRequest — Request message for [DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].

Returns:
  :gcp.developer-knowledge.v1/BatchGetDocumentsResponse.

Examples:
  ;; Batch get documents by their resource names
  (gcp.developer-knowledge/batch-get-documents [\"documents/docs.cloud.google.com/storage/docs/creating-buckets\"])

See Also:
  Validate:     (gcp.developer-knowledge/discover :validate 'batch-get-documents [...])
  Schemas:      (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.core/BatchGetDocuments {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.core/client {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/BatchGetDocumentsRequest {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/BatchGetDocumentsResponse {:depth 2})
                (gcp.global/get-schema :gcp.developer-knowledge.core/BatchGetDocuments)
                (gcp.global/explain :gcp.developer-knowledge.core/BatchGetDocuments <args>)
  Related ops:  get-document, search-document-chunks
  Docs:         https://developers.google.com/knowledge/reference/rest/v1/documents/batchGet"
  {:gcp/cmd :gcp.developer-knowledge.core/BatchGetDocuments}
  ([cmd]
   (g/check-return! (:returns core/BatchGetDocuments-command)
                    (core/execute! (core/->BatchGetDocuments [cmd]))))
  ([client request]
   (g/check-return! (:returns core/BatchGetDocuments-command)
                    (core/execute! (core/->BatchGetDocuments [client request])))))

(defn get-document
  "Retrieves a single developer documentation page by resource name.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.developer-knowledge/get-document \"documents/docs.cloud.google.com/bigquery/docs/tables\")
  (gcp.developer-knowledge/get-document {:request {:name \"documents/docs.cloud.google.com/bigquery/docs/tables\"}})

Pitfalls:
  - Document resource name must follow documents/{uri_without_scheme}.

Arities:
  1 arg:
    (gcp.developer-knowledge/get-document <cmd>)
    (gcp.developer-knowledge/get-document <request>)
    (gcp.developer-knowledge/get-document <documentName>)
    (gcp.developer-knowledge/get-document <name>)
  2 args:
    (gcp.developer-knowledge/get-document <client> <request>)
    (gcp.developer-knowledge/get-document <client> <documentName>)
    (gcp.developer-knowledge/get-document <client> <name>)

Parameters:
  <client>       :gcp.developer-knowledge.core/client — A DeveloperKnowledgeClient instance, DeveloperKnowledgeSettings map/instance, or nil for the default client.
  <cmd>          :gcp.developer-knowledge.core/GetDocument — {:client :gcp.developer-knowledge.core/client (opt), :op {:= :gcp.developer-knowledge.core/GetDocument} (opt), :request :gcp.developer-knowledge.v1/GetDocumentRequest (req)}
  <documentName> :gcp.developer-knowledge.v1/DocumentName
  <name>         :string
  <request>      :gcp.developer-knowledge.v1/GetDocumentRequest — Request message for [DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument].

Returns:
  :gcp.developer-knowledge.v1/Document.

Examples:
  ;; Retrieve a document by name using default client
  (gcp.developer-knowledge/get-document \"documents/docs.cloud.google.com/storage/docs/creating-buckets\")
  ;; Retrieve a document with an explicit view setting
  (gcp.developer-knowledge/get-document {:name \"documents/docs.cloud.google.com/storage/docs/creating-buckets\" :view \"DOCUMENT_VIEW_FULL\"})

See Also:
  Validate:     (gcp.developer-knowledge/discover :validate 'get-document [...])
  Schemas:      (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.core/GetDocument {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.core/client {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/Document {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/DocumentName {:depth 2})
                (gcp.developer-knowledge/discover :schema :gcp.developer-knowledge.v1/GetDocumentRequest {:depth 2})
                (gcp.global/get-schema :gcp.developer-knowledge.core/GetDocument)
                (gcp.global/explain :gcp.developer-knowledge.core/GetDocument <args>)
  Related ops:  batch-get-documents, search-document-chunks
  Docs:         https://developers.google.com/knowledge/reference/rest/v1/documents/get"
  {:gcp/cmd :gcp.developer-knowledge.core/GetDocument}
  ([cmd]
   (g/check-return! (:returns core/GetDocument-command)
                    (core/execute! (core/->GetDocument [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetDocument-command)
                    (core/execute! (core/->GetDocument [client request])))))
