(ns gcp.iam-admin.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.foreign.com.google.iam.v1 :as v1]
   [gcp.iam-admin.IAMSettings :as IAMSettings]
   [gcp.iam-admin.v1.CreateRoleRequest :as CreateRoleRequest]
   [gcp.iam-admin.v1.CreateServiceAccountKeyRequest :as CreateServiceAccountKeyRequest]
   [gcp.iam-admin.v1.CreateServiceAccountRequest :as CreateServiceAccountRequest]
   [gcp.iam-admin.v1.DeleteRoleRequest :as DeleteRoleRequest]
   [gcp.iam-admin.v1.DeleteServiceAccountKeyRequest :as DeleteServiceAccountKeyRequest]
   [gcp.iam-admin.v1.DeleteServiceAccountRequest :as DeleteServiceAccountRequest]
   [gcp.iam-admin.v1.DisableServiceAccountKeyRequest :as DisableServiceAccountKeyRequest]
   [gcp.iam-admin.v1.DisableServiceAccountRequest :as DisableServiceAccountRequest]
   [gcp.iam-admin.v1.EnableServiceAccountKeyRequest :as EnableServiceAccountKeyRequest]
   [gcp.iam-admin.v1.EnableServiceAccountRequest :as EnableServiceAccountRequest]
   [gcp.iam-admin.v1.GetRoleRequest :as GetRoleRequest]
   [gcp.iam-admin.v1.GetServiceAccountKeyRequest :as GetServiceAccountKeyRequest]
   [gcp.iam-admin.v1.GetServiceAccountRequest :as GetServiceAccountRequest]
   [gcp.iam-admin.v1.LintPolicyRequest :as LintPolicyRequest]
   [gcp.iam-admin.v1.LintPolicyResponse :as LintPolicyResponse]
   [gcp.iam-admin.v1.ListRolesRequest :as ListRolesRequest]
   [gcp.iam-admin.v1.ListServiceAccountKeysRequest :as ListServiceAccountKeysRequest]
   [gcp.iam-admin.v1.ListServiceAccountKeysResponse :as ListServiceAccountKeysResponse]
   [gcp.iam-admin.v1.ListServiceAccountsRequest :as ListServiceAccountsRequest]
   [gcp.iam-admin.v1.PatchServiceAccountRequest :as PatchServiceAccountRequest]
   [gcp.iam-admin.v1.QueryAuditableServicesRequest :as QueryAuditableServicesRequest]
   [gcp.iam-admin.v1.QueryAuditableServicesResponse :as QueryAuditableServicesResponse]
   [gcp.iam-admin.v1.QueryGrantableRolesRequest :as QueryGrantableRolesRequest]
   [gcp.iam-admin.v1.QueryTestablePermissionsRequest :as QueryTestablePermissionsRequest]
   [gcp.iam-admin.v1.Role :as Role]
   [gcp.iam-admin.v1.ServiceAccount :as ServiceAccount]
   [gcp.iam-admin.v1.ServiceAccountKey :as ServiceAccountKey]
   [gcp.iam-admin.v1.UndeleteRoleRequest :as UndeleteRoleRequest]
   [gcp.iam-admin.v1.UndeleteServiceAccountRequest :as UndeleteServiceAccountRequest]
   [gcp.iam-admin.v1.UndeleteServiceAccountResponse :as UndeleteServiceAccountResponse]
   [gcp.iam-admin.v1.UpdateRoleRequest :as UpdateRoleRequest]
   [gcp.iam-admin.v1.UploadServiceAccountKeyRequest :as UploadServiceAccountKeyRequest])
  (:import
   (com.google.cloud.iam.admin.v1 IAMClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a IAMClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? IAMClient arg)
         arg
         (or (get @*clients arg)
             (let [c (IAMClient/create (IAMSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.iam-admin.core/client
   [:or
    {:gcp/key       :gcp.iam-admin.core/client
     :doc           "A IAMClient instance, IAMSettings map/instance, or nil for the default client."
     :error/message "a IAMClient, IAMSettings, or nil for default"}
    (g/instance-schema com.google.cloud.iam.admin.v1.IAMClient)
    :gcp.iam-admin/IAMSettings]

   :gcp.iam-admin.core/CreateRole
   [:map {:closed true :doc "cmd definition for IAMClient.createRole"}
    [:op {:optional true} [:= :gcp.iam-admin.core/CreateRole]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/CreateRoleRequest]]

   :gcp.iam-admin.core/CreateServiceAccount
   [:map {:closed true :doc "cmd definition for IAMClient.createServiceAccount"}
    [:op {:optional true} [:= :gcp.iam-admin.core/CreateServiceAccount]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/CreateServiceAccountRequest]]

   :gcp.iam-admin.core/CreateServiceAccountKey
   [:map {:closed true :doc "cmd definition for IAMClient.createServiceAccountKey"}
    [:op {:optional true} [:= :gcp.iam-admin.core/CreateServiceAccountKey]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/CreateServiceAccountKeyRequest]]

   :gcp.iam-admin.core/DeleteRole
   [:map {:closed true :doc "cmd definition for IAMClient.deleteRole"}
    [:op {:optional true} [:= :gcp.iam-admin.core/DeleteRole]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/DeleteRoleRequest]]

   :gcp.iam-admin.core/DeleteServiceAccount
   [:map {:closed true :doc "cmd definition for IAMClient.deleteServiceAccount"}
    [:op {:optional true} [:= :gcp.iam-admin.core/DeleteServiceAccount]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/DeleteServiceAccountRequest]]

   :gcp.iam-admin.core/DeleteServiceAccountKey
   [:map {:closed true :doc "cmd definition for IAMClient.deleteServiceAccountKey"}
    [:op {:optional true} [:= :gcp.iam-admin.core/DeleteServiceAccountKey]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/DeleteServiceAccountKeyRequest]]

   :gcp.iam-admin.core/DisableServiceAccount
   [:map {:closed true :doc "cmd definition for IAMClient.disableServiceAccount"}
    [:op {:optional true} [:= :gcp.iam-admin.core/DisableServiceAccount]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/DisableServiceAccountRequest]]

   :gcp.iam-admin.core/DisableServiceAccountKey
   [:map {:closed true :doc "cmd definition for IAMClient.disableServiceAccountKey"}
    [:op {:optional true} [:= :gcp.iam-admin.core/DisableServiceAccountKey]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/DisableServiceAccountKeyRequest]]

   :gcp.iam-admin.core/EnableServiceAccount
   [:map {:closed true :doc "cmd definition for IAMClient.enableServiceAccount"}
    [:op {:optional true} [:= :gcp.iam-admin.core/EnableServiceAccount]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/EnableServiceAccountRequest]]

   :gcp.iam-admin.core/EnableServiceAccountKey
   [:map {:closed true :doc "cmd definition for IAMClient.enableServiceAccountKey"}
    [:op {:optional true} [:= :gcp.iam-admin.core/EnableServiceAccountKey]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/EnableServiceAccountKeyRequest]]

   :gcp.iam-admin.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for IAMClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.iam-admin.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.iam-admin.core/GetRole
   [:map {:closed true :doc "cmd definition for IAMClient.getRole"}
    [:op {:optional true} [:= :gcp.iam-admin.core/GetRole]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/GetRoleRequest]]

   :gcp.iam-admin.core/GetServiceAccount
   [:map {:closed true :doc "cmd definition for IAMClient.getServiceAccount"}
    [:op {:optional true} [:= :gcp.iam-admin.core/GetServiceAccount]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/GetServiceAccountRequest]]

   :gcp.iam-admin.core/GetServiceAccountKey
   [:map {:closed true :doc "cmd definition for IAMClient.getServiceAccountKey"}
    [:op {:optional true} [:= :gcp.iam-admin.core/GetServiceAccountKey]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/GetServiceAccountKeyRequest]]

   :gcp.iam-admin.core/LintPolicy
   [:map {:closed true :doc "cmd definition for IAMClient.lintPolicy"}
    [:op {:optional true} [:= :gcp.iam-admin.core/LintPolicy]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/LintPolicyRequest]]

   :gcp.iam-admin.core/ListRoles
   [:map {:closed true :doc "cmd definition for IAMClient.listRoles"}
    [:op {:optional true} [:= :gcp.iam-admin.core/ListRoles]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/ListRolesRequest]]

   :gcp.iam-admin.core/ListServiceAccountKeys
   [:map {:closed true :doc "cmd definition for IAMClient.listServiceAccountKeys"}
    [:op {:optional true} [:= :gcp.iam-admin.core/ListServiceAccountKeys]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/ListServiceAccountKeysRequest]]

   :gcp.iam-admin.core/ListServiceAccounts
   [:map {:closed true :doc "cmd definition for IAMClient.listServiceAccounts"}
    [:op {:optional true} [:= :gcp.iam-admin.core/ListServiceAccounts]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/ListServiceAccountsRequest]]

   :gcp.iam-admin.core/PatchServiceAccount
   [:map {:closed true :doc "cmd definition for IAMClient.patchServiceAccount"}
    [:op {:optional true} [:= :gcp.iam-admin.core/PatchServiceAccount]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/PatchServiceAccountRequest]]

   :gcp.iam-admin.core/QueryAuditableServices
   [:map {:closed true :doc "cmd definition for IAMClient.queryAuditableServices"}
    [:op {:optional true} [:= :gcp.iam-admin.core/QueryAuditableServices]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/QueryAuditableServicesRequest]]

   :gcp.iam-admin.core/QueryGrantableRoles
   [:map {:closed true :doc "cmd definition for IAMClient.queryGrantableRoles"}
    [:op {:optional true} [:= :gcp.iam-admin.core/QueryGrantableRoles]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/QueryGrantableRolesRequest]]

   :gcp.iam-admin.core/QueryTestablePermissions
   [:map {:closed true :doc "cmd definition for IAMClient.queryTestablePermissions"}
    [:op {:optional true} [:= :gcp.iam-admin.core/QueryTestablePermissions]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/QueryTestablePermissionsRequest]]

   :gcp.iam-admin.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for IAMClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.iam-admin.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.iam-admin.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for IAMClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.iam-admin.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.iam-admin.core/UndeleteRole
   [:map {:closed true :doc "cmd definition for IAMClient.undeleteRole"}
    [:op {:optional true} [:= :gcp.iam-admin.core/UndeleteRole]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/UndeleteRoleRequest]]

   :gcp.iam-admin.core/UndeleteServiceAccount
   [:map {:closed true :doc "cmd definition for IAMClient.undeleteServiceAccount"}
    [:op {:optional true} [:= :gcp.iam-admin.core/UndeleteServiceAccount]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/UndeleteServiceAccountRequest]]

   :gcp.iam-admin.core/UpdateRole
   [:map {:closed true :doc "cmd definition for IAMClient.updateRole"}
    [:op {:optional true} [:= :gcp.iam-admin.core/UpdateRole]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/UpdateRoleRequest]]

   :gcp.iam-admin.core/UpdateServiceAccount
   [:map {:closed true :doc "cmd definition for IAMClient.updateServiceAccount"}
    [:op {:optional true} [:= :gcp.iam-admin.core/UpdateServiceAccount]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/ServiceAccount]]

   :gcp.iam-admin.core/UploadServiceAccountKey
   [:map {:closed true :doc "cmd definition for IAMClient.uploadServiceAccountKey"}
    [:op {:optional true} [:= :gcp.iam-admin.core/UploadServiceAccountKey]]
    [:client {:optional true} [:ref :gcp.iam-admin.core/client]]
    [:request :gcp.iam-admin.v1/UploadServiceAccountKeyRequest]]})

(g/include-registry! "gcp.iam-admin.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreateRole

(def ^:private CreateRole-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/CreateRole]]]
      [:request [:catn [:request :gcp.iam-admin.v1/CreateRoleRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/CreateRoleRequest]]]]})

