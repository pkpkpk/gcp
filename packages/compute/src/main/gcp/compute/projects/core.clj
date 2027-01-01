(ns gcp.compute.projects.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.DisableXpnHostProjectRequest :as DisableXpnHostProjectRequest]
   [gcp.compute.v1.DisableXpnResourceProjectRequest :as DisableXpnResourceProjectRequest]
   [gcp.compute.v1.EnableXpnHostProjectRequest :as EnableXpnHostProjectRequest]
   [gcp.compute.v1.EnableXpnResourceProjectRequest :as EnableXpnResourceProjectRequest]
   [gcp.compute.v1.GetProjectRequest :as GetProjectRequest]
   [gcp.compute.v1.GetXpnHostProjectRequest :as GetXpnHostProjectRequest]
   [gcp.compute.v1.GetXpnResourcesProjectsRequest :as GetXpnResourcesProjectsRequest]
   [gcp.compute.v1.ListXpnHostsProjectsRequest :as ListXpnHostsProjectsRequest]
   [gcp.compute.v1.MoveDiskProjectRequest :as MoveDiskProjectRequest]
   [gcp.compute.v1.MoveInstanceProjectRequest :as MoveInstanceProjectRequest]
   [gcp.compute.v1.Operation :as Operation]
   [gcp.compute.v1.Project :as Project]
   [gcp.compute.v1.SetCloudArmorTierProjectRequest :as SetCloudArmorTierProjectRequest]
   [gcp.compute.v1.SetCommonInstanceMetadataProjectRequest :as SetCommonInstanceMetadataProjectRequest]
   [gcp.compute.v1.SetDefaultNetworkTierProjectRequest :as SetDefaultNetworkTierProjectRequest]
   [gcp.compute.v1.SetUsageExportBucketProjectRequest :as SetUsageExportBucketProjectRequest]
   [gcp.compute.v1.XpnResourceId :as XpnResourceId])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 ProjectsClient ProjectsSettings)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable ProjectsClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (ProjectsClient/create ^ProjectsSettings (settings/build-settings ProjectsSettings #(ProjectsSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared ProjectsClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a ProjectsClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? ProjectsClient arg)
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
  {:gcp.compute.projects.core/client
   [:or
    {:gcp/key       :gcp.compute.projects.core/client
     :doc           "A ProjectsClient instance, or nil for the default client."
     :error/message "a ProjectsClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.ProjectsClient)
    :gcp.compute/Settings]

   :gcp.compute.projects.core/DisableXpnHostAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.disableXpnHostAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/DisableXpnHostAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/DisableXpnHostProjectRequest]]

   :gcp.compute.projects.core/DisableXpnResourceAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.disableXpnResourceAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/DisableXpnResourceAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/DisableXpnResourceProjectRequest]]

   :gcp.compute.projects.core/EnableXpnHostAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.enableXpnHostAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/EnableXpnHostAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/EnableXpnHostProjectRequest]]

   :gcp.compute.projects.core/EnableXpnResourceAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.enableXpnResourceAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/EnableXpnResourceAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/EnableXpnResourceProjectRequest]]

   :gcp.compute.projects.core/Get
   [:map {:closed true :doc "cmd definition for ProjectsClient.get"}
    [:op {:optional true} [:= :gcp.compute.projects.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/GetProjectRequest]]

   :gcp.compute.projects.core/GetXpnHost
   [:map {:closed true :doc "cmd definition for ProjectsClient.getXpnHost"}
    [:op {:optional true} [:= :gcp.compute.projects.core/GetXpnHost]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/GetXpnHostProjectRequest]]

   :gcp.compute.projects.core/GetXpnResources
   [:map {:closed true :doc "cmd definition for ProjectsClient.getXpnResources"}
    [:op {:optional true} [:= :gcp.compute.projects.core/GetXpnResources]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/GetXpnResourcesProjectsRequest]]

   :gcp.compute.projects.core/ListXpnHosts
   [:map {:closed true :doc "cmd definition for ProjectsClient.listXpnHosts"}
    [:op {:optional true} [:= :gcp.compute.projects.core/ListXpnHosts]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/ListXpnHostsProjectsRequest]]

   :gcp.compute.projects.core/MoveDiskAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.moveDiskAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/MoveDiskAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/MoveDiskProjectRequest]]

   :gcp.compute.projects.core/MoveInstanceAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.moveInstanceAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/MoveInstanceAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/MoveInstanceProjectRequest]]

   :gcp.compute.projects.core/SetCloudArmorTierAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.setCloudArmorTierAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/SetCloudArmorTierAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/SetCloudArmorTierProjectRequest]]

   :gcp.compute.projects.core/SetCommonInstanceMetadataAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.setCommonInstanceMetadataAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/SetCommonInstanceMetadataAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/SetCommonInstanceMetadataProjectRequest]]

   :gcp.compute.projects.core/SetDefaultNetworkTierAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.setDefaultNetworkTierAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/SetDefaultNetworkTierAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/SetDefaultNetworkTierProjectRequest]]

   :gcp.compute.projects.core/SetUsageExportBucketAsync
   [:map {:closed true :doc "cmd definition for ProjectsClient.setUsageExportBucketAsync"}
    [:op {:optional true} [:= :gcp.compute.projects.core/SetUsageExportBucketAsync]]
    [:client {:optional true} [:ref :gcp.compute.projects.core/client]]
    [:request :gcp.compute.v1/SetUsageExportBucketProjectRequest]]})

