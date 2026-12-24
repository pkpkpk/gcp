(ns gcp.iam-policy.access-policies.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.foreign.com.google.api.gax.httpjson.longrunning :as longrunning]
   [gcp.iam-policy.AccessPoliciesSettings :as AccessPoliciesSettings]
   [gcp.iam-policy.v3.AccessPolicy :as AccessPolicy]
   [gcp.iam-policy.v3.CreateAccessPolicyRequest :as CreateAccessPolicyRequest]
   [gcp.iam-policy.v3.DeleteAccessPolicyRequest :as DeleteAccessPolicyRequest]
   [gcp.iam-policy.v3.GetAccessPolicyRequest :as GetAccessPolicyRequest]
   [gcp.iam-policy.v3.ListAccessPoliciesRequest :as ListAccessPoliciesRequest]
   [gcp.iam-policy.v3.SearchAccessPolicyBindingsRequest :as SearchAccessPolicyBindingsRequest]
   [gcp.iam-policy.v3.UpdateAccessPolicyRequest :as UpdateAccessPolicyRequest])
  (:import
   (com.google.iam.v3 AccessPoliciesClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a AccessPoliciesClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? AccessPoliciesClient arg)
         arg
         (or (get @*clients arg)
             (let [c (AccessPoliciesClient/create (AccessPoliciesSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.iam-policy.access-policies.core/client
   [:or
    {:gcp/key       :gcp.iam-policy.access-policies.core/client
     :doc           "A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client."
     :error/message "a AccessPoliciesClient, AccessPoliciesSettings, or nil for default"}
    (g/instance-schema com.google.iam.v3.AccessPoliciesClient)
    :gcp.iam-policy/AccessPoliciesSettings]

   :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync
   [:map {:closed true :doc "cmd definition for AccessPoliciesClient.createAccessPolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.access-policies.core/client]]
    [:request :gcp.iam-policy.v3/CreateAccessPolicyRequest]]

   :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync
   [:map {:closed true :doc "cmd definition for AccessPoliciesClient.deleteAccessPolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.access-policies.core/client]]
    [:request :gcp.iam-policy.v3/DeleteAccessPolicyRequest]]

   :gcp.iam-policy.access-policies.core/GetAccessPolicy
   [:map {:closed true :doc "cmd definition for AccessPoliciesClient.getAccessPolicy"}
    [:op {:optional true} [:= :gcp.iam-policy.access-policies.core/GetAccessPolicy]]
    [:client {:optional true} [:ref :gcp.iam-policy.access-policies.core/client]]
    [:request :gcp.iam-policy.v3/GetAccessPolicyRequest]]

   :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient
   [:map {:closed true :doc "cmd definition for AccessPoliciesClient.getHttpJsonOperationsClient"}
    [:op {:optional true} [:= :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient]]
    [:client {:optional true} [:ref :gcp.iam-policy.access-policies.core/client]]]

   :gcp.iam-policy.access-policies.core/GetOperationsClient
   [:map {:closed true :doc "cmd definition for AccessPoliciesClient.getOperationsClient"}
    [:op {:optional true} [:= :gcp.iam-policy.access-policies.core/GetOperationsClient]]
    [:client {:optional true} [:ref :gcp.iam-policy.access-policies.core/client]]]

   :gcp.iam-policy.access-policies.core/ListAccessPolicies
   [:map {:closed true :doc "cmd definition for AccessPoliciesClient.listAccessPolicies"}
    [:op {:optional true} [:= :gcp.iam-policy.access-policies.core/ListAccessPolicies]]
    [:client {:optional true} [:ref :gcp.iam-policy.access-policies.core/client]]
    [:request :gcp.iam-policy.v3/ListAccessPoliciesRequest]]

   :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings
   [:map {:closed true :doc "cmd definition for AccessPoliciesClient.searchAccessPolicyBindings"}
    [:op {:optional true} [:= :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings]]
    [:client {:optional true} [:ref :gcp.iam-policy.access-policies.core/client]]
    [:request :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest]]

   :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync
   [:map {:closed true :doc "cmd definition for AccessPoliciesClient.updateAccessPolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.access-policies.core/client]]
    [:request :gcp.iam-policy.v3/UpdateAccessPolicyRequest]]})

(g/include-registry! "gcp.iam-policy.access-policies.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreateAccessPolicyAsync

(def ^:private CreateAccessPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/CreateAccessPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/CreateAccessPolicyRequest]]]]})

(dwim/defdwim ->CreateAccessPolicyAsync
  {:facade    gcp.iam-policy.access-policies/create-access-policy-async
   :cmd       :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync
   :arities   CreateAccessPolicyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync))
                    (cond-> {:op :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createAccessPolicyAsync cli (CreateAccessPolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v3.AccessPolicy com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteAccessPolicyAsync

(def ^:private DeleteAccessPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/DeleteAccessPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/DeleteAccessPolicyRequest]]]]})

(dwim/defdwim ->DeleteAccessPolicyAsync
  {:facade    gcp.iam-policy.access-policies/delete-access-policy-async
   :cmd       :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync
   :arities   DeleteAccessPolicyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync))
                    (cond-> {:op :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deleteAccessPolicyAsync cli (DeleteAccessPolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.protobuf.Empty com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetAccessPolicy

(def ^:private GetAccessPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/GetAccessPolicy]]]
      [:request [:catn [:request :gcp.iam-policy.v3/GetAccessPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/GetAccessPolicyRequest]]]]})

