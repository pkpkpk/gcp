(ns gcp.compute.global-operations.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.AggregatedListGlobalOperationsRequest :as AggregatedListGlobalOperationsRequest]
   [gcp.compute.v1.DeleteGlobalOperationRequest :as DeleteGlobalOperationRequest]
   [gcp.compute.v1.DeleteGlobalOperationResponse :as DeleteGlobalOperationResponse]
   [gcp.compute.v1.GetGlobalOperationRequest :as GetGlobalOperationRequest]
   [gcp.compute.v1.ListGlobalOperationsRequest :as ListGlobalOperationsRequest]
   [gcp.compute.v1.Operation :as Operation]
   [gcp.compute.v1.OperationsScopedList :as OperationsScopedList])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 GlobalOperationsClient GlobalOperationsSettings)
   (java.util Map$Entry)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable GlobalOperationsClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (GlobalOperationsClient/create ^GlobalOperationsSettings (settings/build-settings GlobalOperationsSettings #(GlobalOperationsSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared GlobalOperationsClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a GlobalOperationsClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? GlobalOperationsClient arg)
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
  {:gcp.compute.global-operations.core/client
   [:or
    {:gcp/key       :gcp.compute.global-operations.core/client
     :doc           "A GlobalOperationsClient instance, or nil for the default client."
     :error/message "a GlobalOperationsClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.GlobalOperationsClient)
    :gcp.compute/Settings]

   :gcp.compute.global-operations.core/AggregatedList
   [:map {:closed true :doc "cmd definition for GlobalOperationsClient.aggregatedList"}
    [:op {:optional true} [:= :gcp.compute.global-operations.core/AggregatedList]]
    [:client {:optional true} [:ref :gcp.compute.global-operations.core/client]]
    [:request :gcp.compute.v1/AggregatedListGlobalOperationsRequest]]

   :gcp.compute.global-operations.core/Delete
   [:map {:closed true :doc "cmd definition for GlobalOperationsClient.delete"}
    [:op {:optional true} [:= :gcp.compute.global-operations.core/Delete]]
    [:client {:optional true} [:ref :gcp.compute.global-operations.core/client]]
    [:request :gcp.compute.v1/DeleteGlobalOperationRequest]]

   :gcp.compute.global-operations.core/Get
   [:map {:closed true :doc "cmd definition for GlobalOperationsClient.get"}
    [:op {:optional true} [:= :gcp.compute.global-operations.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.global-operations.core/client]]
    [:request :gcp.compute.v1/GetGlobalOperationRequest]]

   :gcp.compute.global-operations.core/List
   [:map {:closed true :doc "cmd definition for GlobalOperationsClient.list"}
    [:op {:optional true} [:= :gcp.compute.global-operations.core/List]]
    [:client {:optional true} [:ref :gcp.compute.global-operations.core/client]]
    [:request :gcp.compute.v1/ListGlobalOperationsRequest]]})

(g/include-registry! "gcp.compute.global-operations.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! AggregatedList

(def ^:private AggregatedList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.global-operations.core/AggregatedList]]]
      [:request [:catn [:request :gcp.compute.v1/AggregatedListGlobalOperationsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.global-operations.core/client] [:request :gcp.compute.v1/AggregatedListGlobalOperationsRequest]]]]})

(dwim/defdwim ->AggregatedList
  {:facade    gcp.compute.global-operations/aggregated-list
   :cmd       :gcp.compute.global-operations.core/AggregatedList
   :group     :global-operations
   :semantics #{:sync :read-only}
   :java/method "aggregatedList"
   :returns   {:schema [:map-of :string :gcp.compute.v1/OperationsScopedList]}
   :arities   AggregatedList-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.global-operations.core/AggregatedList))
                    (cond-> {:op :gcp.compute.global-operations.core/AggregatedList
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.global-operations.core/AggregatedList [{c :client :keys [request]}]
  (let [^GlobalOperationsClient cli (client c)]
    (let [^AbstractPagedListResponse response (.aggregatedList cli (AggregatedListGlobalOperationsRequest/from-edn request))]
      (into {}
            (map (fn [^Map$Entry e]
                   [(.getKey e) (OperationsScopedList/to-edn (.getValue e))]))
            (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! Delete

(def ^:private Delete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.global-operations.core/Delete]]]
      [:request [:catn [:request :gcp.compute.v1/DeleteGlobalOperationRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.global-operations.core/client] [:request :gcp.compute.v1/DeleteGlobalOperationRequest]]]]})

(dwim/defdwim ->Delete
  {:facade    gcp.compute.global-operations/delete
   :cmd       :gcp.compute.global-operations.core/Delete
   :group     :global-operations
   :semantics #{:sync :destructive}
   :java/method "delete"
   :returns   {:schema :gcp.compute.v1/DeleteGlobalOperationResponse}
   :arities   Delete-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.global-operations.core/Delete))
                    (cond-> {:op :gcp.compute.global-operations.core/Delete
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.global-operations.core/Delete [{c :client :keys [request]}]
  (let [^GlobalOperationsClient cli (client c)]
    (let [response (.delete cli (DeleteGlobalOperationRequest/from-edn request))]
      (DeleteGlobalOperationResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.global-operations.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetGlobalOperationRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.global-operations.core/client] [:request :gcp.compute.v1/GetGlobalOperationRequest]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.global-operations/get
   :cmd       :gcp.compute.global-operations.core/Get
   :group     :global-operations
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Operation}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.global-operations.core/Get))
                    (cond-> {:op :gcp.compute.global-operations.core/Get
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.global-operations.core/Get [{c :client :keys [request]}]
  (let [^GlobalOperationsClient cli (client c)]
    (let [response (.get cli (GetGlobalOperationRequest/from-edn request))]
      (Operation/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.global-operations.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListGlobalOperationsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.global-operations.core/client] [:request :gcp.compute.v1/ListGlobalOperationsRequest]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.global-operations/list
   :cmd       :gcp.compute.global-operations.core/List
   :group     :global-operations
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Operation}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.global-operations.core/List))
                    (cond-> {:op :gcp.compute.global-operations.core/List
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.global-operations.core/List [{c :client :keys [request]}]
  (let [^GlobalOperationsClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListGlobalOperationsRequest/from-edn request))]
      (map Operation/to-edn (seq (.iterateAll response))))))
