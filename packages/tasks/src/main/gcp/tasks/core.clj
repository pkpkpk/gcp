(ns gcp.tasks.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.cloud.location :as location]
   [gcp.foreign.com.google.iam.v1 :as iam]
   [gcp.global :as g]
   [gcp.tasks.CloudTasksSettings :as CloudTasksSettings]
   [gcp.tasks.v2.BatchCreateTasksMetadata :as BatchCreateTasksMetadata]
   [gcp.tasks.v2.BatchCreateTasksRequest :as BatchCreateTasksRequest]
   [gcp.tasks.v2.BatchCreateTasksResponse :as BatchCreateTasksResponse]
   [gcp.tasks.v2.BatchDeleteTasksMetadata :as BatchDeleteTasksMetadata]
   [gcp.tasks.v2.BatchDeleteTasksRequest :as BatchDeleteTasksRequest]
   [gcp.tasks.v2.CmekConfig :as CmekConfig]
   [gcp.tasks.v2.CreateQueueRequest :as CreateQueueRequest]
   [gcp.tasks.v2.CreateTaskRequest :as CreateTaskRequest]
   [gcp.tasks.v2.DeleteQueueRequest :as DeleteQueueRequest]
   [gcp.tasks.v2.DeleteTaskRequest :as DeleteTaskRequest]
   [gcp.tasks.v2.GetCmekConfigRequest :as GetCmekConfigRequest]
   [gcp.tasks.v2.GetQueueRequest :as GetQueueRequest]
   [gcp.tasks.v2.GetTaskRequest :as GetTaskRequest]
   [gcp.tasks.v2.ListQueuesRequest :as ListQueuesRequest]
   [gcp.tasks.v2.ListTasksRequest :as ListTasksRequest]
   [gcp.tasks.v2.PauseQueueRequest :as PauseQueueRequest]
   [gcp.tasks.v2.PurgeQueueRequest :as PurgeQueueRequest]
   [gcp.tasks.v2.Queue :as Queue]
   [gcp.tasks.v2.ResumeQueueRequest :as ResumeQueueRequest]
   [gcp.tasks.v2.RunTaskRequest :as RunTaskRequest]
   [gcp.tasks.v2.Task :as Task]
   [gcp.tasks.v2.UpdateCmekConfigRequest :as UpdateCmekConfigRequest]
   [gcp.tasks.v2.UpdateQueueRequest :as UpdateQueueRequest])
  (:import
   (com.google.cloud.tasks.v2 CloudTasksClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a CloudTasksClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? CloudTasksClient arg)
         arg
         (or (get @*clients arg)
             (let [c (CloudTasksClient/create (CloudTasksSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.tasks.core/client
   [:or
    {:gcp/key       :gcp.tasks.core/client
     :doc           "A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client."
     :error/message "a CloudTasksClient, CloudTasksSettings, or nil for default"}
    (g/instance-schema com.google.cloud.tasks.v2.CloudTasksClient)
    :gcp.tasks/CloudTasksSettings]

   :gcp.tasks.core/BatchCreateTasksAsync
   [:map {:closed true :doc "cmd definition for CloudTasksClient.batchCreateTasksAsync"}
    [:op {:optional true} [:= :gcp.tasks.core/BatchCreateTasksAsync]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/BatchCreateTasksRequest]]

   :gcp.tasks.core/BatchDeleteTasksAsync
   [:map {:closed true :doc "cmd definition for CloudTasksClient.batchDeleteTasksAsync"}
    [:op {:optional true} [:= :gcp.tasks.core/BatchDeleteTasksAsync]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/BatchDeleteTasksRequest]]

   :gcp.tasks.core/CreateQueue
   [:map {:closed true :doc "cmd definition for CloudTasksClient.createQueue"}
    [:op {:optional true} [:= :gcp.tasks.core/CreateQueue]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/CreateQueueRequest]]

   :gcp.tasks.core/CreateTask
   [:map {:closed true :doc "cmd definition for CloudTasksClient.createTask"}
    [:op {:optional true} [:= :gcp.tasks.core/CreateTask]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/CreateTaskRequest]]

   :gcp.tasks.core/DeleteQueue
   [:map {:closed true :doc "cmd definition for CloudTasksClient.deleteQueue"}
    [:op {:optional true} [:= :gcp.tasks.core/DeleteQueue]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/DeleteQueueRequest]]

   :gcp.tasks.core/DeleteTask
   [:map {:closed true :doc "cmd definition for CloudTasksClient.deleteTask"}
    [:op {:optional true} [:= :gcp.tasks.core/DeleteTask]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/DeleteTaskRequest]]

   :gcp.tasks.core/GetCmekConfig
   [:map {:closed true :doc "cmd definition for CloudTasksClient.getCmekConfig"}
    [:op {:optional true} [:= :gcp.tasks.core/GetCmekConfig]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/GetCmekConfigRequest]]

   :gcp.tasks.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for CloudTasksClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.tasks.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.tasks.core/GetLocation
   [:map {:closed true :doc "cmd definition for CloudTasksClient.getLocation"}
    [:op {:optional true} [:= :gcp.tasks.core/GetLocation]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]

   :gcp.tasks.core/GetQueue
   [:map {:closed true :doc "cmd definition for CloudTasksClient.getQueue"}
    [:op {:optional true} [:= :gcp.tasks.core/GetQueue]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/GetQueueRequest]]

   :gcp.tasks.core/GetTask
   [:map {:closed true :doc "cmd definition for CloudTasksClient.getTask"}
    [:op {:optional true} [:= :gcp.tasks.core/GetTask]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/GetTaskRequest]]

   :gcp.tasks.core/ListLocations
   [:map {:closed true :doc "cmd definition for CloudTasksClient.listLocations"}
    [:op {:optional true} [:= :gcp.tasks.core/ListLocations]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]

   :gcp.tasks.core/ListQueues
   [:map {:closed true :doc "cmd definition for CloudTasksClient.listQueues"}
    [:op {:optional true} [:= :gcp.tasks.core/ListQueues]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/ListQueuesRequest]]

   :gcp.tasks.core/ListTasks
   [:map {:closed true :doc "cmd definition for CloudTasksClient.listTasks"}
    [:op {:optional true} [:= :gcp.tasks.core/ListTasks]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/ListTasksRequest]]

   :gcp.tasks.core/PauseQueue
   [:map {:closed true :doc "cmd definition for CloudTasksClient.pauseQueue"}
    [:op {:optional true} [:= :gcp.tasks.core/PauseQueue]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/PauseQueueRequest]]

   :gcp.tasks.core/PurgeQueue
   [:map {:closed true :doc "cmd definition for CloudTasksClient.purgeQueue"}
    [:op {:optional true} [:= :gcp.tasks.core/PurgeQueue]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/PurgeQueueRequest]]

   :gcp.tasks.core/ResumeQueue
   [:map {:closed true :doc "cmd definition for CloudTasksClient.resumeQueue"}
    [:op {:optional true} [:= :gcp.tasks.core/ResumeQueue]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/ResumeQueueRequest]]

   :gcp.tasks.core/RunTask
   [:map {:closed true :doc "cmd definition for CloudTasksClient.runTask"}
    [:op {:optional true} [:= :gcp.tasks.core/RunTask]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/RunTaskRequest]]

   :gcp.tasks.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for CloudTasksClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.tasks.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.tasks.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for CloudTasksClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.tasks.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.tasks.core/UpdateCmekConfig
   [:map {:closed true :doc "cmd definition for CloudTasksClient.updateCmekConfig"}
    [:op {:optional true} [:= :gcp.tasks.core/UpdateCmekConfig]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/UpdateCmekConfigRequest]]

   :gcp.tasks.core/UpdateQueue
   [:map {:closed true :doc "cmd definition for CloudTasksClient.updateQueue"}
    [:op {:optional true} [:= :gcp.tasks.core/UpdateQueue]]
    [:client {:optional true} [:ref :gcp.tasks.core/client]]
    [:request :gcp.tasks.v2/UpdateQueueRequest]]})

(g/include-registry! "gcp.tasks.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! BatchCreateTasksAsync

(def ^:private BatchCreateTasksAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/BatchCreateTasksAsync]]]
      [:request [:catn [:request :gcp.tasks.v2/BatchCreateTasksRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/BatchCreateTasksRequest]]]]})

(dwim/defdwim ->BatchCreateTasksAsync
  {:facade      gcp.tasks/batch-create-tasks-async
   :cmd         :gcp.tasks.core/BatchCreateTasksAsync
   :group       :tasks
   :semantics   #{:async :create}
   :returns     {:future :operation-future :schema :gcp.tasks.v2/BatchCreateTasksResponse :metadata :gcp.tasks.v2/BatchCreateTasksMetadata}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "batchCreateTasksAsync"}
   :arities     BatchCreateTasksAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/BatchCreateTasksAsync))
                      (cond-> {:op      :gcp.tasks.core/BatchCreateTasksAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/BatchCreateTasksAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.batchCreateTasksAsync cli (BatchCreateTasksRequest/from-edn request))
      BatchCreateTasksResponse/to-edn
      BatchCreateTasksMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! BatchDeleteTasksAsync

(def ^:private BatchDeleteTasksAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/BatchDeleteTasksAsync]]]
      [:request [:catn [:request :gcp.tasks.v2/BatchDeleteTasksRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/BatchDeleteTasksRequest]]]]})

