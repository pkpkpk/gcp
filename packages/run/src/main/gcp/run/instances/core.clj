(ns gcp.run.instances.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.iam.v1 :as v1]
   [gcp.global :as g]
   [gcp.run.InstancesSettings :as InstancesSettings]
   [gcp.run.v2.CreateInstanceRequest :as CreateInstanceRequest]
   [gcp.run.v2.DeleteInstanceRequest :as DeleteInstanceRequest]
   [gcp.run.v2.GetInstanceRequest :as GetInstanceRequest]
   [gcp.run.v2.Instance :as Instance]
   [gcp.run.v2.ListInstancesRequest :as ListInstancesRequest]
   [gcp.run.v2.StartInstanceRequest :as StartInstanceRequest]
   [gcp.run.v2.StopInstanceRequest :as StopInstanceRequest]
   [gcp.run.v2.UpdateInstanceRequest :as UpdateInstanceRequest])
  (:import
   (com.google.cloud.run.v2 InstancesClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a InstancesClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? InstancesClient arg)
         arg
         (or (get @*clients arg)
             (let [c (InstancesClient/create (InstancesSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.instances.core/client
   [:or
    {:gcp/key       :gcp.run.instances.core/client
     :doc           "A InstancesClient instance, InstancesSettings map/instance, or nil for the default client."
     :error/message "a InstancesClient, InstancesSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.InstancesClient)
    :gcp.run/InstancesSettings]

   :gcp.run.instances.core/CreateInstanceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.createInstanceAsync"}
    [:op {:optional true} [:= :gcp.run.instances.core/CreateInstanceAsync]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.run.v2/CreateInstanceRequest]]

   :gcp.run.instances.core/DeleteInstanceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.deleteInstanceAsync"}
    [:op {:optional true} [:= :gcp.run.instances.core/DeleteInstanceAsync]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.run.v2/DeleteInstanceRequest]]

   :gcp.run.instances.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for InstancesClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.run.instances.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.run.instances.core/GetInstance
   [:map {:closed true :doc "cmd definition for InstancesClient.getInstance"}
    [:op {:optional true} [:= :gcp.run.instances.core/GetInstance]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.run.v2/GetInstanceRequest]]

   :gcp.run.instances.core/ListInstances
   [:map {:closed true :doc "cmd definition for InstancesClient.listInstances"}
    [:op {:optional true} [:= :gcp.run.instances.core/ListInstances]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.run.v2/ListInstancesRequest]]

   :gcp.run.instances.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for InstancesClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.run.instances.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.run.instances.core/StartInstanceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.startInstanceAsync"}
    [:op {:optional true} [:= :gcp.run.instances.core/StartInstanceAsync]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.run.v2/StartInstanceRequest]]

   :gcp.run.instances.core/StopInstanceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.stopInstanceAsync"}
    [:op {:optional true} [:= :gcp.run.instances.core/StopInstanceAsync]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.run.v2/StopInstanceRequest]]

   :gcp.run.instances.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for InstancesClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.run.instances.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.run.instances.core/UpdateInstanceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.updateInstanceAsync"}
    [:op {:optional true} [:= :gcp.run.instances.core/UpdateInstanceAsync]]
    [:client {:optional true} [:ref :gcp.run.instances.core/client]]
    [:request :gcp.run.v2/UpdateInstanceRequest]]})

(g/include-registry! "gcp.run.instances.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreateInstanceAsync

(def ^:private CreateInstanceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/CreateInstanceAsync]]]
      [:request [:catn [:request :gcp.run.v2/CreateInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.run.v2/CreateInstanceRequest]]]]})

(dwim/defdwim ->CreateInstanceAsync
  {:facade      gcp.run.instances/create-instance-async
   :cmd         :gcp.run.instances.core/CreateInstanceAsync
   :group       :instances
   :semantics   #{:async :create}
   :returns     {:schema :gcp.run.v2/Instance :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Instance)"}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "createInstanceAsync"}
   :arities     CreateInstanceAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/CreateInstanceAsync))
                      (cond-> {:op      :gcp.run.instances.core/CreateInstanceAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/CreateInstanceAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.createInstanceAsync cli (CreateInstanceRequest/from-edn request))
      Instance/to-edn
      Instance/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteInstanceAsync

(def ^:private DeleteInstanceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/DeleteInstanceAsync]]]
      [:request [:catn [:request :gcp.run.v2/DeleteInstanceRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.run.v2/DeleteInstanceRequest]]]
      [:client-name [:catn [:client :gcp.run.instances.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteInstanceAsync
  {:facade      gcp.run.instances/delete-instance-async
   :cmd         :gcp.run.instances.core/DeleteInstanceAsync
   :group       :instances
   :semantics   #{:async :destructive}
   :returns     {:schema :gcp.run.v2/Instance :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Instance)"}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "deleteInstanceAsync"}
   :arities     DeleteInstanceAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/DeleteInstanceAsync))
                      (cond-> {:op      :gcp.run.instances.core/DeleteInstanceAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/DeleteInstanceAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteInstanceAsync cli (DeleteInstanceRequest/from-edn request))
      Instance/to-edn
      Instance/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:resource [:catn [:resource :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-resource [:catn [:client :gcp.run.instances.core/client] [:resource :string]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade      gcp.run.instances/get-iam-policy
   :cmd         :gcp.run.instances.core/GetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "getIamPolicy"}
   :arities     GetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request resource]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/GetIamPolicy))
                      (cond-> {:op      :gcp.run.instances.core/GetIamPolicy
                               :request (or request {:resource resource})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli (v1/GetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetInstance

(def ^:private GetInstance-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/GetInstance]]]
      [:request [:catn [:request :gcp.run.v2/GetInstanceRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.run.v2/GetInstanceRequest]]]
      [:client-name [:catn [:client :gcp.run.instances.core/client] [:name :string]]]]})

