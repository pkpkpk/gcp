;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild
  {:gcp.dev/facade-hash "1c1de050-80a2-501a-8c38-92292d9fc4f6"}
  (:require
   [gcp.cloudbuild.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.cloudbuild."
  ([] (discovery/discover 'gcp.cloudbuild))
  ([action & args] (apply discovery/discover 'gcp.cloudbuild action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.cloudbuild."
  []
  (manifest/build-info 'gcp.cloudbuild))

#!----------------------------------------------------------------------------------------------------------------------
#! BUILDS

(defn approve-build-async
  "Invokes gcp.cloudbuild/approve-build-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.cloudbuild/approve-build-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/approve-build-async <cmd>)
    (gcp.cloudbuild/approve-build-async <request>)
  2 args:
    (gcp.cloudbuild/approve-build-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ApproveBuildAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ApproveBuildAsync} (opt), :request :gcp.cloudbuild.v1/ApproveBuildRequest (req)}
  <request> :gcp.cloudbuild.v1/ApproveBuildRequest — Request to approve or reject a pending build.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/Build; g/operation-metadata -> :gcp.cloudbuild.v1/BuildOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'approve-build-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ApproveBuildAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ApproveBuildRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/Build {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BuildOperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ApproveBuildAsync)
                (gcp.global/explain :gcp.cloudbuild.core/ApproveBuildAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ApproveBuildAsync}
  [& args]
  (g/execute! (core/->ApproveBuildAsync (vec args))))

(defn cancel-build
  "Invokes gcp.cloudbuild/cancel-build.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.cloudbuild/cancel-build {:request {:id \"example\", :projectId \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/cancel-build <cmd>)
    (gcp.cloudbuild/cancel-build <request>)
  2 args:
    (gcp.cloudbuild/cancel-build <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/CancelBuild — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/CancelBuild} (opt), :request :gcp.cloudbuild.v1/CancelBuildRequest (req)}
  <request> :gcp.cloudbuild.v1/CancelBuildRequest — Request to cancel an ongoing build.

Returns:
  :gcp.cloudbuild.v1/Build.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'cancel-build [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/CancelBuild {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/Build {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CancelBuildRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/CancelBuild)
                (gcp.global/explain :gcp.cloudbuild.core/CancelBuild <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/CancelBuild}
  [& args]
  (g/execute! (core/->CancelBuild (vec args))))

(defn create-build-async
  "Invokes gcp.cloudbuild/create-build-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild/create-build-async <cmd>)
    (gcp.cloudbuild/create-build-async <request>)
  2 args:
    (gcp.cloudbuild/create-build-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/CreateBuildAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/CreateBuildAsync} (opt), :request :gcp.cloudbuild.v1/CreateBuildRequest (req)}
  <request> :gcp.cloudbuild.v1/CreateBuildRequest — Request to create a new build.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/Build; g/operation-metadata -> :gcp.cloudbuild.v1/BuildOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'create-build-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/CreateBuildAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/Build {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BuildOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CreateBuildRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/CreateBuildAsync)
                (gcp.global/explain :gcp.cloudbuild.core/CreateBuildAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/CreateBuildAsync}
  [& args]
  (g/execute! (core/->CreateBuildAsync (vec args))))

(defn get-build
  "Invokes gcp.cloudbuild/get-build.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild/get-build {:request {:id \"example\", :projectId \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/get-build <cmd>)
    (gcp.cloudbuild/get-build <request>)
    (gcp.cloudbuild/get-build <name>)
  2 args:
    (gcp.cloudbuild/get-build <project-id> <id>)
    (gcp.cloudbuild/get-build <client> <request>)
    (gcp.cloudbuild/get-build <client> <name>)
  3 args:
    (gcp.cloudbuild/get-build <client> <project-id> <id>)

Parameters:
  <client>     :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>        :gcp.cloudbuild.core/GetBuild — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/GetBuild} (opt), :request :gcp.cloudbuild.v1/GetBuildRequest (req)}
  <id>         :string
  <name>       :string
  <project-id> :string
  <request>    :gcp.cloudbuild.v1/GetBuildRequest — Request to get a build.

Returns:
  :gcp.cloudbuild.v1/Build.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'get-build [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/GetBuild {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/Build {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GetBuildRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/GetBuild)
                (gcp.global/explain :gcp.cloudbuild.core/GetBuild <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/GetBuild}
  [& args]
  (g/execute! (core/->GetBuild (vec args))))

(defn get-default-service-account
  "Invokes gcp.cloudbuild/get-default-service-account.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild/get-default-service-account {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/get-default-service-account <cmd>)
    (gcp.cloudbuild/get-default-service-account <request>)
    (gcp.cloudbuild/get-default-service-account <name>)
  2 args:
    (gcp.cloudbuild/get-default-service-account <client> <request>)
    (gcp.cloudbuild/get-default-service-account <client> <name>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/GetDefaultServiceAccount — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/GetDefaultServiceAccount} (opt), :request :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest (req)}
  <name>    :string
  <request> :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest — Returns the default service account that will be used for `Builds`.

Returns:
  :gcp.cloudbuild.v1/DefaultServiceAccount.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'get-default-service-account [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/GetDefaultServiceAccount {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/DefaultServiceAccount {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/GetDefaultServiceAccount)
                (gcp.global/explain :gcp.cloudbuild.core/GetDefaultServiceAccount <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/GetDefaultServiceAccount}
  [& args]
  (g/execute! (core/->GetDefaultServiceAccount (vec args))))

(defn list-builds
  "Invokes gcp.cloudbuild/list-builds.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.cloudbuild/list-builds {:request {:projectId \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/list-builds <cmd>)
    (gcp.cloudbuild/list-builds <request>)
    (gcp.cloudbuild/list-builds <project-or-parent>)
  2 args:
    (gcp.cloudbuild/list-builds <client> <request>)
    (gcp.cloudbuild/list-builds <client> <project-or-parent>)

Parameters:
  <client>            :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>               :gcp.cloudbuild.core/ListBuilds — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ListBuilds} (opt), :request :gcp.cloudbuild.v1/ListBuildsRequest (req)}
  <project-or-parent> :string
  <request>           :gcp.cloudbuild.v1/ListBuildsRequest — Request to list builds.

