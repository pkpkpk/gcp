(ns gcp.cloudbuild.repositories.core
  (:require
   [clojure.string :as string]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.cloudbuild.RepositoryManagerSettings :as RepositoryManagerSettings]
   [gcp.cloudbuild.v2.BatchCreateRepositoriesRequest :as BatchCreateRepositoriesRequest]
   [gcp.cloudbuild.v2.BatchCreateRepositoriesResponse :as BatchCreateRepositoriesResponse]
   [gcp.cloudbuild.v2.Connection :as Connection]
   [gcp.cloudbuild.v2.CreateConnectionRequest :as CreateConnectionRequest]
   [gcp.cloudbuild.v2.CreateRepositoryRequest :as CreateRepositoryRequest]
   [gcp.cloudbuild.v2.DeleteConnectionRequest :as DeleteConnectionRequest]
   [gcp.cloudbuild.v2.DeleteRepositoryRequest :as DeleteRepositoryRequest]
   [gcp.cloudbuild.v2.FetchGitRefsRequest :as FetchGitRefsRequest]
   [gcp.cloudbuild.v2.FetchGitRefsResponse :as FetchGitRefsResponse]
   [gcp.cloudbuild.v2.FetchLinkableRepositoriesRequest :as FetchLinkableRepositoriesRequest]
   [gcp.cloudbuild.v2.FetchReadTokenRequest :as FetchReadTokenRequest]
   [gcp.cloudbuild.v2.FetchReadTokenResponse :as FetchReadTokenResponse]
   [gcp.cloudbuild.v2.FetchReadWriteTokenRequest :as FetchReadWriteTokenRequest]
   [gcp.cloudbuild.v2.FetchReadWriteTokenResponse :as FetchReadWriteTokenResponse]
   [gcp.cloudbuild.v2.GetConnectionRequest :as GetConnectionRequest]
   [gcp.cloudbuild.v2.GetRepositoryRequest :as GetRepositoryRequest]
   [gcp.cloudbuild.v2.ListConnectionsRequest :as ListConnectionsRequest]
   [gcp.cloudbuild.v2.ListRepositoriesRequest :as ListRepositoriesRequest]
   [gcp.cloudbuild.v2.OperationMetadata :as OperationMetadata]
   [gcp.cloudbuild.v2.Repository :as Repository]
   [gcp.cloudbuild.v2.UpdateConnectionRequest :as UpdateConnectionRequest]
   [gcp.foreign.com.google.iam.v1 :as v1])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.devtools.cloudbuild.v2 RepositoryManagerClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable RepositoryManagerClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (RepositoryManagerClient/create (RepositoryManagerSettings/from-edn arg))))

(defn client
  "Returns a cached shared RepositoryManagerClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a RepositoryManagerClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? RepositoryManagerClient arg)
         arg
         (or (get @*clients arg)
             (let [c (new-client arg)]
               (swap! *clients assoc arg c)
               c))))))

(defn close-clients!
  "Closes and evicts all cached clients in `*clients`. Optional `opts` forwarded to `g/close!`."
  ([]
   (close-clients! nil))
  ([opts]
   (let [[old _] (reset-vals! *clients {})]
     (doseq [c (vals old)]
       (g/close! c opts)))
   nil))

(def registry
  {:gcp.cloudbuild.repositories.core/client
   [:or
    {:gcp/key       :gcp.cloudbuild.repositories.core/client
     :doc           "A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client."
     :error/message "a RepositoryManagerClient, RepositoryManagerSettings, or nil for default"}
    (g/instance-schema com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient)
    :gcp.cloudbuild/RepositoryManagerSettings]

   :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.batchCreateRepositoriesAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest]]

   :gcp.cloudbuild.repositories.core/CreateConnectionAsync
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.createConnectionAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/CreateConnectionAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/CreateConnectionRequest]]

   :gcp.cloudbuild.repositories.core/CreateRepositoryAsync
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.createRepositoryAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/CreateRepositoryAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/CreateRepositoryRequest]]

   :gcp.cloudbuild.repositories.core/DeleteConnectionAsync
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.deleteConnectionAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/DeleteConnectionAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/DeleteConnectionRequest]]

   :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.deleteRepositoryAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/DeleteRepositoryRequest]]

   :gcp.cloudbuild.repositories.core/FetchGitRefs
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.fetchGitRefs"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/FetchGitRefs]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/FetchGitRefsRequest]]

   :gcp.cloudbuild.repositories.core/FetchLinkableRepositories
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.fetchLinkableRepositories"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/FetchLinkableRepositories]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/FetchLinkableRepositoriesRequest]]

   :gcp.cloudbuild.repositories.core/FetchReadToken
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.fetchReadToken"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/FetchReadToken]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/FetchReadTokenRequest]]

   :gcp.cloudbuild.repositories.core/FetchReadWriteToken
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.fetchReadWriteToken"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/FetchReadWriteToken]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/FetchReadWriteTokenRequest]]

   :gcp.cloudbuild.repositories.core/GetConnection
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.getConnection"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/GetConnection]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/GetConnectionRequest]]

   :gcp.cloudbuild.repositories.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.cloudbuild.repositories.core/GetRepository
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.getRepository"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/GetRepository]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/GetRepositoryRequest]]

   :gcp.cloudbuild.repositories.core/ListConnections
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.listConnections"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/ListConnections]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/ListConnectionsRequest]]

   :gcp.cloudbuild.repositories.core/ListRepositories
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.listRepositories"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/ListRepositories]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/ListRepositoriesRequest]]

   :gcp.cloudbuild.repositories.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.cloudbuild.repositories.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.cloudbuild.repositories.core/UpdateConnectionAsync
   [:map {:closed true :doc "cmd definition for RepositoryManagerClient.updateConnectionAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.repositories.core/UpdateConnectionAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.repositories.core/client]]
    [:request :gcp.cloudbuild.v2/UpdateConnectionRequest]]})

