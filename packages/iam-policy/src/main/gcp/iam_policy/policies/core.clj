(ns gcp.iam-policy.policies.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.foreign.com.google.api.gax.httpjson.longrunning :as longrunning]
   [gcp.iam-policy.PoliciesSettings :as PoliciesSettings]
   [gcp.iam-policy.v2.CreatePolicyRequest :as CreatePolicyRequest]
   [gcp.iam-policy.v2.DeletePolicyRequest :as DeletePolicyRequest]
   [gcp.iam-policy.v2.GetPolicyRequest :as GetPolicyRequest]
   [gcp.iam-policy.v2.ListPoliciesRequest :as ListPoliciesRequest]
   [gcp.iam-policy.v2.Policy :as Policy]
   [gcp.iam-policy.v2.UpdatePolicyRequest :as UpdatePolicyRequest])
  (:import
   (com.google.iam.v2 PoliciesClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a PoliciesClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? PoliciesClient arg)
         arg
         (or (get @*clients arg)
             (let [c (PoliciesClient/create (PoliciesSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.iam-policy.policies.core/client
   [:or
    {:gcp/key       :gcp.iam-policy.policies.core/client
     :doc           "A PoliciesClient instance, PoliciesSettings map/instance, or nil for the default client."
     :error/message "a PoliciesClient, PoliciesSettings, or nil for default"}
    (g/instance-schema com.google.iam.v2.PoliciesClient)
    :gcp.iam-policy/PoliciesSettings]

   :gcp.iam-policy.policies.core/CreatePolicyAsync
   [:map {:closed true :doc "cmd definition for PoliciesClient.createPolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.policies.core/CreatePolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.policies.core/client]]
    [:request :gcp.iam-policy.v2/CreatePolicyRequest]]

   :gcp.iam-policy.policies.core/DeletePolicyAsync
   [:map {:closed true :doc "cmd definition for PoliciesClient.deletePolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.policies.core/DeletePolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.policies.core/client]]
    [:request :gcp.iam-policy.v2/DeletePolicyRequest]]

   :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient
   [:map {:closed true :doc "cmd definition for PoliciesClient.getHttpJsonOperationsClient"}
    [:op {:optional true} [:= :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient]]
    [:client {:optional true} [:ref :gcp.iam-policy.policies.core/client]]]

   :gcp.iam-policy.policies.core/GetOperationsClient
   [:map {:closed true :doc "cmd definition for PoliciesClient.getOperationsClient"}
    [:op {:optional true} [:= :gcp.iam-policy.policies.core/GetOperationsClient]]
    [:client {:optional true} [:ref :gcp.iam-policy.policies.core/client]]]

   :gcp.iam-policy.policies.core/GetPolicy
   [:map {:closed true :doc "cmd definition for PoliciesClient.getPolicy"}
    [:op {:optional true} [:= :gcp.iam-policy.policies.core/GetPolicy]]
    [:client {:optional true} [:ref :gcp.iam-policy.policies.core/client]]
    [:request :gcp.iam-policy.v2/GetPolicyRequest]]

   :gcp.iam-policy.policies.core/ListPolicies
   [:map {:closed true :doc "cmd definition for PoliciesClient.listPolicies"}
    [:op {:optional true} [:= :gcp.iam-policy.policies.core/ListPolicies]]
    [:client {:optional true} [:ref :gcp.iam-policy.policies.core/client]]
    [:request :gcp.iam-policy.v2/ListPoliciesRequest]]

   :gcp.iam-policy.policies.core/UpdatePolicyAsync
   [:map {:closed true :doc "cmd definition for PoliciesClient.updatePolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.policies.core/UpdatePolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.policies.core/client]]
    [:request :gcp.iam-policy.v2/UpdatePolicyRequest]]})

(g/include-registry! "gcp.iam-policy.policies.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreatePolicyAsync

(def ^:private CreatePolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policies.core/CreatePolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v2/CreatePolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policies.core/client] [:request :gcp.iam-policy.v2/CreatePolicyRequest]]]]})

(dwim/defdwim ->CreatePolicyAsync
  {:facade    gcp.iam-policy.policies/create-policy-async
   :cmd       :gcp.iam-policy.policies.core/CreatePolicyAsync
   :arities   CreatePolicyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.policies.core/CreatePolicyAsync))
                    (cond-> {:op :gcp.iam-policy.policies.core/CreatePolicyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policies.core/CreatePolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createPolicyAsync cli (CreatePolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v2.Policy com.google.iam.v2.PolicyOperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! DeletePolicyAsync

(def ^:private DeletePolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policies.core/DeletePolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v2/DeletePolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policies.core/client] [:request :gcp.iam-policy.v2/DeletePolicyRequest]]]]})

(dwim/defdwim ->DeletePolicyAsync
  {:facade    gcp.iam-policy.policies/delete-policy-async
   :cmd       :gcp.iam-policy.policies.core/DeletePolicyAsync
   :arities   DeletePolicyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.policies.core/DeletePolicyAsync))
                    (cond-> {:op :gcp.iam-policy.policies.core/DeletePolicyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policies.core/DeletePolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deletePolicyAsync cli (DeletePolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v2.Policy com.google.iam.v2.PolicyOperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetHttpJsonOperationsClient

(def ^:private GetHttpJsonOperationsClient-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient]]]
      [:client [:catn [:client :gcp.iam-policy.policies.core/client]]]]})

