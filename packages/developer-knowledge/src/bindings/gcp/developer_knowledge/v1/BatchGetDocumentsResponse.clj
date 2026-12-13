;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.BatchGetDocumentsResponse
  {:doc
     "<pre>\nResponse message for\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.BatchGetDocumentsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.developers.knowledge.v1.BatchGetDocumentsResponse"
   :gcp.dev/certification
     {:base-seed 1797169750424
      :manifest "3e3b1b62-a116-5a3d-a366-d47cf5a317c4"
      :passed-stages
        {:smoke 1797169750424 :standard 1797169750425 :stress 1797169750426}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T13:49:11.211093745Z"}}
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
  {:post [(global/strict! :gcp.developer-knowledge.v1/BatchGetDocumentsResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getDocumentsList arg))
        (assoc :documents (mapv Document/to-edn (.getDocumentsList arg))))))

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