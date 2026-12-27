;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.BatchGetDocumentsResponse
  {:doc
     "<pre>\nResponse message for\n[DeveloperKnowledge.BatchGetDocuments][google.developers.knowledge.v1.DeveloperKnowledge.BatchGetDocuments].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.BatchGetDocumentsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.developers.knowledge.v1.BatchGetDocumentsResponse"
   :gcp.dev/certification
     {:base-seed 1798405047226
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798405047226 :standard 1798405047227 :stress 1798405047228}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:57:30.063522002Z"}}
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