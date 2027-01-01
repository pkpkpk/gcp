;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.DocumentChunk
  {:doc
     "<pre>\nA DocumentChunk represents a piece of content from a\n[Document][google.developers.knowledge.v1.Document] in the DeveloperKnowledge\ncorpus. To fetch the entire document content, pass the `parent` to\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\nor\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.DocumentChunk}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.developers.knowledge.v1.DocumentChunk"
   :gcp.dev/certification
     {:base-seed 1798637255235
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798637255235 :standard 1798637255236 :stress 1798637255237}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:35.242563697Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let not= some->> some?
                   when])
  (:require [gcp.developer-knowledge.v1.Document :as Document]
            [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 DocumentChunk
            DocumentChunk$Builder]))

(declare from-edn to-edn)

(defn ^DocumentChunk from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/DocumentChunk arg :from-edn)
  (let [builder (DocumentChunk/newBuilder)]
    (when (some? (get arg :content)) (.setContent builder (get arg :content)))
    (when (some? (get arg :document))
      (.setDocument builder (Document/from-edn (get arg :document))))
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :relevanceScore))
      (.setRelevanceScore builder (double (get arg :relevanceScore))))
    (.build builder)))

(defn to-edn
  [^DocumentChunk arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getContent arg)
                         (not= ""))
                  (assoc :content (.getContent arg))
                (.hasDocument arg) (assoc :document
                                     (Document/to-edn (.getDocument arg)))
                (some->> (.getId arg)
                         (not= ""))
                  (assoc :id (.getId arg))
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg))
                (.hasRelevanceScore arg) (assoc :relevanceScore
                                           (.getRelevanceScore arg)))]
      (global/strict! :gcp.developer-knowledge.v1/DocumentChunk res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA DocumentChunk represents a piece of content from a\n[Document][google.developers.knowledge.v1.Document] in the DeveloperKnowledge\ncorpus. To fetch the entire document content, pass the `parent` to\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\nor\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.DocumentChunk}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/DocumentChunk}
   [:content
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Contains the content of the document chunk.\n</pre>\n\n<code>string content = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The content."}
    [:string {:min 1, :gen/max 1}]]
   [:document
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents metadata about the\n[Document][google.developers.knowledge.v1.Document] this chunk is from. The\n[DocumentView][google.developers.knowledge.v1.DocumentView] of this\n[Document][google.developers.knowledge.v1.Document] message will be set to\n`DOCUMENT_VIEW_BASIC`. It is included here for convenience so that clients\ndo not need to call\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\nor\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments]\nif they only need the metadata fields. Otherwise, clients should use\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\nor\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments]\nto fetch the full document content.\n</pre>\n\n<code>\n.google.developers.knowledge.v1.Document document = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The document."}
    :gcp.developer-knowledge.v1/Document]
   [:id
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Specifies the ID of this chunk within the document. The chunk\nID is unique within a document, but not globally unique across documents.\nThe chunk ID is not stable and may change over time.\n</pre>\n\n<code>string id = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The id."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Contains the resource name of the document this chunk is from.\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent."}
    [:string {:min 1, :gen/max 1}]]
   [:relevanceScore
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents the relevance score of the chunk to the search\nquery. Higher score indicates higher chunk relevance. The score is in range\n[0.0, 1.0].\n</pre>\n\n<code>optional double relevance_score = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The relevanceScore."}
    :f64]])

(global/include-registry! "gcp.developer-knowledge.v1.DocumentChunk"
                          {:gcp.developer-knowledge.v1/DocumentChunk schema})