Returns:
  lazy-seq of :gcp.cloudbuild.v1/Build.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'list-builds [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ListBuilds {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/Build {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ListBuildsRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ListBuilds)
                (gcp.global/explain :gcp.cloudbuild.core/ListBuilds <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ListBuilds}
  [& args]
  (g/execute! (core/->ListBuilds (vec args))))

(defn retry-build-async
  "Invokes gcp.cloudbuild/retry-build-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.cloudbuild/retry-build-async {:request {:id \"example\", :projectId \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/retry-build-async <cmd>)
    (gcp.cloudbuild/retry-build-async <request>)
  2 args:
    (gcp.cloudbuild/retry-build-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/RetryBuildAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/RetryBuildAsync} (opt), :request :gcp.cloudbuild.v1/RetryBuildRequest (req)}
  <request> :gcp.cloudbuild.v1/RetryBuildRequest — Specifies a build to retry.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/Build; g/operation-metadata -> :gcp.cloudbuild.v1/BuildOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'retry-build-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/RetryBuildAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/Build {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BuildOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/RetryBuildRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/RetryBuildAsync)
                (gcp.global/explain :gcp.cloudbuild.core/RetryBuildAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/RetryBuildAsync}
  [& args]
  (g/execute! (core/->RetryBuildAsync (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! LEGACY-SCM

(defn batch-create-bitbucket-server-connected-repositories-async
  "Invokes gcp.cloudbuild/batch-create-bitbucket-server-connected-repositories-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild/batch-create-bitbucket-server-connected-repositories-async <cmd>)
    (gcp.cloudbuild/batch-create-bitbucket-server-connected-repositories-async <request>)
  2 args:
    (gcp.cloudbuild/batch-create-bitbucket-server-connected-repositories-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync} (opt), :request :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest (req)}
  <request> :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest — RPC request object accepted by BatchCreateBitbucketServerConnectedRepositories RPC method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponse; g/operation-metadata -> :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'batch-create-bitbucket-server-connected-repositories-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponse {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync)
                (gcp.global/explain :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/BatchCreateBitbucketServerConnectedRepositoriesAsync}
  [& args]
  (g/execute! (core/->BatchCreateBitbucketServerConnectedRepositoriesAsync (vec args))))

(defn create-bitbucket-server-config-async
  "Invokes gcp.cloudbuild/create-bitbucket-server-config-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild/create-bitbucket-server-config-async <cmd>)
    (gcp.cloudbuild/create-bitbucket-server-config-async <request>)
  2 args:
    (gcp.cloudbuild/create-bitbucket-server-config-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync} (opt), :request :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest (req)}
  <request> :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest — RPC request object accepted by the CreateBitbucketServerConfig RPC method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/BitbucketServerConfig; g/operation-metadata -> :gcp.cloudbuild.v1/CreateBitbucketServerConfigOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'create-bitbucket-server-config-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BitbucketServerConfig {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CreateBitbucketServerConfigOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync)
                (gcp.global/explain :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/CreateBitbucketServerConfigAsync}
  [& args]
  (g/execute! (core/->CreateBitbucketServerConfigAsync (vec args))))

(defn create-git-hub-enterprise-config-async
  "Invokes gcp.cloudbuild/create-git-hub-enterprise-config-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild/create-git-hub-enterprise-config-async <cmd>)
    (gcp.cloudbuild/create-git-hub-enterprise-config-async <request>)
  2 args:
    (gcp.cloudbuild/create-git-hub-enterprise-config-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync} (opt), :request :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest (req)}
  <request> :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest — RPC request object accepted by CreateGitHubEnterpriseConfig RPC method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/GitHubEnterpriseConfig; g/operation-metadata -> :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'create-git-hub-enterprise-config-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GitHubEnterpriseConfig {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync)
                (gcp.global/explain :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/CreateGitHubEnterpriseConfigAsync}
  [& args]
  (g/execute! (core/->CreateGitHubEnterpriseConfigAsync (vec args))))