(dwim/defdwim ->CreateRole
  {:facade    gcp.iam-admin/create-role
   :cmd       :gcp.iam-admin.core/CreateRole
   :arities   CreateRole-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/CreateRole))
                    (cond-> {:op :gcp.iam-admin.core/CreateRole
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/CreateRole [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createRole cli (CreateRoleRequest/from-edn request))]
    (Role/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateServiceAccount

(def ^:private CreateServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/CreateServiceAccount]]]
      [:request [:catn [:request :gcp.iam-admin.v1/CreateServiceAccountRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/CreateServiceAccountRequest]]]]})

(dwim/defdwim ->CreateServiceAccount
  {:facade    gcp.iam-admin/create-service-account
   :cmd       :gcp.iam-admin.core/CreateServiceAccount
   :arities   CreateServiceAccount-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/CreateServiceAccount))
                    (cond-> {:op :gcp.iam-admin.core/CreateServiceAccount
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/CreateServiceAccount [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createServiceAccount cli (CreateServiceAccountRequest/from-edn request))]
    (ServiceAccount/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateServiceAccountKey

(def ^:private CreateServiceAccountKey-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/CreateServiceAccountKey]]]
      [:request [:catn [:request :gcp.iam-admin.v1/CreateServiceAccountKeyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/CreateServiceAccountKeyRequest]]]]})

