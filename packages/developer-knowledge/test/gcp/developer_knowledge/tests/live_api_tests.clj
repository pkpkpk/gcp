(ns gcp.developer-knowledge.tests.live-api-tests
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is testing]]
   [gcp.developer-knowledge :as dk]
   [gcp.global :as g]))

(deftest live-developer-knowledge-api-test
  (testing "search-document-chunks (request map & string shorthand)"
    (let [chunks (vec (take 3 (dk/search-document-chunks {:query "bigquery object tables" :pageSize 3})))
          short-chunks (vec (take 2 (dk/search-document-chunks "bigquery object tables")))]
      (is (pos? (count chunks)))
      (is (every? #(g/valid? :gcp.developer-knowledge.v1/DocumentChunk %) chunks))
      (is (pos? (count short-chunks)))
      (is (every? #(g/valid? :gcp.developer-knowledge.v1/DocumentChunk %) short-chunks))

      (let [doc-names (vec (distinct (keep :parent chunks)))
            first-name (first doc-names)]
        (is (seq doc-names))

        (testing "get-document (string shorthand & request map with view)"
          (let [doc (dk/get-document first-name)
                basic-doc (dk/get-document {:name first-name :view "DOCUMENT_VIEW_BASIC"})]
            (is (g/valid? :gcp.developer-knowledge.v1/Document doc))
            (is (= first-name (:name doc)))
            (is (not (string/blank? (:content doc))))
            (is (g/valid? :gcp.developer-knowledge.v1/Document basic-doc))
            (is (= first-name (:name basic-doc)))))

        (testing "batch-get-documents (vector shorthand & request map)"
          (let [batch (dk/batch-get-documents (vec (take 2 doc-names)))
                batch-req (dk/batch-get-documents {:names [first-name] :view "DOCUMENT_VIEW_BASIC"})]
            (is (g/valid? :gcp.developer-knowledge.v1/BatchGetDocumentsResponse batch))
            (is (pos? (count (:documents batch))))
            (is (g/valid? :gcp.developer-knowledge.v1/BatchGetDocumentsResponse batch-req))
            (is (= [first-name] (mapv :name (:documents batch-req)))))))))

  (testing "answer-query (string shorthand)"
    (let [res (dk/answer-query "tell me about bigquery object tables")]
      (is (g/valid? :gcp.developer-knowledge.v1/AnswerQueryResponse res))
      (is (not (string/blank? (get-in res [:answer :answerText])))))))