(defn delete-bitbucket-server-config-async
  "Invokes gcp.cloudbuild/delete-bitbucket-server-config-async.

Semantics: Async · Destructive

Preferred:
  (gcp.cloudbuild/delete-bitbucket-server-config-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/delete-bitbucket-server-config-async <cmd>)
    (gcp.cloudbuild/delete-bitbucket-server-config-async <request>)
  2 args:
    (gcp.cloudbuild/delete-bitbucket-server-config-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync} (opt), :request :gcp.cloudbuild.v1/DeleteBitbucketServerConfigRequest (req)}
  <request> :gcp.cloudbuild.v1/DeleteBitbucketServerConfigRequest — RPC request object accepted by DeleteGitHubEnterpriseConfig RPC method.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.cloudbuild.v1/DeleteBitbucketServerConfigOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'delete-bitbucket-server-config-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/DeleteBitbucketServerConfigOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/DeleteBitbucketServerConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync)
                (gcp.global/explain :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/DeleteBitbucketServerConfigAsync}
  [& args]
  (g/execute! (core/->DeleteBitbucketServerConfigAsync (vec args))))

(defn delete-git-hub-enterprise-config-async
  "Invokes gcp.cloudbuild/delete-git-hub-enterprise-config-async.

Semantics: Async · Destructive

Preferred:
  (gcp.cloudbuild/delete-git-hub-enterprise-config-async {:request {}})

Arities:
  1 arg:
    (gcp.cloudbuild/delete-git-hub-enterprise-config-async <cmd>)
    (gcp.cloudbuild/delete-git-hub-enterprise-config-async <request>)
  2 args:
    (gcp.cloudbuild/delete-git-hub-enterprise-config-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync} (opt), :request :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest (req)}
  <request> :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest — RPC request object accepted by DeleteGitHubEnterpriseConfig RPC method.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'delete-git-hub-enterprise-config-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync)
                (gcp.global/explain :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/DeleteGitHubEnterpriseConfigAsync}
  [& args]
  (g/execute! (core/->DeleteGitHubEnterpriseConfigAsync (vec args))))

(defn get-bitbucket-server-config
  "Invokes gcp.cloudbuild/get-bitbucket-server-config.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild/get-bitbucket-server-config {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/get-bitbucket-server-config <cmd>)
    (gcp.cloudbuild/get-bitbucket-server-config <request>)
  2 args:
    (gcp.cloudbuild/get-bitbucket-server-config <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/GetBitbucketServerConfig — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/GetBitbucketServerConfig} (opt), :request :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest (req)}
  <request> :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest — RPC request object accepted by the GetBitbucketServerConfig RPC method.

Returns:
  :gcp.cloudbuild.v1/BitbucketServerConfig.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'get-bitbucket-server-config [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/GetBitbucketServerConfig {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BitbucketServerConfig {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/GetBitbucketServerConfig)
                (gcp.global/explain :gcp.cloudbuild.core/GetBitbucketServerConfig <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/GetBitbucketServerConfig}
  [& args]
  (g/execute! (core/->GetBitbucketServerConfig (vec args))))

(defn get-git-hub-enterprise-config
  "Invokes gcp.cloudbuild/get-git-hub-enterprise-config.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild/get-git-hub-enterprise-config {:request {}})

Arities:
  1 arg:
    (gcp.cloudbuild/get-git-hub-enterprise-config <cmd>)
    (gcp.cloudbuild/get-git-hub-enterprise-config <request>)
  2 args:
    (gcp.cloudbuild/get-git-hub-enterprise-config <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/GetGitHubEnterpriseConfig — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/GetGitHubEnterpriseConfig} (opt), :request :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest (req)}
  <request> :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest — RPC request object accepted by GetGitHubEnterpriseConfig RPC method.