(g/include-registry! "gcp.cloudbuild.repositories.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! BatchCreateRepositoriesAsync

(def ^:private BatchCreateRepositoriesAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest]]]]})

(dwim/defdwim ->BatchCreateRepositoriesAsync
  {:facade    gcp.cloudbuild.repositories/batch-create-repositories-async
   :cmd       :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync
   :group       :repositories
   :semantics #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "batchCreateRepositoriesAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v2/BatchCreateRepositoriesResponse :metadata :gcp.cloudbuild.v2/OperationMetadata}
   :arities   BatchCreateRepositoriesAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (g/wrap-operation-future
      (.batchCreateRepositoriesAsync cli (BatchCreateRepositoriesRequest/from-edn request))
      BatchCreateRepositoriesResponse/to-edn
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateConnectionAsync

(def ^:private CreateConnectionAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/CreateConnectionAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/CreateConnectionRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/CreateConnectionRequest]]]]})

(dwim/defdwim ->CreateConnectionAsync
  {:facade    gcp.cloudbuild.repositories/create-connection-async
   :cmd       :gcp.cloudbuild.repositories.core/CreateConnectionAsync
   :group       :connections
   :semantics #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "createConnectionAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v2/Connection :metadata :gcp.cloudbuild.v2/OperationMetadata}
   :arities   CreateConnectionAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/CreateConnectionAsync))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/CreateConnectionAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/CreateConnectionAsync [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (g/wrap-operation-future
      (.createConnectionAsync cli (CreateConnectionRequest/from-edn request))
      Connection/to-edn
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateRepositoryAsync

(def ^:private CreateRepositoryAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/CreateRepositoryAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/CreateRepositoryRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/CreateRepositoryRequest]]]]})

