(ns gcp.compute.zone-operations.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.DeleteZoneOperationRequest :as DeleteZoneOperationRequest]
   [gcp.compute.v1.DeleteZoneOperationResponse :as DeleteZoneOperationResponse]
   [gcp.compute.v1.GetZoneOperationRequest :as GetZoneOperationRequest]
   [gcp.compute.v1.ListZoneOperationsRequest :as ListZoneOperationsRequest]
   [gcp.compute.v1.Operation :as Operation])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 ZoneOperationsClient ZoneOperationsSettings)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable ZoneOperationsClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (ZoneOperationsClient/create ^ZoneOperationsSettings (settings/build-settings ZoneOperationsSettings #(ZoneOperationsSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared ZoneOperationsClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a ZoneOperationsClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? ZoneOperationsClient arg)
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
  {:gcp.compute.zone-operations.core/client
   [:or
    {:gcp/key       :gcp.compute.zone-operations.core/client
     :doc           "A ZoneOperationsClient instance, or nil for the default client."
     :error/message "a ZoneOperationsClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.ZoneOperationsClient)
    :gcp.compute/Settings]

   :gcp.compute.zone-operations.core/Delete
   [:map {:closed true :doc "cmd definition for ZoneOperationsClient.delete"}
    [:op {:optional true} [:= :gcp.compute.zone-operations.core/Delete]]
    [:client {:optional true} [:ref :gcp.compute.zone-operations.core/client]]
    [:request :gcp.compute.v1/DeleteZoneOperationRequest]]

   :gcp.compute.zone-operations.core/Get
   [:map {:closed true :doc "cmd definition for ZoneOperationsClient.get"}
    [:op {:optional true} [:= :gcp.compute.zone-operations.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.zone-operations.core/client]]
    [:request :gcp.compute.v1/GetZoneOperationRequest]]

   :gcp.compute.zone-operations.core/List
   [:map {:closed true :doc "cmd definition for ZoneOperationsClient.list"}
    [:op {:optional true} [:= :gcp.compute.zone-operations.core/List]]
    [:client {:optional true} [:ref :gcp.compute.zone-operations.core/client]]
    [:request :gcp.compute.v1/ListZoneOperationsRequest]]})

(g/include-registry! "gcp.compute.zone-operations.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! Delete

(def ^:private Delete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.zone-operations.core/Delete]]]
      [:request [:catn [:request :gcp.compute.v1/DeleteZoneOperationRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.zone-operations.core/client] [:request :gcp.compute.v1/DeleteZoneOperationRequest]]]]})

(dwim/defdwim ->Delete
  {:facade    gcp.compute.zone-operations/delete
   :cmd       :gcp.compute.zone-operations.core/Delete
   :group     :zone-operations
   :semantics #{:sync :destructive}
   :java/method "delete"
   :returns   {:schema :gcp.compute.v1/DeleteZoneOperationResponse}
   :arities   Delete-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.zone-operations.core/Delete))
                    (cond-> {:op :gcp.compute.zone-operations.core/Delete
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.zone-operations.core/Delete [{c :client :keys [request]}]
  (let [^ZoneOperationsClient cli (client c)]
    (let [response (.delete cli (DeleteZoneOperationRequest/from-edn request))]
      (DeleteZoneOperationResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.zone-operations.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetZoneOperationRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.zone-operations.core/client] [:request :gcp.compute.v1/GetZoneOperationRequest]]]]
   3 [:altn
      [:project-zone-operation [:catn [:project :string] [:zone :string] [:operation :string]]]]
   4 [:altn
      [:client-project-zone-operation [:catn [:client :gcp.compute.zone-operations.core/client] [:project :string] [:zone :string] [:operation :string]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.zone-operations/get
   :cmd       :gcp.compute.zone-operations.core/Get
   :group     :zone-operations
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Operation}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request project zone operation]}]
                (or (some-> cmd (assoc :op :gcp.compute.zone-operations.core/Get))
                    (cond-> {:op :gcp.compute.zone-operations.core/Get
                             :request (or request {:project project :zone zone :operation operation})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.zone-operations.core/Get [{c :client :keys [request]}]
  (let [^ZoneOperationsClient cli (client c)]
    (let [response (.get cli (GetZoneOperationRequest/from-edn request))]
      (Operation/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.zone-operations.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListZoneOperationsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.zone-operations.core/client] [:request :gcp.compute.v1/ListZoneOperationsRequest]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.zone-operations/list
   :cmd       :gcp.compute.zone-operations.core/List
   :group     :zone-operations
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Operation}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.zone-operations.core/List))
                    (cond-> {:op :gcp.compute.zone-operations.core/List
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.zone-operations.core/List [{c :client :keys [request]}]
  (let [^ZoneOperationsClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListZoneOperationsRequest/from-edn request))]
      (map Operation/to-edn (seq (.iterateAll response))))))
