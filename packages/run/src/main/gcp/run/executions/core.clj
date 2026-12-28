(ns gcp.run.executions.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.run.ExecutionsSettings :as ExecutionsSettings]
   [gcp.run.v2.CancelExecutionRequest :as CancelExecutionRequest]
   [gcp.run.v2.DeleteExecutionRequest :as DeleteExecutionRequest]
   [gcp.run.v2.Execution :as Execution]
   [gcp.run.v2.GetExecutionRequest :as GetExecutionRequest]
   [gcp.run.v2.ListExecutionsRequest :as ListExecutionsRequest])
  (:import
   (com.google.cloud.run.v2 ExecutionsClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a ExecutionsClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? ExecutionsClient arg)
         arg
         (or (get @*clients arg)
             (let [c (ExecutionsClient/create (ExecutionsSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.executions.core/client
   [:or
    {:gcp/key       :gcp.run.executions.core/client
     :doc           "A ExecutionsClient instance, ExecutionsSettings map/instance, or nil for the default client."
     :error/message "a ExecutionsClient, ExecutionsSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.ExecutionsClient)
    :gcp.run/ExecutionsSettings]

   :gcp.run.executions.core/CancelExecutionAsync
   [:map {:closed true :doc "cmd definition for ExecutionsClient.cancelExecutionAsync"}
    [:op {:optional true} [:= :gcp.run.executions.core/CancelExecutionAsync]]
    [:client {:optional true} [:ref :gcp.run.executions.core/client]]
    [:request :gcp.run.v2/CancelExecutionRequest]]

   :gcp.run.executions.core/DeleteExecutionAsync
   [:map {:closed true :doc "cmd definition for ExecutionsClient.deleteExecutionAsync"}
    [:op {:optional true} [:= :gcp.run.executions.core/DeleteExecutionAsync]]
    [:client {:optional true} [:ref :gcp.run.executions.core/client]]
    [:request :gcp.run.v2/DeleteExecutionRequest]]

   :gcp.run.executions.core/GetExecution
   [:map {:closed true :doc "cmd definition for ExecutionsClient.getExecution"}
    [:op {:optional true} [:= :gcp.run.executions.core/GetExecution]]
    [:client {:optional true} [:ref :gcp.run.executions.core/client]]
    [:request :gcp.run.v2/GetExecutionRequest]]

   :gcp.run.executions.core/ListExecutions
   [:map {:closed true :doc "cmd definition for ExecutionsClient.listExecutions"}
    [:op {:optional true} [:= :gcp.run.executions.core/ListExecutions]]
    [:client {:optional true} [:ref :gcp.run.executions.core/client]]
    [:request :gcp.run.v2/ListExecutionsRequest]]})

(g/include-registry! "gcp.run.executions.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CancelExecutionAsync

(def ^:private CancelExecutionAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.executions.core/CancelExecutionAsync]]]
      [:request [:catn [:request :gcp.run.v2/CancelExecutionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.executions.core/client] [:request :gcp.run.v2/CancelExecutionRequest]]]
      [:client-name [:catn [:client :gcp.run.executions.core/client] [:name :string]]]]})

(dwim/defdwim ->CancelExecutionAsync
  {:facade      gcp.run.executions/cancel-execution-async
   :cmd         :gcp.run.executions.core/CancelExecutionAsync
   :group       :executions
   :semantics   #{:async :update}
   :returns     {:schema :gcp.run.v2/Execution :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Execution)"}
   :java/method {:class "com.google.cloud.run.v2.ExecutionsClient" :method "cancelExecutionAsync"}
   :arities     CancelExecutionAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.executions.core/CancelExecutionAsync))
                      (cond-> {:op      :gcp.run.executions.core/CancelExecutionAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.executions.core/CancelExecutionAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.cancelExecutionAsync cli (CancelExecutionRequest/from-edn request))
      Execution/to-edn
      Execution/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteExecutionAsync

(def ^:private DeleteExecutionAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.executions.core/DeleteExecutionAsync]]]
      [:request [:catn [:request :gcp.run.v2/DeleteExecutionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.executions.core/client] [:request :gcp.run.v2/DeleteExecutionRequest]]]
      [:client-name [:catn [:client :gcp.run.executions.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteExecutionAsync
  {:facade      gcp.run.executions/delete-execution-async
   :cmd         :gcp.run.executions.core/DeleteExecutionAsync
   :group       :executions
   :semantics   #{:async :destructive}
   :returns     {:schema :gcp.run.v2/Execution :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Execution)"}
   :java/method {:class "com.google.cloud.run.v2.ExecutionsClient" :method "deleteExecutionAsync"}
   :arities     DeleteExecutionAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.executions.core/DeleteExecutionAsync))
                      (cond-> {:op      :gcp.run.executions.core/DeleteExecutionAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.executions.core/DeleteExecutionAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteExecutionAsync cli (DeleteExecutionRequest/from-edn request))
      Execution/to-edn
      Execution/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetExecution

(def ^:private GetExecution-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.executions.core/GetExecution]]]
      [:request [:catn [:request :gcp.run.v2/GetExecutionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.executions.core/client] [:request :gcp.run.v2/GetExecutionRequest]]]
      [:client-name [:catn [:client :gcp.run.executions.core/client] [:name :string]]]]})

(dwim/defdwim ->GetExecution
  {:facade      gcp.run.executions/get-execution
   :cmd         :gcp.run.executions.core/GetExecution
   :group       :executions
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.run.v2/Execution}
   :java/method {:class "com.google.cloud.run.v2.ExecutionsClient" :method "getExecution"}
   :arities     GetExecution-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.executions.core/GetExecution))
                      (cond-> {:op      :gcp.run.executions.core/GetExecution
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.executions.core/GetExecution [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getExecution cli (GetExecutionRequest/from-edn request))]
    (Execution/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListExecutions

(def ^:private ListExecutions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.executions.core/ListExecutions]]]
      [:request [:catn [:request :gcp.run.v2/ListExecutionsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.executions.core/client] [:request :gcp.run.v2/ListExecutionsRequest]]]
      [:client-parent [:catn [:client :gcp.run.executions.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListExecutions
  {:facade      gcp.run.executions/list-executions
   :cmd         :gcp.run.executions.core/ListExecutions
   :group       :executions
   :semantics   #{:lazy :read-only}
   :returns     {:lazy-seq :gcp.run.v2/Execution}
   :java/method {:class "com.google.cloud.run.v2.ExecutionsClient" :method "listExecutions"}
   :arities     ListExecutions-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.run.executions.core/ListExecutions))
                      (cond-> {:op      :gcp.run.executions.core/ListExecutions
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.executions.core/ListExecutions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listExecutions cli (ListExecutionsRequest/from-edn request))]
    (map Execution/to-edn (seq (.iterateAll response)))))