(dwim/defdwim ->CreateRepositoryAsync
  {:facade    gcp.cloudbuild.repositories/create-repository-async
   :cmd       :gcp.cloudbuild.repositories.core/CreateRepositoryAsync
   :group       :repositories
   :semantics #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "createRepositoryAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v2/Repository :metadata :gcp.cloudbuild.v2/OperationMetadata}
   :arities   CreateRepositoryAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/CreateRepositoryAsync))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/CreateRepositoryAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/CreateRepositoryAsync [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (g/wrap-operation-future
      (.createRepositoryAsync cli (CreateRepositoryRequest/from-edn request))
      Repository/to-edn
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteConnectionAsync

(def ^:private DeleteConnectionAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/DeleteConnectionAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/DeleteConnectionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/DeleteConnectionRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.repositories.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteConnectionAsync
  {:facade    gcp.cloudbuild.repositories/delete-connection-async
   :cmd       :gcp.cloudbuild.repositories.core/DeleteConnectionAsync
   :group       :connections
   :semantics #{:async :destructive}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "deleteConnectionAsync"}
   :returns   {:future :operation-future :schema :nil :metadata :gcp.cloudbuild.v2/OperationMetadata}
   :arities   DeleteConnectionAsync-arities
   :normalize (fn [{:keys [cmd client request name]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/DeleteConnectionAsync))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/DeleteConnectionAsync
                             :request (or request {:name name})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/DeleteConnectionAsync [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (g/wrap-operation-future
      (.deleteConnectionAsync cli (DeleteConnectionRequest/from-edn request))
      (constantly nil)
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteRepositoryAsync

(def ^:private DeleteRepositoryAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/DeleteRepositoryRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/DeleteRepositoryRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.repositories.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteRepositoryAsync
  {:facade    gcp.cloudbuild.repositories/delete-repository-async
   :cmd       :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync
   :group       :repositories
   :semantics #{:async :destructive}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "deleteRepositoryAsync"}
   :returns   {:future :operation-future :schema :nil :metadata :gcp.cloudbuild.v2/OperationMetadata}
   :arities   DeleteRepositoryAsync-arities
   :normalize (fn [{:keys [cmd client request name]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync
                             :request (or request {:name name})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (g/wrap-operation-future
      (.deleteRepositoryAsync cli (DeleteRepositoryRequest/from-edn request))
      (constantly nil)
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! FetchGitRefs

(def ^:private FetchGitRefs-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/FetchGitRefs]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/FetchGitRefsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/FetchGitRefsRequest]]]]})

(dwim/defdwim ->FetchGitRefs
  {:facade    gcp.cloudbuild.repositories/fetch-git-refs
   :cmd       :gcp.cloudbuild.repositories.core/FetchGitRefs
   :group       :repositories
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "fetchGitRefs"}
   :returns   {:schema :gcp.cloudbuild.v2/FetchGitRefsResponse}
   :arities   FetchGitRefs-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/FetchGitRefs))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/FetchGitRefs
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/FetchGitRefs [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [response (.fetchGitRefs cli (FetchGitRefsRequest/from-edn request))]
      (FetchGitRefsResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! FetchLinkableRepositories

(def ^:private FetchLinkableRepositories-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/FetchLinkableRepositories]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/FetchLinkableRepositoriesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/FetchLinkableRepositoriesRequest]]]]})

(dwim/defdwim ->FetchLinkableRepositories
  {:facade    gcp.cloudbuild.repositories/fetch-linkable-repositories
   :cmd       :gcp.cloudbuild.repositories.core/FetchLinkableRepositories
   :group       :repositories
   :semantics   #{:lazy :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "fetchLinkableRepositories"}
   :returns   {:collection :lazy-seq :schema :gcp.cloudbuild.v2/Repository}
   :arities   FetchLinkableRepositories-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/FetchLinkableRepositories))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/FetchLinkableRepositories
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/FetchLinkableRepositories [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [^AbstractPagedListResponse response (.fetchLinkableRepositories cli (FetchLinkableRepositoriesRequest/from-edn request))]
      (map Repository/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! FetchReadToken

(def ^:private FetchReadToken-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/FetchReadToken]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/FetchReadTokenRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/FetchReadTokenRequest]]]]})

(dwim/defdwim ->FetchReadToken
  {:facade    gcp.cloudbuild.repositories/fetch-read-token
   :cmd       :gcp.cloudbuild.repositories.core/FetchReadToken
   :group       :repositories
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "fetchReadToken"}
   :returns   {:schema :gcp.cloudbuild.v2/FetchReadTokenResponse}
   :arities   FetchReadToken-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/FetchReadToken))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/FetchReadToken
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/FetchReadToken [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [response (.fetchReadToken cli (FetchReadTokenRequest/from-edn request))]
      (FetchReadTokenResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! FetchReadWriteToken

(def ^:private FetchReadWriteToken-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/FetchReadWriteToken]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/FetchReadWriteTokenRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/FetchReadWriteTokenRequest]]]]})

(dwim/defdwim ->FetchReadWriteToken
  {:facade    gcp.cloudbuild.repositories/fetch-read-write-token
   :cmd       :gcp.cloudbuild.repositories.core/FetchReadWriteToken
   :group       :repositories
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "fetchReadWriteToken"}
   :returns   {:schema :gcp.cloudbuild.v2/FetchReadWriteTokenResponse}
   :arities   FetchReadWriteToken-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/FetchReadWriteToken))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/FetchReadWriteToken
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/FetchReadWriteToken [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [response (.fetchReadWriteToken cli (FetchReadWriteTokenRequest/from-edn request))]
      (FetchReadWriteTokenResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetConnection

(def ^:private GetConnection-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/GetConnection]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/GetConnectionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/GetConnectionRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.repositories.core/client] [:name :string]]]]})

(dwim/defdwim ->GetConnection
  {:facade    gcp.cloudbuild.repositories/get-connection
   :cmd       :gcp.cloudbuild.repositories.core/GetConnection
   :group       :connections
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "getConnection"}
   :returns   {:schema :gcp.cloudbuild.v2/Connection}
   :arities   GetConnection-arities
   :normalize (fn [{:keys [cmd client request name]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/GetConnection))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/GetConnection
                             :request (or request {:name name})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/GetConnection [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [response (.getConnection cli (GetConnectionRequest/from-edn request))]
      (Connection/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade    gcp.cloudbuild.repositories/get-iam-policy
   :cmd       :gcp.cloudbuild.repositories.core/GetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "getIamPolicy"}
   :returns   {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :arities   GetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/GetIamPolicy))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/GetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/GetIamPolicy [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [response (.getIamPolicy cli (v1/GetIamPolicyRequest-from-edn request))]
      (v1/Policy-to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetRepository

(def ^:private GetRepository-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/GetRepository]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/GetRepositoryRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/GetRepositoryRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.repositories.core/client] [:name :string]]]]})

