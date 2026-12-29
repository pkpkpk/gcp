(ns gcp.pubsub.SchemaService
  (:require
   [clojure.string :as string]
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.iam.v1 :as iam]
   [gcp.global :as g]
   [gcp.global.util :as gu]
   [gcp.pubsub.SchemaServiceSettings :as SchemaServiceSettings]
   [gcp.pubsub.v1.CommitSchemaRequest :as CommitSchemaRequest]
   [gcp.pubsub.v1.CreateSchemaRequest :as CreateSchemaRequest]
   [gcp.pubsub.v1.DeleteSchemaRequest :as DeleteSchemaRequest]
   [gcp.pubsub.v1.DeleteSchemaRevisionRequest :as DeleteSchemaRevisionRequest]
   [gcp.pubsub.v1.GetSchemaRequest :as GetSchemaRequest]
   [gcp.pubsub.v1.ListSchemaRevisionsRequest :as ListSchemaRevisionsRequest]
   [gcp.pubsub.v1.ListSchemasRequest :as ListSchemasRequest]
   [gcp.pubsub.v1.ProjectName :as ProjectName]
   [gcp.pubsub.v1.RollbackSchemaRequest :as RollbackSchemaRequest]
   [gcp.pubsub.v1.Schema :as Schema]
   [gcp.pubsub.v1.SchemaName :as SchemaName]
   [gcp.pubsub.v1.ValidateMessageRequest :as ValidateMessageRequest]
   [gcp.pubsub.v1.ValidateMessageResponse :as ValidateMessageResponse]
   [gcp.pubsub.v1.ValidateSchemaRequest :as ValidateSchemaRequest]
   [gcp.pubsub.v1.ValidateSchemaResponse :as ValidateSchemaResponse]
   [malli.core :as m])
  (:import
   (com.google.api.gax.rpc NotFoundException)
   (com.google.cloud.pubsub.v1 SchemaServiceClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? SchemaServiceClient arg)
         arg
         (or (get @*clients arg)
             (let [client (SchemaServiceClient/create (SchemaServiceSettings/from-edn arg))]
               (swap! *clients assoc arg client)
               client))))))

(defn emulator-client
  "nil if the PUBSUB_EMULATOR_HOST environment variable is not set."
  []
  (when (System/getenv "PUBSUB_EMULATOR_HOST")
    (client)))

(defn emulator-client!
  "Throws if PUBSUB_EMULATOR_HOST is not set"
  []
  (or (emulator-client)
      (throw (Exception. "PUBSUB_EMULATOR_HOST is not set."))))