(dwim/defdwim ->BatchDeleteTasksAsync
  {:facade      gcp.tasks/batch-delete-tasks-async
   :cmd         :gcp.tasks.core/BatchDeleteTasksAsync
   :group       :tasks
   :semantics   #{:async :destructive}
   :returns     {:future :operation-future :schema :nil :metadata :gcp.tasks.v2/BatchDeleteTasksMetadata}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "batchDeleteTasksAsync"}
   :arities     BatchDeleteTasksAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/BatchDeleteTasksAsync))
                      (cond-> {:op      :gcp.tasks.core/BatchDeleteTasksAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/BatchDeleteTasksAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.batchDeleteTasksAsync cli (BatchDeleteTasksRequest/from-edn request))
      (constantly nil)
      BatchDeleteTasksMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateQueue

(def ^:private CreateQueue-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/CreateQueue]]]
      [:request [:catn [:request :gcp.tasks.v2/CreateQueueRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/CreateQueueRequest]]]]})

(dwim/defdwim ->CreateQueue
  {:facade      gcp.tasks/create-queue
   :cmd         :gcp.tasks.core/CreateQueue
   :group       :queues
   :semantics   #{:sync :blocking :create}
   :returns     {:schema :gcp.tasks.v2/Queue}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "createQueue"}
   :arities     CreateQueue-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/CreateQueue))
                      (cond-> {:op      :gcp.tasks.core/CreateQueue
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/CreateQueue [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createQueue cli (CreateQueueRequest/from-edn request))]
    (Queue/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateTask

(def ^:private CreateTask-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/CreateTask]]]
      [:request [:catn [:request :gcp.tasks.v2/CreateTaskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/CreateTaskRequest]]]]})

