(ns gcp.cloudbuild.core
  (:require
   [clojure.string :as string]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.cloudbuild.CloudBuildSettings :as CloudBuildSettings]
   [gcp.cloudbuild.v1.ApproveBuildRequest :as ApproveBuildRequest]
   [gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesRequest :as BatchCreateBitbucketServerConnectedRepositoriesRequest]
   [gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponse :as BatchCreateBitbucketServerConnectedRepositoriesResponse]
   [gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata :as BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata]
   [gcp.cloudbuild.v1.BitbucketServerConfig :as BitbucketServerConfig]
   [gcp.cloudbuild.v1.BitbucketServerRepository :as BitbucketServerRepository]
   [gcp.cloudbuild.v1.Build :as Build]
   [gcp.cloudbuild.v1.BuildOperationMetadata :as BuildOperationMetadata]
   [gcp.cloudbuild.v1.BuildTrigger :as BuildTrigger]
   [gcp.cloudbuild.v1.CancelBuildRequest :as CancelBuildRequest]
   [gcp.cloudbuild.v1.CreateBitbucketServerConfigOperationMetadata :as CreateBitbucketServerConfigOperationMetadata]
   [gcp.cloudbuild.v1.CreateBitbucketServerConfigRequest :as CreateBitbucketServerConfigRequest]
   [gcp.cloudbuild.v1.CreateBuildRequest :as CreateBuildRequest]
   [gcp.cloudbuild.v1.CreateBuildTriggerRequest :as CreateBuildTriggerRequest]
   [gcp.cloudbuild.v1.CreateGitHubEnterpriseConfigOperationMetadata :as CreateGitHubEnterpriseConfigOperationMetadata]
   [gcp.cloudbuild.v1.CreateGitHubEnterpriseConfigRequest :as CreateGitHubEnterpriseConfigRequest]
   [gcp.cloudbuild.v1.CreateWorkerPoolOperationMetadata :as CreateWorkerPoolOperationMetadata]
   [gcp.cloudbuild.v1.CreateWorkerPoolRequest :as CreateWorkerPoolRequest]
   [gcp.cloudbuild.v1.DefaultServiceAccount :as DefaultServiceAccount]
   [gcp.cloudbuild.v1.DeleteBitbucketServerConfigOperationMetadata :as DeleteBitbucketServerConfigOperationMetadata]
   [gcp.cloudbuild.v1.DeleteBitbucketServerConfigRequest :as DeleteBitbucketServerConfigRequest]
   [gcp.cloudbuild.v1.DeleteBuildTriggerRequest :as DeleteBuildTriggerRequest]
   [gcp.cloudbuild.v1.DeleteGitHubEnterpriseConfigOperationMetadata :as DeleteGitHubEnterpriseConfigOperationMetadata]
   [gcp.cloudbuild.v1.DeleteGitHubEnterpriseConfigRequest :as DeleteGitHubEnterpriseConfigRequest]
   [gcp.cloudbuild.v1.DeleteWorkerPoolOperationMetadata :as DeleteWorkerPoolOperationMetadata]
   [gcp.cloudbuild.v1.DeleteWorkerPoolRequest :as DeleteWorkerPoolRequest]
   [gcp.cloudbuild.v1.GetBitbucketServerConfigRequest :as GetBitbucketServerConfigRequest]
   [gcp.cloudbuild.v1.GetBuildRequest :as GetBuildRequest]
   [gcp.cloudbuild.v1.GetBuildTriggerRequest :as GetBuildTriggerRequest]
   [gcp.cloudbuild.v1.GetDefaultServiceAccountRequest :as GetDefaultServiceAccountRequest]
   [gcp.cloudbuild.v1.GetGitHubEnterpriseConfigRequest :as GetGitHubEnterpriseConfigRequest]
   [gcp.cloudbuild.v1.GetWorkerPoolRequest :as GetWorkerPoolRequest]
   [gcp.cloudbuild.v1.GitHubEnterpriseConfig :as GitHubEnterpriseConfig]
   [gcp.cloudbuild.v1.ListBitbucketServerConfigsRequest :as ListBitbucketServerConfigsRequest]
   [gcp.cloudbuild.v1.ListBitbucketServerRepositoriesRequest :as ListBitbucketServerRepositoriesRequest]
   [gcp.cloudbuild.v1.ListBuildTriggersRequest :as ListBuildTriggersRequest]
   [gcp.cloudbuild.v1.ListBuildsRequest :as ListBuildsRequest]
   [gcp.cloudbuild.v1.ListGithubEnterpriseConfigsRequest :as ListGithubEnterpriseConfigsRequest]
   [gcp.cloudbuild.v1.ListGithubEnterpriseConfigsResponse :as ListGithubEnterpriseConfigsResponse]
   [gcp.cloudbuild.v1.ListWorkerPoolsRequest :as ListWorkerPoolsRequest]
   [gcp.cloudbuild.v1.ReceiveTriggerWebhookRequest :as ReceiveTriggerWebhookRequest]
   [gcp.cloudbuild.v1.ReceiveTriggerWebhookResponse :as ReceiveTriggerWebhookResponse]
   [gcp.cloudbuild.v1.RegionalWebhookRequest :as RegionalWebhookRequest]
   [gcp.cloudbuild.v1.RetryBuildRequest :as RetryBuildRequest]
   [gcp.cloudbuild.v1.RunBuildTriggerRequest :as RunBuildTriggerRequest]
   [gcp.cloudbuild.v1.UpdateBitbucketServerConfigOperationMetadata :as UpdateBitbucketServerConfigOperationMetadata]
   [gcp.cloudbuild.v1.UpdateBitbucketServerConfigRequest :as UpdateBitbucketServerConfigRequest]
   [gcp.cloudbuild.v1.UpdateBuildTriggerRequest :as UpdateBuildTriggerRequest]
   [gcp.cloudbuild.v1.UpdateGitHubEnterpriseConfigOperationMetadata :as UpdateGitHubEnterpriseConfigOperationMetadata]
   [gcp.cloudbuild.v1.UpdateGitHubEnterpriseConfigRequest :as UpdateGitHubEnterpriseConfigRequest]
   [gcp.cloudbuild.v1.UpdateWorkerPoolOperationMetadata :as UpdateWorkerPoolOperationMetadata]
   [gcp.cloudbuild.v1.UpdateWorkerPoolRequest :as UpdateWorkerPoolRequest]
   [gcp.cloudbuild.v1.WebhookRequest :as WebhookRequest]
   [gcp.cloudbuild.v1.WorkerPool :as WorkerPool])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.devtools.cloudbuild.v1 CloudBuildClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable CloudBuildClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (CloudBuildClient/create (CloudBuildSettings/from-edn arg))))