(g/include-registry! "gcp.compute.projects.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! DisableXpnHostAsync

(def ^:private DisableXpnHostAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/DisableXpnHostAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DisableXpnHostProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/DisableXpnHostProjectRequest]]]]})

(dwim/defdwim ->DisableXpnHostAsync
  {:facade    gcp.compute.projects/disable-xpn-host-async
   :cmd       :gcp.compute.projects.core/DisableXpnHostAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "disableXpnHostAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DisableXpnHostAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/DisableXpnHostAsync))
                    (cond-> {:op :gcp.compute.projects.core/DisableXpnHostAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/DisableXpnHostAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.disableXpnHostAsync cli (DisableXpnHostProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DisableXpnResourceAsync

(def ^:private DisableXpnResourceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/DisableXpnResourceAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DisableXpnResourceProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/DisableXpnResourceProjectRequest]]]]})

(dwim/defdwim ->DisableXpnResourceAsync
  {:facade    gcp.compute.projects/disable-xpn-resource-async
   :cmd       :gcp.compute.projects.core/DisableXpnResourceAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "disableXpnResourceAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DisableXpnResourceAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/DisableXpnResourceAsync))
                    (cond-> {:op :gcp.compute.projects.core/DisableXpnResourceAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/DisableXpnResourceAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.disableXpnResourceAsync cli (DisableXpnResourceProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! EnableXpnHostAsync

(def ^:private EnableXpnHostAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/EnableXpnHostAsync]]]
      [:request [:catn [:request :gcp.compute.v1/EnableXpnHostProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/EnableXpnHostProjectRequest]]]]})

(dwim/defdwim ->EnableXpnHostAsync
  {:facade    gcp.compute.projects/enable-xpn-host-async
   :cmd       :gcp.compute.projects.core/EnableXpnHostAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "enableXpnHostAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   EnableXpnHostAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/EnableXpnHostAsync))
                    (cond-> {:op :gcp.compute.projects.core/EnableXpnHostAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/EnableXpnHostAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.enableXpnHostAsync cli (EnableXpnHostProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! EnableXpnResourceAsync

(def ^:private EnableXpnResourceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/EnableXpnResourceAsync]]]
      [:request [:catn [:request :gcp.compute.v1/EnableXpnResourceProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/EnableXpnResourceProjectRequest]]]]})