(dwim/defdwim ->GetRepository
  {:facade    gcp.cloudbuild.repositories/get-repository
   :cmd       :gcp.cloudbuild.repositories.core/GetRepository
   :group       :repositories
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "getRepository"}
   :returns   {:schema :gcp.cloudbuild.v2/Repository}
   :arities   GetRepository-arities
   :normalize (fn [{:keys [cmd client request name]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/GetRepository))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/GetRepository
                             :request (or request {:name name})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/GetRepository [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [response (.getRepository cli (GetRepositoryRequest/from-edn request))]
      (Repository/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListConnections

(def ^:private ListConnections-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/ListConnections]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/ListConnectionsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/ListConnectionsRequest]]]
      [:client-parent [:catn [:client :gcp.cloudbuild.repositories.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListConnections
  {:facade    gcp.cloudbuild.repositories/list-connections
   :cmd       :gcp.cloudbuild.repositories.core/ListConnections
   :group       :connections
   :semantics   #{:lazy :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "listConnections"}
   :returns   {:collection :lazy-seq :schema :gcp.cloudbuild.v2/Connection}
   :arities   ListConnections-arities
   :normalize (fn [{:keys [cmd client request parent]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/ListConnections))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/ListConnections
                             :request (or request {:parent parent})}
                      (some? client) (assoc :client client))))})

#!----------------------------------------------------------------------------------------------------------------------
#! ListRepositories

(def ^:private ListRepositories-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/ListRepositories]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/ListRepositoriesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/ListRepositoriesRequest]]]
      [:client-parent [:catn [:client :gcp.cloudbuild.repositories.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListRepositories
  {:facade    gcp.cloudbuild.repositories/list-repositories
   :cmd       :gcp.cloudbuild.repositories.core/ListRepositories
   :group       :repositories
   :semantics   #{:lazy :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "listRepositories"}
   :returns   {:collection :lazy-seq :schema :gcp.cloudbuild.v2/Repository}
   :arities   ListRepositories-arities
   :normalize (fn [{:keys [cmd client request parent]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/ListRepositories))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/ListRepositories
                             :request (or request {:parent parent})}
                      (some? client) (assoc :client client))))})

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade    gcp.cloudbuild.repositories/set-iam-policy
   :cmd       :gcp.cloudbuild.repositories.core/SetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :update :admin-iam}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "setIamPolicy"}
   :returns   {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :arities   SetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/SetIamPolicy))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/SetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/SetIamPolicy [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [response (.setIamPolicy cli (v1/SetIamPolicyRequest-from-edn request))]
      (v1/Policy-to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade    gcp.cloudbuild.repositories/test-iam-permissions
   :cmd       :gcp.cloudbuild.repositories.core/TestIamPermissions
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "testIamPermissions"}
   :returns   {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
   :arities   TestIamPermissions-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/TestIamPermissions))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/TestIamPermissions
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/TestIamPermissions [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (let [response (.testIamPermissions cli (v1/TestIamPermissionsRequest-from-edn request))]
      (v1/TestIamPermissionsResponse-to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateConnectionAsync

(def ^:private UpdateConnectionAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.repositories.core/UpdateConnectionAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v2/UpdateConnectionRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.repositories.core/client] [:request :gcp.cloudbuild.v2/UpdateConnectionRequest]]]]})

(dwim/defdwim ->UpdateConnectionAsync
  {:facade    gcp.cloudbuild.repositories/update-connection-async
   :cmd       :gcp.cloudbuild.repositories.core/UpdateConnectionAsync
   :group       :connections
   :semantics   #{:async :update}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient" :method "updateConnectionAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v2/Connection :metadata :gcp.cloudbuild.v2/OperationMetadata}
   :arities   UpdateConnectionAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.repositories.core/UpdateConnectionAsync))
                    (cond-> {:op :gcp.cloudbuild.repositories.core/UpdateConnectionAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.repositories.core/UpdateConnectionAsync [{c :client :keys [request]}]
  (let [^RepositoryManagerClient cli (client c)]
    (g/wrap-operation-future
      (.updateConnectionAsync cli (UpdateConnectionRequest/from-edn request))
      Connection/to-edn
      OperationMetadata/to-edn)))