(defn client
  "Returns a cached shared CloudBuildClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a CloudBuildClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? CloudBuildClient arg)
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
  {:gcp.cloudbuild.core/client
   [:or
    {:gcp/key       :gcp.cloudbuild.core/client
     :doc           "A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client."
     :error/message "a CloudBuildClient, CloudBuildSettings, or nil for default"}
    (g/instance-schema com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient)
    :gcp.cloudbuild/CloudBuildSettings]

   :gcp.cloudbuild.core/ApproveBuildAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.approveBuildAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ApproveBuildAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/ApproveBuildRequest]]

   :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.batchCreateBitbucketServerConnectedRepositoriesAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest]]

   :gcp.cloudbuild.core/CancelBuild
   [:map {:closed true :doc "cmd definition for CloudBuildClient.cancelBuild"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/CancelBuild]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/CancelBuildRequest]]

   :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.createBitbucketServerConfigAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest]]

   :gcp.cloudbuild.core/CreateBuildAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.createBuildAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/CreateBuildAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/CreateBuildRequest]]

   :gcp.cloudbuild.core/CreateBuildTrigger
   [:map {:closed true :doc "cmd definition for CloudBuildClient.createBuildTrigger"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/CreateBuildTrigger]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/CreateBuildTriggerRequest]]

   :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.createGitHubEnterpriseConfigAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest]]

   :gcp.cloudbuild.core/CreateWorkerPoolAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.createWorkerPoolAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/CreateWorkerPoolAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/CreateWorkerPoolRequest]]

   :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.deleteBitbucketServerConfigAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/DeleteBitbucketServerConfigRequest]]

   :gcp.cloudbuild.core/DeleteBuildTrigger
   [:map {:closed true :doc "cmd definition for CloudBuildClient.deleteBuildTrigger"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/DeleteBuildTrigger]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/DeleteBuildTriggerRequest]]

   :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.deleteGitHubEnterpriseConfigAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest]]

   :gcp.cloudbuild.core/DeleteWorkerPoolAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.deleteWorkerPoolAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/DeleteWorkerPoolAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/DeleteWorkerPoolRequest]]

   :gcp.cloudbuild.core/GetBitbucketServerConfig
   [:map {:closed true :doc "cmd definition for CloudBuildClient.getBitbucketServerConfig"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/GetBitbucketServerConfig]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest]]

   :gcp.cloudbuild.core/GetBuild
   [:map {:closed true :doc "cmd definition for CloudBuildClient.getBuild"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/GetBuild]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/GetBuildRequest]]

   :gcp.cloudbuild.core/GetBuildTrigger
   [:map {:closed true :doc "cmd definition for CloudBuildClient.getBuildTrigger"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/GetBuildTrigger]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/GetBuildTriggerRequest]]

   :gcp.cloudbuild.core/GetDefaultServiceAccount
   [:map {:closed true :doc "cmd definition for CloudBuildClient.getDefaultServiceAccount"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/GetDefaultServiceAccount]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest]]

   :gcp.cloudbuild.core/GetGitHubEnterpriseConfig
   [:map {:closed true :doc "cmd definition for CloudBuildClient.getGitHubEnterpriseConfig"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/GetGitHubEnterpriseConfig]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest]]

   :gcp.cloudbuild.core/GetWorkerPool
   [:map {:closed true :doc "cmd definition for CloudBuildClient.getWorkerPool"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/GetWorkerPool]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/GetWorkerPoolRequest]]

   :gcp.cloudbuild.core/ListBitbucketServerConfigs
   [:map {:closed true :doc "cmd definition for CloudBuildClient.listBitbucketServerConfigs"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ListBitbucketServerConfigs]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/ListBitbucketServerConfigsRequest]]

   :gcp.cloudbuild.core/ListBitbucketServerRepositories
   [:map {:closed true :doc "cmd definition for CloudBuildClient.listBitbucketServerRepositories"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ListBitbucketServerRepositories]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest]]

   :gcp.cloudbuild.core/ListBuildTriggers
   [:map {:closed true :doc "cmd definition for CloudBuildClient.listBuildTriggers"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ListBuildTriggers]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/ListBuildTriggersRequest]]

   :gcp.cloudbuild.core/ListBuilds
   [:map {:closed true :doc "cmd definition for CloudBuildClient.listBuilds"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ListBuilds]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/ListBuildsRequest]]

   :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs
   [:map {:closed true :doc "cmd definition for CloudBuildClient.listGitHubEnterpriseConfigs"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest]]

   :gcp.cloudbuild.core/ListWorkerPools
   [:map {:closed true :doc "cmd definition for CloudBuildClient.listWorkerPools"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ListWorkerPools]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/ListWorkerPoolsRequest]]

   :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook
   [:map {:closed true :doc "cmd definition for CloudBuildClient.receiveGitHubDotComWebhook"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/WebhookRequest]]

   :gcp.cloudbuild.core/ReceiveRegionalWebhook
   [:map {:closed true :doc "cmd definition for CloudBuildClient.receiveRegionalWebhook"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ReceiveRegionalWebhook]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/RegionalWebhookRequest]]

   :gcp.cloudbuild.core/ReceiveTriggerWebhook
   [:map {:closed true :doc "cmd definition for CloudBuildClient.receiveTriggerWebhook"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ReceiveTriggerWebhook]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest]]

   :gcp.cloudbuild.core/ReceiveWebhook
   [:map {:closed true :doc "cmd definition for CloudBuildClient.receiveWebhook"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/ReceiveWebhook]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/WebhookRequest]]

   :gcp.cloudbuild.core/RetryBuildAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.retryBuildAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/RetryBuildAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/RetryBuildRequest]]

   :gcp.cloudbuild.core/RunBuildTriggerAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.runBuildTriggerAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/RunBuildTriggerAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/RunBuildTriggerRequest]]

   :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.updateBitbucketServerConfigAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest]]

   :gcp.cloudbuild.core/UpdateBuildTrigger
   [:map {:closed true :doc "cmd definition for CloudBuildClient.updateBuildTrigger"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/UpdateBuildTrigger]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/UpdateBuildTriggerRequest]]

   :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.updateGitHubEnterpriseConfigAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest]]

   :gcp.cloudbuild.core/UpdateWorkerPoolAsync
   [:map {:closed true :doc "cmd definition for CloudBuildClient.updateWorkerPoolAsync"}
    [:op {:optional true} [:= :gcp.cloudbuild.core/UpdateWorkerPoolAsync]]
    [:client {:optional true} [:ref :gcp.cloudbuild.core/client]]
    [:request :gcp.cloudbuild.v1/UpdateWorkerPoolRequest]]})

