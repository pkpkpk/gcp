(ns gcp.compute.disks.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.AddResourcePoliciesDiskRequest :as AddResourcePoliciesDiskRequest]
   [gcp.compute.v1.AggregatedListDisksRequest :as AggregatedListDisksRequest]
   [gcp.compute.v1.BulkInsertDiskRequest :as BulkInsertDiskRequest]
   [gcp.compute.v1.BulkSetLabelsDiskRequest :as BulkSetLabelsDiskRequest]
   [gcp.compute.v1.CreateSnapshotDiskRequest :as CreateSnapshotDiskRequest]
   [gcp.compute.v1.DeleteDiskRequest :as DeleteDiskRequest]
   [gcp.compute.v1.Disk :as Disk]
   [gcp.compute.v1.DisksScopedList :as DisksScopedList]
   [gcp.compute.v1.GetDiskRequest :as GetDiskRequest]
   [gcp.compute.v1.GetIamPolicyDiskRequest :as GetIamPolicyDiskRequest]
   [gcp.compute.v1.InsertDiskRequest :as InsertDiskRequest]
   [gcp.compute.v1.ListDisksRequest :as ListDisksRequest]
   [gcp.compute.v1.Operation :as Operation]
   [gcp.compute.v1.Policy :as Policy]
   [gcp.compute.v1.ResizeDiskRequest :as ResizeDiskRequest]
   [gcp.compute.v1.SetIamPolicyDiskRequest :as SetIamPolicyDiskRequest]
   [gcp.compute.v1.SetLabelsDiskRequest :as SetLabelsDiskRequest]
   [gcp.compute.v1.StartAsyncReplicationDiskRequest :as StartAsyncReplicationDiskRequest]
   [gcp.compute.v1.StopAsyncReplicationDiskRequest :as StopAsyncReplicationDiskRequest]
   [gcp.compute.v1.StopGroupAsyncReplicationDiskRequest :as StopGroupAsyncReplicationDiskRequest]
   [gcp.compute.v1.TestIamPermissionsDiskRequest :as TestIamPermissionsDiskRequest]
   [gcp.compute.v1.TestPermissionsResponse :as TestPermissionsResponse]
   [gcp.compute.v1.UpdateDiskRequest :as UpdateDiskRequest]
   [gcp.compute.v1.UpdateKmsKeyDiskRequest :as UpdateKmsKeyDiskRequest])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 DisksClient DisksSettings)
   (java.util Map$Entry)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable DisksClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (DisksClient/create ^DisksSettings (settings/build-settings DisksSettings #(DisksSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared DisksClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a DisksClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? DisksClient arg)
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
  {:gcp.compute.disks.core/client
   [:or
    {:gcp/key       :gcp.compute.disks.core/client
     :doc           "A DisksClient instance, or nil for the default client."
     :error/message "a DisksClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.DisksClient)
    :gcp.compute/Settings]

   :gcp.compute.disks.core/AddResourcePoliciesAsync
   [:map {:closed true :doc "cmd definition for DisksClient.addResourcePoliciesAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/AddResourcePoliciesAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/AddResourcePoliciesDiskRequest]]

   :gcp.compute.disks.core/AggregatedList
   [:map {:closed true :doc "cmd definition for DisksClient.aggregatedList"}
    [:op {:optional true} [:= :gcp.compute.disks.core/AggregatedList]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/AggregatedListDisksRequest]]

   :gcp.compute.disks.core/BulkInsertAsync
   [:map {:closed true :doc "cmd definition for DisksClient.bulkInsertAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/BulkInsertAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/BulkInsertDiskRequest]]

   :gcp.compute.disks.core/BulkSetLabelsAsync
   [:map {:closed true :doc "cmd definition for DisksClient.bulkSetLabelsAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/BulkSetLabelsAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/BulkSetLabelsDiskRequest]]

   :gcp.compute.disks.core/CreateSnapshotAsync
   [:map {:closed true :doc "cmd definition for DisksClient.createSnapshotAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/CreateSnapshotAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/CreateSnapshotDiskRequest]]

   :gcp.compute.disks.core/DeleteAsync
   [:map {:closed true :doc "cmd definition for DisksClient.deleteAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/DeleteAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/DeleteDiskRequest]]

   :gcp.compute.disks.core/Get
   [:map {:closed true :doc "cmd definition for DisksClient.get"}
    [:op {:optional true} [:= :gcp.compute.disks.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/GetDiskRequest]]

   :gcp.compute.disks.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for DisksClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.compute.disks.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/GetIamPolicyDiskRequest]]

   :gcp.compute.disks.core/InsertAsync
   [:map {:closed true :doc "cmd definition for DisksClient.insertAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/InsertAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/InsertDiskRequest]]

   :gcp.compute.disks.core/List
   [:map {:closed true :doc "cmd definition for DisksClient.list"}
    [:op {:optional true} [:= :gcp.compute.disks.core/List]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/ListDisksRequest]]

   :gcp.compute.disks.core/ResizeAsync
   [:map {:closed true :doc "cmd definition for DisksClient.resizeAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/ResizeAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/ResizeDiskRequest]]

   :gcp.compute.disks.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for DisksClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.compute.disks.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/SetIamPolicyDiskRequest]]

   :gcp.compute.disks.core/SetLabelsAsync
   [:map {:closed true :doc "cmd definition for DisksClient.setLabelsAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/SetLabelsAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/SetLabelsDiskRequest]]

   :gcp.compute.disks.core/StartAsyncReplicationAsync
   [:map {:closed true :doc "cmd definition for DisksClient.startAsyncReplicationAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/StartAsyncReplicationAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/StartAsyncReplicationDiskRequest]]

   :gcp.compute.disks.core/StopAsyncReplicationAsync
   [:map {:closed true :doc "cmd definition for DisksClient.stopAsyncReplicationAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/StopAsyncReplicationAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/StopAsyncReplicationDiskRequest]]

   :gcp.compute.disks.core/StopGroupAsyncReplicationAsync
   [:map {:closed true :doc "cmd definition for DisksClient.stopGroupAsyncReplicationAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/StopGroupAsyncReplicationAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest]]

   :gcp.compute.disks.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for DisksClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.compute.disks.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/TestIamPermissionsDiskRequest]]

   :gcp.compute.disks.core/UpdateAsync
   [:map {:closed true :doc "cmd definition for DisksClient.updateAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/UpdateAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/UpdateDiskRequest]]

   :gcp.compute.disks.core/UpdateKmsKeyAsync
   [:map {:closed true :doc "cmd definition for DisksClient.updateKmsKeyAsync"}
    [:op {:optional true} [:= :gcp.compute.disks.core/UpdateKmsKeyAsync]]
    [:client {:optional true} [:ref :gcp.compute.disks.core/client]]
    [:request :gcp.compute.v1/UpdateKmsKeyDiskRequest]]})

(g/include-registry! "gcp.compute.disks.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! AddResourcePoliciesAsync

(def ^:private AddResourcePoliciesAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/AddResourcePoliciesAsync]]]
      [:request [:catn [:request :gcp.compute.v1/AddResourcePoliciesDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/AddResourcePoliciesDiskRequest]]]]})

(dwim/defdwim ->AddResourcePoliciesAsync
  {:facade    gcp.compute.disks/add-resource-policies-async
   :cmd       :gcp.compute.disks.core/AddResourcePoliciesAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "addResourcePoliciesAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   AddResourcePoliciesAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/AddResourcePoliciesAsync))
                    (cond-> {:op :gcp.compute.disks.core/AddResourcePoliciesAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/AddResourcePoliciesAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.addResourcePoliciesAsync cli (AddResourcePoliciesDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! AggregatedList

(def ^:private AggregatedList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/AggregatedList]]]
      [:request [:catn [:request :gcp.compute.v1/AggregatedListDisksRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/AggregatedListDisksRequest]]]]})

(dwim/defdwim ->AggregatedList
  {:facade    gcp.compute.disks/aggregated-list
   :cmd       :gcp.compute.disks.core/AggregatedList
   :group     :disks
   :semantics #{:sync :read-only}
   :java/method "aggregatedList"
   :returns   {:schema [:map-of :string :gcp.compute.v1/DisksScopedList]}
   :arities   AggregatedList-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/AggregatedList))
                    (cond-> {:op :gcp.compute.disks.core/AggregatedList
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/AggregatedList [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (let [^AbstractPagedListResponse response (.aggregatedList cli (AggregatedListDisksRequest/from-edn request))]
      (into {}
            (map (fn [^Map$Entry e]
                   [(.getKey e) (DisksScopedList/to-edn (.getValue e))]))
            (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! BulkInsertAsync

(def ^:private BulkInsertAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/BulkInsertAsync]]]
      [:request [:catn [:request :gcp.compute.v1/BulkInsertDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/BulkInsertDiskRequest]]]]})

(dwim/defdwim ->BulkInsertAsync
  {:facade    gcp.compute.disks/bulk-insert-async
   :cmd       :gcp.compute.disks.core/BulkInsertAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "bulkInsertAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   BulkInsertAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/BulkInsertAsync))
                    (cond-> {:op :gcp.compute.disks.core/BulkInsertAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/BulkInsertAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.bulkInsertAsync cli (BulkInsertDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! BulkSetLabelsAsync

(def ^:private BulkSetLabelsAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/BulkSetLabelsAsync]]]
      [:request [:catn [:request :gcp.compute.v1/BulkSetLabelsDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/BulkSetLabelsDiskRequest]]]]})

(dwim/defdwim ->BulkSetLabelsAsync
  {:facade    gcp.compute.disks/bulk-set-labels-async
   :cmd       :gcp.compute.disks.core/BulkSetLabelsAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "bulkSetLabelsAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   BulkSetLabelsAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/BulkSetLabelsAsync))
                    (cond-> {:op :gcp.compute.disks.core/BulkSetLabelsAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/BulkSetLabelsAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.bulkSetLabelsAsync cli (BulkSetLabelsDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateSnapshotAsync

(def ^:private CreateSnapshotAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/CreateSnapshotAsync]]]
      [:request [:catn [:request :gcp.compute.v1/CreateSnapshotDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/CreateSnapshotDiskRequest]]]]})

(dwim/defdwim ->CreateSnapshotAsync
  {:facade    gcp.compute.disks/create-snapshot-async
   :cmd       :gcp.compute.disks.core/CreateSnapshotAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "createSnapshotAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   CreateSnapshotAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/CreateSnapshotAsync))
                    (cond-> {:op :gcp.compute.disks.core/CreateSnapshotAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/CreateSnapshotAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.createSnapshotAsync cli (CreateSnapshotDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteAsync

(def ^:private DeleteAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/DeleteAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DeleteDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/DeleteDiskRequest]]]]})

(dwim/defdwim ->DeleteAsync
  {:facade    gcp.compute.disks/delete-async
   :cmd       :gcp.compute.disks.core/DeleteAsync
   :group     :disks
   :semantics #{:async :destructive}
   :java/method "deleteAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DeleteAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/DeleteAsync))
                    (cond-> {:op :gcp.compute.disks.core/DeleteAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/DeleteAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.deleteAsync cli (DeleteDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/GetDiskRequest]]]]
   3 [:altn
      [:project-zone-disk [:catn [:project :string] [:zone :string] [:disk :string]]]]
   4 [:altn
      [:client-project-zone-disk [:catn [:client :gcp.compute.disks.core/client] [:project :string] [:zone :string] [:disk :string]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.disks/get
   :cmd       :gcp.compute.disks.core/Get
   :group     :disks
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Disk}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request project zone disk]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/Get))
                    (cond-> {:op :gcp.compute.disks.core/Get
                             :request (or request {:project project :zone zone :disk disk})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/Get [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (let [response (.get cli (GetDiskRequest/from-edn request))]
      (Disk/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.compute.v1/GetIamPolicyDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/GetIamPolicyDiskRequest]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade    gcp.compute.disks/get-iam-policy
   :cmd       :gcp.compute.disks.core/GetIamPolicy
   :group     :disks
   :semantics #{:sync :read-only}
   :java/method "getIamPolicy"
   :returns   {:schema :gcp.compute.v1/Policy}
   :arities   GetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/GetIamPolicy))
                    (cond-> {:op :gcp.compute.disks.core/GetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/GetIamPolicy [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (let [response (.getIamPolicy cli (GetIamPolicyDiskRequest/from-edn request))]
      (Policy/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! InsertAsync

(def ^:private InsertAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/InsertAsync]]]
      [:request [:catn [:request :gcp.compute.v1/InsertDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/InsertDiskRequest]]]]})

(dwim/defdwim ->InsertAsync
  {:facade    gcp.compute.disks/insert-async
   :cmd       :gcp.compute.disks.core/InsertAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "insertAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   InsertAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/InsertAsync))
                    (cond-> {:op :gcp.compute.disks.core/InsertAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/InsertAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.insertAsync cli (InsertDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListDisksRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/ListDisksRequest]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.disks/list
   :cmd       :gcp.compute.disks.core/List
   :group     :disks
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Disk}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/List))
                    (cond-> {:op :gcp.compute.disks.core/List
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/List [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListDisksRequest/from-edn request))]
      (map Disk/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! ResizeAsync

(def ^:private ResizeAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/ResizeAsync]]]
      [:request [:catn [:request :gcp.compute.v1/ResizeDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/ResizeDiskRequest]]]]})

(dwim/defdwim ->ResizeAsync
  {:facade    gcp.compute.disks/resize-async
   :cmd       :gcp.compute.disks.core/ResizeAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "resizeAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   ResizeAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/ResizeAsync))
                    (cond-> {:op :gcp.compute.disks.core/ResizeAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/ResizeAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.resizeAsync cli (ResizeDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.compute.v1/SetIamPolicyDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/SetIamPolicyDiskRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade    gcp.compute.disks/set-iam-policy
   :cmd       :gcp.compute.disks.core/SetIamPolicy
   :group     :disks
   :semantics #{:sync :write}
   :java/method "setIamPolicy"
   :returns   {:schema :gcp.compute.v1/Policy}
   :arities   SetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/SetIamPolicy))
                    (cond-> {:op :gcp.compute.disks.core/SetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/SetIamPolicy [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (let [response (.setIamPolicy cli (SetIamPolicyDiskRequest/from-edn request))]
      (Policy/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetLabelsAsync

(def ^:private SetLabelsAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/SetLabelsAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetLabelsDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/SetLabelsDiskRequest]]]]})

(dwim/defdwim ->SetLabelsAsync
  {:facade    gcp.compute.disks/set-labels-async
   :cmd       :gcp.compute.disks.core/SetLabelsAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "setLabelsAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetLabelsAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/SetLabelsAsync))
                    (cond-> {:op :gcp.compute.disks.core/SetLabelsAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/SetLabelsAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.setLabelsAsync cli (SetLabelsDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! StartAsyncReplicationAsync

(def ^:private StartAsyncReplicationAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/StartAsyncReplicationAsync]]]
      [:request [:catn [:request :gcp.compute.v1/StartAsyncReplicationDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/StartAsyncReplicationDiskRequest]]]]})

(dwim/defdwim ->StartAsyncReplicationAsync
  {:facade    gcp.compute.disks/start-async-replication-async
   :cmd       :gcp.compute.disks.core/StartAsyncReplicationAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "startAsyncReplicationAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   StartAsyncReplicationAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/StartAsyncReplicationAsync))
                    (cond-> {:op :gcp.compute.disks.core/StartAsyncReplicationAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/StartAsyncReplicationAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.startAsyncReplicationAsync cli (StartAsyncReplicationDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! StopAsyncReplicationAsync

(def ^:private StopAsyncReplicationAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/StopAsyncReplicationAsync]]]
      [:request [:catn [:request :gcp.compute.v1/StopAsyncReplicationDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/StopAsyncReplicationDiskRequest]]]]})

(dwim/defdwim ->StopAsyncReplicationAsync
  {:facade    gcp.compute.disks/stop-async-replication-async
   :cmd       :gcp.compute.disks.core/StopAsyncReplicationAsync
   :group     :disks
   :semantics #{:async :destructive}
   :java/method "stopAsyncReplicationAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   StopAsyncReplicationAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/StopAsyncReplicationAsync))
                    (cond-> {:op :gcp.compute.disks.core/StopAsyncReplicationAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/StopAsyncReplicationAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.stopAsyncReplicationAsync cli (StopAsyncReplicationDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! StopGroupAsyncReplicationAsync

(def ^:private StopGroupAsyncReplicationAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/StopGroupAsyncReplicationAsync]]]
      [:request [:catn [:request :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest]]]]})

(dwim/defdwim ->StopGroupAsyncReplicationAsync
  {:facade    gcp.compute.disks/stop-group-async-replication-async
   :cmd       :gcp.compute.disks.core/StopGroupAsyncReplicationAsync
   :group     :disks
   :semantics #{:async :destructive}
   :java/method "stopGroupAsyncReplicationAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   StopGroupAsyncReplicationAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/StopGroupAsyncReplicationAsync))
                    (cond-> {:op :gcp.compute.disks.core/StopGroupAsyncReplicationAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/StopGroupAsyncReplicationAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.stopGroupAsyncReplicationAsync cli (StopGroupAsyncReplicationDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.compute.v1/TestIamPermissionsDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/TestIamPermissionsDiskRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade    gcp.compute.disks/test-iam-permissions
   :cmd       :gcp.compute.disks.core/TestIamPermissions
   :group     :disks
   :semantics #{:sync :write}
   :java/method "testIamPermissions"
   :returns   {:schema :gcp.compute.v1/TestPermissionsResponse}
   :arities   TestIamPermissions-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/TestIamPermissions))
                    (cond-> {:op :gcp.compute.disks.core/TestIamPermissions
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/TestIamPermissions [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (let [response (.testIamPermissions cli (TestIamPermissionsDiskRequest/from-edn request))]
      (TestPermissionsResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateAsync

(def ^:private UpdateAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/UpdateAsync]]]
      [:request [:catn [:request :gcp.compute.v1/UpdateDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/UpdateDiskRequest]]]]})

(dwim/defdwim ->UpdateAsync
  {:facade    gcp.compute.disks/update-async
   :cmd       :gcp.compute.disks.core/UpdateAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "updateAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   UpdateAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/UpdateAsync))
                    (cond-> {:op :gcp.compute.disks.core/UpdateAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/UpdateAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.updateAsync cli (UpdateDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateKmsKeyAsync

(def ^:private UpdateKmsKeyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.disks.core/UpdateKmsKeyAsync]]]
      [:request [:catn [:request :gcp.compute.v1/UpdateKmsKeyDiskRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.disks.core/client] [:request :gcp.compute.v1/UpdateKmsKeyDiskRequest]]]]})

(dwim/defdwim ->UpdateKmsKeyAsync
  {:facade    gcp.compute.disks/update-kms-key-async
   :cmd       :gcp.compute.disks.core/UpdateKmsKeyAsync
   :group     :disks
   :semantics #{:async :write}
   :java/method "updateKmsKeyAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   UpdateKmsKeyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.disks.core/UpdateKmsKeyAsync))
                    (cond-> {:op :gcp.compute.disks.core/UpdateKmsKeyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.disks.core/UpdateKmsKeyAsync [{c :client :keys [request]}]
  (let [^DisksClient cli (client c)]
    (g/wrap-operation-future
      (.updateKmsKeyAsync cli (UpdateKmsKeyDiskRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))