(dwim/defdwim ->CreateServiceAccountKey
  {:facade    gcp.iam-admin/create-service-account-key
   :cmd       :gcp.iam-admin.core/CreateServiceAccountKey
   :arities   CreateServiceAccountKey-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/CreateServiceAccountKey))
                    (cond-> {:op :gcp.iam-admin.core/CreateServiceAccountKey
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/CreateServiceAccountKey [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createServiceAccountKey cli (CreateServiceAccountKeyRequest/from-edn request))]
    (ServiceAccountKey/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteRole

(def ^:private DeleteRole-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/DeleteRole]]]
      [:request [:catn [:request :gcp.iam-admin.v1/DeleteRoleRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/DeleteRoleRequest]]]]})

(dwim/defdwim ->DeleteRole
  {:facade    gcp.iam-admin/delete-role
   :cmd       :gcp.iam-admin.core/DeleteRole
   :arities   DeleteRole-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/DeleteRole))
                    (cond-> {:op :gcp.iam-admin.core/DeleteRole
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/DeleteRole [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deleteRole cli (DeleteRoleRequest/from-edn request))]
    (Role/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteServiceAccount

(def ^:private DeleteServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/DeleteServiceAccount]]]
      [:request [:catn [:request :gcp.iam-admin.v1/DeleteServiceAccountRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/DeleteServiceAccountRequest]]]]})