(g/include-registry! "gcp.cloudbuild.core" registry)

(def execute! g/execute!)

(defn- parse-project-or-parent
  [s]
  (if (string/starts-with? s "projects/")
    (let [parts (string/split s #"/")]
      {:projectId (second parts) :parent s})
    {:projectId s}))

(defn- parse-build-name
  [s]
  (if-let [[_ project-id _ id] (re-matches #"projects/([^/]+)/locations/([^/]+)/builds/([^/]+)" s)]
    {:projectId project-id :id id :name s}
    (if-let [[_ project-id id] (re-matches #"projects/([^/]+)/builds/([^/]+)" s)]
      {:projectId project-id :id id :name s}
      {:projectId "" :id s :name s})))

(defn- parse-trigger-name
  [s]
  (if-let [[_ project-id _ id] (re-matches #"projects/([^/]+)/locations/([^/]+)/triggers/([^/]+)" s)]
    {:projectId project-id :triggerId id :name s}
    (if-let [[_ project-id id] (re-matches #"projects/([^/]+)/triggers/([^/]+)" s)]
      {:projectId project-id :triggerId id :name s}
      {:projectId "" :triggerId s :name s})))


#!----------------------------------------------------------------------------------------------------------------------
#! ApproveBuildAsync

(def ^:private ApproveBuildAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/ApproveBuildAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/ApproveBuildRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/ApproveBuildRequest]]]]})

(dwim/defdwim ->ApproveBuildAsync
  {:facade    gcp.cloudbuild/approve-build-async
   :cmd       :gcp.cloudbuild.core/ApproveBuildAsync
   :group       :builds
   :semantics   #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "approveBuildAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/Build :metadata :gcp.cloudbuild.v1/BuildOperationMetadata}
   :arities   ApproveBuildAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ApproveBuildAsync))
                    (cond-> {:op :gcp.cloudbuild.core/ApproveBuildAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/ApproveBuildAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.approveBuildAsync cli (ApproveBuildRequest/from-edn request))
      Build/to-edn
      BuildOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! BatchCreateBitbucketServerConnectedRepositoriesAsync

(def ^:private BatchCreateBitbucketServerConnectedRepositoriesAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest]]]]})

(dwim/defdwim ->BatchCreateBitbucketServerConnectedRepositoriesAsync
  {:facade    gcp.cloudbuild/batch-create-bitbucket-server-connected-repositories-async
   :cmd       :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync
   :group       :legacy-scm
   :semantics   #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "batchCreateBitbucketServerConnectedRepositoriesAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponse :metadata :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata}
   :arities   BatchCreateBitbucketServerConnectedRepositoriesAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync))
                    (cond-> {:op :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.batchCreateBitbucketServerConnectedRepositoriesAsync cli (BatchCreateBitbucketServerConnectedRepositoriesRequest/from-edn request))
      BatchCreateBitbucketServerConnectedRepositoriesResponse/to-edn
      BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CancelBuild

(def ^:private CancelBuild-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/CancelBuild]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/CancelBuildRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/CancelBuildRequest]]]]})

(dwim/defdwim ->CancelBuild
  {:facade    gcp.cloudbuild/cancel-build
   :cmd       :gcp.cloudbuild.core/CancelBuild
   :group       :builds
   :semantics   #{:sync :blocking :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "cancelBuild"}
   :returns   {:schema :gcp.cloudbuild.v1/Build}
   :arities   CancelBuild-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/CancelBuild))
                    (cond-> {:op :gcp.cloudbuild.core/CancelBuild
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/CancelBuild [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.cancelBuild cli (CancelBuildRequest/from-edn request))]
      (Build/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateBitbucketServerConfigAsync

(def ^:private CreateBitbucketServerConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest]]]]})