(def registry
  {:gcp.pubsub.SchemaService/client
   [:or
    {:gcp/key       :gcp.pubsub.SchemaService/client
     :doc           "A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client."
     :error/message "a SchemaServiceClient, SchemaServiceSettings, or nil for default"}
    (g/instance-schema com.google.cloud.pubsub.v1.SchemaServiceClient)
    :gcp.pubsub/SchemaServiceSettings]

   :gcp.pubsub.SchemaService/project-path
   [:re
    {:doc           "A GCP project resource path in the form 'projects/{project}'."
     :error/message "project resource path ('projects/{project}')"
     :error/example "projects/my-project"}
    #"^projects/[^/]+$"]

   :gcp.pubsub.SchemaService/project-id
   [:re
    {:doc           "A GCP project ID (non-empty string without '/')."
     :error/message "project ID"
     :error/example "my-project"}
    #"^[^/]+$"]

   :gcp.pubsub.SchemaService/schema-path
   [:re
    {:doc           "A Pub/Sub schema resource path in the form 'projects/{project}/schemas/{schema}'."
     :error/message "schema resource path ('projects/{project}/schemas/{schema}')"
     :error/example "projects/my-project/schemas/my-schema"}
    #"^projects/[^/]+/schemas/[^/]+$"]

   :gcp.pubsub.SchemaService/schema-shorthand
   [:re
    {:doc           "A Pub/Sub schema shorthand in the form '{project}.{schema}'."
     :error/message "schema shorthand ('{project}.{schema}')"
     :error/example "my-project.my-schema"}
    #"^[^/.]+\.[^/]+$"]

   :gcp.pubsub.SchemaService/schema-ref
   [:or
    {:doc           "A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'."
     :error/message "schema path ('projects/{project}/schemas/{schema}') or '{project}.{schema}'"}
    [:ref :gcp.pubsub.SchemaService/schema-path]
    [:ref :gcp.pubsub.SchemaService/schema-shorthand]]

   :gcp.pubsub.SchemaService/SchemaList
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.listSchemas"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaList]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request :gcp.pubsub.v1/ListSchemasRequest]]

   :gcp.pubsub.SchemaService/GetSchemaRequest
   (m/form (gu/assoc :gcp.pubsub.v1/GetSchemaRequest :name [:ref :gcp.pubsub.SchemaService/schema-path]))

   :gcp.pubsub.SchemaService/SchemaGet
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.getSchema"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaGet]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request [:ref :gcp.pubsub.SchemaService/GetSchemaRequest]]]

   :gcp.pubsub.SchemaService/SchemaCreate
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.createSchema"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaCreate]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request :gcp.pubsub.v1/CreateSchemaRequest]]

   :gcp.pubsub.SchemaService/DeleteSchemaRequest
   (m/form (gu/assoc :gcp.pubsub.v1/DeleteSchemaRequest :name [:ref :gcp.pubsub.SchemaService/schema-path]))

   :gcp.pubsub.SchemaService/SchemaDelete
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.deleteSchema"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaDelete]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request [:ref :gcp.pubsub.SchemaService/DeleteSchemaRequest]]]

   :gcp.pubsub.SchemaService/ListSchemaRevisionsRequest
   (m/form (gu/assoc :gcp.pubsub.v1/ListSchemaRevisionsRequest :name [:ref :gcp.pubsub.SchemaService/schema-path]))

   :gcp.pubsub.SchemaService/SchemaListRevisions
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.listSchemaRevisions"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaListRevisions]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request [:ref :gcp.pubsub.SchemaService/ListSchemaRevisionsRequest]]]

   :gcp.pubsub.SchemaService/SchemaCommit
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.commitSchema"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaCommit]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request :gcp.pubsub.v1/CommitSchemaRequest]]

   :gcp.pubsub.SchemaService/RollbackSchemaRequest
   (m/form (gu/assoc :gcp.pubsub.v1/RollbackSchemaRequest :name [:ref :gcp.pubsub.SchemaService/schema-path]))

   :gcp.pubsub.SchemaService/SchemaRollback
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.rollbackSchema"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaRollback]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request [:ref :gcp.pubsub.SchemaService/RollbackSchemaRequest]]]

   :gcp.pubsub.SchemaService/DeleteSchemaRevisionRequest
   (m/form (gu/assoc :gcp.pubsub.v1/DeleteSchemaRevisionRequest :name [:ref :gcp.pubsub.SchemaService/schema-path]))

   :gcp.pubsub.SchemaService/SchemaDeleteRevision
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.deleteSchemaRevision"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaDeleteRevision]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request [:ref :gcp.pubsub.SchemaService/DeleteSchemaRevisionRequest]]]

   :gcp.pubsub.SchemaService/SchemaValidate
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.validateSchema"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaValidate]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request :gcp.pubsub.v1/ValidateSchemaRequest]]

   :gcp.pubsub.SchemaService/MessageValidate
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.validateMessage"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/MessageValidate]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request :gcp.pubsub.v1/ValidateMessageRequest]]

   :gcp.pubsub.SchemaService/SchemaGetIamPolicy
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaGetIamPolicy]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.pubsub.SchemaService/SchemaSetIamPolicy
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaSetIamPolicy]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.pubsub.SchemaService/SchemaTestIamPermissions
   [:map {:closed true :doc "cmd definition for SchemaServiceClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.pubsub.SchemaService/SchemaTestIamPermissions]]
    [:schemaService {:optional true} [:ref :gcp.pubsub.SchemaService/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]})

(g/include-registry! "gcp.pubsub.SchemaService" registry)

#!----------------------------------------------------------------------------------------------------------------------

(defn conform-project-resource-string [project]
  (if (g/valid? :gcp.pubsub.SchemaService/project-path project)
    project
    (str "projects/" project)))

(defn conform-schema-resource-string [s]
  (if (g/valid? :gcp.pubsub.SchemaService/schema-path s)
    s
    (let [[project schema-id] (string/split s #"\.")]
      (if schema-id
        (str "projects/" project "/schemas/" schema-id)
        (throw (ex-info "Invalid schema string. Must be 'projects/{project}/schemas/{schema}' or '{project}.{schema}'" {:schema s}))))))

(defn- resolve-project-ref [{:keys [projectName project]}]
  (if projectName
    (str (ProjectName/from-edn projectName))
    (conform-project-resource-string project)))

(defn- resolve-schema-ref [{:keys [schemaRef schemaName project schema]}]
  (cond
    schemaName (str (SchemaName/from-edn schemaName))
    schemaRef  (conform-schema-resource-string schemaRef)
    :else      (str "projects/" project "/schemas/" schema)))

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaList

(def ^:private SchemaList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaList]]]
      [:request [:catn [:request :gcp.pubsub.v1/ListSchemasRequest]]]
      [:projectName [:catn [:projectName :gcp.pubsub.v1/ProjectName]]]
      [:projectPath [:catn [:project :gcp.pubsub.SchemaService/project-path]]]
      [:project [:catn [:project :gcp.pubsub.SchemaService/project-id]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.pubsub.v1/ListSchemasRequest]]]
      [:client-projectName [:catn [:client :gcp.pubsub.SchemaService/client] [:projectName :gcp.pubsub.v1/ProjectName]]]
      [:client-projectPath [:catn [:client :gcp.pubsub.SchemaService/client] [:project :gcp.pubsub.SchemaService/project-path]]]
      [:client-project [:catn [:client :gcp.pubsub.SchemaService/client] [:project :gcp.pubsub.SchemaService/project-id]]]]})

(dwim/defdwim ->SchemaList
              {:facade    gcp.pubsub/list-schemas
               :cmd       :gcp.pubsub.SchemaService/SchemaList
               :returns   {:collection :lazy-seq, :schema :gcp.pubsub.v1/Schema}
               :arities   SchemaList-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaList))
                                (let [resolved-req (if request
                                                     (update request :parent conform-project-resource-string)
                                                     {:parent (resolve-project-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaList
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaList [{:keys [schemaService request]}]
  (let [client   (client schemaService)
        response (.listSchemas client (ListSchemasRequest/from-edn request))]
    (map Schema/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaGet

(def ^:private SchemaGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaGet]]]
      [:request [:catn [:request :gcp.pubsub.SchemaService/GetSchemaRequest]]]
      [:schemaName [:catn [:schemaName :gcp.pubsub.v1/SchemaName]]]
      [:schemaRef [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.pubsub.SchemaService/GetSchemaRequest]]]
      [:client-schemaName [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName]]]
      [:client-schemaRef [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref]]]
      [:project-schema [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schema :non-empty-string]]})

(dwim/defdwim ->SchemaGet
              {:facade    gcp.pubsub/get-schema
               :cmd       :gcp.pubsub.SchemaService/SchemaGet
               :returns   {:schema :gcp.pubsub.v1/Schema, :nullable? true}
               :arities   SchemaGet-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaGet))
                                (let [resolved-req (or request {:name (resolve-schema-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaGet
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaGet [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (try
      (Schema/to-edn (.getSchema client (GetSchemaRequest/from-edn request)))
      (catch NotFoundException _
        nil))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaCreate

(def ^:private SchemaCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaCreate]]]
      [:request [:catn [:request :gcp.pubsub.v1/CreateSchemaRequest]]]]
   2 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:request :gcp.pubsub.v1/CreateSchemaRequest]]
   3 [:altn
      [:projectName-schema-id [:catn [:projectName :gcp.pubsub.v1/ProjectName] [:schema :gcp.pubsub.v1/Schema] [:schemaId :non-empty-string]]]
      [:projectPath-schema-id [:catn [:project :gcp.pubsub.SchemaService/project-path] [:schema :gcp.pubsub.v1/Schema] [:schemaId :non-empty-string]]]
      [:project-schema-id [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :gcp.pubsub.v1/Schema] [:schemaId :non-empty-string]]]]
   4 [:altn
      [:client-projectName-schema-id [:catn [:client :gcp.pubsub.SchemaService/client] [:projectName :gcp.pubsub.v1/ProjectName] [:schema :gcp.pubsub.v1/Schema] [:schemaId :non-empty-string]]]
      [:client-projectPath-schema-id [:catn [:client :gcp.pubsub.SchemaService/client] [:project :gcp.pubsub.SchemaService/project-path] [:schema :gcp.pubsub.v1/Schema] [:schemaId :non-empty-string]]]
      [:client-project-schema-id [:catn [:client :gcp.pubsub.SchemaService/client] [:project :gcp.pubsub.SchemaService/project-id] [:schema :gcp.pubsub.v1/Schema] [:schemaId :non-empty-string]]]]})

