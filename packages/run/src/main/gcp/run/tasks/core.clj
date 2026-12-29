(ns gcp.run.tasks.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.run.TasksSettings :as TasksSettings]
   [gcp.run.v2.GetTaskRequest :as GetTaskRequest]
   [gcp.run.v2.ListTasksRequest :as ListTasksRequest]
   [gcp.run.v2.Task :as Task])
  (:import
   (com.google.cloud.run.v2 TasksClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a TasksClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? TasksClient arg)
         arg
         (or (get @*clients arg)
             (let [c (TasksClient/create (TasksSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.tasks.core/client
   [:or
    {:gcp/key       :gcp.run.tasks.core/client
     :doc           "A TasksClient instance, TasksSettings map/instance, or nil for the default client."
     :error/message "a TasksClient, TasksSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.TasksClient)
    :gcp.run/TasksSettings]

   :gcp.run.tasks.core/GetTask
   [:map {:closed true :doc "cmd definition for TasksClient.getTask"}
    [:op {:optional true} [:= :gcp.run.tasks.core/GetTask]]
    [:client {:optional true} [:ref :gcp.run.tasks.core/client]]
    [:request :gcp.run.v2/GetTaskRequest]]

   :gcp.run.tasks.core/ListTasks
   [:map {:closed true :doc "cmd definition for TasksClient.listTasks"}
    [:op {:optional true} [:= :gcp.run.tasks.core/ListTasks]]
    [:client {:optional true} [:ref :gcp.run.tasks.core/client]]
    [:request :gcp.run.v2/ListTasksRequest]]})

(g/include-registry! "gcp.run.tasks.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! GetTask

(def ^:private GetTask-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.tasks.core/GetTask]]]
      [:request [:catn [:request :gcp.run.v2/GetTaskRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.tasks.core/client] [:request :gcp.run.v2/GetTaskRequest]]]
      [:client-name [:catn [:client :gcp.run.tasks.core/client] [:name :string]]]]})

(dwim/defdwim ->GetTask
  {:facade      gcp.run.tasks/get-task
   :cmd         :gcp.run.tasks.core/GetTask
   :group       :tasks
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.run.v2/Task}
   :java/method {:class "com.google.cloud.run.v2.TasksClient" :method "getTask"}
   :arities     GetTask-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.tasks.core/GetTask))
                      (cond-> {:op      :gcp.run.tasks.core/GetTask
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.run.tasks.core/GetTask [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getTask cli (GetTaskRequest/from-edn request))]
    (Task/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListTasks

(def ^:private ListTasks-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.tasks.core/ListTasks]]]
      [:request [:catn [:request :gcp.run.v2/ListTasksRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.tasks.core/client] [:request :gcp.run.v2/ListTasksRequest]]]
      [:client-parent [:catn [:client :gcp.run.tasks.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListTasks
  {:facade      gcp.run.tasks/list-tasks
   :cmd         :gcp.run.tasks.core/ListTasks
   :group       :tasks
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.run.v2/Task}
   :java/method {:class "com.google.cloud.run.v2.TasksClient" :method "listTasks"}
   :arities     ListTasks-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.run.tasks.core/ListTasks))
                      (cond-> {:op      :gcp.run.tasks.core/ListTasks
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.run.tasks.core/ListTasks [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listTasks cli (ListTasksRequest/from-edn request))]
    (map Task/to-edn (seq (.iterateAll response)))))