(dwim/defdwim ->CreateTask
  {:facade      gcp.tasks/create-task
   :cmd         :gcp.tasks.core/CreateTask
   :group       :tasks
   :semantics   #{:sync :blocking :create}
   :returns     {:schema :gcp.tasks.v2/Task}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "createTask"}
   :arities     CreateTask-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/CreateTask))
                      (cond-> {:op      :gcp.tasks.core/CreateTask
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/CreateTask [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createTask cli (CreateTaskRequest/from-edn request))]
    (Task/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteQueue

(def ^:private DeleteQueue-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/DeleteQueue]]]
      [:request [:catn [:request :gcp.tasks.v2/DeleteQueueRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/DeleteQueueRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteQueue
  {:facade      gcp.tasks/delete-queue
   :cmd         :gcp.tasks.core/DeleteQueue
   :group       :queues
   :semantics   #{:sync :blocking :destructive}
   :returns     {:schema :nil}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "deleteQueue"}
   :arities     DeleteQueue-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/DeleteQueue))
                      (cond-> {:op      :gcp.tasks.core/DeleteQueue
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/DeleteQueue [{c :client :keys [request]}]
  (let [cli (client c)]
    (.deleteQueue cli (DeleteQueueRequest/from-edn request))
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteTask

(def ^:private DeleteTask-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/DeleteTask]]]
      [:request [:catn [:request :gcp.tasks.v2/DeleteTaskRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/DeleteTaskRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteTask
  {:facade      gcp.tasks/delete-task
   :cmd         :gcp.tasks.core/DeleteTask
   :group       :tasks
   :semantics   #{:sync :blocking :destructive}
   :returns     {:schema :nil}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "deleteTask"}
   :arities     DeleteTask-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/DeleteTask))
                      (cond-> {:op      :gcp.tasks.core/DeleteTask
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/DeleteTask [{c :client :keys [request]}]
  (let [cli (client c)]
    (.deleteTask cli (DeleteTaskRequest/from-edn request))
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! GetCmekConfig

(def ^:private GetCmekConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/GetCmekConfig]]]
      [:request [:catn [:request :gcp.tasks.v2/GetCmekConfigRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/GetCmekConfigRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->GetCmekConfig
  {:facade      gcp.tasks/get-cmek-config
   :cmd         :gcp.tasks.core/GetCmekConfig
   :group       :cmek
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.tasks.v2/CmekConfig}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "getCmekConfig"}
   :arities     GetCmekConfig-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/GetCmekConfig))
                      (cond-> {:op      :gcp.tasks.core/GetCmekConfig
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/GetCmekConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getCmekConfig cli (GetCmekConfigRequest/from-edn request))]
    (CmekConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:resource [:catn [:resource :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-resource [:catn [:client :gcp.tasks.core/client] [:resource :string]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade      gcp.tasks/get-iam-policy
   :cmd         :gcp.tasks.core/GetIamPolicy
   :group       :iam
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "getIamPolicy"}
   :arities     GetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request resource]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/GetIamPolicy))
                      (cond-> {:op      :gcp.tasks.core/GetIamPolicy
                               :request (or request {:resource resource})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli (iam/GetIamPolicyRequest-from-edn request))]
    (iam/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetLocation

(def ^:private GetLocation-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/GetLocation]]]
      [:request [:catn [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->GetLocation
  {:facade      gcp.tasks/get-location
   :cmd         :gcp.tasks.core/GetLocation
   :group       :locations
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.foreign.com.google.cloud.location/Location}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "getLocation"}
   :arities     GetLocation-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/GetLocation))
                      (cond-> {:op      :gcp.tasks.core/GetLocation
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/GetLocation [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getLocation cli (location/GetLocationRequest-from-edn request))]
    (location/Location-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetQueue

(def ^:private GetQueue-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/GetQueue]]]
      [:request [:catn [:request :gcp.tasks.v2/GetQueueRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/GetQueueRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->GetQueue
  {:facade      gcp.tasks/get-queue
   :cmd         :gcp.tasks.core/GetQueue
   :group       :queues
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.tasks.v2/Queue}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "getQueue"}
   :arities     GetQueue-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/GetQueue))
                      (cond-> {:op      :gcp.tasks.core/GetQueue
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/GetQueue [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getQueue cli (GetQueueRequest/from-edn request))]
    (Queue/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetTask

(def ^:private GetTask-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/GetTask]]]
      [:request [:catn [:request :gcp.tasks.v2/GetTaskRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/GetTaskRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->GetTask
  {:facade      gcp.tasks/get-task
   :cmd         :gcp.tasks.core/GetTask
   :group       :tasks
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.tasks.v2/Task}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "getTask"}
   :arities     GetTask-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/GetTask))
                      (cond-> {:op      :gcp.tasks.core/GetTask
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/GetTask [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getTask cli (GetTaskRequest/from-edn request))]
    (Task/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListLocations

(def ^:private ListLocations-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/ListLocations]]]
      [:request [:catn [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]]]})

(dwim/defdwim ->ListLocations
  {:facade      gcp.tasks/list-locations
   :cmd         :gcp.tasks.core/ListLocations
   :group       :locations
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.foreign.com.google.cloud.location/Location}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "listLocations"}
   :arities     ListLocations-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/ListLocations))
                      (cond-> {:op      :gcp.tasks.core/ListLocations
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/ListLocations [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listLocations cli (location/ListLocationsRequest-from-edn request))]
    (map location/Location-to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListQueues

(def ^:private ListQueues-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/ListQueues]]]
      [:request [:catn [:request :gcp.tasks.v2/ListQueuesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/ListQueuesRequest]]]
      [:client-parent [:catn [:client :gcp.tasks.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListQueues
  {:facade      gcp.tasks/list-queues
   :cmd         :gcp.tasks.core/ListQueues
   :group       :queues
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.tasks.v2/Queue}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "listQueues"}
   :arities     ListQueues-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/ListQueues))
                      (cond-> {:op      :gcp.tasks.core/ListQueues
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/ListQueues [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listQueues cli (ListQueuesRequest/from-edn request))]
    (map Queue/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListTasks

(def ^:private ListTasks-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/ListTasks]]]
      [:request [:catn [:request :gcp.tasks.v2/ListTasksRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/ListTasksRequest]]]
      [:client-parent [:catn [:client :gcp.tasks.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListTasks
  {:facade      gcp.tasks/list-tasks
   :cmd         :gcp.tasks.core/ListTasks
   :group       :tasks
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.tasks.v2/Task}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "listTasks"}
   :arities     ListTasks-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/ListTasks))
                      (cond-> {:op      :gcp.tasks.core/ListTasks
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/ListTasks [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listTasks cli (ListTasksRequest/from-edn request))]
    (map Task/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! PauseQueue

(def ^:private PauseQueue-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/PauseQueue]]]
      [:request [:catn [:request :gcp.tasks.v2/PauseQueueRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/PauseQueueRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->PauseQueue
  {:facade      gcp.tasks/pause-queue
   :cmd         :gcp.tasks.core/PauseQueue
   :group       :queues
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.tasks.v2/Queue}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "pauseQueue"}
   :arities     PauseQueue-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/PauseQueue))
                      (cond-> {:op      :gcp.tasks.core/PauseQueue
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/PauseQueue [{c :client :keys [request]}]
  (let [cli (client c)
        response (.pauseQueue cli (PauseQueueRequest/from-edn request))]
    (Queue/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! PurgeQueue

(def ^:private PurgeQueue-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/PurgeQueue]]]
      [:request [:catn [:request :gcp.tasks.v2/PurgeQueueRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/PurgeQueueRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->PurgeQueue
  {:facade      gcp.tasks/purge-queue
   :cmd         :gcp.tasks.core/PurgeQueue
   :group       :queues
   :semantics   #{:sync :blocking :destructive}
   :returns     {:schema :gcp.tasks.v2/Queue}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "purgeQueue"}
   :arities     PurgeQueue-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/PurgeQueue))
                      (cond-> {:op      :gcp.tasks.core/PurgeQueue
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/PurgeQueue [{c :client :keys [request]}]
  (let [cli (client c)
        response (.purgeQueue cli (PurgeQueueRequest/from-edn request))]
    (Queue/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ResumeQueue

(def ^:private ResumeQueue-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/ResumeQueue]]]
      [:request [:catn [:request :gcp.tasks.v2/ResumeQueueRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/ResumeQueueRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->ResumeQueue
  {:facade      gcp.tasks/resume-queue
   :cmd         :gcp.tasks.core/ResumeQueue
   :group       :queues
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.tasks.v2/Queue}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "resumeQueue"}
   :arities     ResumeQueue-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/ResumeQueue))
                      (cond-> {:op      :gcp.tasks.core/ResumeQueue
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/ResumeQueue [{c :client :keys [request]}]
  (let [cli (client c)
        response (.resumeQueue cli (ResumeQueueRequest/from-edn request))]
    (Queue/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! RunTask

(def ^:private RunTask-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/RunTask]]]
      [:request [:catn [:request :gcp.tasks.v2/RunTaskRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/RunTaskRequest]]]
      [:client-name [:catn [:client :gcp.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->RunTask
  {:facade      gcp.tasks/run-task
   :cmd         :gcp.tasks.core/RunTask
   :group       :tasks
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.tasks.v2/Task}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "runTask"}
   :arities     RunTask-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/RunTask))
                      (cond-> {:op      :gcp.tasks.core/RunTask
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/RunTask [{c :client :keys [request]}]
  (let [cli (client c)
        response (.runTask cli (RunTaskRequest/from-edn request))]
    (Task/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade      gcp.tasks/set-iam-policy
   :cmd         :gcp.tasks.core/SetIamPolicy
   :group       :iam
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "setIamPolicy"}
   :arities     SetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/SetIamPolicy))
                      (cond-> {:op      :gcp.tasks.core/SetIamPolicy
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli (iam/SetIamPolicyRequest-from-edn request))]
    (iam/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade      gcp.tasks/test-iam-permissions
   :cmd         :gcp.tasks.core/TestIamPermissions
   :group       :iam
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "testIamPermissions"}
   :arities     TestIamPermissions-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/TestIamPermissions))
                      (cond-> {:op      :gcp.tasks.core/TestIamPermissions
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli (iam/TestIamPermissionsRequest-from-edn request))]
    (iam/TestIamPermissionsResponse-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateCmekConfig

(def ^:private UpdateCmekConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/UpdateCmekConfig]]]
      [:request [:catn [:request :gcp.tasks.v2/UpdateCmekConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/UpdateCmekConfigRequest]]]]})

(dwim/defdwim ->UpdateCmekConfig
  {:facade      gcp.tasks/update-cmek-config
   :cmd         :gcp.tasks.core/UpdateCmekConfig
   :group       :cmek
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.tasks.v2/CmekConfig}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "updateCmekConfig"}
   :arities     UpdateCmekConfig-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/UpdateCmekConfig))
                      (cond-> {:op      :gcp.tasks.core/UpdateCmekConfig
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/UpdateCmekConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateCmekConfig cli (UpdateCmekConfigRequest/from-edn request))]
    (CmekConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateQueue

(def ^:private UpdateQueue-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.tasks.core/UpdateQueue]]]
      [:request [:catn [:request :gcp.tasks.v2/UpdateQueueRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.tasks.core/client] [:request :gcp.tasks.v2/UpdateQueueRequest]]]]})

(dwim/defdwim ->UpdateQueue
  {:facade      gcp.tasks/update-queue
   :cmd         :gcp.tasks.core/UpdateQueue
   :group       :queues
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.tasks.v2/Queue}
   :java/method {:class "com.google.cloud.tasks.v2.CloudTasksClient" :method "updateQueue"}
   :arities     UpdateQueue-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.tasks.core/UpdateQueue))
                      (cond-> {:op      :gcp.tasks.core/UpdateQueue
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.tasks.core/UpdateQueue [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateQueue cli (UpdateQueueRequest/from-edn request))]
    (Queue/to-edn response)))
