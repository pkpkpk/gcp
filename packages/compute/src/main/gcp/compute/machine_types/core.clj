(ns gcp.compute.machine-types.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.AggregatedListMachineTypesRequest :as AggregatedListMachineTypesRequest]
   [gcp.compute.v1.GetMachineTypeRequest :as GetMachineTypeRequest]
   [gcp.compute.v1.ListMachineTypesRequest :as ListMachineTypesRequest]
   [gcp.compute.v1.MachineType :as MachineType]
   [gcp.compute.v1.MachineTypesScopedList :as MachineTypesScopedList])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 MachineTypesClient MachineTypesSettings)
   (java.util Map$Entry)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable MachineTypesClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (MachineTypesClient/create ^MachineTypesSettings (settings/build-settings MachineTypesSettings #(MachineTypesSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared MachineTypesClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a MachineTypesClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? MachineTypesClient arg)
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
  {:gcp.compute.machine-types.core/client
   [:or
    {:gcp/key       :gcp.compute.machine-types.core/client
     :doc           "A MachineTypesClient instance, or nil for the default client."
     :error/message "a MachineTypesClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.MachineTypesClient)
    :gcp.compute/Settings]

   :gcp.compute.machine-types.core/AggregatedList
   [:map {:closed true :doc "cmd definition for MachineTypesClient.aggregatedList"}
    [:op {:optional true} [:= :gcp.compute.machine-types.core/AggregatedList]]
    [:client {:optional true} [:ref :gcp.compute.machine-types.core/client]]
    [:request :gcp.compute.v1/AggregatedListMachineTypesRequest]]

   :gcp.compute.machine-types.core/Get
   [:map {:closed true :doc "cmd definition for MachineTypesClient.get"}
    [:op {:optional true} [:= :gcp.compute.machine-types.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.machine-types.core/client]]
    [:request :gcp.compute.v1/GetMachineTypeRequest]]

   :gcp.compute.machine-types.core/List
   [:map {:closed true :doc "cmd definition for MachineTypesClient.list"}
    [:op {:optional true} [:= :gcp.compute.machine-types.core/List]]
    [:client {:optional true} [:ref :gcp.compute.machine-types.core/client]]
    [:request :gcp.compute.v1/ListMachineTypesRequest]]})

(g/include-registry! "gcp.compute.machine-types.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! AggregatedList

(def ^:private AggregatedList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.machine-types.core/AggregatedList]]]
      [:request [:catn [:request :gcp.compute.v1/AggregatedListMachineTypesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.machine-types.core/client] [:request :gcp.compute.v1/AggregatedListMachineTypesRequest]]]]})

(dwim/defdwim ->AggregatedList
  {:facade    gcp.compute.machine-types/aggregated-list
   :cmd       :gcp.compute.machine-types.core/AggregatedList
   :group     :machine-types
   :semantics #{:sync :read-only}
   :java/method "aggregatedList"
   :returns   {:schema [:map-of :string :gcp.compute.v1/MachineTypesScopedList]}
   :arities   AggregatedList-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.machine-types.core/AggregatedList))
                    (cond-> {:op :gcp.compute.machine-types.core/AggregatedList
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.machine-types.core/AggregatedList [{c :client :keys [request]}]
  (let [^MachineTypesClient cli (client c)]
    (let [^AbstractPagedListResponse response (.aggregatedList cli (AggregatedListMachineTypesRequest/from-edn request))]
      (into {}
            (map (fn [^Map$Entry e]
                   [(.getKey e) (MachineTypesScopedList/to-edn (.getValue e))]))
            (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.machine-types.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetMachineTypeRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.machine-types.core/client] [:request :gcp.compute.v1/GetMachineTypeRequest]]]]
   3 [:altn
      [:project-zone-machine-type [:catn [:project :string] [:zone :string] [:machineType :string]]]]
   4 [:altn
      [:client-project-zone-machine-type [:catn [:client :gcp.compute.machine-types.core/client] [:project :string] [:zone :string] [:machineType :string]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.machine-types/get
   :cmd       :gcp.compute.machine-types.core/Get
   :group     :machine-types
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/MachineType}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request project zone machineType]}]
                (or (some-> cmd (assoc :op :gcp.compute.machine-types.core/Get))
                    (cond-> {:op :gcp.compute.machine-types.core/Get
                             :request (or request {:project project :zone zone :machineType machineType})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.machine-types.core/Get [{c :client :keys [request]}]
  (let [^MachineTypesClient cli (client c)]
    (let [response (.get cli (GetMachineTypeRequest/from-edn request))]
      (MachineType/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.machine-types.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListMachineTypesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.machine-types.core/client] [:request :gcp.compute.v1/ListMachineTypesRequest]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.machine-types/list
   :cmd       :gcp.compute.machine-types.core/List
   :group     :machine-types
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/MachineType}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.machine-types.core/List))
                    (cond-> {:op :gcp.compute.machine-types.core/List
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.machine-types.core/List [{c :client :keys [request]}]
  (let [^MachineTypesClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListMachineTypesRequest/from-edn request))]
      (map MachineType/to-edn (seq (.iterateAll response))))))