(dwim/defdwim ->CreateBitbucketServerConfigAsync
  {:facade    gcp.cloudbuild/create-bitbucket-server-config-async
   :cmd       :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync
   :group       :legacy-scm
   :semantics   #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "createBitbucketServerConfigAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/BitbucketServerConfig :metadata :gcp.cloudbuild.v1/CreateBitbucketServerConfigOperationMetadata}
   :arities   CreateBitbucketServerConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync))
                    (cond-> {:op :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.createBitbucketServerConfigAsync cli (CreateBitbucketServerConfigRequest/from-edn request))
      BitbucketServerConfig/to-edn
      CreateBitbucketServerConfigOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateBuildAsync

(def ^:private CreateBuildAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/CreateBuildAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/CreateBuildRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/CreateBuildRequest]]]]})

(dwim/defdwim ->CreateBuildAsync
  {:facade    gcp.cloudbuild/create-build-async
   :cmd       :gcp.cloudbuild.core/CreateBuildAsync
   :group       :builds
   :semantics   #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "createBuildAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/Build :metadata :gcp.cloudbuild.v1/BuildOperationMetadata}
   :arities   CreateBuildAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/CreateBuildAsync))
                    (cond-> {:op :gcp.cloudbuild.core/CreateBuildAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/CreateBuildAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.createBuildAsync cli (CreateBuildRequest/from-edn request))
      Build/to-edn
      BuildOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateBuildTrigger

(def ^:private CreateBuildTrigger-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/CreateBuildTrigger]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/CreateBuildTriggerRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/CreateBuildTriggerRequest]]]]})

(dwim/defdwim ->CreateBuildTrigger
  {:facade    gcp.cloudbuild/create-build-trigger
   :cmd       :gcp.cloudbuild.core/CreateBuildTrigger
   :group       :triggers
   :semantics   #{:sync :blocking :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "createBuildTrigger"}
   :returns   {:schema :gcp.cloudbuild.v1/BuildTrigger}
   :arities   CreateBuildTrigger-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/CreateBuildTrigger))
                    (cond-> {:op :gcp.cloudbuild.core/CreateBuildTrigger
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/CreateBuildTrigger [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.createBuildTrigger cli (CreateBuildTriggerRequest/from-edn request))]
      (BuildTrigger/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateGitHubEnterpriseConfigAsync

(def ^:private CreateGitHubEnterpriseConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest]]]]})

(dwim/defdwim ->CreateGitHubEnterpriseConfigAsync
  {:facade    gcp.cloudbuild/create-git-hub-enterprise-config-async
   :cmd       :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync
   :group       :legacy-scm
   :semantics   #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "createGitHubEnterpriseConfigAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/GitHubEnterpriseConfig :metadata :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigOperationMetadata}
   :arities   CreateGitHubEnterpriseConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync))
                    (cond-> {:op :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.createGitHubEnterpriseConfigAsync cli (CreateGitHubEnterpriseConfigRequest/from-edn request))
      GitHubEnterpriseConfig/to-edn
      CreateGitHubEnterpriseConfigOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateWorkerPoolAsync

(def ^:private CreateWorkerPoolAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/CreateWorkerPoolAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/CreateWorkerPoolRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/CreateWorkerPoolRequest]]]]})

(dwim/defdwim ->CreateWorkerPoolAsync
  {:facade    gcp.cloudbuild/create-worker-pool-async
   :cmd       :gcp.cloudbuild.core/CreateWorkerPoolAsync
   :group       :worker-pools
   :semantics   #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "createWorkerPoolAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/WorkerPool :metadata :gcp.cloudbuild.v1/CreateWorkerPoolOperationMetadata}
   :arities   CreateWorkerPoolAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/CreateWorkerPoolAsync))
                    (cond-> {:op :gcp.cloudbuild.core/CreateWorkerPoolAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/CreateWorkerPoolAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.createWorkerPoolAsync cli (CreateWorkerPoolRequest/from-edn request))
      WorkerPool/to-edn
      CreateWorkerPoolOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteBitbucketServerConfigAsync

(def ^:private DeleteBitbucketServerConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/DeleteBitbucketServerConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/DeleteBitbucketServerConfigRequest]]]]})

(dwim/defdwim ->DeleteBitbucketServerConfigAsync
  {:facade    gcp.cloudbuild/delete-bitbucket-server-config-async
   :cmd       :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync
   :group       :legacy-scm
   :semantics   #{:async :destructive}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "deleteBitbucketServerConfigAsync"}
   :returns   {:future :operation-future :schema :nil :metadata :gcp.cloudbuild.v1/DeleteBitbucketServerConfigOperationMetadata}
   :arities   DeleteBitbucketServerConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync))
                    (cond-> {:op :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.deleteBitbucketServerConfigAsync cli (DeleteBitbucketServerConfigRequest/from-edn request))
      (constantly nil)
      DeleteBitbucketServerConfigOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteBuildTrigger

(def ^:private DeleteBuildTrigger-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/DeleteBuildTrigger]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/DeleteBuildTriggerRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:project-trigger [:catn [:project-id :string] [:trigger-id :string]]]
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/DeleteBuildTriggerRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.core/client] [:name :string]]]]
   3 [:altn
      [:client-project-trigger [:catn [:client :gcp.cloudbuild.core/client] [:project-id :string] [:trigger-id :string]]]]})

(dwim/defdwim ->DeleteBuildTrigger
  {:facade    gcp.cloudbuild/delete-build-trigger
   :cmd       :gcp.cloudbuild.core/DeleteBuildTrigger
   :group       :triggers
   :semantics   #{:sync :blocking :destructive}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "deleteBuildTrigger"}
   :returns   {:schema :nil}
   :arities   DeleteBuildTrigger-arities
   :normalize (fn [{:keys [cmd client request name project-id trigger-id]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/DeleteBuildTrigger))
                    (cond-> {:op :gcp.cloudbuild.core/DeleteBuildTrigger
                             :request (or request (if project-id {:projectId project-id :triggerId trigger-id} (parse-trigger-name name)))}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/DeleteBuildTrigger [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.deleteBuildTrigger cli (DeleteBuildTriggerRequest/from-edn request))]
      nil)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteGitHubEnterpriseConfigAsync

(def ^:private DeleteGitHubEnterpriseConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest]]]]})

