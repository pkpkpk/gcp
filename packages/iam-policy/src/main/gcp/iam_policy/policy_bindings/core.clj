(ns gcp.iam-policy.policy-bindings.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.iam-policy.PolicyBindingsSettings :as PolicyBindingsSettings]
   [gcp.iam-policy.v3.CreatePolicyBindingRequest :as CreatePolicyBindingRequest]
   [gcp.iam-policy.v3.DeletePolicyBindingRequest :as DeletePolicyBindingRequest]
   [gcp.iam-policy.v3.GetPolicyBindingRequest :as GetPolicyBindingRequest]
   [gcp.iam-policy.v3.ListPolicyBindingsRequest :as ListPolicyBindingsRequest]
   [gcp.iam-policy.v3.PolicyBinding :as PolicyBinding]
   [gcp.iam-policy.v3.SearchTargetPolicyBindingsRequest :as SearchTargetPolicyBindingsRequest]
   [gcp.iam-policy.v3.UpdatePolicyBindingRequest :as UpdatePolicyBindingRequest])
  (:import
   (com.google.iam.v3 PolicyBindingsClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a PolicyBindingsClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? PolicyBindingsClient arg)
         arg
         (or (get @*clients arg)
             (let [c (PolicyBindingsClient/create (PolicyBindingsSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.iam-policy.policy-bindings.core/client
   [:or
    {:gcp/key       :gcp.iam-policy.policy-bindings.core/client
     :doc           "A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client."
     :error/message "a PolicyBindingsClient, PolicyBindingsSettings, or nil for default"}
    (g/instance-schema com.google.iam.v3.PolicyBindingsClient)
    :gcp.iam-policy/PolicyBindingsSettings]

   :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync
   [:map {:closed true :doc "cmd definition for PolicyBindingsClient.createPolicyBindingAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.policy-bindings.core/client]]
    [:request :gcp.iam-policy.v3/CreatePolicyBindingRequest]]

   :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync
   [:map {:closed true :doc "cmd definition for PolicyBindingsClient.deletePolicyBindingAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.policy-bindings.core/client]]
    [:request :gcp.iam-policy.v3/DeletePolicyBindingRequest]]

   :gcp.iam-policy.policy-bindings.core/GetPolicyBinding
   [:map {:closed true :doc "cmd definition for PolicyBindingsClient.getPolicyBinding"}
    [:op {:optional true} [:= :gcp.iam-policy.policy-bindings.core/GetPolicyBinding]]
    [:client {:optional true} [:ref :gcp.iam-policy.policy-bindings.core/client]]
    [:request :gcp.iam-policy.v3/GetPolicyBindingRequest]]

   :gcp.iam-policy.policy-bindings.core/ListPolicyBindings
   [:map {:closed true :doc "cmd definition for PolicyBindingsClient.listPolicyBindings"}
    [:op {:optional true} [:= :gcp.iam-policy.policy-bindings.core/ListPolicyBindings]]
    [:client {:optional true} [:ref :gcp.iam-policy.policy-bindings.core/client]]
    [:request :gcp.iam-policy.v3/ListPolicyBindingsRequest]]

   :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings
   [:map {:closed true :doc "cmd definition for PolicyBindingsClient.searchTargetPolicyBindings"}
    [:op {:optional true} [:= :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings]]
    [:client {:optional true} [:ref :gcp.iam-policy.policy-bindings.core/client]]
    [:request :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest]]

   :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync
   [:map {:closed true :doc "cmd definition for PolicyBindingsClient.updatePolicyBindingAsync"}
    [:op {:optional true} [:= :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync]]
    [:client {:optional true} [:ref :gcp.iam-policy.policy-bindings.core/client]]
    [:request :gcp.iam-policy.v3/UpdatePolicyBindingRequest]]})

(g/include-registry! "gcp.iam-policy.policy-bindings.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreatePolicyBindingAsync

(def ^:private CreatePolicyBindingAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/CreatePolicyBindingRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:request :gcp.iam-policy.v3/CreatePolicyBindingRequest]]]]})

(dwim/defdwim ->CreatePolicyBindingAsync
  {:facade      gcp.iam-policy.policy-bindings/create-policy-binding-async
   :cmd         :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync
   :group       :policy-bindings
   :semantics   #{:async :create :admin-iam}
   :returns     {:doc "OperationFuture<PolicyBinding, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.PolicyBindingsClient" :method "createPolicyBindingAsync"}
   :arities     CreatePolicyBindingAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync))
                      (cond-> {:op      :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createPolicyBindingAsync cli (CreatePolicyBindingRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v3.PolicyBinding com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! DeletePolicyBindingAsync

(def ^:private DeletePolicyBindingAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/DeletePolicyBindingRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:request :gcp.iam-policy.v3/DeletePolicyBindingRequest]]]
      [:client-name [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:name :string]]]]})

