;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.BatchGetDocumentsRequest
  {:doc
     "<pre>\nRequest message for\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.BatchGetDocumentsRequest}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.developers.knowledge.v1.BatchGetDocumentsRequest"
   :gcp.dev/certification
     {:base-seed 1798637255194
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798637255194 :standard 1798637255195 :stress 1798637255196}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:35.209815977Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 BatchGetDocumentsRequest
            BatchGetDocumentsRequest$Builder DocumentView]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^BatchGetDocumentsRequest from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/BatchGetDocumentsRequest
                  arg
                  :from-edn)
  (let [builder (BatchGetDocumentsRequest/newBuilder)]
    (when (seq (get arg :names)) (.addAllNames builder (seq (get arg :names))))
    (when (some? (get arg :view))
      (.setView builder (DocumentView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^BatchGetDocumentsRequest arg]
  (when arg
    (let [res (cond-> {:names (protobuf/ProtocolStringList-to-edn (.getNamesList
                                                                    arg))}
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.developer-knowledge.v1/BatchGetDocumentsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.BatchGetDocumentsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/BatchGetDocumentsRequest}
   [:names
    {:getter-doc
       "<pre>\nRequired. Specifies the names of the documents to retrieve. A maximum of 20\ndocuments can be retrieved in a batch. The documents are returned in the\nsame order as the `names` in the request.\n\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n\nEach name must not exceed 500 characters; values longer than 500 characters\nwill result in an `INVALID_ARGUMENT` error.\n</pre>\n\n<code>\nrepeated string names = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return A list containing the names.",
     :setter-doc
       "<pre>\nRequired. Specifies the names of the documents to retrieve. A maximum of 20\ndocuments can be retrieved in a batch. The documents are returned in the\nsame order as the `names` in the request.\n\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n\nEach name must not exceed 500 characters; values longer than 500 characters\nwill result in an `INVALID_ARGUMENT` error.\n</pre>\n\n<code>\nrepeated string names = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param values The names to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:view
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Specifies the\n[DocumentView][google.developers.knowledge.v1.DocumentView] of the\ndocument. If unspecified,\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments]\ndefaults to `DOCUMENT_VIEW_CONTENT`.\n</pre>\n\n<code>\n.google.developers.knowledge.v1.DocumentView view = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The view.",
     :setter-doc
       "<pre>\nOptional. Specifies the\n[DocumentView][google.developers.knowledge.v1.DocumentView] of the\ndocument. If unspecified,\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments]\ndefaults to `DOCUMENT_VIEW_CONTENT`.\n</pre>\n\n<code>\n.google.developers.knowledge.v1.DocumentView view = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The view to set.\n@return This builder for chaining."}
    [:enum {:closed true} "DOCUMENT_VIEW_UNSPECIFIED" "DOCUMENT_VIEW_BASIC"
     "DOCUMENT_VIEW_FULL" "DOCUMENT_VIEW_CONTENT"]]])

(global/include-registry! "gcp.developer-knowledge.v1.BatchGetDocumentsRequest"
                          {:gcp.developer-knowledge.v1/BatchGetDocumentsRequest
                             schema})