(dwim/defdwim ->DeleteGitHubEnterpriseConfigAsync
  {:facade    gcp.cloudbuild/delete-git-hub-enterprise-config-async
   :cmd       :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync
   :group       :legacy-scm
   :semantics   #{:async :destructive}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "deleteGitHubEnterpriseConfigAsync"}
   :returns   {:future :operation-future :schema :nil :metadata :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigOperationMetadata}
   :arities   DeleteGitHubEnterpriseConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync))
                    (cond-> {:op :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.deleteGitHubEnterpriseConfigAsync cli (DeleteGitHubEnterpriseConfigRequest/from-edn request))
      (constantly nil)
      DeleteGitHubEnterpriseConfigOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteWorkerPoolAsync

(def ^:private DeleteWorkerPoolAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/DeleteWorkerPoolAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/DeleteWorkerPoolRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/DeleteWorkerPoolRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteWorkerPoolAsync
  {:facade    gcp.cloudbuild/delete-worker-pool-async
   :cmd       :gcp.cloudbuild.core/DeleteWorkerPoolAsync
   :group       :worker-pools
   :semantics   #{:async :destructive}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "deleteWorkerPoolAsync"}
   :returns   {:future :operation-future :schema :nil :metadata :gcp.cloudbuild.v1/DeleteWorkerPoolOperationMetadata}
   :arities   DeleteWorkerPoolAsync-arities
   :normalize (fn [{:keys [cmd client request name]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/DeleteWorkerPoolAsync))
                    (cond-> {:op :gcp.cloudbuild.core/DeleteWorkerPoolAsync
                             :request (or request {:name name})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/DeleteWorkerPoolAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.deleteWorkerPoolAsync cli (DeleteWorkerPoolRequest/from-edn request))
      (constantly nil)
      DeleteWorkerPoolOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetBitbucketServerConfig

(def ^:private GetBitbucketServerConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/GetBitbucketServerConfig]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest]]]]})

(dwim/defdwim ->GetBitbucketServerConfig
  {:facade    gcp.cloudbuild/get-bitbucket-server-config
   :cmd       :gcp.cloudbuild.core/GetBitbucketServerConfig
   :group       :legacy-scm
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "getBitbucketServerConfig"}
   :returns   {:schema :gcp.cloudbuild.v1/BitbucketServerConfig}
   :arities   GetBitbucketServerConfig-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/GetBitbucketServerConfig))
                    (cond-> {:op :gcp.cloudbuild.core/GetBitbucketServerConfig
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/GetBitbucketServerConfig [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.getBitbucketServerConfig cli (GetBitbucketServerConfigRequest/from-edn request))]
      (BitbucketServerConfig/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetBuild

(def ^:private GetBuild-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/GetBuild]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/GetBuildRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:project-id [:catn [:project-id :string] [:id :string]]]
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/GetBuildRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.core/client] [:name :string]]]]
   3 [:altn
      [:client-project-id [:catn [:client :gcp.cloudbuild.core/client] [:project-id :string] [:id :string]]]]})

(dwim/defdwim ->GetBuild
  {:facade    gcp.cloudbuild/get-build
   :cmd       :gcp.cloudbuild.core/GetBuild
   :group       :builds
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "getBuild"}
   :returns   {:schema :gcp.cloudbuild.v1/Build}
   :arities   GetBuild-arities
   :normalize (fn [{:keys [cmd client request name project-id id]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/GetBuild))
                    (cond-> {:op :gcp.cloudbuild.core/GetBuild
                             :request (or request (if project-id {:projectId project-id :id id} (parse-build-name name)))}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/GetBuild [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.getBuild cli (GetBuildRequest/from-edn request))]
      (Build/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetBuildTrigger

(def ^:private GetBuildTrigger-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/GetBuildTrigger]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/GetBuildTriggerRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:project-trigger [:catn [:project-id :string] [:trigger-id :string]]]
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/GetBuildTriggerRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.core/client] [:name :string]]]]
   3 [:altn
      [:client-project-trigger [:catn [:client :gcp.cloudbuild.core/client] [:project-id :string] [:trigger-id :string]]]]})

(dwim/defdwim ->GetBuildTrigger
  {:facade    gcp.cloudbuild/get-build-trigger
   :cmd       :gcp.cloudbuild.core/GetBuildTrigger
   :group       :triggers
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "getBuildTrigger"}
   :returns   {:schema :gcp.cloudbuild.v1/BuildTrigger}
   :arities   GetBuildTrigger-arities
   :normalize (fn [{:keys [cmd client request name project-id trigger-id]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/GetBuildTrigger))
                    (cond-> {:op :gcp.cloudbuild.core/GetBuildTrigger
                             :request (or request (if project-id {:projectId project-id :triggerId trigger-id} (parse-trigger-name name)))}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/GetBuildTrigger [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.getBuildTrigger cli (GetBuildTriggerRequest/from-edn request))]
      (BuildTrigger/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetDefaultServiceAccount

(def ^:private GetDefaultServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/GetDefaultServiceAccount]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.core/client] [:name :string]]]]})

