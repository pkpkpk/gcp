(ns gcp.compute.zones.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.GetZoneRequest :as GetZoneRequest]
   [gcp.compute.v1.ListZonesRequest :as ListZonesRequest]
   [gcp.compute.v1.Zone :as Zone])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 ZonesClient ZonesSettings)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable ZonesClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (ZonesClient/create ^ZonesSettings (settings/build-settings ZonesSettings #(ZonesSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared ZonesClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a ZonesClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? ZonesClient arg)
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
  {:gcp.compute.zones.core/client
   [:or
    {:gcp/key       :gcp.compute.zones.core/client
     :doc           "A ZonesClient instance, or nil for the default client."
     :error/message "a ZonesClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.ZonesClient)
    :gcp.compute/Settings]

   :gcp.compute.zones.core/Get
   [:map {:closed true :doc "cmd definition for ZonesClient.get"}
    [:op {:optional true} [:= :gcp.compute.zones.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.zones.core/client]]
    [:request :gcp.compute.v1/GetZoneRequest]]

   :gcp.compute.zones.core/List
   [:map {:closed true :doc "cmd definition for ZonesClient.list"}
    [:op {:optional true} [:= :gcp.compute.zones.core/List]]
    [:client {:optional true} [:ref :gcp.compute.zones.core/client]]
    [:request :gcp.compute.v1/ListZonesRequest]]})

(g/include-registry! "gcp.compute.zones.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.zones.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetZoneRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.zones.core/client] [:request :gcp.compute.v1/GetZoneRequest]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.zones/get
   :cmd       :gcp.compute.zones.core/Get
   :group     :zones
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Zone}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.zones.core/Get))
                    (cond-> {:op :gcp.compute.zones.core/Get
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.zones.core/Get [{c :client :keys [request]}]
  (let [^ZonesClient cli (client c)]
    (let [response (.get cli (GetZoneRequest/from-edn request))]
      (Zone/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.zones.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListZonesRequest]]]
      [:project [:catn [:project :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.zones.core/client] [:request :gcp.compute.v1/ListZonesRequest]]]
      [:client-project [:catn [:client :gcp.compute.zones.core/client] [:project :string]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.zones/list
   :cmd       :gcp.compute.zones.core/List
   :group     :zones
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Zone}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request project]}]
                (or (some-> cmd (assoc :op :gcp.compute.zones.core/List))
                    (cond-> {:op :gcp.compute.zones.core/List
                             :request (or request {:project project})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.zones.core/List [{c :client :keys [request]}]
  (let [^ZonesClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListZonesRequest/from-edn request))]
      (map Zone/to-edn (seq (.iterateAll response))))))