(dwim/defdwim ->GetHttpJsonOperationsClient
  {:facade    gcp.iam-policy.policies/get-http-json-operations-client
   :cmd       :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient
   :arities   GetHttpJsonOperationsClient-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient))
                    (cond-> {:op :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient [{c :client}]
  (let [cli (client c)
        response (.getHttpJsonOperationsClient cli)]
    (longrunning/OperationsClient-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetOperationsClient

(def ^:private GetOperationsClient-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policies.core/GetOperationsClient]]]
      [:client [:catn [:client :gcp.iam-policy.policies.core/client]]]]})

(dwim/defdwim ->GetOperationsClient
  {:facade    gcp.iam-policy.policies/get-operations-client
   :cmd       :gcp.iam-policy.policies.core/GetOperationsClient
   :arities   GetOperationsClient-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.policies.core/GetOperationsClient))
                    (cond-> {:op :gcp.iam-policy.policies.core/GetOperationsClient}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policies.core/GetOperationsClient [{c :client}]
  (let [cli (client c)
        response (.getOperationsClient cli)]
    ;; Returns com.google.longrunning.OperationsClient handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetPolicy

(def ^:private GetPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policies.core/GetPolicy]]]
      [:request [:catn [:request :gcp.iam-policy.v2/GetPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policies.core/client] [:request :gcp.iam-policy.v2/GetPolicyRequest]]]]})

(dwim/defdwim ->GetPolicy
  {:facade    gcp.iam-policy.policies/get-policy
   :cmd       :gcp.iam-policy.policies.core/GetPolicy
   :arities   GetPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.policies.core/GetPolicy))
                    (cond-> {:op :gcp.iam-policy.policies.core/GetPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policies.core/GetPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getPolicy cli (GetPolicyRequest/from-edn request))]
    (Policy/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListPolicies

(def ^:private ListPolicies-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policies.core/ListPolicies]]]
      [:request [:catn [:request :gcp.iam-policy.v2/ListPoliciesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policies.core/client] [:request :gcp.iam-policy.v2/ListPoliciesRequest]]]]})

(dwim/defdwim ->ListPolicies
  {:facade    gcp.iam-policy.policies/list-policies
   :cmd       :gcp.iam-policy.policies.core/ListPolicies
   :arities   ListPolicies-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.policies.core/ListPolicies))
                    (cond-> {:op :gcp.iam-policy.policies.core/ListPolicies
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policies.core/ListPolicies [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listPolicies cli (ListPoliciesRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdatePolicyAsync

(def ^:private UpdatePolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policies.core/UpdatePolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v2/UpdatePolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policies.core/client] [:request :gcp.iam-policy.v2/UpdatePolicyRequest]]]]})

(dwim/defdwim ->UpdatePolicyAsync
  {:facade    gcp.iam-policy.policies/update-policy-async
   :cmd       :gcp.iam-policy.policies.core/UpdatePolicyAsync
   :arities   UpdatePolicyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.iam-policy.policies.core/UpdatePolicyAsync))
                    (cond-> {:op :gcp.iam-policy.policies.core/UpdatePolicyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policies.core/UpdatePolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updatePolicyAsync cli (UpdatePolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v2.Policy com.google.iam.v2.PolicyOperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))
