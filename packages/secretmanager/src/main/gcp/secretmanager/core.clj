(ns gcp.secretmanager.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.iam.v1 :as iam]
   [gcp.global :as g]
   [gcp.secretmanager.SecretManagerServiceSettings :as SecretManagerServiceSettings]
   [gcp.secretmanager.v1.AccessSecretVersionRequest :as AccessSecretVersionRequest]
   [gcp.secretmanager.v1.AccessSecretVersionResponse :as AccessSecretVersionResponse]
   [gcp.secretmanager.v1.AddSecretVersionRequest :as AddSecretVersionRequest]
   [gcp.secretmanager.v1.CreateSecretRequest :as CreateSecretRequest]
   [gcp.secretmanager.v1.DeleteSecretRequest :as DeleteSecretRequest]
   [gcp.secretmanager.v1.DestroySecretVersionRequest :as DestroySecretVersionRequest]
   [gcp.secretmanager.v1.DisableSecretVersionRequest :as DisableSecretVersionRequest]
   [gcp.secretmanager.v1.EnableManagedRotationRequest :as EnableManagedRotationRequest]
   [gcp.secretmanager.v1.EnableSecretVersionRequest :as EnableSecretVersionRequest]
   [gcp.secretmanager.v1.GetSecretRequest :as GetSecretRequest]
   [gcp.secretmanager.v1.GetSecretVersionRequest :as GetSecretVersionRequest]
   [gcp.secretmanager.v1.ListSecretVersionsRequest :as ListSecretVersionsRequest]
   [gcp.secretmanager.v1.ListSecretsRequest :as ListSecretsRequest]
   [gcp.secretmanager.v1.RotateSecretRequest :as RotateSecretRequest]
   [gcp.secretmanager.v1.Secret :as Secret]
   [gcp.secretmanager.v1.SecretVersion :as SecretVersion]
   [gcp.secretmanager.v1.UpdateSecretRequest :as UpdateSecretRequest])
  (:import
   (com.google.cloud.secretmanager.v1 SecretManagerServiceClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a SecretManagerServiceClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? SecretManagerServiceClient arg)
         arg
         (or (get @*clients arg)
             (let [c (SecretManagerServiceClient/create (SecretManagerServiceSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.secretmanager.core/client
   [:or
    {:gcp/key       :gcp.secretmanager.core/client
     :doc           "A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client."
     :error/message "a SecretManagerServiceClient, SecretManagerServiceSettings, or nil for default"}
    (g/instance-schema com.google.cloud.secretmanager.v1.SecretManagerServiceClient)
    :gcp.secretmanager/SecretManagerServiceSettings]

   :gcp.secretmanager.core/AccessSecretVersion
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.accessSecretVersion"}
    [:op {:optional true} [:= :gcp.secretmanager.core/AccessSecretVersion]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/AccessSecretVersionRequest]]

   :gcp.secretmanager.core/AddSecretVersion
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.addSecretVersion"}
    [:op {:optional true} [:= :gcp.secretmanager.core/AddSecretVersion]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/AddSecretVersionRequest]]

   :gcp.secretmanager.core/CreateSecret
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.createSecret"}
    [:op {:optional true} [:= :gcp.secretmanager.core/CreateSecret]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/CreateSecretRequest]]

   :gcp.secretmanager.core/DeleteSecret
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.deleteSecret"}
    [:op {:optional true} [:= :gcp.secretmanager.core/DeleteSecret]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/DeleteSecretRequest]]

   :gcp.secretmanager.core/DestroySecretVersion
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.destroySecretVersion"}
    [:op {:optional true} [:= :gcp.secretmanager.core/DestroySecretVersion]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/DestroySecretVersionRequest]]

   :gcp.secretmanager.core/DisableSecretVersion
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.disableSecretVersion"}
    [:op {:optional true} [:= :gcp.secretmanager.core/DisableSecretVersion]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/DisableSecretVersionRequest]]

   :gcp.secretmanager.core/EnableManagedRotation
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.enableManagedRotation"}
    [:op {:optional true} [:= :gcp.secretmanager.core/EnableManagedRotation]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/EnableManagedRotationRequest]]

   :gcp.secretmanager.core/EnableSecretVersion
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.enableSecretVersion"}
    [:op {:optional true} [:= :gcp.secretmanager.core/EnableSecretVersion]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/EnableSecretVersionRequest]]

   :gcp.secretmanager.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.secretmanager.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.secretmanager.core/GetSecret
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.getSecret"}
    [:op {:optional true} [:= :gcp.secretmanager.core/GetSecret]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/GetSecretRequest]]

   :gcp.secretmanager.core/GetSecretVersion
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.getSecretVersion"}
    [:op {:optional true} [:= :gcp.secretmanager.core/GetSecretVersion]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/GetSecretVersionRequest]]

   :gcp.secretmanager.core/ListSecretVersions
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.listSecretVersions"}
    [:op {:optional true} [:= :gcp.secretmanager.core/ListSecretVersions]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/ListSecretVersionsRequest]]

   :gcp.secretmanager.core/ListSecrets
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.listSecrets"}
    [:op {:optional true} [:= :gcp.secretmanager.core/ListSecrets]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/ListSecretsRequest]]

   :gcp.secretmanager.core/RotateSecret
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.rotateSecret"}
    [:op {:optional true} [:= :gcp.secretmanager.core/RotateSecret]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/RotateSecretRequest]]

   :gcp.secretmanager.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.secretmanager.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.secretmanager.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.secretmanager.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.secretmanager.core/UpdateSecret
   [:map {:closed true :doc "cmd definition for SecretManagerServiceClient.updateSecret"}
    [:op {:optional true} [:= :gcp.secretmanager.core/UpdateSecret]]
    [:client {:optional true} [:ref :gcp.secretmanager.core/client]]
    [:request :gcp.secretmanager.v1/UpdateSecretRequest]]})