(dwim/defdwim ->DeleteServiceAccount
  {:facade    gcp.iam-admin/delete-service-account
   :cmd       :gcp.iam-admin.core/DeleteServiceAccount
   :arities   DeleteServiceAccount-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/DeleteServiceAccount))
                    (cond-> {:op :gcp.iam-admin.core/DeleteServiceAccount
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/DeleteServiceAccount [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deleteServiceAccount cli (DeleteServiceAccountRequest/from-edn request))]
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteServiceAccountKey

(def ^:private DeleteServiceAccountKey-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/DeleteServiceAccountKey]]]
      [:request [:catn [:request :gcp.iam-admin.v1/DeleteServiceAccountKeyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/DeleteServiceAccountKeyRequest]]]]})

(dwim/defdwim ->DeleteServiceAccountKey
  {:facade    gcp.iam-admin/delete-service-account-key
   :cmd       :gcp.iam-admin.core/DeleteServiceAccountKey
   :arities   DeleteServiceAccountKey-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/DeleteServiceAccountKey))
                    (cond-> {:op :gcp.iam-admin.core/DeleteServiceAccountKey
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/DeleteServiceAccountKey [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deleteServiceAccountKey cli (DeleteServiceAccountKeyRequest/from-edn request))]
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DisableServiceAccount

(def ^:private DisableServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/DisableServiceAccount]]]
      [:request [:catn [:request :gcp.iam-admin.v1/DisableServiceAccountRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/DisableServiceAccountRequest]]]]})

