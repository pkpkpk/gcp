(ns gcp.run.worker-pools.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.iam.v1 :as v1]
   [gcp.global :as g]
   [gcp.run.WorkerPoolsSettings :as WorkerPoolsSettings]
   [gcp.run.v2.CreateWorkerPoolRequest :as CreateWorkerPoolRequest]
   [gcp.run.v2.DeleteWorkerPoolRequest :as DeleteWorkerPoolRequest]
   [gcp.run.v2.GetWorkerPoolRequest :as GetWorkerPoolRequest]
   [gcp.run.v2.ListWorkerPoolsRequest :as ListWorkerPoolsRequest]
   [gcp.run.v2.UpdateWorkerPoolRequest :as UpdateWorkerPoolRequest]
   [gcp.run.v2.WorkerPool :as WorkerPool])
  (:import
   (com.google.cloud.run.v2 WorkerPoolsClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a WorkerPoolsClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? WorkerPoolsClient arg)
         arg
         (or (get @*clients arg)
             (let [c (WorkerPoolsClient/create (WorkerPoolsSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.worker-pools.core/client
   [:or
    {:gcp/key       :gcp.run.worker-pools.core/client
     :doc           "A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client."
     :error/message "a WorkerPoolsClient, WorkerPoolsSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.WorkerPoolsClient)
    :gcp.run/WorkerPoolsSettings]

   :gcp.run.worker-pools.core/CreateWorkerPoolAsync
   [:map {:closed true :doc "cmd definition for WorkerPoolsClient.createWorkerPoolAsync"}
    [:op {:optional true} [:= :gcp.run.worker-pools.core/CreateWorkerPoolAsync]]
    [:client {:optional true} [:ref :gcp.run.worker-pools.core/client]]
    [:request :gcp.run.v2/CreateWorkerPoolRequest]]

   :gcp.run.worker-pools.core/DeleteWorkerPoolAsync
   [:map {:closed true :doc "cmd definition for WorkerPoolsClient.deleteWorkerPoolAsync"}
    [:op {:optional true} [:= :gcp.run.worker-pools.core/DeleteWorkerPoolAsync]]
    [:client {:optional true} [:ref :gcp.run.worker-pools.core/client]]
    [:request :gcp.run.v2/DeleteWorkerPoolRequest]]

   :gcp.run.worker-pools.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for WorkerPoolsClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.run.worker-pools.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.run.worker-pools.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.run.worker-pools.core/GetWorkerPool
   [:map {:closed true :doc "cmd definition for WorkerPoolsClient.getWorkerPool"}
    [:op {:optional true} [:= :gcp.run.worker-pools.core/GetWorkerPool]]
    [:client {:optional true} [:ref :gcp.run.worker-pools.core/client]]
    [:request :gcp.run.v2/GetWorkerPoolRequest]]

   :gcp.run.worker-pools.core/ListWorkerPools
   [:map {:closed true :doc "cmd definition for WorkerPoolsClient.listWorkerPools"}
    [:op {:optional true} [:= :gcp.run.worker-pools.core/ListWorkerPools]]
    [:client {:optional true} [:ref :gcp.run.worker-pools.core/client]]
    [:request :gcp.run.v2/ListWorkerPoolsRequest]]

   :gcp.run.worker-pools.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for WorkerPoolsClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.run.worker-pools.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.run.worker-pools.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.run.worker-pools.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for WorkerPoolsClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.run.worker-pools.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.run.worker-pools.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.run.worker-pools.core/UpdateWorkerPoolAsync
   [:map {:closed true :doc "cmd definition for WorkerPoolsClient.updateWorkerPoolAsync"}
    [:op {:optional true} [:= :gcp.run.worker-pools.core/UpdateWorkerPoolAsync]]
    [:client {:optional true} [:ref :gcp.run.worker-pools.core/client]]
    [:request :gcp.run.v2/UpdateWorkerPoolRequest]]})

(g/include-registry! "gcp.run.worker-pools.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreateWorkerPoolAsync

(def ^:private CreateWorkerPoolAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.worker-pools.core/CreateWorkerPoolAsync]]]
      [:request [:catn [:request :gcp.run.v2/CreateWorkerPoolRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.worker-pools.core/client] [:request :gcp.run.v2/CreateWorkerPoolRequest]]]]})

(dwim/defdwim ->CreateWorkerPoolAsync
  {:facade      gcp.run.worker-pools/create-worker-pool-async
   :cmd         :gcp.run.worker-pools.core/CreateWorkerPoolAsync
   :group       :worker-pools
   :semantics   #{:async :create}
   :returns     {:schema :gcp.run.v2/WorkerPool :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/WorkerPool)"}
   :java/method {:class "com.google.cloud.run.v2.WorkerPoolsClient" :method "createWorkerPoolAsync"}
   :arities     CreateWorkerPoolAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.worker-pools.core/CreateWorkerPoolAsync))
                      (cond-> {:op      :gcp.run.worker-pools.core/CreateWorkerPoolAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.worker-pools.core/CreateWorkerPoolAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.createWorkerPoolAsync cli (CreateWorkerPoolRequest/from-edn request))
      WorkerPool/to-edn
      WorkerPool/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteWorkerPoolAsync

(def ^:private DeleteWorkerPoolAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.worker-pools.core/DeleteWorkerPoolAsync]]]
      [:request [:catn [:request :gcp.run.v2/DeleteWorkerPoolRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.worker-pools.core/client] [:request :gcp.run.v2/DeleteWorkerPoolRequest]]]
      [:client-name [:catn [:client :gcp.run.worker-pools.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteWorkerPoolAsync
  {:facade      gcp.run.worker-pools/delete-worker-pool-async
   :cmd         :gcp.run.worker-pools.core/DeleteWorkerPoolAsync
   :group       :worker-pools
   :semantics   #{:async :destructive}
   :returns     {:schema :gcp.run.v2/WorkerPool :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/WorkerPool)"}
   :java/method {:class "com.google.cloud.run.v2.WorkerPoolsClient" :method "deleteWorkerPoolAsync"}
   :arities     DeleteWorkerPoolAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.worker-pools.core/DeleteWorkerPoolAsync))
                      (cond-> {:op      :gcp.run.worker-pools.core/DeleteWorkerPoolAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.worker-pools.core/DeleteWorkerPoolAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteWorkerPoolAsync cli (DeleteWorkerPoolRequest/from-edn request))
      WorkerPool/to-edn
      WorkerPool/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.worker-pools.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:resource [:catn [:resource :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.worker-pools.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-resource [:catn [:client :gcp.run.worker-pools.core/client] [:resource :string]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade      gcp.run.worker-pools/get-iam-policy
   :cmd         :gcp.run.worker-pools.core/GetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.run.v2.WorkerPoolsClient" :method "getIamPolicy"}
   :arities     GetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request resource]}]
                  (or (some-> cmd (assoc :op :gcp.run.worker-pools.core/GetIamPolicy))
                      (cond-> {:op      :gcp.run.worker-pools.core/GetIamPolicy
                               :request (or request {:resource resource})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.worker-pools.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli (v1/GetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetWorkerPool

(def ^:private GetWorkerPool-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.worker-pools.core/GetWorkerPool]]]
      [:request [:catn [:request :gcp.run.v2/GetWorkerPoolRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.worker-pools.core/client] [:request :gcp.run.v2/GetWorkerPoolRequest]]]
      [:client-name [:catn [:client :gcp.run.worker-pools.core/client] [:name :string]]]]})

(dwim/defdwim ->GetWorkerPool
  {:facade      gcp.run.worker-pools/get-worker-pool
   :cmd         :gcp.run.worker-pools.core/GetWorkerPool
   :group       :worker-pools
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.run.v2/WorkerPool}
   :java/method {:class "com.google.cloud.run.v2.WorkerPoolsClient" :method "getWorkerPool"}
   :arities     GetWorkerPool-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.worker-pools.core/GetWorkerPool))
                      (cond-> {:op      :gcp.run.worker-pools.core/GetWorkerPool
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.worker-pools.core/GetWorkerPool [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getWorkerPool cli (GetWorkerPoolRequest/from-edn request))]
    (WorkerPool/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListWorkerPools

(def ^:private ListWorkerPools-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.worker-pools.core/ListWorkerPools]]]
      [:request [:catn [:request :gcp.run.v2/ListWorkerPoolsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.worker-pools.core/client] [:request :gcp.run.v2/ListWorkerPoolsRequest]]]
      [:client-parent [:catn [:client :gcp.run.worker-pools.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListWorkerPools
  {:facade      gcp.run.worker-pools/list-worker-pools
   :cmd         :gcp.run.worker-pools.core/ListWorkerPools
   :group       :worker-pools
   :semantics   #{:lazy :read-only}
   :returns     {:lazy-seq :gcp.run.v2/WorkerPool}
   :java/method {:class "com.google.cloud.run.v2.WorkerPoolsClient" :method "listWorkerPools"}
   :arities     ListWorkerPools-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.run.worker-pools.core/ListWorkerPools))
                      (cond-> {:op      :gcp.run.worker-pools.core/ListWorkerPools
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.worker-pools.core/ListWorkerPools [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listWorkerPools cli (ListWorkerPoolsRequest/from-edn request))]
    (map WorkerPool/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.worker-pools.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.worker-pools.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade      gcp.run.worker-pools/set-iam-policy
   :cmd         :gcp.run.worker-pools.core/SetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :update :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.run.v2.WorkerPoolsClient" :method "setIamPolicy"}
   :arities     SetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.worker-pools.core/SetIamPolicy))
                      (cond-> {:op      :gcp.run.worker-pools.core/SetIamPolicy
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.worker-pools.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli (v1/SetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.worker-pools.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.worker-pools.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade      gcp.run.worker-pools/test-iam-permissions
   :cmd         :gcp.run.worker-pools.core/TestIamPermissions
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
   :java/method {:class "com.google.cloud.run.v2.WorkerPoolsClient" :method "testIamPermissions"}
   :arities     TestIamPermissions-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.worker-pools.core/TestIamPermissions))
                      (cond-> {:op      :gcp.run.worker-pools.core/TestIamPermissions
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.worker-pools.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli (v1/TestIamPermissionsRequest-from-edn request))]
    (v1/TestIamPermissionsResponse-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateWorkerPoolAsync

(def ^:private UpdateWorkerPoolAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.worker-pools.core/UpdateWorkerPoolAsync]]]
      [:request [:catn [:request :gcp.run.v2/UpdateWorkerPoolRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.worker-pools.core/client] [:request :gcp.run.v2/UpdateWorkerPoolRequest]]]]})

(dwim/defdwim ->UpdateWorkerPoolAsync
  {:facade      gcp.run.worker-pools/update-worker-pool-async
   :cmd         :gcp.run.worker-pools.core/UpdateWorkerPoolAsync
   :group       :worker-pools
   :semantics   #{:async :update}
   :returns     {:schema :gcp.run.v2/WorkerPool :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/WorkerPool)"}
   :java/method {:class "com.google.cloud.run.v2.WorkerPoolsClient" :method "updateWorkerPoolAsync"}
   :arities     UpdateWorkerPoolAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.worker-pools.core/UpdateWorkerPoolAsync))
                      (cond-> {:op      :gcp.run.worker-pools.core/UpdateWorkerPoolAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.worker-pools.core/UpdateWorkerPoolAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.updateWorkerPoolAsync cli (UpdateWorkerPoolRequest/from-edn request))
      WorkerPool/to-edn
      WorkerPool/to-edn)))
