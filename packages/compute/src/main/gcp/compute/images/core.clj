(ns gcp.compute.images.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.DeleteImageRequest :as DeleteImageRequest]
   [gcp.compute.v1.DeprecateImageRequest :as DeprecateImageRequest]
   [gcp.compute.v1.GetFromFamilyImageRequest :as GetFromFamilyImageRequest]
   [gcp.compute.v1.GetIamPolicyImageRequest :as GetIamPolicyImageRequest]
   [gcp.compute.v1.GetImageRequest :as GetImageRequest]
   [gcp.compute.v1.Image :as Image]
   [gcp.compute.v1.InsertImageRequest :as InsertImageRequest]
   [gcp.compute.v1.ListImagesRequest :as ListImagesRequest]
   [gcp.compute.v1.Operation :as Operation]
   [gcp.compute.v1.PatchImageRequest :as PatchImageRequest]
   [gcp.compute.v1.Policy :as Policy]
   [gcp.compute.v1.SetIamPolicyImageRequest :as SetIamPolicyImageRequest]
   [gcp.compute.v1.SetLabelsImageRequest :as SetLabelsImageRequest]
   [gcp.compute.v1.TestIamPermissionsImageRequest :as TestIamPermissionsImageRequest]
   [gcp.compute.v1.TestPermissionsResponse :as TestPermissionsResponse])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 ImagesClient ImagesSettings)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable ImagesClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (ImagesClient/create ^ImagesSettings (settings/build-settings ImagesSettings #(ImagesSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared ImagesClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a ImagesClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? ImagesClient arg)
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
  {:gcp.compute.images.core/client
   [:or
    {:gcp/key       :gcp.compute.images.core/client
     :doc           "A ImagesClient instance, or nil for the default client."
     :error/message "a ImagesClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.ImagesClient)
    :gcp.compute/Settings]

   :gcp.compute.images.core/DeleteAsync
   [:map {:closed true :doc "cmd definition for ImagesClient.deleteAsync"}
    [:op {:optional true} [:= :gcp.compute.images.core/DeleteAsync]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/DeleteImageRequest]]

   :gcp.compute.images.core/DeprecateAsync
   [:map {:closed true :doc "cmd definition for ImagesClient.deprecateAsync"}
    [:op {:optional true} [:= :gcp.compute.images.core/DeprecateAsync]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/DeprecateImageRequest]]

   :gcp.compute.images.core/Get
   [:map {:closed true :doc "cmd definition for ImagesClient.get"}
    [:op {:optional true} [:= :gcp.compute.images.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/GetImageRequest]]

   :gcp.compute.images.core/GetFromFamily
   [:map {:closed true :doc "cmd definition for ImagesClient.getFromFamily"}
    [:op {:optional true} [:= :gcp.compute.images.core/GetFromFamily]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/GetFromFamilyImageRequest]]

   :gcp.compute.images.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for ImagesClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.compute.images.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/GetIamPolicyImageRequest]]

   :gcp.compute.images.core/InsertAsync
   [:map {:closed true :doc "cmd definition for ImagesClient.insertAsync"}
    [:op {:optional true} [:= :gcp.compute.images.core/InsertAsync]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/InsertImageRequest]]

   :gcp.compute.images.core/List
   [:map {:closed true :doc "cmd definition for ImagesClient.list"}
    [:op {:optional true} [:= :gcp.compute.images.core/List]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/ListImagesRequest]]

   :gcp.compute.images.core/PatchAsync
   [:map {:closed true :doc "cmd definition for ImagesClient.patchAsync"}
    [:op {:optional true} [:= :gcp.compute.images.core/PatchAsync]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/PatchImageRequest]]

   :gcp.compute.images.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for ImagesClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.compute.images.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/SetIamPolicyImageRequest]]

   :gcp.compute.images.core/SetLabelsAsync
   [:map {:closed true :doc "cmd definition for ImagesClient.setLabelsAsync"}
    [:op {:optional true} [:= :gcp.compute.images.core/SetLabelsAsync]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/SetLabelsImageRequest]]

   :gcp.compute.images.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for ImagesClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.compute.images.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.compute.images.core/client]]
    [:request :gcp.compute.v1/TestIamPermissionsImageRequest]]})

(g/include-registry! "gcp.compute.images.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteAsync

(def ^:private DeleteAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/DeleteAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DeleteImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/DeleteImageRequest]]]]})

