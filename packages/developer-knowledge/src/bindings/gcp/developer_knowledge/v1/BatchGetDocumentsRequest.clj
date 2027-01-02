;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.BatchGetDocumentsRequest
  {:doc
     "Request message for\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n\nProtobuf type `google.developers.knowledge.v1.BatchGetDocumentsRequest`"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.developers.knowledge.v1.BatchGetDocumentsRequest"
   :gcp.dev/certification
     {:base-seed 1798842835817
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798842835817 :standard 1798842835818 :stress 1798842835819}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:55.833655316Z"}}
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
      "Request message for\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n\nProtobuf type `google.developers.knowledge.v1.BatchGetDocumentsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/BatchGetDocumentsRequest}
   [:names
    {:doc
       "Required. Specifies the names of the documents to retrieve. A maximum of 20\ndocuments can be retrieved in a batch. The documents are returned in the\nsame order as the `names` in the request.\n\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n\nEach name must not exceed 500 characters; values longer than 500 characters\nwill result in an `INVALID_ARGUMENT` error.\n\n`repeated string names = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:view
    {:optional true,
     :doc
       "Optional. Specifies the\n[DocumentView][google.developers.knowledge.v1.DocumentView] of the\ndocument. If unspecified,\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments]\ndefaults to `DOCUMENT_VIEW_CONTENT`.\n\n`.google.developers.knowledge.v1.DocumentView view = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "DOCUMENT_VIEW_UNSPECIFIED" "DOCUMENT_VIEW_BASIC"
     "DOCUMENT_VIEW_FULL" "DOCUMENT_VIEW_CONTENT"]]])

(global/include-registry! "gcp.developer-knowledge.v1.BatchGetDocumentsRequest"
                          {:gcp.developer-knowledge.v1/BatchGetDocumentsRequest
                             schema})