(dwim/defdwim ->GetInstance
  {:facade      gcp.run.instances/get-instance
   :cmd         :gcp.run.instances.core/GetInstance
   :group       :instances
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.run.v2/Instance}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "getInstance"}
   :arities     GetInstance-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/GetInstance))
                      (cond-> {:op      :gcp.run.instances.core/GetInstance
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/GetInstance [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getInstance cli (GetInstanceRequest/from-edn request))]
    (Instance/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListInstances

(def ^:private ListInstances-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/ListInstances]]]
      [:request [:catn [:request :gcp.run.v2/ListInstancesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.run.v2/ListInstancesRequest]]]
      [:client-parent [:catn [:client :gcp.run.instances.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListInstances
  {:facade      gcp.run.instances/list-instances
   :cmd         :gcp.run.instances.core/ListInstances
   :group       :instances
   :semantics   #{:lazy :read-only}
   :returns     {:lazy-seq :gcp.run.v2/Instance}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "listInstances"}
   :arities     ListInstances-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/ListInstances))
                      (cond-> {:op      :gcp.run.instances.core/ListInstances
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/ListInstances [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listInstances cli (ListInstancesRequest/from-edn request))]
    (map Instance/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade      gcp.run.instances/set-iam-policy
   :cmd         :gcp.run.instances.core/SetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :update :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "setIamPolicy"}
   :arities     SetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/SetIamPolicy))
                      (cond-> {:op      :gcp.run.instances.core/SetIamPolicy
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli (v1/SetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! StartInstanceAsync

(def ^:private StartInstanceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/StartInstanceAsync]]]
      [:request [:catn [:request :gcp.run.v2/StartInstanceRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.run.v2/StartInstanceRequest]]]
      [:client-name [:catn [:client :gcp.run.instances.core/client] [:name :string]]]]})

(dwim/defdwim ->StartInstanceAsync
  {:facade      gcp.run.instances/start-instance-async
   :cmd         :gcp.run.instances.core/StartInstanceAsync
   :group       :instances
   :semantics   #{:async :update}
   :returns     {:schema :gcp.run.v2/Instance :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Instance)"}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "startInstanceAsync"}
   :arities     StartInstanceAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/StartInstanceAsync))
                      (cond-> {:op      :gcp.run.instances.core/StartInstanceAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/StartInstanceAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.startInstanceAsync cli (StartInstanceRequest/from-edn request))
      Instance/to-edn
      Instance/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! StopInstanceAsync

(def ^:private StopInstanceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/StopInstanceAsync]]]
      [:request [:catn [:request :gcp.run.v2/StopInstanceRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.run.v2/StopInstanceRequest]]]
      [:client-name [:catn [:client :gcp.run.instances.core/client] [:name :string]]]]})

(dwim/defdwim ->StopInstanceAsync
  {:facade      gcp.run.instances/stop-instance-async
   :cmd         :gcp.run.instances.core/StopInstanceAsync
   :group       :instances
   :semantics   #{:async :update}
   :returns     {:schema :gcp.run.v2/Instance :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Instance)"}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "stopInstanceAsync"}
   :arities     StopInstanceAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/StopInstanceAsync))
                      (cond-> {:op      :gcp.run.instances.core/StopInstanceAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/StopInstanceAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.stopInstanceAsync cli (StopInstanceRequest/from-edn request))
      Instance/to-edn
      Instance/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade      gcp.run.instances/test-iam-permissions
   :cmd         :gcp.run.instances.core/TestIamPermissions
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "testIamPermissions"}
   :arities     TestIamPermissions-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/TestIamPermissions))
                      (cond-> {:op      :gcp.run.instances.core/TestIamPermissions
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli (v1/TestIamPermissionsRequest-from-edn request))]
    (v1/TestIamPermissionsResponse-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateInstanceAsync

(def ^:private UpdateInstanceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.instances.core/UpdateInstanceAsync]]]
      [:request [:catn [:request :gcp.run.v2/UpdateInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.instances.core/client] [:request :gcp.run.v2/UpdateInstanceRequest]]]]})

(dwim/defdwim ->UpdateInstanceAsync
  {:facade      gcp.run.instances/update-instance-async
   :cmd         :gcp.run.instances.core/UpdateInstanceAsync
   :group       :instances
   :semantics   #{:async :update}
   :returns     {:schema :gcp.run.v2/Instance :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Instance)"}
   :java/method {:class "com.google.cloud.run.v2.InstancesClient" :method "updateInstanceAsync"}
   :arities     UpdateInstanceAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.instances.core/UpdateInstanceAsync))
                      (cond-> {:op      :gcp.run.instances.core/UpdateInstanceAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.instances.core/UpdateInstanceAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.updateInstanceAsync cli (UpdateInstanceRequest/from-edn request))
      Instance/to-edn
      Instance/to-edn)))