Returns:
  :gcp.cloudbuild.v1/GitHubEnterpriseConfig.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'get-git-hub-enterprise-config [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/GetGitHubEnterpriseConfig {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GitHubEnterpriseConfig {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/GetGitHubEnterpriseConfig)
                (gcp.global/explain :gcp.cloudbuild.core/GetGitHubEnterpriseConfig <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/GetGitHubEnterpriseConfig}
  [& args]
  (g/execute! (core/->GetGitHubEnterpriseConfig (vec args))))

(defn list-bitbucket-server-configs
  "Invokes gcp.cloudbuild/list-bitbucket-server-configs.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.cloudbuild/list-bitbucket-server-configs {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/list-bitbucket-server-configs <cmd>)
    (gcp.cloudbuild/list-bitbucket-server-configs <request>)
  2 args:
    (gcp.cloudbuild/list-bitbucket-server-configs <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ListBitbucketServerConfigs — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ListBitbucketServerConfigs} (opt), :request :gcp.cloudbuild.v1/ListBitbucketServerConfigsRequest (req)}
  <request> :gcp.cloudbuild.v1/ListBitbucketServerConfigsRequest — RPC request object accepted by ListBitbucketServerConfigs RPC method.

Returns:
  lazy-seq of :gcp.cloudbuild.v1/BitbucketServerConfig.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'list-bitbucket-server-configs [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ListBitbucketServerConfigs {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BitbucketServerConfig {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ListBitbucketServerConfigsRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ListBitbucketServerConfigs)
                (gcp.global/explain :gcp.cloudbuild.core/ListBitbucketServerConfigs <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ListBitbucketServerConfigs}
  [& args]
  (g/execute! (core/->ListBitbucketServerConfigs (vec args))))

(defn list-bitbucket-server-repositories
  "Invokes gcp.cloudbuild/list-bitbucket-server-repositories.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.cloudbuild/list-bitbucket-server-repositories {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/list-bitbucket-server-repositories <cmd>)
    (gcp.cloudbuild/list-bitbucket-server-repositories <request>)
  2 args:
    (gcp.cloudbuild/list-bitbucket-server-repositories <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ListBitbucketServerRepositories — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ListBitbucketServerRepositories} (opt), :request :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest (req)}
  <request> :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest — RPC request object accepted by ListBitbucketServerRepositories RPC method.

Returns:
  lazy-seq of :gcp.cloudbuild.v1/BitbucketServerRepository.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'list-bitbucket-server-repositories [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ListBitbucketServerRepositories {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BitbucketServerRepository {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ListBitbucketServerRepositories)
                (gcp.global/explain :gcp.cloudbuild.core/ListBitbucketServerRepositories <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ListBitbucketServerRepositories}
  [& args]
  (g/execute! (core/->ListBitbucketServerRepositories (vec args))))

(defn list-git-hub-enterprise-configs
  "Invokes gcp.cloudbuild/list-git-hub-enterprise-configs.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild/list-git-hub-enterprise-configs {:request {}})

Arities:
  1 arg:
    (gcp.cloudbuild/list-git-hub-enterprise-configs <cmd>)
    (gcp.cloudbuild/list-git-hub-enterprise-configs <request>)
  2 args:
    (gcp.cloudbuild/list-git-hub-enterprise-configs <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs} (opt), :request :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest (req)}
  <request> :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest — RPC request object accepted by ListGithubEnterpriseConfigs RPC method.

Returns:
  :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsResponse.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'list-git-hub-enterprise-configs [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsResponse {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs)
                (gcp.global/explain :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ListGitHubEnterpriseConfigs}
  [& args]
  (g/execute! (core/->ListGitHubEnterpriseConfigs (vec args))))

(defn update-bitbucket-server-config-async
  "Invokes gcp.cloudbuild/update-bitbucket-server-config-async.

Semantics: Async · Update/Mutate

Arities:
  1 arg:
    (gcp.cloudbuild/update-bitbucket-server-config-async <cmd>)
    (gcp.cloudbuild/update-bitbucket-server-config-async <request>)
  2 args:
    (gcp.cloudbuild/update-bitbucket-server-config-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync} (opt), :request :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest (req)}
  <request> :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest — RPC request object accepted by the UpdateBitbucketServerConfig RPC method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/BitbucketServerConfig; g/operation-metadata -> :gcp.cloudbuild.v1/UpdateBitbucketServerConfigOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'update-bitbucket-server-config-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BitbucketServerConfig {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/UpdateBitbucketServerConfigOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync)
                (gcp.global/explain :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/UpdateBitbucketServerConfigAsync}
  [& args]
  (g/execute! (core/->UpdateBitbucketServerConfigAsync (vec args))))