(dwim/defdwim ->SchemaCreate
              {:facade    gcp.pubsub/create-schema
               :cmd       :gcp.pubsub.SchemaService/SchemaCreate
               :returns   {:schema :gcp.pubsub.v1/Schema}
               :arities   SchemaCreate-arities
               :normalize (fn [{:keys [cmd client request schema schemaId] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaCreate))
                                (let [resolved-req (or (some-> request (update :parent conform-project-resource-string))
                                                       {:parent   (resolve-project-ref m)
                                                        :schema   schema
                                                        :schemaId schemaId})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaCreate
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaCreate [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (Schema/to-edn (.createSchema client (CreateSchemaRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaDelete

(def ^:private SchemaDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaDelete]]]
      [:request [:catn [:request :gcp.pubsub.SchemaService/DeleteSchemaRequest]]]
      [:schemaName [:catn [:schemaName :gcp.pubsub.v1/SchemaName]]]
      [:schemaRef [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.pubsub.SchemaService/DeleteSchemaRequest]]]
      [:client-schemaName [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName]]]
      [:client-schemaRef [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref]]]
      [:project-schema [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schema :non-empty-string]]})

(dwim/defdwim ->SchemaDelete
              {:facade    gcp.pubsub/delete-schema
               :cmd       :gcp.pubsub.SchemaService/SchemaDelete
               :returns   {:schema :nil}
               :arities   SchemaDelete-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaDelete))
                                (let [resolved-req (or request {:name (resolve-schema-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaDelete
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaDelete [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (.deleteSchema client (DeleteSchemaRequest/from-edn request))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaListRevisions

(def ^:private SchemaListRevisions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaListRevisions]]]
      [:request [:catn [:request :gcp.pubsub.SchemaService/ListSchemaRevisionsRequest]]]
      [:schemaName [:catn [:schemaName :gcp.pubsub.v1/SchemaName]]]
      [:schemaRef [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.pubsub.SchemaService/ListSchemaRevisionsRequest]]]
      [:client-schemaName [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName]]]
      [:client-schemaRef [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref]]]
      [:project-schema [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schema :non-empty-string]]})

(dwim/defdwim ->SchemaListRevisions
              {:facade    gcp.pubsub/list-schema-revisions
               :cmd       :gcp.pubsub.SchemaService/SchemaListRevisions
               :returns   {:collection :lazy-seq, :schema :gcp.pubsub.v1/Schema}
               :arities   SchemaListRevisions-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaListRevisions))
                                (let [resolved-req (or request {:name (resolve-schema-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaListRevisions
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaListRevisions [{:keys [schemaService request]}]
  (let [client   (client schemaService)
        response (.listSchemaRevisions client (ListSchemaRevisionsRequest/from-edn request))]
    (map Schema/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaCommit

(def ^:private SchemaCommit-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaCommit]]]
      [:request [:catn [:request :gcp.pubsub.v1/CommitSchemaRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.pubsub.v1/CommitSchemaRequest]]]
      [:schemaName-schema [:catn [:schemaName :gcp.pubsub.v1/SchemaName] [:schema :gcp.pubsub.v1/Schema]]]
      [:schemaRef-schema [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:schema :gcp.pubsub.v1/Schema]]]]
   3 [:altn
      [:client-schemaName-schema [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName] [:schema :gcp.pubsub.v1/Schema]]]
      [:client-schemaRef-schema [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:schema :gcp.pubsub.v1/Schema]]]
      [:project-schema-def [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schemaId :non-empty-string] [:schema :gcp.pubsub.v1/Schema]]]]
   4 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schemaId :non-empty-string]
      [:schema :gcp.pubsub.v1/Schema]]})