(g/include-registry! "gcp.secretmanager.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! AccessSecretVersion

(def ^:private AccessSecretVersion-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/AccessSecretVersion]]]
      [:request [:catn [:request :gcp.secretmanager.v1/AccessSecretVersionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/AccessSecretVersionRequest]]]
      [:client-name [:catn [:client :gcp.secretmanager.core/client] [:name :string]]]]})

(dwim/defdwim ->AccessSecretVersion
  {:facade      gcp.secretmanager/access-secret-version
   :cmd         :gcp.secretmanager.core/AccessSecretVersion
   :group       :versions
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.secretmanager.v1/AccessSecretVersionResponse}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "accessSecretVersion"}
   :arities     AccessSecretVersion-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/AccessSecretVersion))
                      (cond-> {:op      :gcp.secretmanager.core/AccessSecretVersion
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/AccessSecretVersion [{c :client :keys [request]}]
  (let [cli (client c)
        response (.accessSecretVersion cli (AccessSecretVersionRequest/from-edn request))]
    (AccessSecretVersionResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! AddSecretVersion

(def ^:private AddSecretVersion-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/AddSecretVersion]]]
      [:request [:catn [:request :gcp.secretmanager.v1/AddSecretVersionRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/AddSecretVersionRequest]]]]})

(dwim/defdwim ->AddSecretVersion
  {:facade      gcp.secretmanager/add-secret-version
   :cmd         :gcp.secretmanager.core/AddSecretVersion
   :group       :versions
   :semantics   #{:sync :blocking :create}
   :returns     {:schema :gcp.secretmanager.v1/SecretVersion}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "addSecretVersion"}
   :arities     AddSecretVersion-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/AddSecretVersion))
                      (cond-> {:op      :gcp.secretmanager.core/AddSecretVersion
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/AddSecretVersion [{c :client :keys [request]}]
  (let [cli (client c)
        response (.addSecretVersion cli (AddSecretVersionRequest/from-edn request))]
    (SecretVersion/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateSecret

(def ^:private CreateSecret-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/CreateSecret]]]
      [:request [:catn [:request :gcp.secretmanager.v1/CreateSecretRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/CreateSecretRequest]]]]})