(dwim/defdwim ->DisableServiceAccount
  {:facade    gcp.iam-admin/disable-service-account
   :cmd       :gcp.iam-admin.core/DisableServiceAccount
   :arities   DisableServiceAccount-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/DisableServiceAccount))
                    (cond-> {:op :gcp.iam-admin.core/DisableServiceAccount
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/DisableServiceAccount [{c :client :keys [request]}]
  (let [cli (client c)
        response (.disableServiceAccount cli (DisableServiceAccountRequest/from-edn request))]
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DisableServiceAccountKey

(def ^:private DisableServiceAccountKey-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/DisableServiceAccountKey]]]
      [:request [:catn [:request :gcp.iam-admin.v1/DisableServiceAccountKeyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/DisableServiceAccountKeyRequest]]]]})

(dwim/defdwim ->DisableServiceAccountKey
  {:facade    gcp.iam-admin/disable-service-account-key
   :cmd       :gcp.iam-admin.core/DisableServiceAccountKey
   :arities   DisableServiceAccountKey-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/DisableServiceAccountKey))
                    (cond-> {:op :gcp.iam-admin.core/DisableServiceAccountKey
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/DisableServiceAccountKey [{c :client :keys [request]}]
  (let [cli (client c)
        response (.disableServiceAccountKey cli (DisableServiceAccountKeyRequest/from-edn request))]
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! EnableServiceAccount

(def ^:private EnableServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/EnableServiceAccount]]]
      [:request [:catn [:request :gcp.iam-admin.v1/EnableServiceAccountRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/EnableServiceAccountRequest]]]]})

(dwim/defdwim ->EnableServiceAccount
  {:facade    gcp.iam-admin/enable-service-account
   :cmd       :gcp.iam-admin.core/EnableServiceAccount
   :arities   EnableServiceAccount-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/EnableServiceAccount))
                    (cond-> {:op :gcp.iam-admin.core/EnableServiceAccount
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/EnableServiceAccount [{c :client :keys [request]}]
  (let [cli (client c)
        response (.enableServiceAccount cli (EnableServiceAccountRequest/from-edn request))]
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! EnableServiceAccountKey

(def ^:private EnableServiceAccountKey-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/EnableServiceAccountKey]]]
      [:request [:catn [:request :gcp.iam-admin.v1/EnableServiceAccountKeyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/EnableServiceAccountKeyRequest]]]]})

(dwim/defdwim ->EnableServiceAccountKey
  {:facade    gcp.iam-admin/enable-service-account-key
   :cmd       :gcp.iam-admin.core/EnableServiceAccountKey
   :arities   EnableServiceAccountKey-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/EnableServiceAccountKey))
                    (cond-> {:op :gcp.iam-admin.core/EnableServiceAccountKey
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/EnableServiceAccountKey [{c :client :keys [request]}]
  (let [cli (client c)
        response (.enableServiceAccountKey cli (EnableServiceAccountKeyRequest/from-edn request))]
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade    gcp.iam-admin/get-iam-policy
   :cmd       :gcp.iam-admin.core/GetIamPolicy
   :arities   GetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/GetIamPolicy))
                    (cond-> {:op :gcp.iam-admin.core/GetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli (v1/GetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetRole

(def ^:private GetRole-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/GetRole]]]
      [:request [:catn [:request :gcp.iam-admin.v1/GetRoleRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/GetRoleRequest]]]]})