(defn update-git-hub-enterprise-config-async
  "Invokes gcp.cloudbuild/update-git-hub-enterprise-config-async.

Semantics: Async · Update/Mutate

Arities:
  1 arg:
    (gcp.cloudbuild/update-git-hub-enterprise-config-async <cmd>)
    (gcp.cloudbuild/update-git-hub-enterprise-config-async <request>)
  2 args:
    (gcp.cloudbuild/update-git-hub-enterprise-config-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync} (opt), :request :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest (req)}
  <request> :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest — RPC request object accepted by UpdateGitHubEnterpriseConfigRequest RPC method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/GitHubEnterpriseConfig; g/operation-metadata -> :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'update-git-hub-enterprise-config-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GitHubEnterpriseConfig {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync)
                (gcp.global/explain :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/UpdateGitHubEnterpriseConfigAsync}
  [& args]
  (g/execute! (core/->UpdateGitHubEnterpriseConfigAsync (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! TRIGGERS

(defn create-build-trigger
  "Invokes gcp.cloudbuild/create-build-trigger.

Semantics: Sync/Blocking · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild/create-build-trigger <cmd>)
    (gcp.cloudbuild/create-build-trigger <request>)
  2 args:
    (gcp.cloudbuild/create-build-trigger <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/CreateBuildTrigger — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/CreateBuildTrigger} (opt), :request :gcp.cloudbuild.v1/CreateBuildTriggerRequest (req)}
  <request> :gcp.cloudbuild.v1/CreateBuildTriggerRequest — Request to create a new `BuildTrigger`.

Returns:
  :gcp.cloudbuild.v1/BuildTrigger.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'create-build-trigger [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/CreateBuildTrigger {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BuildTrigger {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CreateBuildTriggerRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/CreateBuildTrigger)
                (gcp.global/explain :gcp.cloudbuild.core/CreateBuildTrigger <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/CreateBuildTrigger}
  [& args]
  (g/execute! (core/->CreateBuildTrigger (vec args))))

(defn delete-build-trigger
  "Invokes gcp.cloudbuild/delete-build-trigger.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.cloudbuild/delete-build-trigger {:request {:projectId \"example\", :triggerId \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/delete-build-trigger <cmd>)
    (gcp.cloudbuild/delete-build-trigger <request>)
    (gcp.cloudbuild/delete-build-trigger <name>)
  2 args:
    (gcp.cloudbuild/delete-build-trigger <project-id> <trigger-id>)
    (gcp.cloudbuild/delete-build-trigger <client> <request>)
    (gcp.cloudbuild/delete-build-trigger <client> <name>)
  3 args:
    (gcp.cloudbuild/delete-build-trigger <client> <project-id> <trigger-id>)

Parameters:
  <client>     :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>        :gcp.cloudbuild.core/DeleteBuildTrigger — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/DeleteBuildTrigger} (opt), :request :gcp.cloudbuild.v1/DeleteBuildTriggerRequest (req)}
  <name>       :string
  <project-id> :string
  <request>    :gcp.cloudbuild.v1/DeleteBuildTriggerRequest — Request to delete a `BuildTrigger`.
  <trigger-id> :string

Returns:
  nil.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'delete-build-trigger [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/DeleteBuildTrigger {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/DeleteBuildTriggerRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/DeleteBuildTrigger)
                (gcp.global/explain :gcp.cloudbuild.core/DeleteBuildTrigger <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/DeleteBuildTrigger}
  [& args]
  (g/execute! (core/->DeleteBuildTrigger (vec args))))

(defn get-build-trigger
  "Invokes gcp.cloudbuild/get-build-trigger.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild/get-build-trigger {:request {:projectId \"example\", :triggerId \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/get-build-trigger <cmd>)
    (gcp.cloudbuild/get-build-trigger <request>)
    (gcp.cloudbuild/get-build-trigger <name>)
  2 args:
    (gcp.cloudbuild/get-build-trigger <project-id> <trigger-id>)
    (gcp.cloudbuild/get-build-trigger <client> <request>)
    (gcp.cloudbuild/get-build-trigger <client> <name>)
  3 args:
    (gcp.cloudbuild/get-build-trigger <client> <project-id> <trigger-id>)

Parameters:
  <client>     :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>        :gcp.cloudbuild.core/GetBuildTrigger — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/GetBuildTrigger} (opt), :request :gcp.cloudbuild.v1/GetBuildTriggerRequest (req)}
  <name>       :string
  <project-id> :string
  <request>    :gcp.cloudbuild.v1/GetBuildTriggerRequest — Returns the `BuildTrigger` with the specified ID.
  <trigger-id> :string

Returns:
  :gcp.cloudbuild.v1/BuildTrigger.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'get-build-trigger [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/GetBuildTrigger {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BuildTrigger {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GetBuildTriggerRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/GetBuildTrigger)
                (gcp.global/explain :gcp.cloudbuild.core/GetBuildTrigger <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/GetBuildTrigger}
  [& args]
  (g/execute! (core/->GetBuildTrigger (vec args))))