(dwim/defdwim ->SchemaCommit
              {:facade    gcp.pubsub/commit-schema
               :cmd       :gcp.pubsub.SchemaService/SchemaCommit
               :returns   {:schema :gcp.pubsub.v1/Schema}
               :arities   SchemaCommit-arities
               :normalize (fn [{:keys [cmd client request project schemaId schema] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaCommit))
                                (let [resolved-req (or request
                                                       {:name   (if schemaId
                                                                  (str "projects/" project "/schemas/" schemaId)
                                                                  (resolve-schema-ref m))
                                                        :schema schema})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaCommit
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaCommit [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (Schema/to-edn (.commitSchema client (CommitSchemaRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaRollback

(def ^:private SchemaRollback-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaRollback]]]
      [:request [:catn [:request :gcp.pubsub.SchemaService/RollbackSchemaRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.pubsub.SchemaService/RollbackSchemaRequest]]]
      [:schemaName-rev [:catn [:schemaName :gcp.pubsub.v1/SchemaName] [:revisionId :non-empty-string]]]
      [:schemaRef-rev [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:revisionId :non-empty-string]]]]
   3 [:altn
      [:client-schemaName-rev [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName] [:revisionId :non-empty-string]]]
      [:client-schemaRef-rev [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:revisionId :non-empty-string]]]
      [:project-schema-rev [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :non-empty-string] [:revisionId :non-empty-string]]]]
   4 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schema :non-empty-string]
      [:revisionId :non-empty-string]]})

