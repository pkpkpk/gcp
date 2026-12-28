(ns gcp.run.services.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.iam.v1 :as v1]
   [gcp.global :as g]
   [gcp.run.ServicesSettings :as ServicesSettings]
   [gcp.run.v2.CreateServiceRequest :as CreateServiceRequest]
   [gcp.run.v2.DeleteServiceRequest :as DeleteServiceRequest]
   [gcp.run.v2.GetServiceRequest :as GetServiceRequest]
   [gcp.run.v2.ListServicesRequest :as ListServicesRequest]
   [gcp.run.v2.Service :as Service]
   [gcp.run.v2.UpdateServiceRequest :as UpdateServiceRequest])
  (:import
   (com.google.cloud.run.v2 ServicesClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a ServicesClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? ServicesClient arg)
         arg
         (or (get @*clients arg)
             (let [c (ServicesClient/create (ServicesSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.services.core/client
   [:or
    {:gcp/key       :gcp.run.services.core/client
     :doc           "A ServicesClient instance, ServicesSettings map/instance, or nil for the default client."
     :error/message "a ServicesClient, ServicesSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.ServicesClient)
    :gcp.run/ServicesSettings]

   :gcp.run.services.core/CreateServiceAsync
   [:map {:closed true :doc "cmd definition for ServicesClient.createServiceAsync"}
    [:op {:optional true} [:= :gcp.run.services.core/CreateServiceAsync]]
    [:client {:optional true} [:ref :gcp.run.services.core/client]]
    [:request :gcp.run.v2/CreateServiceRequest]]

   :gcp.run.services.core/DeleteServiceAsync
   [:map {:closed true :doc "cmd definition for ServicesClient.deleteServiceAsync"}
    [:op {:optional true} [:= :gcp.run.services.core/DeleteServiceAsync]]
    [:client {:optional true} [:ref :gcp.run.services.core/client]]
    [:request :gcp.run.v2/DeleteServiceRequest]]

   :gcp.run.services.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for ServicesClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.run.services.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.run.services.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.run.services.core/GetService
   [:map {:closed true :doc "cmd definition for ServicesClient.getService"}
    [:op {:optional true} [:= :gcp.run.services.core/GetService]]
    [:client {:optional true} [:ref :gcp.run.services.core/client]]
    [:request :gcp.run.v2/GetServiceRequest]]

   :gcp.run.services.core/ListServices
   [:map {:closed true :doc "cmd definition for ServicesClient.listServices"}
    [:op {:optional true} [:= :gcp.run.services.core/ListServices]]
    [:client {:optional true} [:ref :gcp.run.services.core/client]]
    [:request :gcp.run.v2/ListServicesRequest]]

   :gcp.run.services.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for ServicesClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.run.services.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.run.services.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.run.services.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for ServicesClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.run.services.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.run.services.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.run.services.core/UpdateServiceAsync
   [:map {:closed true :doc "cmd definition for ServicesClient.updateServiceAsync"}
    [:op {:optional true} [:= :gcp.run.services.core/UpdateServiceAsync]]
    [:client {:optional true} [:ref :gcp.run.services.core/client]]
    [:request :gcp.run.v2/UpdateServiceRequest]]})

(g/include-registry! "gcp.run.services.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreateServiceAsync

(def ^:private CreateServiceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.services.core/CreateServiceAsync]]]
      [:request [:catn [:request :gcp.run.v2/CreateServiceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.services.core/client] [:request :gcp.run.v2/CreateServiceRequest]]]]})

(dwim/defdwim ->CreateServiceAsync
  {:facade      gcp.run.services/create-service-async
   :cmd         :gcp.run.services.core/CreateServiceAsync
   :group       :services
   :semantics   #{:async :create}
   :returns     {:schema :gcp.run.v2/Service :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Service)"}
   :java/method {:class "com.google.cloud.run.v2.ServicesClient" :method "createServiceAsync"}
   :arities     CreateServiceAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.services.core/CreateServiceAsync))
                      (cond-> {:op      :gcp.run.services.core/CreateServiceAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.services.core/CreateServiceAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.createServiceAsync cli (CreateServiceRequest/from-edn request))
      Service/to-edn
      Service/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteServiceAsync

(def ^:private DeleteServiceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.services.core/DeleteServiceAsync]]]
      [:request [:catn [:request :gcp.run.v2/DeleteServiceRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.services.core/client] [:request :gcp.run.v2/DeleteServiceRequest]]]
      [:client-name [:catn [:client :gcp.run.services.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteServiceAsync
  {:facade      gcp.run.services/delete-service-async
   :cmd         :gcp.run.services.core/DeleteServiceAsync
   :group       :services
   :semantics   #{:async :destructive}
   :returns     {:schema :gcp.run.v2/Service :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Service)"}
   :java/method {:class "com.google.cloud.run.v2.ServicesClient" :method "deleteServiceAsync"}
   :arities     DeleteServiceAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.services.core/DeleteServiceAsync))
                      (cond-> {:op      :gcp.run.services.core/DeleteServiceAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.services.core/DeleteServiceAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteServiceAsync cli (DeleteServiceRequest/from-edn request))
      Service/to-edn
      Service/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.services.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:resource [:catn [:resource :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.services.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-resource [:catn [:client :gcp.run.services.core/client] [:resource :string]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade      gcp.run.services/get-iam-policy
   :cmd         :gcp.run.services.core/GetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.run.v2.ServicesClient" :method "getIamPolicy"}
   :arities     GetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request resource]}]
                  (or (some-> cmd (assoc :op :gcp.run.services.core/GetIamPolicy))
                      (cond-> {:op      :gcp.run.services.core/GetIamPolicy
                               :request (or request {:resource resource})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.services.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli (v1/GetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetService

(def ^:private GetService-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.services.core/GetService]]]
      [:request [:catn [:request :gcp.run.v2/GetServiceRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.services.core/client] [:request :gcp.run.v2/GetServiceRequest]]]
      [:client-name [:catn [:client :gcp.run.services.core/client] [:name :string]]]]})

(dwim/defdwim ->GetService
  {:facade      gcp.run.services/get-service
   :cmd         :gcp.run.services.core/GetService
   :group       :services
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.run.v2/Service}
   :java/method {:class "com.google.cloud.run.v2.ServicesClient" :method "getService"}
   :arities     GetService-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.services.core/GetService))
                      (cond-> {:op      :gcp.run.services.core/GetService
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.services.core/GetService [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getService cli (GetServiceRequest/from-edn request))]
    (Service/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListServices

(def ^:private ListServices-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.services.core/ListServices]]]
      [:request [:catn [:request :gcp.run.v2/ListServicesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.services.core/client] [:request :gcp.run.v2/ListServicesRequest]]]
      [:client-parent [:catn [:client :gcp.run.services.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListServices
  {:facade      gcp.run.services/list-services
   :cmd         :gcp.run.services.core/ListServices
   :group       :services
   :semantics   #{:lazy :read-only}
   :returns     {:lazy-seq :gcp.run.v2/Service}
   :java/method {:class "com.google.cloud.run.v2.ServicesClient" :method "listServices"}
   :arities     ListServices-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.run.services.core/ListServices))
                      (cond-> {:op      :gcp.run.services.core/ListServices
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.services.core/ListServices [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listServices cli (ListServicesRequest/from-edn request))]
    (map Service/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.services.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.services.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade      gcp.run.services/set-iam-policy
   :cmd         :gcp.run.services.core/SetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :update :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.run.v2.ServicesClient" :method "setIamPolicy"}
   :arities     SetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.services.core/SetIamPolicy))
                      (cond-> {:op      :gcp.run.services.core/SetIamPolicy
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.services.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli (v1/SetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.services.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.services.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade      gcp.run.services/test-iam-permissions
   :cmd         :gcp.run.services.core/TestIamPermissions
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
   :java/method {:class "com.google.cloud.run.v2.ServicesClient" :method "testIamPermissions"}
   :arities     TestIamPermissions-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.services.core/TestIamPermissions))
                      (cond-> {:op      :gcp.run.services.core/TestIamPermissions
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.services.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli (v1/TestIamPermissionsRequest-from-edn request))]
    (v1/TestIamPermissionsResponse-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateServiceAsync

(def ^:private UpdateServiceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.services.core/UpdateServiceAsync]]]
      [:request [:catn [:request :gcp.run.v2/UpdateServiceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.services.core/client] [:request :gcp.run.v2/UpdateServiceRequest]]]]})

(dwim/defdwim ->UpdateServiceAsync
  {:facade      gcp.run.services/update-service-async
   :cmd         :gcp.run.services.core/UpdateServiceAsync
   :group       :services
   :semantics   #{:async :update}
   :returns     {:schema :gcp.run.v2/Service :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Service)"}
   :java/method {:class "com.google.cloud.run.v2.ServicesClient" :method "updateServiceAsync"}
   :arities     UpdateServiceAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.services.core/UpdateServiceAsync))
                      (cond-> {:op      :gcp.run.services.core/UpdateServiceAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.services.core/UpdateServiceAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.updateServiceAsync cli (UpdateServiceRequest/from-edn request))
      Service/to-edn
      Service/to-edn)))
