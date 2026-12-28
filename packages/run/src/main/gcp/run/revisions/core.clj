(ns gcp.run.revisions.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.run.RevisionsSettings :as RevisionsSettings]
   [gcp.run.v2.DeleteRevisionRequest :as DeleteRevisionRequest]
   [gcp.run.v2.GetRevisionRequest :as GetRevisionRequest]
   [gcp.run.v2.ListRevisionsRequest :as ListRevisionsRequest]
   [gcp.run.v2.Revision :as Revision])
  (:import
   (com.google.cloud.run.v2 RevisionsClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a RevisionsClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? RevisionsClient arg)
         arg
         (or (get @*clients arg)
             (let [c (RevisionsClient/create (RevisionsSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.revisions.core/client
   [:or
    {:gcp/key       :gcp.run.revisions.core/client
     :doc           "A RevisionsClient instance, RevisionsSettings map/instance, or nil for the default client."
     :error/message "a RevisionsClient, RevisionsSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.RevisionsClient)
    :gcp.run/RevisionsSettings]

   :gcp.run.revisions.core/DeleteRevisionAsync
   [:map {:closed true :doc "cmd definition for RevisionsClient.deleteRevisionAsync"}
    [:op {:optional true} [:= :gcp.run.revisions.core/DeleteRevisionAsync]]
    [:client {:optional true} [:ref :gcp.run.revisions.core/client]]
    [:request :gcp.run.v2/DeleteRevisionRequest]]

   :gcp.run.revisions.core/GetRevision
   [:map {:closed true :doc "cmd definition for RevisionsClient.getRevision"}
    [:op {:optional true} [:= :gcp.run.revisions.core/GetRevision]]
    [:client {:optional true} [:ref :gcp.run.revisions.core/client]]
    [:request :gcp.run.v2/GetRevisionRequest]]

   :gcp.run.revisions.core/ListRevisions
   [:map {:closed true :doc "cmd definition for RevisionsClient.listRevisions"}
    [:op {:optional true} [:= :gcp.run.revisions.core/ListRevisions]]
    [:client {:optional true} [:ref :gcp.run.revisions.core/client]]
    [:request :gcp.run.v2/ListRevisionsRequest]]})

(g/include-registry! "gcp.run.revisions.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteRevisionAsync

(def ^:private DeleteRevisionAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.revisions.core/DeleteRevisionAsync]]]
      [:request [:catn [:request :gcp.run.v2/DeleteRevisionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.revisions.core/client] [:request :gcp.run.v2/DeleteRevisionRequest]]]
      [:client-name [:catn [:client :gcp.run.revisions.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteRevisionAsync
  {:facade      gcp.run.revisions/delete-revision-async
   :cmd         :gcp.run.revisions.core/DeleteRevisionAsync
   :group       :revisions
   :semantics   #{:async :destructive}
   :returns     {:schema :gcp.run.v2/Revision :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Revision)"}
   :java/method {:class "com.google.cloud.run.v2.RevisionsClient" :method "deleteRevisionAsync"}
   :arities     DeleteRevisionAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.revisions.core/DeleteRevisionAsync))
                      (cond-> {:op      :gcp.run.revisions.core/DeleteRevisionAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.revisions.core/DeleteRevisionAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteRevisionAsync cli (DeleteRevisionRequest/from-edn request))
      Revision/to-edn
      Revision/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetRevision

(def ^:private GetRevision-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.revisions.core/GetRevision]]]
      [:request [:catn [:request :gcp.run.v2/GetRevisionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.revisions.core/client] [:request :gcp.run.v2/GetRevisionRequest]]]
      [:client-name [:catn [:client :gcp.run.revisions.core/client] [:name :string]]]]})

(dwim/defdwim ->GetRevision
  {:facade      gcp.run.revisions/get-revision
   :cmd         :gcp.run.revisions.core/GetRevision
   :group       :revisions
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.run.v2/Revision}
   :java/method {:class "com.google.cloud.run.v2.RevisionsClient" :method "getRevision"}
   :arities     GetRevision-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.revisions.core/GetRevision))
                      (cond-> {:op      :gcp.run.revisions.core/GetRevision
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.revisions.core/GetRevision [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getRevision cli (GetRevisionRequest/from-edn request))]
    (Revision/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListRevisions

(def ^:private ListRevisions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.revisions.core/ListRevisions]]]
      [:request [:catn [:request :gcp.run.v2/ListRevisionsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.revisions.core/client] [:request :gcp.run.v2/ListRevisionsRequest]]]
      [:client-parent [:catn [:client :gcp.run.revisions.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListRevisions
  {:facade      gcp.run.revisions/list-revisions
   :cmd         :gcp.run.revisions.core/ListRevisions
   :group       :revisions
   :semantics   #{:lazy :read-only}
   :returns     {:lazy-seq :gcp.run.v2/Revision}
   :java/method {:class "com.google.cloud.run.v2.RevisionsClient" :method "listRevisions"}
   :arities     ListRevisions-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.run.revisions.core/ListRevisions))
                      (cond-> {:op      :gcp.run.revisions.core/ListRevisions
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.revisions.core/ListRevisions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listRevisions cli (ListRevisionsRequest/from-edn request))]
    (map Revision/to-edn (seq (.iterateAll response)))))