(dwim/defdwim ->DeletePolicyBindingAsync
  {:facade      gcp.iam-policy.policy-bindings/delete-policy-binding-async
   :cmd         :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync
   :group       :policy-bindings
   :semantics   #{:async :destructive :admin-iam}
   :returns     {:doc "OperationFuture<Empty, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.PolicyBindingsClient" :method "deletePolicyBindingAsync"}
   :arities     DeletePolicyBindingAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync))
                      (cond-> {:op      :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deletePolicyBindingAsync cli (DeletePolicyBindingRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.protobuf.Empty com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetPolicyBinding

(def ^:private GetPolicyBinding-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policy-bindings.core/GetPolicyBinding]]]
      [:request [:catn [:request :gcp.iam-policy.v3/GetPolicyBindingRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:request :gcp.iam-policy.v3/GetPolicyBindingRequest]]]
      [:client-name [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:name :string]]]]})

(dwim/defdwim ->GetPolicyBinding
  {:facade      gcp.iam-policy.policy-bindings/get-policy-binding
   :cmd         :gcp.iam-policy.policy-bindings.core/GetPolicyBinding
   :group       :policy-bindings
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.iam-policy.v3/PolicyBinding}
   :java/method {:class "com.google.iam.v3.PolicyBindingsClient" :method "getPolicyBinding"}
   :arities     GetPolicyBinding-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.policy-bindings.core/GetPolicyBinding))
                      (cond-> {:op      :gcp.iam-policy.policy-bindings.core/GetPolicyBinding
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policy-bindings.core/GetPolicyBinding [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getPolicyBinding cli (GetPolicyBindingRequest/from-edn request))]
    (PolicyBinding/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListPolicyBindings

(def ^:private ListPolicyBindings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policy-bindings.core/ListPolicyBindings]]]
      [:request [:catn [:request :gcp.iam-policy.v3/ListPolicyBindingsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:request :gcp.iam-policy.v3/ListPolicyBindingsRequest]]]
      [:client-parent [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListPolicyBindings
  {:facade      gcp.iam-policy.policy-bindings/list-policy-bindings
   :cmd         :gcp.iam-policy.policy-bindings.core/ListPolicyBindings
   :group       :policy-bindings
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.iam-policy.v3/PolicyBinding}
   :java/method {:class "com.google.iam.v3.PolicyBindingsClient" :method "listPolicyBindings"}
   :arities     ListPolicyBindings-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.policy-bindings.core/ListPolicyBindings))
                      (cond-> {:op      :gcp.iam-policy.policy-bindings.core/ListPolicyBindings
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policy-bindings.core/ListPolicyBindings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listPolicyBindings cli (ListPolicyBindingsRequest/from-edn request))]
    (map PolicyBinding/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SearchTargetPolicyBindings

(def ^:private SearchTargetPolicyBindings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings]]]
      [:request [:catn [:request :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:request :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest]]]
      [:parent-target [:catn [:parent :string] [:target :string]]]]
   3 [:altn
      [:client-parent-target [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:parent :string] [:target :string]]]]})

(dwim/defdwim ->SearchTargetPolicyBindings
  {:facade      gcp.iam-policy.policy-bindings/search-target-policy-bindings
   :cmd         :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings
   :group       :policy-bindings
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.iam-policy.v3/PolicyBinding}
   :java/method {:class "com.google.iam.v3.PolicyBindingsClient" :method "searchTargetPolicyBindings"}
   :arities     SearchTargetPolicyBindings-arities
   :normalize   (fn [{:keys [cmd client request parent target]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings))
                      (cond-> {:op      :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings
                               :request (or request {:parent parent :target target})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.searchTargetPolicyBindings cli (SearchTargetPolicyBindingsRequest/from-edn request))]
    (map PolicyBinding/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdatePolicyBindingAsync

(def ^:private UpdatePolicyBindingAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync]]]
      [:request [:catn [:request :gcp.iam-policy.v3/UpdatePolicyBindingRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-policy.policy-bindings.core/client] [:request :gcp.iam-policy.v3/UpdatePolicyBindingRequest]]]]})

(dwim/defdwim ->UpdatePolicyBindingAsync
  {:facade      gcp.iam-policy.policy-bindings/update-policy-binding-async
   :cmd         :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync
   :group       :policy-bindings
   :semantics   #{:async :update :admin-iam}
   :returns     {:doc "OperationFuture<PolicyBinding, OperationMetadata>"}
   :java/method {:class "com.google.iam.v3.PolicyBindingsClient" :method "updatePolicyBindingAsync"}
   :arities     UpdatePolicyBindingAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync))
                      (cond-> {:op      :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updatePolicyBindingAsync cli (UpdatePolicyBindingRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.iam.v3.PolicyBinding com.google.iam.v3.OperationMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))