(defn list-build-triggers
  "Invokes gcp.cloudbuild/list-build-triggers.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.cloudbuild/list-build-triggers {:request {:projectId \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/list-build-triggers <cmd>)
    (gcp.cloudbuild/list-build-triggers <request>)
    (gcp.cloudbuild/list-build-triggers <project-or-parent>)
  2 args:
    (gcp.cloudbuild/list-build-triggers <client> <request>)
    (gcp.cloudbuild/list-build-triggers <client> <project-or-parent>)

Parameters:
  <client>            :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>               :gcp.cloudbuild.core/ListBuildTriggers — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ListBuildTriggers} (opt), :request :gcp.cloudbuild.v1/ListBuildTriggersRequest (req)}
  <project-or-parent> :string
  <request>           :gcp.cloudbuild.v1/ListBuildTriggersRequest — Request to list existing `BuildTriggers`.

Returns:
  lazy-seq of :gcp.cloudbuild.v1/BuildTrigger.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'list-build-triggers [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ListBuildTriggers {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BuildTrigger {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ListBuildTriggersRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ListBuildTriggers)
                (gcp.global/explain :gcp.cloudbuild.core/ListBuildTriggers <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ListBuildTriggers}
  [& args]
  (g/execute! (core/->ListBuildTriggers (vec args))))

(defn run-build-trigger-async
  "Invokes gcp.cloudbuild/run-build-trigger-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.cloudbuild/run-build-trigger-async {:request {:projectId \"example\", :triggerId \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/run-build-trigger-async <cmd>)
    (gcp.cloudbuild/run-build-trigger-async <request>)
  2 args:
    (gcp.cloudbuild/run-build-trigger-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/RunBuildTriggerAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/RunBuildTriggerAsync} (opt), :request :gcp.cloudbuild.v1/RunBuildTriggerRequest (req)}
  <request> :gcp.cloudbuild.v1/RunBuildTriggerRequest — Specifies a build trigger to run and the source to use.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/Build; g/operation-metadata -> :gcp.cloudbuild.v1/BuildOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'run-build-trigger-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/RunBuildTriggerAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/Build {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BuildOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/RunBuildTriggerRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/RunBuildTriggerAsync)
                (gcp.global/explain :gcp.cloudbuild.core/RunBuildTriggerAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/RunBuildTriggerAsync}
  [& args]
  (g/execute! (core/->RunBuildTriggerAsync (vec args))))

(defn update-build-trigger
  "Invokes gcp.cloudbuild/update-build-trigger.

Semantics: Sync/Blocking · Update/Mutate

Arities:
  1 arg:
    (gcp.cloudbuild/update-build-trigger <cmd>)
    (gcp.cloudbuild/update-build-trigger <request>)
  2 args:
    (gcp.cloudbuild/update-build-trigger <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/UpdateBuildTrigger — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/UpdateBuildTrigger} (opt), :request :gcp.cloudbuild.v1/UpdateBuildTriggerRequest (req)}
  <request> :gcp.cloudbuild.v1/UpdateBuildTriggerRequest — Request to update an existing `BuildTrigger`.