(dwim/defdwim ->DeleteAsync
  {:facade    gcp.compute.images/delete-async
   :cmd       :gcp.compute.images.core/DeleteAsync
   :group     :images
   :semantics #{:async :destructive}
   :java/method "deleteAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DeleteAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/DeleteAsync))
                    (cond-> {:op :gcp.compute.images.core/DeleteAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/DeleteAsync [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (g/wrap-operation-future
      (.deleteAsync cli (DeleteImageRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeprecateAsync

(def ^:private DeprecateAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/DeprecateAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DeprecateImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/DeprecateImageRequest]]]]})

(dwim/defdwim ->DeprecateAsync
  {:facade    gcp.compute.images/deprecate-async
   :cmd       :gcp.compute.images.core/DeprecateAsync
   :group     :images
   :semantics #{:async :write}
   :java/method "deprecateAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DeprecateAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/DeprecateAsync))
                    (cond-> {:op :gcp.compute.images.core/DeprecateAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/DeprecateAsync [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (g/wrap-operation-future
      (.deprecateAsync cli (DeprecateImageRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/GetImageRequest]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.images/get
   :cmd       :gcp.compute.images.core/Get
   :group     :images
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Image}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/Get))
                    (cond-> {:op :gcp.compute.images.core/Get
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/Get [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (let [response (.get cli (GetImageRequest/from-edn request))]
      (Image/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetFromFamily

(def ^:private GetFromFamily-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/GetFromFamily]]]
      [:request [:catn [:request :gcp.compute.v1/GetFromFamilyImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/GetFromFamilyImageRequest]]]
      [:project-family [:catn [:project :string] [:family :string]]]]
   3 [:altn
      [:client-project-family [:catn [:client :gcp.compute.images.core/client] [:project :string] [:family :string]]]]})

(dwim/defdwim ->GetFromFamily
  {:facade    gcp.compute.images/get-from-family
   :cmd       :gcp.compute.images.core/GetFromFamily
   :group     :images
   :semantics #{:sync :read-only}
   :java/method "getFromFamily"
   :returns   {:schema :gcp.compute.v1/Image}
   :arities   GetFromFamily-arities
   :normalize (fn [{:keys [cmd client request project family]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/GetFromFamily))
                    (cond-> {:op :gcp.compute.images.core/GetFromFamily
                             :request (or request {:project project :family family})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/GetFromFamily [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (let [response (.getFromFamily cli (GetFromFamilyImageRequest/from-edn request))]
      (Image/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.compute.v1/GetIamPolicyImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/GetIamPolicyImageRequest]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade    gcp.compute.images/get-iam-policy
   :cmd       :gcp.compute.images.core/GetIamPolicy
   :group     :images
   :semantics #{:sync :read-only}
   :java/method "getIamPolicy"
   :returns   {:schema :gcp.compute.v1/Policy}
   :arities   GetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/GetIamPolicy))
                    (cond-> {:op :gcp.compute.images.core/GetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/GetIamPolicy [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (let [response (.getIamPolicy cli (GetIamPolicyImageRequest/from-edn request))]
      (Policy/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! InsertAsync

(def ^:private InsertAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/InsertAsync]]]
      [:request [:catn [:request :gcp.compute.v1/InsertImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/InsertImageRequest]]]]})

(dwim/defdwim ->InsertAsync
  {:facade    gcp.compute.images/insert-async
   :cmd       :gcp.compute.images.core/InsertAsync
   :group     :images
   :semantics #{:async :write}
   :java/method "insertAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   InsertAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/InsertAsync))
                    (cond-> {:op :gcp.compute.images.core/InsertAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/InsertAsync [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (g/wrap-operation-future
      (.insertAsync cli (InsertImageRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListImagesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/ListImagesRequest]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.images/list
   :cmd       :gcp.compute.images.core/List
   :group     :images
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Image}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/List))
                    (cond-> {:op :gcp.compute.images.core/List
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/List [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListImagesRequest/from-edn request))]
      (map Image/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! PatchAsync

(def ^:private PatchAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/PatchAsync]]]
      [:request [:catn [:request :gcp.compute.v1/PatchImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/PatchImageRequest]]]]})

(dwim/defdwim ->PatchAsync
  {:facade    gcp.compute.images/patch-async
   :cmd       :gcp.compute.images.core/PatchAsync
   :group     :images
   :semantics #{:async :write}
   :java/method "patchAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   PatchAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/PatchAsync))
                    (cond-> {:op :gcp.compute.images.core/PatchAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/PatchAsync [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (g/wrap-operation-future
      (.patchAsync cli (PatchImageRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.compute.v1/SetIamPolicyImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/SetIamPolicyImageRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade    gcp.compute.images/set-iam-policy
   :cmd       :gcp.compute.images.core/SetIamPolicy
   :group     :images
   :semantics #{:sync :write}
   :java/method "setIamPolicy"
   :returns   {:schema :gcp.compute.v1/Policy}
   :arities   SetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/SetIamPolicy))
                    (cond-> {:op :gcp.compute.images.core/SetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/SetIamPolicy [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (let [response (.setIamPolicy cli (SetIamPolicyImageRequest/from-edn request))]
      (Policy/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetLabelsAsync

(def ^:private SetLabelsAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/SetLabelsAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetLabelsImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/SetLabelsImageRequest]]]]})

(dwim/defdwim ->SetLabelsAsync
  {:facade    gcp.compute.images/set-labels-async
   :cmd       :gcp.compute.images.core/SetLabelsAsync
   :group     :images
   :semantics #{:async :write}
   :java/method "setLabelsAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetLabelsAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/SetLabelsAsync))
                    (cond-> {:op :gcp.compute.images.core/SetLabelsAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/SetLabelsAsync [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (g/wrap-operation-future
      (.setLabelsAsync cli (SetLabelsImageRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.images.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.compute.v1/TestIamPermissionsImageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.images.core/client] [:request :gcp.compute.v1/TestIamPermissionsImageRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade    gcp.compute.images/test-iam-permissions
   :cmd       :gcp.compute.images.core/TestIamPermissions
   :group     :images
   :semantics #{:sync :write}
   :java/method "testIamPermissions"
   :returns   {:schema :gcp.compute.v1/TestPermissionsResponse}
   :arities   TestIamPermissions-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.images.core/TestIamPermissions))
                    (cond-> {:op :gcp.compute.images.core/TestIamPermissions
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.images.core/TestIamPermissions [{c :client :keys [request]}]
  (let [^ImagesClient cli (client c)]
    (let [response (.testIamPermissions cli (TestIamPermissionsImageRequest/from-edn request))]
      (TestPermissionsResponse/to-edn response))))