(dwim/defdwim ->SchemaRollback
              {:facade    gcp.pubsub/rollback-schema
               :cmd       :gcp.pubsub.SchemaService/SchemaRollback
               :returns   {:schema :gcp.pubsub.v1/Schema}
               :arities   SchemaRollback-arities
               :normalize (fn [{:keys [cmd client request revisionId] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaRollback))
                                (let [resolved-req (or request
                                                       {:name       (resolve-schema-ref m)
                                                        :revisionId revisionId})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaRollback
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaRollback [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (Schema/to-edn (.rollbackSchema client (RollbackSchemaRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaDeleteRevision

(def ^:private SchemaDeleteRevision-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaDeleteRevision]]]
      [:request [:catn [:request :gcp.pubsub.SchemaService/DeleteSchemaRevisionRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.pubsub.SchemaService/DeleteSchemaRevisionRequest]]]
      [:schemaName-rev [:catn [:schemaName :gcp.pubsub.v1/SchemaName] [:revisionId :non-empty-string]]]
      [:schemaRef-rev [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:revisionId :non-empty-string]]]]
   3 [:altn
      [:client-schemaName-rev [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName] [:revisionId :non-empty-string]]]
      [:client-schemaRef-rev [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:revisionId :non-empty-string]]]
      [:project-schema-rev [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :non-empty-string] [:revisionId :non-empty-string]]]]
   4 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schema :non-empty-string]
      [:revisionId :non-empty-string]]})