(dwim/defdwim ->GetRole
  {:facade    gcp.iam-admin/get-role
   :cmd       :gcp.iam-admin.core/GetRole
   :arities   GetRole-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/GetRole))
                    (cond-> {:op :gcp.iam-admin.core/GetRole
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/GetRole [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getRole cli (GetRoleRequest/from-edn request))]
    (Role/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetServiceAccount

(def ^:private GetServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/GetServiceAccount]]]
      [:request [:catn [:request :gcp.iam-admin.v1/GetServiceAccountRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/GetServiceAccountRequest]]]]})

(dwim/defdwim ->GetServiceAccount
  {:facade    gcp.iam-admin/get-service-account
   :cmd       :gcp.iam-admin.core/GetServiceAccount
   :arities   GetServiceAccount-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/GetServiceAccount))
                    (cond-> {:op :gcp.iam-admin.core/GetServiceAccount
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/GetServiceAccount [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getServiceAccount cli (GetServiceAccountRequest/from-edn request))]
    (ServiceAccount/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetServiceAccountKey

(def ^:private GetServiceAccountKey-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/GetServiceAccountKey]]]
      [:request [:catn [:request :gcp.iam-admin.v1/GetServiceAccountKeyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/GetServiceAccountKeyRequest]]]]})

(dwim/defdwim ->GetServiceAccountKey
  {:facade    gcp.iam-admin/get-service-account-key
   :cmd       :gcp.iam-admin.core/GetServiceAccountKey
   :arities   GetServiceAccountKey-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/GetServiceAccountKey))
                    (cond-> {:op :gcp.iam-admin.core/GetServiceAccountKey
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/GetServiceAccountKey [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getServiceAccountKey cli (GetServiceAccountKeyRequest/from-edn request))]
    (ServiceAccountKey/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! LintPolicy

(def ^:private LintPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/LintPolicy]]]
      [:request [:catn [:request :gcp.iam-admin.v1/LintPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/LintPolicyRequest]]]]})

(dwim/defdwim ->LintPolicy
  {:facade    gcp.iam-admin/lint-policy
   :cmd       :gcp.iam-admin.core/LintPolicy
   :arities   LintPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/LintPolicy))
                    (cond-> {:op :gcp.iam-admin.core/LintPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/LintPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.lintPolicy cli (LintPolicyRequest/from-edn request))]
    (LintPolicyResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListRoles

(def ^:private ListRoles-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/ListRoles]]]
      [:request [:catn [:request :gcp.iam-admin.v1/ListRolesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/ListRolesRequest]]]]})

(dwim/defdwim ->ListRoles
  {:facade    gcp.iam-admin/list-roles
   :cmd       :gcp.iam-admin.core/ListRoles
   :arities   ListRoles-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/ListRoles))
                    (cond-> {:op :gcp.iam-admin.core/ListRoles
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/ListRoles [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listRoles cli (ListRolesRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListServiceAccountKeys

(def ^:private ListServiceAccountKeys-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/ListServiceAccountKeys]]]
      [:request [:catn [:request :gcp.iam-admin.v1/ListServiceAccountKeysRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/ListServiceAccountKeysRequest]]]]})

(dwim/defdwim ->ListServiceAccountKeys
  {:facade    gcp.iam-admin/list-service-account-keys
   :cmd       :gcp.iam-admin.core/ListServiceAccountKeys
   :arities   ListServiceAccountKeys-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/ListServiceAccountKeys))
                    (cond-> {:op :gcp.iam-admin.core/ListServiceAccountKeys
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/ListServiceAccountKeys [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listServiceAccountKeys cli (ListServiceAccountKeysRequest/from-edn request))]
    (ListServiceAccountKeysResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListServiceAccounts

(def ^:private ListServiceAccounts-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/ListServiceAccounts]]]
      [:request [:catn [:request :gcp.iam-admin.v1/ListServiceAccountsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/ListServiceAccountsRequest]]]]})

