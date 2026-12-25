(ns gcp.iam-policy.principal-access-boundary-policies.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.iam-policy.PrincipalAccessBoundaryPoliciesSettings :as PrincipalAccessBoundaryPoliciesSettings]
   [gcp.iam-policy.v3.CreatePrincipalAccessBoundaryPolicyRequest :as CreatePrincipalAccessBoundaryPolicyRequest]
   [gcp.iam-policy.v3.DeletePrincipalAccessBoundaryPolicyRequest :as DeletePrincipalAccessBoundaryPolicyRequest]
   [gcp.iam-policy.v3.GetPrincipalAccessBoundaryPolicyRequest :as GetPrincipalAccessBoundaryPolicyRequest]
   [gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesRequest :as ListPrincipalAccessBoundaryPoliciesRequest]
   [gcp.iam-policy.v3.PolicyBinding :as PolicyBinding]
   [gcp.iam-policy.v3.PrincipalAccessBoundaryPolicy :as PrincipalAccessBoundaryPolicy]
   [gcp.iam-policy.v3.SearchPrincipalAccessBoundaryPolicyBindingsRequest :as SearchPrincipalAccessBoundaryPolicyBindingsRequest]
   [gcp.iam-policy.v3.UpdatePrincipalAccessBoundaryPolicyRequest :as UpdatePrincipalAccessBoundaryPolicyRequest])
  (:import
   (com.google.iam.v3 PrincipalAccessBoundaryPoliciesClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a PrincipalAccessBoundaryPoliciesClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? PrincipalAccessBoundaryPoliciesClient arg)
         arg
         (or (get @*clients arg)
             (let [c (PrincipalAccessBoundaryPoliciesClient/create (PrincipalAccessBoundaryPoliciesSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.iam-policy.principal-access-boundary-policies.core/client
   [:or
    {:gcp/key       :gcp.iam-policy.principal-access-boundary-policies.core/client
     :doc           "A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client."
     :error/message "a PrincipalAccessBoundaryPoliciesClient, PrincipalAccessBoundaryPoliciesSettings, or nil for default"}
    (g/instance-schema com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient)
    :gcp.iam-policy/PrincipalAccessBoundaryPoliciesSettings]

   :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync
   [:map {:closed true :doc "cmd definition for PrincipalAccessBoundaryPoliciesClient.createPrincipalAccessBoundaryPolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.principal-access-boundary-policies.core/client]]
    [:request :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest]]

   :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync
   [:map {:closed true :doc "cmd definition for PrincipalAccessBoundaryPoliciesClient.deletePrincipalAccessBoundaryPolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.principal-access-boundary-policies.core/client]]
    [:request :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest]]

   :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy
   [:map {:closed true :doc "cmd definition for PrincipalAccessBoundaryPoliciesClient.getPrincipalAccessBoundaryPolicy"}
    [:op {:optional true} [:= :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy]]
    [:client {:optional true} [:ref :gcp.iam-policy.principal-access-boundary-policies.core/client]]
    [:request :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest]]

   :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies
   [:map {:closed true :doc "cmd definition for PrincipalAccessBoundaryPoliciesClient.listPrincipalAccessBoundaryPolicies"}
    [:op {:optional true} [:= :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies]]
    [:client {:optional true} [:ref :gcp.iam-policy.principal-access-boundary-policies.core/client]]
    [:request :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest]]

   :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings
   [:map {:closed true :doc "cmd definition for PrincipalAccessBoundaryPoliciesClient.searchPrincipalAccessBoundaryPolicyBindings"}
    [:op {:optional true} [:= :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings]]
    [:client {:optional true} [:ref :gcp.iam-policy.principal-access-boundary-policies.core/client]]
    [:request :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest]]

   :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync
   [:map {:closed true :doc "cmd definition for PrincipalAccessBoundaryPoliciesClient.updatePrincipalAccessBoundaryPolicyAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.principal-access-boundary-policies.core/client]]
    [:request :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest]]})

(g/include-registry! "gcp.iam-policy.principal-access-boundary-policies.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreatePrincipalAccessBoundaryPolicyAsync

(def ^:private CreatePrincipalAccessBoundaryPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:request :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest]]]]})

(dwim/defdwim ->CreatePrincipalAccessBoundaryPolicyAsync
  {:facade      gcp.iam-policy.principal-access-boundary-policies/create-principal-access-boundary-policy-async
   :cmd         :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync
   :group       :pab-policies
   :semantics   #{:async :create :admin-iam}
   :returns     {:doc "OperationFuture<PrincipalAccessBoundaryPolicy, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient" :method "createPrincipalAccessBoundaryPolicyAsync"}
   :arities     CreatePrincipalAccessBoundaryPolicyAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync))
                      (cond-> {:op      :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createPrincipalAccessBoundaryPolicyAsync cli (CreatePrincipalAccessBoundaryPolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v3.PrincipalAccessBoundaryPolicy com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! DeletePrincipalAccessBoundaryPolicyAsync

(def ^:private DeletePrincipalAccessBoundaryPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:request :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest]]]
      [:client-name [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:name :string]]]]})

