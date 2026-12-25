(ns gcp.iam-policy.access-policies.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.iam-policy.AccessPoliciesSettings :as AccessPoliciesSettings]
   [gcp.iam-policy.v3.AccessPolicy :as AccessPolicy]
   [gcp.iam-policy.v3.CreateAccessPolicyRequest :as CreateAccessPolicyRequest]
   [gcp.iam-policy.v3.DeleteAccessPolicyRequest :as DeleteAccessPolicyRequest]
   [gcp.iam-policy.v3.GetAccessPolicyRequest :as GetAccessPolicyRequest]
   [gcp.iam-policy.v3.ListAccessPoliciesRequest :as ListAccessPoliciesRequest]
   [gcp.iam-policy.v3.PolicyBinding :as PolicyBinding]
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
  {:facade      gcp.iam-policy.access-policies/create-access-policy-async
   :cmd         :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync
   :group       :access-policies
   :semantics   #{:async :create :admin-iam}
   :returns     {:doc "OperationFuture<AccessPolicy, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.AccessPoliciesClient" :method "createAccessPolicyAsync"}
   :arities     CreateAccessPolicyAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync))
                      (cond-> {:op      :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync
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
      [:request [:catn [:request :gcp.iam-policy.v3/DeleteAccessPolicyRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/DeleteAccessPolicyRequest]]]
      [:client-name [:catn [:client :gcp.iam-policy.access-policies.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteAccessPolicyAsync
  {:facade      gcp.iam-policy.access-policies/delete-access-policy-async
   :cmd         :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync
   :group       :access-policies
   :semantics   #{:async :destructive :admin-iam}
   :returns     {:doc "OperationFuture<Empty, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.AccessPoliciesClient" :method "deleteAccessPolicyAsync"}
   :arities     DeleteAccessPolicyAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync))
                      (cond-> {:op      :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync
                               :request (or request {:name name})}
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
      [:request [:catn [:request :gcp.iam-policy.v3/GetAccessPolicyRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/GetAccessPolicyRequest]]]
      [:client-name [:catn [:client :gcp.iam-policy.access-policies.core/client] [:name :string]]]]})

(dwim/defdwim ->GetAccessPolicy
  {:facade      gcp.iam-policy.access-policies/get-access-policy
   :cmd         :gcp.iam-policy.access-policies.core/GetAccessPolicy
   :group       :access-policies
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.iam-policy.v3/AccessPolicy}
   :java/method {:class "com.google.iam.v3.AccessPoliciesClient" :method "getAccessPolicy"}
   :arities     GetAccessPolicy-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/GetAccessPolicy))
                      (cond-> {:op      :gcp.iam-policy.access-policies.core/GetAccessPolicy
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/GetAccessPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getAccessPolicy cli (GetAccessPolicyRequest/from-edn request))]
    (AccessPolicy/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListAccessPolicies

(def ^:private ListAccessPolicies-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/ListAccessPolicies]]]
      [:request [:catn [:request :gcp.iam-policy.v3/ListAccessPoliciesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/ListAccessPoliciesRequest]]]
      [:client-parent [:catn [:client :gcp.iam-policy.access-policies.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListAccessPolicies
  {:facade      gcp.iam-policy.access-policies/list-access-policies
   :cmd         :gcp.iam-policy.access-policies.core/ListAccessPolicies
   :group       :access-policies
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.iam-policy.v3/AccessPolicy}
   :java/method {:class "com.google.iam.v3.AccessPoliciesClient" :method "listAccessPolicies"}
   :arities     ListAccessPolicies-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/ListAccessPolicies))
                      (cond-> {:op      :gcp.iam-policy.access-policies.core/ListAccessPolicies
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/ListAccessPolicies [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listAccessPolicies cli (ListAccessPoliciesRequest/from-edn request))]
    (map AccessPolicy/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SearchAccessPolicyBindings

(def ^:private SearchAccessPolicyBindings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings]]]
      [:request [:catn [:request :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest]]]
      [:client-name [:catn [:client :gcp.iam-policy.access-policies.core/client] [:name :string]]]]})

(dwim/defdwim ->SearchAccessPolicyBindings
  {:facade      gcp.iam-policy.access-policies/search-access-policy-bindings
   :cmd         :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings
   :group       :access-policies
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.iam-policy.v3/PolicyBinding}
   :java/method {:class "com.google.iam.v3.AccessPoliciesClient" :method "searchAccessPolicyBindings"}
   :arities     SearchAccessPolicyBindings-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings))
                      (cond-> {:op      :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.searchAccessPolicyBindings cli (SearchAccessPolicyBindingsRequest/from-edn request))]
    (map PolicyBinding/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateAccessPolicyAsync

(def ^:private UpdateAccessPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/UpdateAccessPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.access-policies.core/client] [:request :gcp.iam-policy.v3/UpdateAccessPolicyRequest]]]]})

(dwim/defdwim ->UpdateAccessPolicyAsync
  {:facade      gcp.iam-policy.access-policies/update-access-policy-async
   :cmd         :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync
   :group       :access-policies
   :semantics   #{:async :update :admin-iam}
   :returns     {:doc "OperationFuture<AccessPolicy, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.AccessPoliciesClient" :method "updateAccessPolicyAsync"}
   :arities     UpdateAccessPolicyAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync))
                      (cond-> {:op      :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateAccessPolicyAsync cli (UpdateAccessPolicyRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v3.AccessPolicy com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))