(dwim/defdwim ->GetDefaultServiceAccount
  {:facade    gcp.cloudbuild/get-default-service-account
   :cmd       :gcp.cloudbuild.core/GetDefaultServiceAccount
   :group       :builds
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "getDefaultServiceAccount"}
   :returns   {:schema :gcp.cloudbuild.v1/DefaultServiceAccount}
   :arities   GetDefaultServiceAccount-arities
   :normalize (fn [{:keys [cmd client request name]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/GetDefaultServiceAccount))
                    (cond-> {:op :gcp.cloudbuild.core/GetDefaultServiceAccount
                             :request (or request {:name name})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/GetDefaultServiceAccount [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.getDefaultServiceAccount cli (GetDefaultServiceAccountRequest/from-edn request))]
      (DefaultServiceAccount/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetGitHubEnterpriseConfig

(def ^:private GetGitHubEnterpriseConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/GetGitHubEnterpriseConfig]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest]]]]})

(dwim/defdwim ->GetGitHubEnterpriseConfig
  {:facade    gcp.cloudbuild/get-git-hub-enterprise-config
   :cmd       :gcp.cloudbuild.core/GetGitHubEnterpriseConfig
   :group       :legacy-scm
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "getGitHubEnterpriseConfig"}
   :returns   {:schema :gcp.cloudbuild.v1/GitHubEnterpriseConfig}
   :arities   GetGitHubEnterpriseConfig-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/GetGitHubEnterpriseConfig))
                    (cond-> {:op :gcp.cloudbuild.core/GetGitHubEnterpriseConfig
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/GetGitHubEnterpriseConfig [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.getGitHubEnterpriseConfig cli (GetGitHubEnterpriseConfigRequest/from-edn request))]
      (GitHubEnterpriseConfig/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetWorkerPool

(def ^:private GetWorkerPool-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/GetWorkerPool]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/GetWorkerPoolRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/GetWorkerPoolRequest]]]
      [:client-name [:catn [:client :gcp.cloudbuild.core/client] [:name :string]]]]})

(dwim/defdwim ->GetWorkerPool
  {:facade    gcp.cloudbuild/get-worker-pool
   :cmd       :gcp.cloudbuild.core/GetWorkerPool
   :group       :worker-pools
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "getWorkerPool"}
   :returns   {:schema :gcp.cloudbuild.v1/WorkerPool}
   :arities   GetWorkerPool-arities
   :normalize (fn [{:keys [cmd client request name]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/GetWorkerPool))
                    (cond-> {:op :gcp.cloudbuild.core/GetWorkerPool
                             :request (or request {:name name})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/GetWorkerPool [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.getWorkerPool cli (GetWorkerPoolRequest/from-edn request))]
      (WorkerPool/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListBitbucketServerConfigs

(def ^:private ListBitbucketServerConfigs-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/ListBitbucketServerConfigs]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/ListBitbucketServerConfigsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/ListBitbucketServerConfigsRequest]]]]})

(dwim/defdwim ->ListBitbucketServerConfigs
  {:facade    gcp.cloudbuild/list-bitbucket-server-configs
   :cmd       :gcp.cloudbuild.core/ListBitbucketServerConfigs
   :group       :legacy-scm
   :semantics   #{:lazy :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "listBitbucketServerConfigs"}
   :returns   {:collection :lazy-seq :schema :gcp.cloudbuild.v1/BitbucketServerConfig}
   :arities   ListBitbucketServerConfigs-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ListBitbucketServerConfigs))
                    (cond-> {:op :gcp.cloudbuild.core/ListBitbucketServerConfigs
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/ListBitbucketServerConfigs [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [^AbstractPagedListResponse response (.listBitbucketServerConfigs cli (ListBitbucketServerConfigsRequest/from-edn request))]
      (map BitbucketServerConfig/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListBitbucketServerRepositories

(def ^:private ListBitbucketServerRepositories-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/ListBitbucketServerRepositories]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest]]]]})

(dwim/defdwim ->ListBitbucketServerRepositories
  {:facade    gcp.cloudbuild/list-bitbucket-server-repositories
   :cmd       :gcp.cloudbuild.core/ListBitbucketServerRepositories
   :group       :legacy-scm
   :semantics   #{:lazy :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "listBitbucketServerRepositories"}
   :returns   {:collection :lazy-seq :schema :gcp.cloudbuild.v1/BitbucketServerRepository}
   :arities   ListBitbucketServerRepositories-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ListBitbucketServerRepositories))
                    (cond-> {:op :gcp.cloudbuild.core/ListBitbucketServerRepositories
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/ListBitbucketServerRepositories [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [^AbstractPagedListResponse response (.listBitbucketServerRepositories cli (ListBitbucketServerRepositoriesRequest/from-edn request))]
      (map BitbucketServerRepository/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListBuildTriggers

(def ^:private ListBuildTriggers-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/ListBuildTriggers]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/ListBuildTriggersRequest]]]
      [:project-or-parent [:catn [:project-or-parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/ListBuildTriggersRequest]]]
      [:client-project-or-parent [:catn [:client :gcp.cloudbuild.core/client] [:project-or-parent :string]]]]})

(dwim/defdwim ->ListBuildTriggers
  {:facade    gcp.cloudbuild/list-build-triggers
   :cmd       :gcp.cloudbuild.core/ListBuildTriggers
   :group       :triggers
   :semantics   #{:lazy :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "listBuildTriggers"}
   :returns   {:collection :lazy-seq :schema :gcp.cloudbuild.v1/BuildTrigger}
   :arities   ListBuildTriggers-arities
   :normalize (fn [{:keys [cmd client request project-or-parent]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ListBuildTriggers))
                    (cond-> {:op :gcp.cloudbuild.core/ListBuildTriggers
                             :request (or request (parse-project-or-parent project-or-parent))}
                      (some? client) (assoc :client client))))})

#!----------------------------------------------------------------------------------------------------------------------
#! ListBuilds

(def ^:private ListBuilds-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/ListBuilds]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/ListBuildsRequest]]]
      [:project-or-parent [:catn [:project-or-parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/ListBuildsRequest]]]
      [:client-project-or-parent [:catn [:client :gcp.cloudbuild.core/client] [:project-or-parent :string]]]]})