(dwim/defdwim ->CreateSecret
  {:facade      gcp.secretmanager/create-secret
   :cmd         :gcp.secretmanager.core/CreateSecret
   :group       :secrets
   :semantics   #{:sync :blocking :create}
   :returns     {:schema :gcp.secretmanager.v1/Secret}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "createSecret"}
   :arities     CreateSecret-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/CreateSecret))
                      (cond-> {:op      :gcp.secretmanager.core/CreateSecret
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/CreateSecret [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createSecret cli (CreateSecretRequest/from-edn request))]
    (Secret/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteSecret

(def ^:private DeleteSecret-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/DeleteSecret]]]
      [:request [:catn [:request :gcp.secretmanager.v1/DeleteSecretRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/DeleteSecretRequest]]]
      [:client-name [:catn [:client :gcp.secretmanager.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteSecret
  {:facade      gcp.secretmanager/delete-secret
   :cmd         :gcp.secretmanager.core/DeleteSecret
   :group       :secrets
   :semantics   #{:sync :blocking :destructive}
   :returns     {:schema :nil}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "deleteSecret"}
   :arities     DeleteSecret-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/DeleteSecret))
                      (cond-> {:op      :gcp.secretmanager.core/DeleteSecret
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/DeleteSecret [{c :client :keys [request]}]
  (let [cli (client c)]
    (.deleteSecret cli (DeleteSecretRequest/from-edn request))
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DestroySecretVersion

(def ^:private DestroySecretVersion-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/DestroySecretVersion]]]
      [:request [:catn [:request :gcp.secretmanager.v1/DestroySecretVersionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/DestroySecretVersionRequest]]]
      [:client-name [:catn [:client :gcp.secretmanager.core/client] [:name :string]]]]})

(dwim/defdwim ->DestroySecretVersion
  {:facade      gcp.secretmanager/destroy-secret-version
   :cmd         :gcp.secretmanager.core/DestroySecretVersion
   :group       :versions
   :semantics   #{:sync :blocking :destructive}
   :returns     {:schema :gcp.secretmanager.v1/SecretVersion}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "destroySecretVersion"}
   :arities     DestroySecretVersion-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/DestroySecretVersion))
                      (cond-> {:op      :gcp.secretmanager.core/DestroySecretVersion
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/DestroySecretVersion [{c :client :keys [request]}]
  (let [cli (client c)
        response (.destroySecretVersion cli (DestroySecretVersionRequest/from-edn request))]
    (SecretVersion/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! DisableSecretVersion

(def ^:private DisableSecretVersion-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/DisableSecretVersion]]]
      [:request [:catn [:request :gcp.secretmanager.v1/DisableSecretVersionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/DisableSecretVersionRequest]]]
      [:client-name [:catn [:client :gcp.secretmanager.core/client] [:name :string]]]]})

(dwim/defdwim ->DisableSecretVersion
  {:facade      gcp.secretmanager/disable-secret-version
   :cmd         :gcp.secretmanager.core/DisableSecretVersion
   :group       :versions
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.secretmanager.v1/SecretVersion}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "disableSecretVersion"}
   :arities     DisableSecretVersion-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/DisableSecretVersion))
                      (cond-> {:op      :gcp.secretmanager.core/DisableSecretVersion
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/DisableSecretVersion [{c :client :keys [request]}]
  (let [cli (client c)
        response (.disableSecretVersion cli (DisableSecretVersionRequest/from-edn request))]
    (SecretVersion/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! EnableManagedRotation

(def ^:private EnableManagedRotation-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/EnableManagedRotation]]]
      [:request [:catn [:request :gcp.secretmanager.v1/EnableManagedRotationRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/EnableManagedRotationRequest]]]]})

