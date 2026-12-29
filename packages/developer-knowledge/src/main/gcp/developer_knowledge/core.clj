(ns gcp.developer-knowledge.core
  (:require
   [gcp.developer-knowledge.DeveloperKnowledgeSettings :as DeveloperKnowledgeSettings]
   [gcp.developer-knowledge.v1.AnswerQueryRequest :as AnswerQueryRequest]
   [gcp.developer-knowledge.v1.AnswerQueryResponse :as AnswerQueryResponse]
   [gcp.developer-knowledge.v1.BatchGetDocumentsRequest :as BatchGetDocumentsRequest]
   [gcp.developer-knowledge.v1.BatchGetDocumentsResponse :as BatchGetDocumentsResponse]
   [gcp.developer-knowledge.v1.Document :as Document]
   [gcp.developer-knowledge.v1.DocumentChunk :as DocumentChunk]
   [gcp.developer-knowledge.v1.DocumentName :as DocumentName]
   [gcp.developer-knowledge.v1.GetDocumentRequest :as GetDocumentRequest]
   [gcp.developer-knowledge.v1.SearchDocumentChunksRequest :as SearchDocumentChunksRequest]
   [gcp.dwim :as dwim]
   [gcp.global :as g])
  (:import
   (com.google.developers.knowledge.v1 DeveloperKnowledgeClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a DeveloperKnowledgeClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? DeveloperKnowledgeClient arg)
         arg
         (or (get @*clients arg)
             (let [c (DeveloperKnowledgeClient/create (DeveloperKnowledgeSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.developer-knowledge.core/client
   [:or
    {:gcp/key       :gcp.developer-knowledge.core/client
     :doc           "A DeveloperKnowledgeClient instance, DeveloperKnowledgeSettings map/instance, or nil for the default client."
     :error/message "a DeveloperKnowledgeClient, DeveloperKnowledgeSettings, or nil for default"}
    (g/instance-schema com.google.developers.knowledge.v1.DeveloperKnowledgeClient)
    :gcp.developer-knowledge/DeveloperKnowledgeSettings]

   :gcp.developer-knowledge.core/AnswerQuery
   [:map {:closed true :doc "cmd definition for DeveloperKnowledgeClient.answerQuery"}
    [:op {:optional true} [:= :gcp.developer-knowledge.core/AnswerQuery]]
    [:client {:optional true} [:ref :gcp.developer-knowledge.core/client]]
    [:request :gcp.developer-knowledge.v1/AnswerQueryRequest]]

   :gcp.developer-knowledge.core/BatchGetDocuments
   [:map {:closed true :doc "cmd definition for DeveloperKnowledgeClient.batchGetDocuments"}
    [:op {:optional true} [:= :gcp.developer-knowledge.core/BatchGetDocuments]]
    [:client {:optional true} [:ref :gcp.developer-knowledge.core/client]]
    [:request :gcp.developer-knowledge.v1/BatchGetDocumentsRequest]]

   :gcp.developer-knowledge.core/GetDocument
   [:map {:closed true :doc "cmd definition for DeveloperKnowledgeClient.getDocument"}
    [:op {:optional true} [:= :gcp.developer-knowledge.core/GetDocument]]
    [:client {:optional true} [:ref :gcp.developer-knowledge.core/client]]
    [:request :gcp.developer-knowledge.v1/GetDocumentRequest]]

   :gcp.developer-knowledge.core/SearchDocumentChunks
   [:map {:closed true :doc "cmd definition for DeveloperKnowledgeClient.searchDocumentChunks"}
    [:op {:optional true} [:= :gcp.developer-knowledge.core/SearchDocumentChunks]]
    [:client {:optional true} [:ref :gcp.developer-knowledge.core/client]]
    [:request :gcp.developer-knowledge.v1/SearchDocumentChunksRequest]]})

(g/include-registry! "gcp.developer-knowledge.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! AnswerQuery

(def ^:private AnswerQuery-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.developer-knowledge.core/AnswerQuery]]]
      [:request [:catn [:request :gcp.developer-knowledge.v1/AnswerQueryRequest]]]
      [:query [:catn [:query :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.developer-knowledge.core/client] [:request :gcp.developer-knowledge.v1/AnswerQueryRequest]]]
      [:client-query [:catn [:client :gcp.developer-knowledge.core/client] [:query :string]]]]})

(dwim/defdwim ->AnswerQuery
  {:facade      gcp.developer-knowledge/answer-query
   :cmd         :gcp.developer-knowledge.core/AnswerQuery
   :group       :query
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.developer-knowledge.v1/AnswerQueryResponse}
   :java/method {:class "com.google.developers.knowledge.v1.DeveloperKnowledgeClient" :method "answerQuery"}
   :arities     AnswerQuery-arities
   :normalize   (fn [{:keys [cmd client request query]}]
                  (or (some-> cmd (assoc :op :gcp.developer-knowledge.core/AnswerQuery))
                      (cond-> {:op      :gcp.developer-knowledge.core/AnswerQuery
                               :request (or request {:query query})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.developer-knowledge.core/AnswerQuery [{c :client :keys [request]}]
  (let [cli (client c)
        response (.answerQuery cli (AnswerQueryRequest/from-edn request))]
    (AnswerQueryResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! BatchGetDocuments

(def ^:private BatchGetDocuments-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.developer-knowledge.core/BatchGetDocuments]]]
      [:request [:catn [:request :gcp.developer-knowledge.v1/BatchGetDocumentsRequest]]]
      [:names [:catn [:names [:sequential {:min 1} :string]]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.developer-knowledge.core/client] [:request :gcp.developer-knowledge.v1/BatchGetDocumentsRequest]]]
      [:client-names [:catn [:client :gcp.developer-knowledge.core/client] [:names [:sequential {:min 1} :string]]]]]})

(dwim/defdwim ->BatchGetDocuments
  {:facade      gcp.developer-knowledge/batch-get-documents
   :cmd         :gcp.developer-knowledge.core/BatchGetDocuments
   :group       :documents
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.developer-knowledge.v1/BatchGetDocumentsResponse}
   :java/method {:class "com.google.developers.knowledge.v1.DeveloperKnowledgeClient" :method "batchGetDocuments"}
   :arities     BatchGetDocuments-arities
   :normalize   (fn [{:keys [cmd client request names]}]
                  (or (some-> cmd (assoc :op :gcp.developer-knowledge.core/BatchGetDocuments))
                      (cond-> {:op      :gcp.developer-knowledge.core/BatchGetDocuments
                               :request (or request {:names (vec names)})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.developer-knowledge.core/BatchGetDocuments [{c :client :keys [request]}]
  (let [cli (client c)
        response (.batchGetDocuments cli (BatchGetDocumentsRequest/from-edn request))]
    (BatchGetDocumentsResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetDocument

(def ^:private GetDocument-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.developer-knowledge.core/GetDocument]]]
      [:request [:catn [:request :gcp.developer-knowledge.v1/GetDocumentRequest]]]
      [:documentName [:catn [:documentName :gcp.developer-knowledge.v1/DocumentName]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.developer-knowledge.core/client] [:request :gcp.developer-knowledge.v1/GetDocumentRequest]]]
      [:client-documentName [:catn [:client :gcp.developer-knowledge.core/client] [:documentName :gcp.developer-knowledge.v1/DocumentName]]]
      [:client-name [:catn [:client :gcp.developer-knowledge.core/client] [:name :string]]]]})

(dwim/defdwim ->GetDocument
  {:facade      gcp.developer-knowledge/get-document
   :cmd         :gcp.developer-knowledge.core/GetDocument
   :group       :documents
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.developer-knowledge.v1/Document}
   :java/method {:class "com.google.developers.knowledge.v1.DeveloperKnowledgeClient" :method "getDocument"}
   :arities     GetDocument-arities
   :normalize   (fn [{:keys [cmd client request documentName name]}]
                  (or (some-> cmd (assoc :op :gcp.developer-knowledge.core/GetDocument))
                      (let [resolved-req (or request
                                             {:name (if documentName
                                                      (str (DocumentName/from-edn documentName))
                                                      name)})]
                        (cond-> {:op      :gcp.developer-knowledge.core/GetDocument
                                 :request resolved-req}
                          (some? client) (assoc :client client)))))})

(defmethod g/-execute! :gcp.developer-knowledge.core/GetDocument [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getDocument cli (GetDocumentRequest/from-edn request))]
    (Document/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! SearchDocumentChunks

(def ^:private SearchDocumentChunks-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.developer-knowledge.core/SearchDocumentChunks]]]
      [:request [:catn [:request :gcp.developer-knowledge.v1/SearchDocumentChunksRequest]]]
      [:query [:catn [:query :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.developer-knowledge.core/client] [:request :gcp.developer-knowledge.v1/SearchDocumentChunksRequest]]]
      [:client-query [:catn [:client :gcp.developer-knowledge.core/client] [:query :string]]]]})

(dwim/defdwim ->SearchDocumentChunks
  {:facade      gcp.developer-knowledge/search-document-chunks
   :cmd         :gcp.developer-knowledge.core/SearchDocumentChunks
   :group       :search
   :semantics   #{:lazy :read-only}
   :returns     {:schema :gcp.developer-knowledge.v1/DocumentChunk :collection :lazy-seq}
   :java/method {:class "com.google.developers.knowledge.v1.DeveloperKnowledgeClient" :method "searchDocumentChunks"}
   :arities     SearchDocumentChunks-arities
   :normalize   (fn [{:keys [cmd client request query]}]
                  (or (some-> cmd (assoc :op :gcp.developer-knowledge.core/SearchDocumentChunks))
                      (cond-> {:op      :gcp.developer-knowledge.core/SearchDocumentChunks
                               :request (or request {:query query})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.developer-knowledge.core/SearchDocumentChunks [{c :client :keys [request]}]
  (let [cli (client c)
        response (.searchDocumentChunks cli (SearchDocumentChunksRequest/from-edn request))]
    (map DocumentChunk/to-edn (seq (.iterateAll response)))))