(dwim/defdwim ->GetAccessPolicy
  {:facade    gcp.iam-policy.access-policies/get-access-policy
   :cmd       :gcp.iam-policy.access-policies.core/GetAccessPolicy
   :arities   GetAccessPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/GetAccessPolicy))
                    (cond-> {:op :gcp.iam-policy.access-policies.core/GetAccessPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/GetAccessPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getAccessPolicy cli (GetAccessPolicyRequest/from-edn request))]
    (AccessPolicy/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetHttpJsonOperationsClient

(def ^:private GetHttpJsonOperationsClient-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient]]]
      [:client [:catn [:client :gcp.iam-policy.access-policies.core/client]]]]})

(dwim/defdwim ->GetHttpJsonOperationsClient
  {:facade    gcp.iam-policy.access-policies/get-http-json-operations-client
   :cmd       :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient
   :arities   GetHttpJsonOperationsClient-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient))
                    (cond-> {:op :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient [{c :client}]
  (let [cli (client c)
        response (.getHttpJsonOperationsClient cli)]
    (longrunning/OperationsClient-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetOperationsClient

(def ^:private GetOperationsClient-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/GetOperationsClient]]]
      [:client [:catn [:client :gcp.iam-policy.access-policies.core/client]]]]})

(dwim/defdwim ->GetOperationsClient
  {:facade    gcp.iam-policy.access-policies/get-operations-client
   :cmd       :gcp.iam-policy.access-policies.core/GetOperationsClient
   :arities   GetOperationsClient-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/GetOperationsClient))
                    (cond-> {:op :gcp.iam-policy.access-policies.core/GetOperationsClient}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/GetOperationsClient [{c :client}]
  (let [cli (client c)
        response (.getOperationsClient cli)]
    ;; Returns com.google.longrunning.OperationsClient handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! ListAccessPolicies

(def ^:private ListAccessPolicies-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/ListAccessPolicies]]]
      [:request [:catn [:request :gcp.iam-policy.v3/ListAccessPoliciesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/ListAccessPoliciesRequest]]]]})

(dwim/defdwim ->ListAccessPolicies
  {:facade    gcp.iam-policy.access-policies/list-access-policies
   :cmd       :gcp.iam-policy.access-policies.core/ListAccessPolicies
   :arities   ListAccessPolicies-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/ListAccessPolicies))
                    (cond-> {:op :gcp.iam-policy.access-policies.core/ListAccessPolicies
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/ListAccessPolicies [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listAccessPolicies cli (ListAccessPoliciesRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SearchAccessPolicyBindings

(def ^:private SearchAccessPolicyBindings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings]]]
      [:request [:catn [:request :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest]]]]})

(dwim/defdwim ->SearchAccessPolicyBindings
  {:facade    gcp.iam-policy.access-policies/search-access-policy-bindings
   :cmd       :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings
   :arities   SearchAccessPolicyBindings-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings))
                    (cond-> {:op :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.searchAccessPolicyBindings cli (SearchAccessPolicyBindingsRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateAccessPolicyAsync

(def ^:private UpdateAccessPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/UpdateAccessPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/UpdateAccessPolicyRequest]]]]})

(dwim/defdwim ->UpdateAccessPolicyAsync
  {:facade    gcp.iam-policy.access-policies/update-access-policy-async
   :cmd       :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync
   :arities   UpdateAccessPolicyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync))
                    (cond-> {:op :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateAccessPolicyAsync cli (UpdateAccessPolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v3.AccessPolicy com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))