(dwim/defdwim ->EnableXpnResourceAsync
  {:facade    gcp.compute.projects/enable-xpn-resource-async
   :cmd       :gcp.compute.projects.core/EnableXpnResourceAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "enableXpnResourceAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   EnableXpnResourceAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/EnableXpnResourceAsync))
                    (cond-> {:op :gcp.compute.projects.core/EnableXpnResourceAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/EnableXpnResourceAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.enableXpnResourceAsync cli (EnableXpnResourceProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetProjectRequest]]]
      [:project [:catn [:project :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/GetProjectRequest]]]
      [:client-project [:catn [:client :gcp.compute.projects.core/client] [:project :string]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.projects/get
   :cmd       :gcp.compute.projects.core/Get
   :group     :projects
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Project}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request project]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/Get))
                    (cond-> {:op :gcp.compute.projects.core/Get
                             :request (or request {:project project})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/Get [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (let [response (.get cli (GetProjectRequest/from-edn request))]
      (Project/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetXpnHost

(def ^:private GetXpnHost-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/GetXpnHost]]]
      [:request [:catn [:request :gcp.compute.v1/GetXpnHostProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/GetXpnHostProjectRequest]]]]})

(dwim/defdwim ->GetXpnHost
  {:facade    gcp.compute.projects/get-xpn-host
   :cmd       :gcp.compute.projects.core/GetXpnHost
   :group     :projects
   :semantics #{:sync :read-only}
   :java/method "getXpnHost"
   :returns   {:schema :gcp.compute.v1/Project}
   :arities   GetXpnHost-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/GetXpnHost))
                    (cond-> {:op :gcp.compute.projects.core/GetXpnHost
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/GetXpnHost [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (let [response (.getXpnHost cli (GetXpnHostProjectRequest/from-edn request))]
      (Project/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetXpnResources

(def ^:private GetXpnResources-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/GetXpnResources]]]
      [:request [:catn [:request :gcp.compute.v1/GetXpnResourcesProjectsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/GetXpnResourcesProjectsRequest]]]]})

(dwim/defdwim ->GetXpnResources
  {:facade    gcp.compute.projects/get-xpn-resources
   :cmd       :gcp.compute.projects.core/GetXpnResources
   :group     :projects
   :semantics #{:sync :read-only}
   :java/method "getXpnResources"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/XpnResourceId}
   :arities   GetXpnResources-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/GetXpnResources))
                    (cond-> {:op :gcp.compute.projects.core/GetXpnResources
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/GetXpnResources [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (let [^AbstractPagedListResponse response (.getXpnResources cli (GetXpnResourcesProjectsRequest/from-edn request))]
      (map XpnResourceId/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListXpnHosts

(def ^:private ListXpnHosts-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/ListXpnHosts]]]
      [:request [:catn [:request :gcp.compute.v1/ListXpnHostsProjectsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/ListXpnHostsProjectsRequest]]]]})

(dwim/defdwim ->ListXpnHosts
  {:facade    gcp.compute.projects/list-xpn-hosts
   :cmd       :gcp.compute.projects.core/ListXpnHosts
   :group     :projects
   :semantics #{:sync :read-only}
   :java/method "listXpnHosts"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Project}
   :arities   ListXpnHosts-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/ListXpnHosts))
                    (cond-> {:op :gcp.compute.projects.core/ListXpnHosts
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/ListXpnHosts [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (let [^AbstractPagedListResponse response (.listXpnHosts cli (ListXpnHostsProjectsRequest/from-edn request))]
      (map Project/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! MoveDiskAsync

(def ^:private MoveDiskAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/MoveDiskAsync]]]
      [:request [:catn [:request :gcp.compute.v1/MoveDiskProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/MoveDiskProjectRequest]]]]})

(dwim/defdwim ->MoveDiskAsync
  {:facade    gcp.compute.projects/move-disk-async
   :cmd       :gcp.compute.projects.core/MoveDiskAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "moveDiskAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   MoveDiskAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/MoveDiskAsync))
                    (cond-> {:op :gcp.compute.projects.core/MoveDiskAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/MoveDiskAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.moveDiskAsync cli (MoveDiskProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! MoveInstanceAsync

(def ^:private MoveInstanceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/MoveInstanceAsync]]]
      [:request [:catn [:request :gcp.compute.v1/MoveInstanceProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/MoveInstanceProjectRequest]]]]})