Returns:
  :gcp.cloudbuild.v1/BuildTrigger.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'update-build-trigger [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/UpdateBuildTrigger {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/BuildTrigger {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/UpdateBuildTriggerRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/UpdateBuildTrigger)
                (gcp.global/explain :gcp.cloudbuild.core/UpdateBuildTrigger <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/UpdateBuildTrigger}
  [& args]
  (g/execute! (core/->UpdateBuildTrigger (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! WEBHOOKS

(defn receive-git-hub-dot-com-webhook
  "Invokes gcp.cloudbuild/receive-git-hub-dot-com-webhook.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.cloudbuild/receive-git-hub-dot-com-webhook {:request {}})

Arities:
  1 arg:
    (gcp.cloudbuild/receive-git-hub-dot-com-webhook <cmd>)
    (gcp.cloudbuild/receive-git-hub-dot-com-webhook <request>)
  2 args:
    (gcp.cloudbuild/receive-git-hub-dot-com-webhook <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook} (opt), :request :gcp.cloudbuild.v1/WebhookRequest (req)}
  <request> :gcp.cloudbuild.v1/WebhookRequest — RPC request object accepted by the ReceiveWebhook RPC method.

Returns:
  nil.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'receive-git-hub-dot-com-webhook [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/WebhookRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook)
                (gcp.global/explain :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ReceiveGitHubDotComWebhook}
  [& args]
  (g/execute! (core/->ReceiveGitHubDotComWebhook (vec args))))

(defn receive-regional-webhook
  "Invokes gcp.cloudbuild/receive-regional-webhook.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.cloudbuild/receive-regional-webhook {:request {:location \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/receive-regional-webhook <cmd>)
    (gcp.cloudbuild/receive-regional-webhook <request>)
  2 args:
    (gcp.cloudbuild/receive-regional-webhook <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ReceiveRegionalWebhook — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ReceiveRegionalWebhook} (opt), :request :gcp.cloudbuild.v1/RegionalWebhookRequest (req)}
  <request> :gcp.cloudbuild.v1/RegionalWebhookRequest — RPC request object accepted by the ReceiveRegionalWebhook RPC method.

Returns:
  nil.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'receive-regional-webhook [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ReceiveRegionalWebhook {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/RegionalWebhookRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ReceiveRegionalWebhook)
                (gcp.global/explain :gcp.cloudbuild.core/ReceiveRegionalWebhook <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ReceiveRegionalWebhook}
  [& args]
  (g/execute! (core/->ReceiveRegionalWebhook (vec args))))

(defn receive-trigger-webhook
  "Invokes gcp.cloudbuild/receive-trigger-webhook.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.cloudbuild/receive-trigger-webhook {:request {}})

Arities:
  1 arg:
    (gcp.cloudbuild/receive-trigger-webhook <cmd>)
    (gcp.cloudbuild/receive-trigger-webhook <request>)
  2 args:
    (gcp.cloudbuild/receive-trigger-webhook <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ReceiveTriggerWebhook — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ReceiveTriggerWebhook} (opt), :request :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest (req)}
  <request> :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest — ReceiveTriggerWebhookRequest [Experimental] is the request object accepted by the ReceiveTriggerWebhook method.

Returns:
  :gcp.cloudbuild.v1/ReceiveTriggerWebhookResponse.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'receive-trigger-webhook [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ReceiveTriggerWebhook {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ReceiveTriggerWebhookResponse {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ReceiveTriggerWebhook)
                (gcp.global/explain :gcp.cloudbuild.core/ReceiveTriggerWebhook <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ReceiveTriggerWebhook}
  [& args]
  (g/execute! (core/->ReceiveTriggerWebhook (vec args))))

(defn receive-webhook
  "Invokes gcp.cloudbuild/receive-webhook.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.cloudbuild/receive-webhook {:request {}})

Arities:
  1 arg:
    (gcp.cloudbuild/receive-webhook <cmd>)
    (gcp.cloudbuild/receive-webhook <request>)
  2 args:
    (gcp.cloudbuild/receive-webhook <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ReceiveWebhook — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ReceiveWebhook} (opt), :request :gcp.cloudbuild.v1/WebhookRequest (req)}
  <request> :gcp.cloudbuild.v1/WebhookRequest — RPC request object accepted by the ReceiveWebhook RPC method.

Returns:
  nil.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'receive-webhook [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ReceiveWebhook {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/WebhookRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ReceiveWebhook)
                (gcp.global/explain :gcp.cloudbuild.core/ReceiveWebhook <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ReceiveWebhook}
  [& args]
  (g/execute! (core/->ReceiveWebhook (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! WORKER-POOLS

(defn create-worker-pool-async
  "Invokes gcp.cloudbuild/create-worker-pool-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild/create-worker-pool-async <cmd>)
    (gcp.cloudbuild/create-worker-pool-async <request>)
  2 args:
    (gcp.cloudbuild/create-worker-pool-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/CreateWorkerPoolAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/CreateWorkerPoolAsync} (opt), :request :gcp.cloudbuild.v1/CreateWorkerPoolRequest (req)}
  <request> :gcp.cloudbuild.v1/CreateWorkerPoolRequest — Request to create a new `WorkerPool`.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/WorkerPool; g/operation-metadata -> :gcp.cloudbuild.v1/CreateWorkerPoolOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'create-worker-pool-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/CreateWorkerPoolAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CreateWorkerPoolOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/CreateWorkerPoolRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/WorkerPool {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/CreateWorkerPoolAsync)
                (gcp.global/explain :gcp.cloudbuild.core/CreateWorkerPoolAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/CreateWorkerPoolAsync}
  [& args]
  (g/execute! (core/->CreateWorkerPoolAsync (vec args))))

(defn delete-worker-pool-async
  "Invokes gcp.cloudbuild/delete-worker-pool-async.

Semantics: Async · Destructive

Preferred:
  (gcp.cloudbuild/delete-worker-pool-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/delete-worker-pool-async <cmd>)
    (gcp.cloudbuild/delete-worker-pool-async <request>)
    (gcp.cloudbuild/delete-worker-pool-async <name>)
  2 args:
    (gcp.cloudbuild/delete-worker-pool-async <client> <request>)
    (gcp.cloudbuild/delete-worker-pool-async <client> <name>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/DeleteWorkerPoolAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/DeleteWorkerPoolAsync} (opt), :request :gcp.cloudbuild.v1/DeleteWorkerPoolRequest (req)}
  <name>    :string
  <request> :gcp.cloudbuild.v1/DeleteWorkerPoolRequest — Request to delete a `WorkerPool`.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.cloudbuild.v1/DeleteWorkerPoolOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'delete-worker-pool-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/DeleteWorkerPoolAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/DeleteWorkerPoolOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/DeleteWorkerPoolRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/DeleteWorkerPoolAsync)
                (gcp.global/explain :gcp.cloudbuild.core/DeleteWorkerPoolAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/DeleteWorkerPoolAsync}
  [& args]
  (g/execute! (core/->DeleteWorkerPoolAsync (vec args))))

(defn get-worker-pool
  "Invokes gcp.cloudbuild/get-worker-pool.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild/get-worker-pool {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/get-worker-pool <cmd>)
    (gcp.cloudbuild/get-worker-pool <request>)
    (gcp.cloudbuild/get-worker-pool <name>)
  2 args:
    (gcp.cloudbuild/get-worker-pool <client> <request>)
    (gcp.cloudbuild/get-worker-pool <client> <name>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/GetWorkerPool — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/GetWorkerPool} (opt), :request :gcp.cloudbuild.v1/GetWorkerPoolRequest (req)}
  <name>    :string
  <request> :gcp.cloudbuild.v1/GetWorkerPoolRequest — Request to get a `WorkerPool` with the specified name.

Returns:
  :gcp.cloudbuild.v1/WorkerPool.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'get-worker-pool [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/GetWorkerPool {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/GetWorkerPoolRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/WorkerPool {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/GetWorkerPool)
                (gcp.global/explain :gcp.cloudbuild.core/GetWorkerPool <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/GetWorkerPool}
  [& args]
  (g/execute! (core/->GetWorkerPool (vec args))))