(dwim/defdwim ->EnableManagedRotation
  {:facade      gcp.secretmanager/enable-managed-rotation
   :cmd         :gcp.secretmanager.core/EnableManagedRotation
   :group       :rotation
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.secretmanager.v1/SecretVersion}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "enableManagedRotation"}
   :arities     EnableManagedRotation-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/EnableManagedRotation))
                      (cond-> {:op      :gcp.secretmanager.core/EnableManagedRotation
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/EnableManagedRotation [{c :client :keys [request]}]
  (let [cli (client c)
        response (.enableManagedRotation cli (EnableManagedRotationRequest/from-edn request))]
    (SecretVersion/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! EnableSecretVersion

(def ^:private EnableSecretVersion-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/EnableSecretVersion]]]
      [:request [:catn [:request :gcp.secretmanager.v1/EnableSecretVersionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/EnableSecretVersionRequest]]]
      [:client-name [:catn [:client :gcp.secretmanager.core/client] [:name :string]]]]})

(dwim/defdwim ->EnableSecretVersion
  {:facade      gcp.secretmanager/enable-secret-version
   :cmd         :gcp.secretmanager.core/EnableSecretVersion
   :group       :versions
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.secretmanager.v1/SecretVersion}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "enableSecretVersion"}
   :arities     EnableSecretVersion-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/EnableSecretVersion))
                      (cond-> {:op      :gcp.secretmanager.core/EnableSecretVersion
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/EnableSecretVersion [{c :client :keys [request]}]
  (let [cli (client c)
        response (.enableSecretVersion cli (EnableSecretVersionRequest/from-edn request))]
    (SecretVersion/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:resource [:catn [:resource :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-resource [:catn [:client :gcp.secretmanager.core/client] [:resource :string]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade      gcp.secretmanager/get-iam-policy
   :cmd         :gcp.secretmanager.core/GetIamPolicy
   :group       :iam
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "getIamPolicy"}
   :arities     GetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request resource]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/GetIamPolicy))
                      (cond-> {:op      :gcp.secretmanager.core/GetIamPolicy
                               :request (or request {:resource resource})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli (iam/GetIamPolicyRequest-from-edn request))]
    (iam/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetSecret

(def ^:private GetSecret-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/GetSecret]]]
      [:request [:catn [:request :gcp.secretmanager.v1/GetSecretRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/GetSecretRequest]]]
      [:client-name [:catn [:client :gcp.secretmanager.core/client] [:name :string]]]]})

(dwim/defdwim ->GetSecret
  {:facade      gcp.secretmanager/get-secret
   :cmd         :gcp.secretmanager.core/GetSecret
   :group       :secrets
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.secretmanager.v1/Secret}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "getSecret"}
   :arities     GetSecret-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/GetSecret))
                      (cond-> {:op      :gcp.secretmanager.core/GetSecret
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/GetSecret [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getSecret cli (GetSecretRequest/from-edn request))]
    (Secret/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetSecretVersion

(def ^:private GetSecretVersion-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/GetSecretVersion]]]
      [:request [:catn [:request :gcp.secretmanager.v1/GetSecretVersionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/GetSecretVersionRequest]]]
      [:client-name [:catn [:client :gcp.secretmanager.core/client] [:name :string]]]]})