(dwim/defdwim ->ListBuilds
  {:facade    gcp.cloudbuild/list-builds
   :cmd       :gcp.cloudbuild.core/ListBuilds
   :group       :builds
   :semantics   #{:lazy :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "listBuilds"}
   :returns   {:collection :lazy-seq :schema :gcp.cloudbuild.v1/Build}
   :arities   ListBuilds-arities
   :normalize (fn [{:keys [cmd client request project-or-parent]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ListBuilds))
                    (cond-> {:op :gcp.cloudbuild.core/ListBuilds
                             :request (or request (parse-project-or-parent project-or-parent))}
                      (some? client) (assoc :client client))))})

#!----------------------------------------------------------------------------------------------------------------------
#! ListGitHubEnterpriseConfigs

(def ^:private ListGitHubEnterpriseConfigs-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest]]]]})

(dwim/defdwim ->ListGitHubEnterpriseConfigs
  {:facade    gcp.cloudbuild/list-git-hub-enterprise-configs
   :cmd       :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs
   :group       :legacy-scm
   :semantics   #{:sync :blocking :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "listGitHubEnterpriseConfigs"}
   :returns   {:schema :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsResponse}
   :arities   ListGitHubEnterpriseConfigs-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs))
                    (cond-> {:op :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.listGitHubEnterpriseConfigs cli (ListGithubEnterpriseConfigsRequest/from-edn request))]
      (ListGithubEnterpriseConfigsResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListWorkerPools

(def ^:private ListWorkerPools-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.cloudbuild.core/ListWorkerPools]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/ListWorkerPoolsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/ListWorkerPoolsRequest]]]
      [:client-parent [:catn [:client :gcp.cloudbuild.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListWorkerPools
  {:facade    gcp.cloudbuild/list-worker-pools
   :cmd       :gcp.cloudbuild.core/ListWorkerPools
   :group       :worker-pools
   :semantics   #{:lazy :read-only}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "listWorkerPools"}
   :returns   {:collection :lazy-seq :schema :gcp.cloudbuild.v1/WorkerPool}
   :arities   ListWorkerPools-arities
   :normalize (fn [{:keys [cmd client request parent]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ListWorkerPools))
                    (cond-> {:op :gcp.cloudbuild.core/ListWorkerPools
                             :request (or request {:parent parent})}
                      (some? client) (assoc :client client))))})

#!----------------------------------------------------------------------------------------------------------------------
#! ReceiveGitHubDotComWebhook

(def ^:private ReceiveGitHubDotComWebhook-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/WebhookRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/WebhookRequest]]]]})

(dwim/defdwim ->ReceiveGitHubDotComWebhook
  {:facade    gcp.cloudbuild/receive-git-hub-dot-com-webhook
   :cmd       :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook
   :group       :webhooks
   :semantics   #{:sync :blocking :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "receiveGitHubDotComWebhook"}
   :returns   {:schema :nil}
   :arities   ReceiveGitHubDotComWebhook-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook))
                    (cond-> {:op :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.receiveGitHubDotComWebhook cli (WebhookRequest/from-edn request))]
      nil)))

#!----------------------------------------------------------------------------------------------------------------------
#! ReceiveRegionalWebhook

(def ^:private ReceiveRegionalWebhook-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/ReceiveRegionalWebhook]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/RegionalWebhookRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/RegionalWebhookRequest]]]]})

(dwim/defdwim ->ReceiveRegionalWebhook
  {:facade    gcp.cloudbuild/receive-regional-webhook
   :cmd       :gcp.cloudbuild.core/ReceiveRegionalWebhook
   :group       :webhooks
   :semantics   #{:sync :blocking :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "receiveRegionalWebhook"}
   :returns   {:schema :nil}
   :arities   ReceiveRegionalWebhook-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ReceiveRegionalWebhook))
                    (cond-> {:op :gcp.cloudbuild.core/ReceiveRegionalWebhook
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/ReceiveRegionalWebhook [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.receiveRegionalWebhook cli (RegionalWebhookRequest/from-edn request))]
      nil)))

#!----------------------------------------------------------------------------------------------------------------------
#! ReceiveTriggerWebhook

(def ^:private ReceiveTriggerWebhook-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/ReceiveTriggerWebhook]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest]]]]})

(dwim/defdwim ->ReceiveTriggerWebhook
  {:facade    gcp.cloudbuild/receive-trigger-webhook
   :cmd       :gcp.cloudbuild.core/ReceiveTriggerWebhook
   :group       :webhooks
   :semantics   #{:sync :blocking :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "receiveTriggerWebhook"}
   :returns   {:schema :gcp.cloudbuild.v1/ReceiveTriggerWebhookResponse}
   :arities   ReceiveTriggerWebhook-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ReceiveTriggerWebhook))
                    (cond-> {:op :gcp.cloudbuild.core/ReceiveTriggerWebhook
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/ReceiveTriggerWebhook [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.receiveTriggerWebhook cli (ReceiveTriggerWebhookRequest/from-edn request))]
      (ReceiveTriggerWebhookResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! ReceiveWebhook

(def ^:private ReceiveWebhook-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/ReceiveWebhook]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/WebhookRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/WebhookRequest]]]]})

(dwim/defdwim ->ReceiveWebhook
  {:facade    gcp.cloudbuild/receive-webhook
   :cmd       :gcp.cloudbuild.core/ReceiveWebhook
   :group       :webhooks
   :semantics   #{:sync :blocking :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "receiveWebhook"}
   :returns   {:schema :nil}
   :arities   ReceiveWebhook-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/ReceiveWebhook))
                    (cond-> {:op :gcp.cloudbuild.core/ReceiveWebhook
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/ReceiveWebhook [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.receiveWebhook cli (WebhookRequest/from-edn request))]
      nil)))

