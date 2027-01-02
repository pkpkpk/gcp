;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.SearchDocumentChunksRequest
  {:doc
     "Request message for\n[DeveloperKnowledge.SearchDocumentChunks][google.developers.knowledge.v1.DeveloperKnowledge.SearchDocumentChunks].\n\nProtobuf type `google.developers.knowledge.v1.SearchDocumentChunksRequest`"
   :file-git-sha "5ef03d05e3e6b46a41e21fc24677de6d547df2bf"
   :fqcn "com.google.developers.knowledge.v1.SearchDocumentChunksRequest"
   :gcp.dev/certification
     {:base-seed 1798842835777
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798842835777 :standard 1798842835778 :stress 1798842835779}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:55.782497409Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 SearchDocumentChunksRequest
            SearchDocumentChunksRequest$Builder]))

(declare from-edn to-edn)

(defn ^SearchDocumentChunksRequest from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/SearchDocumentChunksRequest
                  arg
                  :from-edn)
  (let [builder (SearchDocumentChunksRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :query)) (.setQuery builder (get arg :query)))
    (.build builder)))

(defn to-edn
  [^SearchDocumentChunksRequest arg]
  (when arg
    (let [res (cond-> {:query (.getQuery arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.developer-knowledge.v1/SearchDocumentChunksRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[DeveloperKnowledge.SearchDocumentChunks][google.developers.knowledge.v1.DeveloperKnowledge.SearchDocumentChunks].\n\nProtobuf type `google.developers.knowledge.v1.SearchDocumentChunksRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/SearchDocumentChunksRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. Applies a strict filter to the search results. The expression\nsupports a subset of the syntax described at https://google.aip.dev/160.\n\nWhile `SearchDocumentChunks` returns\n[DocumentChunk][google.developers.knowledge.v1.DocumentChunk]s, the filter\nis applied to `DocumentChunk.document` fields.\n\nSupported fields for filtering:\n\n* `content_length_bytes` (INTEGER): The length of the `Document.content`\nfield in bytes.\n* `data_source` (STRING): The source of the document, e.g.\n`docs.cloud.google.com`. See\nhttps://developers.google.com/knowledge/reference/corpus-reference for\nthe complete list of data sources in the corpus.\n* `update_time` (TIMESTAMP): The timestamp of when the document was last\nmeaningfully updated. A meaningful update is one that changes document's\nmarkdown content or metadata.\n* `uri` (STRING): The document URI, e.g.\n`https://docs.cloud.google.com/bigquery/docs/tables` or\n`https://docs.cloud.google.com/bigquery/*`.\n\nINTEGER fields support `=`, `<`, `<=`, `>`, and `>=` operators.\n\nSTRING fields support `=` (equals) and `!=` (not equals) operators for\n**exact match** on the whole string. The `uri` field also supports `*`\nwildcards, as described below:\n\n* Each dot-separated label in the hostname can be either a literal or a\nsingle `*` (e.g. `uri = \"https://*.google.com/bigquery/*\"` or\n`uri = \"https://*/bigquery/*\"`), where `*` matches zero or more labels.\nPrefix wildcards are not supported for hostnames.\n* Each path segment can be either a literal, a single `*`, or a prefix\nfollowed by a `*`, to a limit of 12 prefix characters (e.g.\n`uri = \"https://docs.cloud.google.com/bigquery/*\"` or\n`uri = \"https://docs.cloud.google.com/*/*/reference/*\"` or\n`uri = \"https://docs.cloud.google.com/*/docs/release-notes\"` or\n`uri = \"https://docs.cloud.google.com/big*/*\"`), where `/*/` matches a\nsingle path segment at that position and a trailing `/*` matches zero or\nmore additional path segments.\n* Wildcard `uri` filters support up to five path segments before a trailing\n`/*`, or four without a trailing `/*`.\n\nTIMESTAMP fields support `=`, `<`, `<=`, `>`, and `>=` operators.\nTimestamps must be in RFC-3339 format, e.g., `\"2025-01-01T00:00:00Z\"`.\n\nNote: Field names must be in `snake_case` (e.g., `data_source`). Values on\nthe right-hand side of filtering expressions must be string literals\nenclosed in double quotes (e.g., `\"docs.cloud.google.com\"`).\n\nYou can combine expressions using `AND`, `OR`, and `NOT` (or `-`) logical\noperators. `OR` has higher precedence than `AND`. Use parentheses for\nexplicit precedence grouping.\n\nExamples:\n\n* Filter by `Document.content_length_bytes`:\n`content_length_bytes < 50000`\n* `data_source = \"docs.cloud.google.com\" OR data_source =\n\"firebase.google.com\"`\n* `data_source != \"firebase.google.com\"`\n* `update_time < \"2024-01-01T00:00:00Z\"`\n* `update_time >= \"2025-01-22T00:00:00Z\" AND (data_source =\n\"developer.chrome.com\" OR data_source = \"web.dev\")`\n* `uri = \"https://docs.cloud.google.com/release-notes\"`\n* `uri = \"https://docs.cloud.google.com/bigquery/*\"`\n* `uri != \"https://docs.cloud.google.com/bigquery/*\"`\n* `uri = \"https://docs.cloud.google.com/*/*/reference/*\"`\n* `uri = \"https://*.google.com/big*/*\"`\n\nThe `filter` string must not exceed 500 characters; values longer than 500\ncharacters will result in an `INVALID_ARGUMENT` error.\n\n`string filter = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional. Specifies the maximum number of results to return. The service\nmay return fewer than this value.\n\nIf unspecified, at most 5 results will be returned.\n\nThe maximum value is 100; values above 100 will be coerced to 100.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. Contains a page token, received from a previous\n`SearchDocumentChunks` call. Provide this to retrieve the subsequent page.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:query
    {:doc
       "Required. Provides the raw query string provided by the user, such as \"How\nto create a Cloud Storage bucket?\". The query must not exceed 500\ncharacters; values longer than 500 characters will result in an\n`INVALID_ARGUMENT` error.\n\n`string query = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.developer-knowledge.v1.SearchDocumentChunksRequest"
  {:gcp.developer-knowledge.v1/SearchDocumentChunksRequest schema})