(ns gcp.developer-knowledge
  (:require
   [gcp.developer-knowledge.core :as core]))

(def client core/client)

(defn discovery
  "Returns discovery metadata for gcp.developer-knowledge."
  []
  ;; TODO: implement discovery metadata
  {:package 'gcp.developer-knowledge})

(defn build-info
  "Returns build and SDK version metadata for gcp.developer-knowledge."
  []
  ;; TODO: implement build-info metadata
  {:package 'gcp.developer-knowledge})

#!----------------------------------------------------------------------------------------------------------------------

(defn answer-query [& args]
  (core/execute! (core/->AnswerQuery (vec args))))

(defn batch-get-documents [& args]
  (core/execute! (core/->BatchGetDocuments (vec args))))

(defn get-document [& args]
  (core/execute! (core/->GetDocument (vec args))))

(defn search-document-chunks [& args]
  (core/execute! (core/->SearchDocumentChunks (vec args))))