#!----------------------------------------------------------------------------------------------------------------------
#! RetryBuildAsync

(def ^:private RetryBuildAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/RetryBuildAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/RetryBuildRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/RetryBuildRequest]]]]})

(dwim/defdwim ->RetryBuildAsync
  {:facade    gcp.cloudbuild/retry-build-async
   :cmd       :gcp.cloudbuild.core/RetryBuildAsync
   :group       :builds
   :semantics   #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "retryBuildAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/Build :metadata :gcp.cloudbuild.v1/BuildOperationMetadata}
   :arities   RetryBuildAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/RetryBuildAsync))
                    (cond-> {:op :gcp.cloudbuild.core/RetryBuildAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/RetryBuildAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.retryBuildAsync cli (RetryBuildRequest/from-edn request))
      Build/to-edn
      BuildOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! RunBuildTriggerAsync

(def ^:private RunBuildTriggerAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/RunBuildTriggerAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/RunBuildTriggerRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/RunBuildTriggerRequest]]]]})

(dwim/defdwim ->RunBuildTriggerAsync
  {:facade    gcp.cloudbuild/run-build-trigger-async
   :cmd       :gcp.cloudbuild.core/RunBuildTriggerAsync
   :group       :triggers
   :semantics   #{:async :write}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "runBuildTriggerAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/Build :metadata :gcp.cloudbuild.v1/BuildOperationMetadata}
   :arities   RunBuildTriggerAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/RunBuildTriggerAsync))
                    (cond-> {:op :gcp.cloudbuild.core/RunBuildTriggerAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/RunBuildTriggerAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.runBuildTriggerAsync cli (RunBuildTriggerRequest/from-edn request))
      Build/to-edn
      BuildOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateBitbucketServerConfigAsync

(def ^:private UpdateBitbucketServerConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest]]]]})

(dwim/defdwim ->UpdateBitbucketServerConfigAsync
  {:facade    gcp.cloudbuild/update-bitbucket-server-config-async
   :cmd       :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync
   :group       :legacy-scm
   :semantics   #{:async :update}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "updateBitbucketServerConfigAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/BitbucketServerConfig :metadata :gcp.cloudbuild.v1/UpdateBitbucketServerConfigOperationMetadata}
   :arities   UpdateBitbucketServerConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync))
                    (cond-> {:op :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.updateBitbucketServerConfigAsync cli (UpdateBitbucketServerConfigRequest/from-edn request))
      BitbucketServerConfig/to-edn
      UpdateBitbucketServerConfigOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateBuildTrigger

(def ^:private UpdateBuildTrigger-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/UpdateBuildTrigger]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/UpdateBuildTriggerRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/UpdateBuildTriggerRequest]]]]})

(dwim/defdwim ->UpdateBuildTrigger
  {:facade    gcp.cloudbuild/update-build-trigger
   :cmd       :gcp.cloudbuild.core/UpdateBuildTrigger
   :group       :triggers
   :semantics   #{:sync :blocking :update}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "updateBuildTrigger"}
   :returns   {:schema :gcp.cloudbuild.v1/BuildTrigger}
   :arities   UpdateBuildTrigger-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/UpdateBuildTrigger))
                    (cond-> {:op :gcp.cloudbuild.core/UpdateBuildTrigger
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/UpdateBuildTrigger [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (let [response (.updateBuildTrigger cli (UpdateBuildTriggerRequest/from-edn request))]
      (BuildTrigger/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateGitHubEnterpriseConfigAsync

(def ^:private UpdateGitHubEnterpriseConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest]]]]})

(dwim/defdwim ->UpdateGitHubEnterpriseConfigAsync
  {:facade    gcp.cloudbuild/update-git-hub-enterprise-config-async
   :cmd       :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync
   :group       :legacy-scm
   :semantics   #{:async :update}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "updateGitHubEnterpriseConfigAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/GitHubEnterpriseConfig :metadata :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigOperationMetadata}
   :arities   UpdateGitHubEnterpriseConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync))
                    (cond-> {:op :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.updateGitHubEnterpriseConfigAsync cli (UpdateGitHubEnterpriseConfigRequest/from-edn request))
      GitHubEnterpriseConfig/to-edn
      UpdateGitHubEnterpriseConfigOperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateWorkerPoolAsync

(def ^:private UpdateWorkerPoolAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd         :gcp.cloudbuild.core/UpdateWorkerPoolAsync]]]
      [:request [:catn [:request :gcp.cloudbuild.v1/UpdateWorkerPoolRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.cloudbuild.core/client] [:request :gcp.cloudbuild.v1/UpdateWorkerPoolRequest]]]]})

(dwim/defdwim ->UpdateWorkerPoolAsync
  {:facade    gcp.cloudbuild/update-worker-pool-async
   :cmd       :gcp.cloudbuild.core/UpdateWorkerPoolAsync
   :group       :worker-pools
   :semantics   #{:async :update}
   :java/method {:class "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient" :method "updateWorkerPoolAsync"}
   :returns   {:future :operation-future :schema :gcp.cloudbuild.v1/WorkerPool :metadata :gcp.cloudbuild.v1/UpdateWorkerPoolOperationMetadata}
   :arities   UpdateWorkerPoolAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.cloudbuild.core/UpdateWorkerPoolAsync))
                    (cond-> {:op :gcp.cloudbuild.core/UpdateWorkerPoolAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.cloudbuild.core/UpdateWorkerPoolAsync [{c :client :keys [request]}]
  (let [^CloudBuildClient cli (client c)]
    (g/wrap-operation-future
      (.updateWorkerPoolAsync cli (UpdateWorkerPoolRequest/from-edn request))
      WorkerPool/to-edn
      UpdateWorkerPoolOperationMetadata/to-edn)))