(dwim/defdwim ->MoveInstanceAsync
  {:facade    gcp.compute.projects/move-instance-async
   :cmd       :gcp.compute.projects.core/MoveInstanceAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "moveInstanceAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   MoveInstanceAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/MoveInstanceAsync))
                    (cond-> {:op :gcp.compute.projects.core/MoveInstanceAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/MoveInstanceAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.moveInstanceAsync cli (MoveInstanceProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetCloudArmorTierAsync

(def ^:private SetCloudArmorTierAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/SetCloudArmorTierAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetCloudArmorTierProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/SetCloudArmorTierProjectRequest]]]]})

(dwim/defdwim ->SetCloudArmorTierAsync
  {:facade    gcp.compute.projects/set-cloud-armor-tier-async
   :cmd       :gcp.compute.projects.core/SetCloudArmorTierAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "setCloudArmorTierAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetCloudArmorTierAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/SetCloudArmorTierAsync))
                    (cond-> {:op :gcp.compute.projects.core/SetCloudArmorTierAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/SetCloudArmorTierAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.setCloudArmorTierAsync cli (SetCloudArmorTierProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetCommonInstanceMetadataAsync

(def ^:private SetCommonInstanceMetadataAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/SetCommonInstanceMetadataAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetCommonInstanceMetadataProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/SetCommonInstanceMetadataProjectRequest]]]]})

(dwim/defdwim ->SetCommonInstanceMetadataAsync
  {:facade    gcp.compute.projects/set-common-instance-metadata-async
   :cmd       :gcp.compute.projects.core/SetCommonInstanceMetadataAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "setCommonInstanceMetadataAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetCommonInstanceMetadataAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/SetCommonInstanceMetadataAsync))
                    (cond-> {:op :gcp.compute.projects.core/SetCommonInstanceMetadataAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/SetCommonInstanceMetadataAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.setCommonInstanceMetadataAsync cli (SetCommonInstanceMetadataProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetDefaultNetworkTierAsync

(def ^:private SetDefaultNetworkTierAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/SetDefaultNetworkTierAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetDefaultNetworkTierProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/SetDefaultNetworkTierProjectRequest]]]]})

(dwim/defdwim ->SetDefaultNetworkTierAsync
  {:facade    gcp.compute.projects/set-default-network-tier-async
   :cmd       :gcp.compute.projects.core/SetDefaultNetworkTierAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "setDefaultNetworkTierAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetDefaultNetworkTierAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/SetDefaultNetworkTierAsync))
                    (cond-> {:op :gcp.compute.projects.core/SetDefaultNetworkTierAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/SetDefaultNetworkTierAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.setDefaultNetworkTierAsync cli (SetDefaultNetworkTierProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetUsageExportBucketAsync

(def ^:private SetUsageExportBucketAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.projects.core/SetUsageExportBucketAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetUsageExportBucketProjectRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.projects.core/client] [:request :gcp.compute.v1/SetUsageExportBucketProjectRequest]]]]})

(dwim/defdwim ->SetUsageExportBucketAsync
  {:facade    gcp.compute.projects/set-usage-export-bucket-async
   :cmd       :gcp.compute.projects.core/SetUsageExportBucketAsync
   :group     :projects
   :semantics #{:async :write}
   :java/method "setUsageExportBucketAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetUsageExportBucketAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.projects.core/SetUsageExportBucketAsync))
                    (cond-> {:op :gcp.compute.projects.core/SetUsageExportBucketAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.projects.core/SetUsageExportBucketAsync [{c :client :keys [request]}]
  (let [^ProjectsClient cli (client c)]
    (g/wrap-operation-future
      (.setUsageExportBucketAsync cli (SetUsageExportBucketProjectRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))