(dwim/defdwim ->GetSecretVersion
  {:facade      gcp.secretmanager/get-secret-version
   :cmd         :gcp.secretmanager.core/GetSecretVersion
   :group       :versions
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.secretmanager.v1/SecretVersion}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "getSecretVersion"}
   :arities     GetSecretVersion-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/GetSecretVersion))
                      (cond-> {:op      :gcp.secretmanager.core/GetSecretVersion
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/GetSecretVersion [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getSecretVersion cli (GetSecretVersionRequest/from-edn request))]
    (SecretVersion/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListSecretVersions

(def ^:private ListSecretVersions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/ListSecretVersions]]]
      [:request [:catn [:request :gcp.secretmanager.v1/ListSecretVersionsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/ListSecretVersionsRequest]]]
      [:client-parent [:catn [:client :gcp.secretmanager.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListSecretVersions
  {:facade      gcp.secretmanager/list-secret-versions
   :cmd         :gcp.secretmanager.core/ListSecretVersions
   :group       :versions
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.secretmanager.v1/SecretVersion}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "listSecretVersions"}
   :arities     ListSecretVersions-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/ListSecretVersions))
                      (cond-> {:op      :gcp.secretmanager.core/ListSecretVersions
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/ListSecretVersions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listSecretVersions cli (ListSecretVersionsRequest/from-edn request))]
    (map SecretVersion/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListSecrets

(def ^:private ListSecrets-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/ListSecrets]]]
      [:request [:catn [:request :gcp.secretmanager.v1/ListSecretsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/ListSecretsRequest]]]
      [:client-parent [:catn [:client :gcp.secretmanager.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListSecrets
  {:facade      gcp.secretmanager/list-secrets
   :cmd         :gcp.secretmanager.core/ListSecrets
   :group       :secrets
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.secretmanager.v1/Secret}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "listSecrets"}
   :arities     ListSecrets-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/ListSecrets))
                      (cond-> {:op      :gcp.secretmanager.core/ListSecrets
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/ListSecrets [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listSecrets cli (ListSecretsRequest/from-edn request))]
    (map Secret/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! RotateSecret

(def ^:private RotateSecret-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/RotateSecret]]]
      [:request [:catn [:request :gcp.secretmanager.v1/RotateSecretRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/RotateSecretRequest]]]
      [:client-parent [:catn [:client :gcp.secretmanager.core/client] [:parent :string]]]]})

(dwim/defdwim ->RotateSecret
  {:facade      gcp.secretmanager/rotate-secret
   :cmd         :gcp.secretmanager.core/RotateSecret
   :group       :rotation
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.secretmanager.v1/SecretVersion}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "rotateSecret"}
   :arities     RotateSecret-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/RotateSecret))
                      (cond-> {:op      :gcp.secretmanager.core/RotateSecret
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/RotateSecret [{c :client :keys [request]}]
  (let [cli (client c)
        response (.rotateSecret cli (RotateSecretRequest/from-edn request))]
    (SecretVersion/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade      gcp.secretmanager/set-iam-policy
   :cmd         :gcp.secretmanager.core/SetIamPolicy
   :group       :iam
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "setIamPolicy"}
   :arities     SetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/SetIamPolicy))
                      (cond-> {:op      :gcp.secretmanager.core/SetIamPolicy
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli (iam/SetIamPolicyRequest-from-edn request))]
    (iam/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade      gcp.secretmanager/test-iam-permissions
   :cmd         :gcp.secretmanager.core/TestIamPermissions
   :group       :iam
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "testIamPermissions"}
   :arities     TestIamPermissions-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/TestIamPermissions))
                      (cond-> {:op      :gcp.secretmanager.core/TestIamPermissions
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli (iam/TestIamPermissionsRequest-from-edn request))]
    (iam/TestIamPermissionsResponse-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateSecret

(def ^:private UpdateSecret-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.secretmanager.core/UpdateSecret]]]
      [:request [:catn [:request :gcp.secretmanager.v1/UpdateSecretRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.secretmanager.core/client] [:request :gcp.secretmanager.v1/UpdateSecretRequest]]]]})

(dwim/defdwim ->UpdateSecret
  {:facade      gcp.secretmanager/update-secret
   :cmd         :gcp.secretmanager.core/UpdateSecret
   :group       :secrets
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.secretmanager.v1/Secret}
   :java/method {:class "com.google.cloud.secretmanager.v1.SecretManagerServiceClient" :method "updateSecret"}
   :arities     UpdateSecret-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.secretmanager.core/UpdateSecret))
                      (cond-> {:op      :gcp.secretmanager.core/UpdateSecret
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.secretmanager.core/UpdateSecret [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateSecret cli (UpdateSecretRequest/from-edn request))]
    (Secret/to-edn response)))
