;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.GetDocumentRequest
  {:doc
     "<pre>\nRequest message for\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.GetDocumentRequest}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.developers.knowledge.v1.GetDocumentRequest"
   :gcp.dev/certification
     {:base-seed 1798637255383
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798637255383 :standard 1798637255384 :stress 1798637255385}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:35.387803815Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 DocumentView GetDocumentRequest
            GetDocumentRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetDocumentRequest from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/GetDocumentRequest arg :from-edn)
  (let [builder (GetDocumentRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :view))
      (.setView builder (DocumentView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^GetDocumentRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.developer-knowledge.v1/GetDocumentRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.GetDocumentRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/GetDocumentRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. Specifies the name of the document to retrieve.\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n\nThe name must not exceed 500 characters; values longer than 500 characters\nwill result in an `INVALID_ARGUMENT` error.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. Specifies the name of the document to retrieve.\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n\nThe name must not exceed 500 characters; values longer than 500 characters\nwill result in an `INVALID_ARGUMENT` error.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Specifies the\n[DocumentView][google.developers.knowledge.v1.DocumentView] of the\ndocument. If unspecified,\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\ndefaults to `DOCUMENT_VIEW_CONTENT`.\n</pre>\n\n<code>\n.google.developers.knowledge.v1.DocumentView view = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The view.",
     :setter-doc
       "<pre>\nOptional. Specifies the\n[DocumentView][google.developers.knowledge.v1.DocumentView] of the\ndocument. If unspecified,\n[DeveloperKnowledge.GetDocument][google.developers.knowledge.v1.DeveloperKnowledge.GetDocument]\ndefaults to `DOCUMENT_VIEW_CONTENT`.\n</pre>\n\n<code>\n.google.developers.knowledge.v1.DocumentView view = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The view to set.\n@return This builder for chaining."}
    [:enum {:closed true} "DOCUMENT_VIEW_UNSPECIFIED" "DOCUMENT_VIEW_BASIC"
     "DOCUMENT_VIEW_FULL" "DOCUMENT_VIEW_CONTENT"]]])

(global/include-registry! "gcp.developer-knowledge.v1.GetDocumentRequest"
                          {:gcp.developer-knowledge.v1/GetDocumentRequest
                             schema})