(dwim/defdwim ->SchemaDeleteRevision
              {:facade    gcp.pubsub/delete-schema-revision
               :cmd       :gcp.pubsub.SchemaService/SchemaDeleteRevision
               :returns   {:schema :gcp.pubsub.v1/Schema}
               :arities   SchemaDeleteRevision-arities
               :normalize (fn [{:keys [cmd client request revisionId] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaDeleteRevision))
                                (let [resolved-req (or request
                                                       {:name (str (resolve-schema-ref m) "@" revisionId)})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaDeleteRevision
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaDeleteRevision [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (Schema/to-edn (.deleteSchemaRevision client (DeleteSchemaRevisionRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaValidate

(def ^:private SchemaValidate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaValidate]]]
      [:request [:catn [:request :gcp.pubsub.v1/ValidateSchemaRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.pubsub.v1/ValidateSchemaRequest]]]
      [:projectName-schema [:catn [:projectName :gcp.pubsub.v1/ProjectName] [:schema :gcp.pubsub.v1/Schema]]]
      [:projectPath-schema [:catn [:project :gcp.pubsub.SchemaService/project-path] [:schema :gcp.pubsub.v1/Schema]]]
      [:project-schema [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :gcp.pubsub.v1/Schema]]]]
   3 [:altn
      [:client-projectName-schema [:catn [:client :gcp.pubsub.SchemaService/client] [:projectName :gcp.pubsub.v1/ProjectName] [:schema :gcp.pubsub.v1/Schema]]]
      [:client-projectPath-schema [:catn [:client :gcp.pubsub.SchemaService/client] [:project :gcp.pubsub.SchemaService/project-path] [:schema :gcp.pubsub.v1/Schema]]]
      [:client-project-schema [:catn [:client :gcp.pubsub.SchemaService/client] [:project :gcp.pubsub.SchemaService/project-id] [:schema :gcp.pubsub.v1/Schema]]]]})

(dwim/defdwim ->SchemaValidate
              {:facade    gcp.pubsub/validate-schema
               :cmd       :gcp.pubsub.SchemaService/SchemaValidate
               :returns   {:schema :gcp.pubsub.v1/ValidateSchemaResponse}
               :arities   SchemaValidate-arities
               :normalize (fn [{:keys [cmd client request schema] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaValidate))
                                (let [resolved-req (or (some-> request (update :parent conform-project-resource-string))
                                                       {:parent (resolve-project-ref m)
                                                        :schema schema})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaValidate
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaValidate [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (ValidateSchemaResponse/to-edn (.validateSchema client (ValidateSchemaRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! MessageValidate

(def ^:private MessageValidate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/MessageValidate]]]
      [:request [:catn [:request :gcp.pubsub.v1/ValidateMessageRequest]]]]
   2 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:request :gcp.pubsub.v1/ValidateMessageRequest]]})

(dwim/defdwim ->MessageValidate
              {:facade    gcp.pubsub/validate-message
               :cmd       :gcp.pubsub.SchemaService/MessageValidate
               :returns   {:schema :gcp.pubsub.v1/ValidateMessageResponse}
               :arities   MessageValidate-arities
               :normalize (fn [{:keys [cmd client request]}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/MessageValidate))
                                (cond-> {:op      :gcp.pubsub.SchemaService/MessageValidate
                                         :request request}
                                  (some? client) (assoc :schemaService client))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/MessageValidate [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (ValidateMessageResponse/to-edn (.validateMessage client (ValidateMessageRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaGetIamPolicy

(def ^:private SchemaGetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaGetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:schemaName [:catn [:schemaName :gcp.pubsub.v1/SchemaName]]]
      [:schemaRef [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-schemaName [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName]]]
      [:client-schemaRef [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref]]]
      [:project-schema [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schema :non-empty-string]]})

(dwim/defdwim ->SchemaGetIamPolicy
              {:facade    gcp.pubsub/get-schema-iam-policy
               :cmd       :gcp.pubsub.SchemaService/SchemaGetIamPolicy
               :returns   {:schema :gcp.foreign.com.google.iam.v1/Policy}
               :arities   SchemaGetIamPolicy-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaGetIamPolicy))
                                (let [resolved-req (or request {:resource (resolve-schema-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaGetIamPolicy
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaGetIamPolicy [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (iam/Policy-to-edn (.getIamPolicy client (iam/GetIamPolicyRequest-from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaSetIamPolicy

(def ^:private SchemaSetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaSetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]
      [:schemaName-policy [:catn [:schemaName :gcp.pubsub.v1/SchemaName] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:schemaRef-policy [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]]
   3 [:altn
      [:client-schemaName-policy [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:client-schemaRef-policy [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:project-schema-policy [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :non-empty-string] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]]
   4 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schema :non-empty-string]
      [:policy :gcp.foreign.com.google.iam.v1/Policy]]})

(dwim/defdwim ->SchemaSetIamPolicy
              {:facade    gcp.pubsub/set-schema-iam-policy
               :cmd       :gcp.pubsub.SchemaService/SchemaSetIamPolicy
               :returns   {:schema :gcp.foreign.com.google.iam.v1/Policy}
               :arities   SchemaSetIamPolicy-arities
               :normalize (fn [{:keys [cmd client request policy] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaSetIamPolicy))
                                (let [resolved-req (or request {:resource (resolve-schema-ref m)
                                                                :policy   policy})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaSetIamPolicy
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaSetIamPolicy [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (iam/Policy-to-edn (.setIamPolicy client (iam/SetIamPolicyRequest-from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SchemaTestIamPermissions

(def ^:private SchemaTestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SchemaService/SchemaTestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SchemaService/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]
      [:schemaName-perms [:catn [:schemaName :gcp.pubsub.v1/SchemaName] [:permissions [:sequential :string]]]]
      [:schemaRef-perms [:catn [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:permissions [:sequential :string]]]]]
   3 [:altn
      [:client-schemaName-perms [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaName :gcp.pubsub.v1/SchemaName] [:permissions [:sequential :string]]]]
      [:client-schemaRef-perms [:catn [:client :gcp.pubsub.SchemaService/client] [:schemaRef :gcp.pubsub.SchemaService/schema-ref] [:permissions [:sequential :string]]]]
      [:project-schema-perms [:catn [:project :gcp.pubsub.SchemaService/project-id] [:schema :non-empty-string] [:permissions [:sequential :string]]]]]
   4 [:catn
      [:client :gcp.pubsub.SchemaService/client]
      [:project :gcp.pubsub.SchemaService/project-id]
      [:schema :non-empty-string]
      [:permissions [:sequential :string]]]})

(dwim/defdwim ->SchemaTestIamPermissions
              {:facade    gcp.pubsub/test-schema-iam-permissions
               :cmd       :gcp.pubsub.SchemaService/SchemaTestIamPermissions
               :returns   {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
               :arities   SchemaTestIamPermissions-arities
               :normalize (fn [{:keys [cmd client request permissions] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SchemaService/SchemaTestIamPermissions))
                                (let [resolved-req (or request {:resource    (resolve-schema-ref m)
                                                                :permissions (vec permissions)})]
                                  (cond-> {:op      :gcp.pubsub.SchemaService/SchemaTestIamPermissions
                                           :request resolved-req}
                                    (some? client) (assoc :schemaService client)))))})

(defmethod g/-execute! :gcp.pubsub.SchemaService/SchemaTestIamPermissions [{:keys [schemaService request]}]
  (let [client (client schemaService)]
    (iam/TestIamPermissionsResponse-to-edn
      (.testIamPermissions client (iam/TestIamPermissionsRequest-from-edn request)))))