(defn list-worker-pools
  "Invokes gcp.cloudbuild/list-worker-pools.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.cloudbuild/list-worker-pools {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild/list-worker-pools <cmd>)
    (gcp.cloudbuild/list-worker-pools <request>)
    (gcp.cloudbuild/list-worker-pools <parent>)
  2 args:
    (gcp.cloudbuild/list-worker-pools <client> <request>)
    (gcp.cloudbuild/list-worker-pools <client> <parent>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/ListWorkerPools — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/ListWorkerPools} (opt), :request :gcp.cloudbuild.v1/ListWorkerPoolsRequest (req)}
  <parent>  :string
  <request> :gcp.cloudbuild.v1/ListWorkerPoolsRequest — Request to list `WorkerPool`s.

Returns:
  lazy-seq of :gcp.cloudbuild.v1/WorkerPool.

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'list-worker-pools [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/ListWorkerPools {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/ListWorkerPoolsRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/WorkerPool {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/ListWorkerPools)
                (gcp.global/explain :gcp.cloudbuild.core/ListWorkerPools <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/ListWorkerPools}
  [& args]
  (g/execute! (core/->ListWorkerPools (vec args))))

(defn update-worker-pool-async
  "Invokes gcp.cloudbuild/update-worker-pool-async.

Semantics: Async · Update/Mutate

Arities:
  1 arg:
    (gcp.cloudbuild/update-worker-pool-async <cmd>)
    (gcp.cloudbuild/update-worker-pool-async <request>)
  2 args:
    (gcp.cloudbuild/update-worker-pool-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.core/client — A CloudBuildClient instance, CloudBuildSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.core/UpdateWorkerPoolAsync — {:client :gcp.cloudbuild.core/client (opt), :op {:= :gcp.cloudbuild.core/UpdateWorkerPoolAsync} (opt), :request :gcp.cloudbuild.v1/UpdateWorkerPoolRequest (req)}
  <request> :gcp.cloudbuild.v1/UpdateWorkerPoolRequest — Request to update a `WorkerPool`.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v1/WorkerPool; g/operation-metadata -> :gcp.cloudbuild.v1/UpdateWorkerPoolOperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild/discover :validate 'update-worker-pool-async [...])
  Schemas:      (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/UpdateWorkerPoolAsync {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.core/client {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/UpdateWorkerPoolOperationMetadata {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/UpdateWorkerPoolRequest {:depth 2})
                (gcp.cloudbuild/discover :schema :gcp.cloudbuild.v1/WorkerPool {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.core/UpdateWorkerPoolAsync)
                (gcp.global/explain :gcp.cloudbuild.core/UpdateWorkerPoolAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.core/UpdateWorkerPoolAsync}
  [& args]
  (g/execute! (core/->UpdateWorkerPoolAsync (vec args))))