(dwim/defdwim ->DeletePrincipalAccessBoundaryPolicyAsync
  {:facade      gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async
   :cmd         :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync
   :group       :pab-policies
   :semantics   #{:async :destructive :admin-iam}
   :returns     {:doc "OperationFuture<Empty, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient" :method "deletePrincipalAccessBoundaryPolicyAsync"}
   :arities     DeletePrincipalAccessBoundaryPolicyAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync))
                      (cond-> {:op      :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deletePrincipalAccessBoundaryPolicyAsync cli (DeletePrincipalAccessBoundaryPolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.protobuf.Empty com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetPrincipalAccessBoundaryPolicy

(def ^:private GetPrincipalAccessBoundaryPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy]]]
      [:request [:catn [:request :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:request :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest]]]
      [:client-name [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:name :string]]]]})

(dwim/defdwim ->GetPrincipalAccessBoundaryPolicy
  {:facade      gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy
   :cmd         :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy
   :group       :pab-policies
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy}
   :java/method {:class "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient" :method "getPrincipalAccessBoundaryPolicy"}
   :arities     GetPrincipalAccessBoundaryPolicy-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy))
                      (cond-> {:op      :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getPrincipalAccessBoundaryPolicy cli (GetPrincipalAccessBoundaryPolicyRequest/from-edn request))]
    (PrincipalAccessBoundaryPolicy/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListPrincipalAccessBoundaryPolicies

(def ^:private ListPrincipalAccessBoundaryPolicies-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies]]]
      [:request [:catn [:request :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:request :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest]]]
      [:client-parent [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListPrincipalAccessBoundaryPolicies
  {:facade      gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies
   :cmd         :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies
   :group       :pab-policies
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy}
   :java/method {:class "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient" :method "listPrincipalAccessBoundaryPolicies"}
   :arities     ListPrincipalAccessBoundaryPolicies-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies))
                      (cond-> {:op      :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listPrincipalAccessBoundaryPolicies cli (ListPrincipalAccessBoundaryPoliciesRequest/from-edn request))]
    (map PrincipalAccessBoundaryPolicy/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SearchPrincipalAccessBoundaryPolicyBindings

(def ^:private SearchPrincipalAccessBoundaryPolicyBindings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings]]]
      [:request [:catn [:request :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:request :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest]]]
      [:client-name [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:name :string]]]]})

(dwim/defdwim ->SearchPrincipalAccessBoundaryPolicyBindings
  {:facade      gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings
   :cmd         :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings
   :group       :pab-policies
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.iam-policy.v3/PolicyBinding}
   :java/method {:class "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient" :method "searchPrincipalAccessBoundaryPolicyBindings"}
   :arities     SearchPrincipalAccessBoundaryPolicyBindings-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings))
                      (cond-> {:op      :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.searchPrincipalAccessBoundaryPolicyBindings cli (SearchPrincipalAccessBoundaryPolicyBindingsRequest/from-edn request))]
    (map PolicyBinding/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdatePrincipalAccessBoundaryPolicyAsync

(def ^:private UpdatePrincipalAccessBoundaryPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.principal-access-boundary-policies.core/client] [:request :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest]]]]})

(dwim/defdwim ->UpdatePrincipalAccessBoundaryPolicyAsync
  {:facade      gcp.iam-policy.principal-access-boundary-policies/update-principal-access-boundary-policy-async
   :cmd         :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync
   :group       :pab-policies
   :semantics   #{:async :update :admin-iam}
   :returns     {:doc "OperationFuture<PrincipalAccessBoundaryPolicy, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient" :method "updatePrincipalAccessBoundaryPolicyAsync"}
   :arities     UpdatePrincipalAccessBoundaryPolicyAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync))
                      (cond-> {:op      :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updatePrincipalAccessBoundaryPolicyAsync cli (UpdatePrincipalAccessBoundaryPolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v3.PrincipalAccessBoundaryPolicy com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))