(dwim/defdwim ->ListServiceAccounts
  {:facade    gcp.iam-admin/list-service-accounts
   :cmd       :gcp.iam-admin.core/ListServiceAccounts
   :arities   ListServiceAccounts-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/ListServiceAccounts))
                    (cond-> {:op :gcp.iam-admin.core/ListServiceAccounts
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/ListServiceAccounts [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listServiceAccounts cli (ListServiceAccountsRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! PatchServiceAccount

(def ^:private PatchServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/PatchServiceAccount]]]
      [:request [:catn [:request :gcp.iam-admin.v1/PatchServiceAccountRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/PatchServiceAccountRequest]]]]})

(dwim/defdwim ->PatchServiceAccount
  {:facade    gcp.iam-admin/patch-service-account
   :cmd       :gcp.iam-admin.core/PatchServiceAccount
   :arities   PatchServiceAccount-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/PatchServiceAccount))
                    (cond-> {:op :gcp.iam-admin.core/PatchServiceAccount
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/PatchServiceAccount [{c :client :keys [request]}]
  (let [cli (client c)
        response (.patchServiceAccount cli (PatchServiceAccountRequest/from-edn request))]
    (ServiceAccount/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! QueryAuditableServices

(def ^:private QueryAuditableServices-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/QueryAuditableServices]]]
      [:request [:catn [:request :gcp.iam-admin.v1/QueryAuditableServicesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/QueryAuditableServicesRequest]]]]})

(dwim/defdwim ->QueryAuditableServices
  {:facade    gcp.iam-admin/query-auditable-services
   :cmd       :gcp.iam-admin.core/QueryAuditableServices
   :arities   QueryAuditableServices-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/QueryAuditableServices))
                    (cond-> {:op :gcp.iam-admin.core/QueryAuditableServices
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/QueryAuditableServices [{c :client :keys [request]}]
  (let [cli (client c)
        response (.queryAuditableServices cli (QueryAuditableServicesRequest/from-edn request))]
    (QueryAuditableServicesResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! QueryGrantableRoles

(def ^:private QueryGrantableRoles-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/QueryGrantableRoles]]]
      [:request [:catn [:request :gcp.iam-admin.v1/QueryGrantableRolesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/QueryGrantableRolesRequest]]]]})

(dwim/defdwim ->QueryGrantableRoles
  {:facade    gcp.iam-admin/query-grantable-roles
   :cmd       :gcp.iam-admin.core/QueryGrantableRoles
   :arities   QueryGrantableRoles-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/QueryGrantableRoles))
                    (cond-> {:op :gcp.iam-admin.core/QueryGrantableRoles
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/QueryGrantableRoles [{c :client :keys [request]}]
  (let [cli (client c)
        response (.queryGrantableRoles cli (QueryGrantableRolesRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! QueryTestablePermissions

(def ^:private QueryTestablePermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/QueryTestablePermissions]]]
      [:request [:catn [:request :gcp.iam-admin.v1/QueryTestablePermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/QueryTestablePermissionsRequest]]]]})

(dwim/defdwim ->QueryTestablePermissions
  {:facade    gcp.iam-admin/query-testable-permissions
   :cmd       :gcp.iam-admin.core/QueryTestablePermissions
   :arities   QueryTestablePermissions-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/QueryTestablePermissions))
                    (cond-> {:op :gcp.iam-admin.core/QueryTestablePermissions
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/QueryTestablePermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.queryTestablePermissions cli (QueryTestablePermissionsRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade    gcp.iam-admin/set-iam-policy
   :cmd       :gcp.iam-admin.core/SetIamPolicy
   :arities   SetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/SetIamPolicy))
                    (cond-> {:op :gcp.iam-admin.core/SetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli (v1/SetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade    gcp.iam-admin/test-iam-permissions
   :cmd       :gcp.iam-admin.core/TestIamPermissions
   :arities   TestIamPermissions-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/TestIamPermissions))
                    (cond-> {:op :gcp.iam-admin.core/TestIamPermissions
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli (v1/TestIamPermissionsRequest-from-edn request))]
    (v1/TestIamPermissionsResponse-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UndeleteRole

(def ^:private UndeleteRole-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/UndeleteRole]]]
      [:request [:catn [:request :gcp.iam-admin.v1/UndeleteRoleRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/UndeleteRoleRequest]]]]})

