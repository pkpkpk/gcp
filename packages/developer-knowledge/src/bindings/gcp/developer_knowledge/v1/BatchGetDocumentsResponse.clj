;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.BatchGetDocumentsResponse
  {:doc
     "<pre>\nResponse message for\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.BatchGetDocumentsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.developers.knowledge.v1.BatchGetDocumentsResponse"
   :gcp.dev/certification
     {:base-seed 1798637255128
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798637255128 :standard 1798637255129 :stress 1798637255130}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:35.136356306Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.developer-knowledge.v1.Document :as Document]
            [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 BatchGetDocumentsResponse
            BatchGetDocumentsResponse$Builder]))

(declare from-edn to-edn)

(defn ^BatchGetDocumentsResponse from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/BatchGetDocumentsResponse
                  arg
                  :from-edn)
  (let [builder (BatchGetDocumentsResponse/newBuilder)]
    (when (seq (get arg :documents))
      (.addAllDocuments builder (mapv Document/from-edn (get arg :documents))))
    (.build builder)))

(defn to-edn
  [^BatchGetDocumentsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getDocumentsList arg)) (assoc :documents
                                                (mapv Document/to-edn
                                                  (.getDocumentsList arg))))]
      (global/strict! :gcp.developer-knowledge.v1/BatchGetDocumentsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.BatchGetDocumentsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/BatchGetDocumentsResponse}
   [:documents
    {:optional true,
     :getter-doc
       "<pre>\nContains the documents requested.\n</pre>\n\n<code>repeated .google.developers.knowledge.v1.Document documents = 1;</code>",
     :setter-doc
       "<pre>\nContains the documents requested.\n</pre>\n\n<code>repeated .google.developers.knowledge.v1.Document documents = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.developer-knowledge.v1/Document]]])

(global/include-registry! "gcp.developer-knowledge.v1.BatchGetDocumentsResponse"
                          {:gcp.developer-knowledge.v1/BatchGetDocumentsResponse
                             schema})