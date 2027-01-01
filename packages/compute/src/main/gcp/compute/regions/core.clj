(ns gcp.compute.regions.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.GetRegionRequest :as GetRegionRequest]
   [gcp.compute.v1.ListRegionsRequest :as ListRegionsRequest]
   [gcp.compute.v1.Region :as Region])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 RegionsClient RegionsSettings)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable RegionsClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (RegionsClient/create ^RegionsSettings (settings/build-settings RegionsSettings #(RegionsSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared RegionsClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a RegionsClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? RegionsClient arg)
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
  {:gcp.compute.regions.core/client
   [:or
    {:gcp/key       :gcp.compute.regions.core/client
     :doc           "A RegionsClient instance, or nil for the default client."
     :error/message "a RegionsClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.RegionsClient)
    :gcp.compute/Settings]

   :gcp.compute.regions.core/Get
   [:map {:closed true :doc "cmd definition for RegionsClient.get"}
    [:op {:optional true} [:= :gcp.compute.regions.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.regions.core/client]]
    [:request :gcp.compute.v1/GetRegionRequest]]

   :gcp.compute.regions.core/List
   [:map {:closed true :doc "cmd definition for RegionsClient.list"}
    [:op {:optional true} [:= :gcp.compute.regions.core/List]]
    [:client {:optional true} [:ref :gcp.compute.regions.core/client]]
    [:request :gcp.compute.v1/ListRegionsRequest]]})

(g/include-registry! "gcp.compute.regions.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.regions.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetRegionRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.regions.core/client] [:request :gcp.compute.v1/GetRegionRequest]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.regions/get
   :cmd       :gcp.compute.regions.core/Get
   :group     :regions
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Region}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.regions.core/Get))
                    (cond-> {:op :gcp.compute.regions.core/Get
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.regions.core/Get [{c :client :keys [request]}]
  (let [^RegionsClient cli (client c)]
    (let [response (.get cli (GetRegionRequest/from-edn request))]
      (Region/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.regions.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListRegionsRequest]]]
      [:project [:catn [:project :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.regions.core/client] [:request :gcp.compute.v1/ListRegionsRequest]]]
      [:client-project [:catn [:client :gcp.compute.regions.core/client] [:project :string]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.regions/list
   :cmd       :gcp.compute.regions.core/List
   :group     :regions
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Region}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request project]}]
                (or (some-> cmd (assoc :op :gcp.compute.regions.core/List))
                    (cond-> {:op :gcp.compute.regions.core/List
                             :request (or request {:project project})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.regions.core/List [{c :client :keys [request]}]
  (let [^RegionsClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListRegionsRequest/from-edn request))]
      (map Region/to-edn (seq (.iterateAll response))))))