(dwim/defdwim ->UndeleteRole
  {:facade    gcp.iam-admin/undelete-role
   :cmd       :gcp.iam-admin.core/UndeleteRole
   :arities   UndeleteRole-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/UndeleteRole))
                    (cond-> {:op :gcp.iam-admin.core/UndeleteRole
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/UndeleteRole [{c :client :keys [request]}]
  (let [cli (client c)
        response (.undeleteRole cli (UndeleteRoleRequest/from-edn request))]
    (Role/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UndeleteServiceAccount

(def ^:private UndeleteServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/UndeleteServiceAccount]]]
      [:request [:catn [:request :gcp.iam-admin.v1/UndeleteServiceAccountRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/UndeleteServiceAccountRequest]]]]})

(dwim/defdwim ->UndeleteServiceAccount
  {:facade    gcp.iam-admin/undelete-service-account
   :cmd       :gcp.iam-admin.core/UndeleteServiceAccount
   :arities   UndeleteServiceAccount-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/UndeleteServiceAccount))
                    (cond-> {:op :gcp.iam-admin.core/UndeleteServiceAccount
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/UndeleteServiceAccount [{c :client :keys [request]}]
  (let [cli (client c)
        response (.undeleteServiceAccount cli (UndeleteServiceAccountRequest/from-edn request))]
    (UndeleteServiceAccountResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateRole

(def ^:private UpdateRole-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/UpdateRole]]]
      [:request [:catn [:request :gcp.iam-admin.v1/UpdateRoleRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/UpdateRoleRequest]]]]})

(dwim/defdwim ->UpdateRole
  {:facade    gcp.iam-admin/update-role
   :cmd       :gcp.iam-admin.core/UpdateRole
   :arities   UpdateRole-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/UpdateRole))
                    (cond-> {:op :gcp.iam-admin.core/UpdateRole
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/UpdateRole [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateRole cli (UpdateRoleRequest/from-edn request))]
    (Role/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateServiceAccount

(def ^:private UpdateServiceAccount-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/UpdateServiceAccount]]]
      [:request [:catn [:request :gcp.iam-admin.v1/ServiceAccount]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/ServiceAccount]]]]})

(dwim/defdwim ->UpdateServiceAccount
  {:facade    gcp.iam-admin/update-service-account
   :cmd       :gcp.iam-admin.core/UpdateServiceAccount
   :arities   UpdateServiceAccount-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/UpdateServiceAccount))
                    (cond-> {:op :gcp.iam-admin.core/UpdateServiceAccount
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/UpdateServiceAccount [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateServiceAccount cli (ServiceAccount/from-edn request))]
    (ServiceAccount/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UploadServiceAccountKey

(def ^:private UploadServiceAccountKey-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-admin.core/UploadServiceAccountKey]]]
      [:request [:catn [:request :gcp.iam-admin.v1/UploadServiceAccountKeyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-admin.core/client] [:request :gcp.iam-admin.v1/UploadServiceAccountKeyRequest]]]]})

(dwim/defdwim ->UploadServiceAccountKey
  {:facade    gcp.iam-admin/upload-service-account-key
   :cmd       :gcp.iam-admin.core/UploadServiceAccountKey
   :arities   UploadServiceAccountKey-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-admin.core/UploadServiceAccountKey))
                    (cond-> {:op :gcp.iam-admin.core/UploadServiceAccountKey
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-admin.core/UploadServiceAccountKey [{c :client :keys [request]}]
  (let [cli (client c)
        response (.uploadServiceAccountKey cli (UploadServiceAccountKeyRequest/from-edn request))]
    (ServiceAccountKey/to-edn response)))
