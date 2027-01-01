(ns gcp.compute.region-operations.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.DeleteRegionOperationRequest :as DeleteRegionOperationRequest]
   [gcp.compute.v1.DeleteRegionOperationResponse :as DeleteRegionOperationResponse]
   [gcp.compute.v1.GetRegionOperationRequest :as GetRegionOperationRequest]
   [gcp.compute.v1.ListRegionOperationsRequest :as ListRegionOperationsRequest]
   [gcp.compute.v1.Operation :as Operation])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 RegionOperationsClient RegionOperationsSettings)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable RegionOperationsClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (RegionOperationsClient/create ^RegionOperationsSettings (settings/build-settings RegionOperationsSettings #(RegionOperationsSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared RegionOperationsClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a RegionOperationsClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? RegionOperationsClient arg)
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
  {:gcp.compute.region-operations.core/client
   [:or
    {:gcp/key       :gcp.compute.region-operations.core/client
     :doc           "A RegionOperationsClient instance, or nil for the default client."
     :error/message "a RegionOperationsClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.RegionOperationsClient)
    :gcp.compute/Settings]

   :gcp.compute.region-operations.core/Delete
   [:map {:closed true :doc "cmd definition for RegionOperationsClient.delete"}
    [:op {:optional true} [:= :gcp.compute.region-operations.core/Delete]]
    [:client {:optional true} [:ref :gcp.compute.region-operations.core/client]]
    [:request :gcp.compute.v1/DeleteRegionOperationRequest]]

   :gcp.compute.region-operations.core/Get
   [:map {:closed true :doc "cmd definition for RegionOperationsClient.get"}
    [:op {:optional true} [:= :gcp.compute.region-operations.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.region-operations.core/client]]
    [:request :gcp.compute.v1/GetRegionOperationRequest]]

   :gcp.compute.region-operations.core/List
   [:map {:closed true :doc "cmd definition for RegionOperationsClient.list"}
    [:op {:optional true} [:= :gcp.compute.region-operations.core/List]]
    [:client {:optional true} [:ref :gcp.compute.region-operations.core/client]]
    [:request :gcp.compute.v1/ListRegionOperationsRequest]]})

(g/include-registry! "gcp.compute.region-operations.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! Delete

(def ^:private Delete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.region-operations.core/Delete]]]
      [:request [:catn [:request :gcp.compute.v1/DeleteRegionOperationRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.region-operations.core/client] [:request :gcp.compute.v1/DeleteRegionOperationRequest]]]]})

(dwim/defdwim ->Delete
  {:facade    gcp.compute.region-operations/delete
   :cmd       :gcp.compute.region-operations.core/Delete
   :group     :region-operations
   :semantics #{:sync :destructive}
   :java/method "delete"
   :returns   {:schema :gcp.compute.v1/DeleteRegionOperationResponse}
   :arities   Delete-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.region-operations.core/Delete))
                    (cond-> {:op :gcp.compute.region-operations.core/Delete
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.region-operations.core/Delete [{c :client :keys [request]}]
  (let [^RegionOperationsClient cli (client c)]
    (let [response (.delete cli (DeleteRegionOperationRequest/from-edn request))]
      (DeleteRegionOperationResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.region-operations.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetRegionOperationRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.region-operations.core/client] [:request :gcp.compute.v1/GetRegionOperationRequest]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.region-operations/get
   :cmd       :gcp.compute.region-operations.core/Get
   :group     :region-operations
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Operation}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.region-operations.core/Get))
                    (cond-> {:op :gcp.compute.region-operations.core/Get
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.region-operations.core/Get [{c :client :keys [request]}]
  (let [^RegionOperationsClient cli (client c)]
    (let [response (.get cli (GetRegionOperationRequest/from-edn request))]
      (Operation/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.region-operations.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListRegionOperationsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.region-operations.core/client] [:request :gcp.compute.v1/ListRegionOperationsRequest]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.region-operations/list
   :cmd       :gcp.compute.region-operations.core/List
   :group     :region-operations
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Operation}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.region-operations.core/List))
                    (cond-> {:op :gcp.compute.region-operations.core/List
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.region-operations.core/List [{c :client :keys [request]}]
  (let [^RegionOperationsClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListRegionOperationsRequest/from-edn request))]
      (map Operation/to-edn (seq (.iterateAll response))))))
