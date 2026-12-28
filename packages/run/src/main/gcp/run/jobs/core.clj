(ns gcp.run.jobs.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.iam.v1 :as v1]
   [gcp.global :as g]
   [gcp.run.JobsSettings :as JobsSettings]
   [gcp.run.v2.CreateJobRequest :as CreateJobRequest]
   [gcp.run.v2.DeleteJobRequest :as DeleteJobRequest]
   [gcp.run.v2.Execution :as Execution]
   [gcp.run.v2.GetJobRequest :as GetJobRequest]
   [gcp.run.v2.Job :as Job]
   [gcp.run.v2.ListJobsRequest :as ListJobsRequest]
   [gcp.run.v2.RunJobRequest :as RunJobRequest]
   [gcp.run.v2.UpdateJobRequest :as UpdateJobRequest])
  (:import
   (com.google.cloud.run.v2 JobsClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a JobsClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? JobsClient arg)
         arg
         (or (get @*clients arg)
             (let [c (JobsClient/create (JobsSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.jobs.core/client
   [:or
    {:gcp/key       :gcp.run.jobs.core/client
     :doc           "A JobsClient instance, JobsSettings map/instance, or nil for the default client."
     :error/message "a JobsClient, JobsSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.JobsClient)
    :gcp.run/JobsSettings]

   :gcp.run.jobs.core/CreateJobAsync
   [:map {:closed true :doc "cmd definition for JobsClient.createJobAsync"}
    [:op {:optional true} [:= :gcp.run.jobs.core/CreateJobAsync]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.run.v2/CreateJobRequest]]

   :gcp.run.jobs.core/DeleteJobAsync
   [:map {:closed true :doc "cmd definition for JobsClient.deleteJobAsync"}
    [:op {:optional true} [:= :gcp.run.jobs.core/DeleteJobAsync]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.run.v2/DeleteJobRequest]]

   :gcp.run.jobs.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for JobsClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.run.jobs.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.run.jobs.core/GetJob
   [:map {:closed true :doc "cmd definition for JobsClient.getJob"}
    [:op {:optional true} [:= :gcp.run.jobs.core/GetJob]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.run.v2/GetJobRequest]]

   :gcp.run.jobs.core/ListJobs
   [:map {:closed true :doc "cmd definition for JobsClient.listJobs"}
    [:op {:optional true} [:= :gcp.run.jobs.core/ListJobs]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.run.v2/ListJobsRequest]]

   :gcp.run.jobs.core/RunJobAsync
   [:map {:closed true :doc "cmd definition for JobsClient.runJobAsync"}
    [:op {:optional true} [:= :gcp.run.jobs.core/RunJobAsync]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.run.v2/RunJobRequest]]

   :gcp.run.jobs.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for JobsClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.run.jobs.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.run.jobs.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for JobsClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.run.jobs.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.run.jobs.core/UpdateJobAsync
   [:map {:closed true :doc "cmd definition for JobsClient.updateJobAsync"}
    [:op {:optional true} [:= :gcp.run.jobs.core/UpdateJobAsync]]
    [:client {:optional true} [:ref :gcp.run.jobs.core/client]]
    [:request :gcp.run.v2/UpdateJobRequest]]})

(g/include-registry! "gcp.run.jobs.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreateJobAsync

(def ^:private CreateJobAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/CreateJobAsync]]]
      [:request [:catn [:request :gcp.run.v2/CreateJobRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.run.v2/CreateJobRequest]]]]})

(dwim/defdwim ->CreateJobAsync
  {:facade      gcp.run.jobs/create-job-async
   :cmd         :gcp.run.jobs.core/CreateJobAsync
   :group       :jobs
   :semantics   #{:async :create}
   :returns     {:schema :gcp.run.v2/Job :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Job)"}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "createJobAsync"}
   :arities     CreateJobAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/CreateJobAsync))
                      (cond-> {:op      :gcp.run.jobs.core/CreateJobAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/CreateJobAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.createJobAsync cli (CreateJobRequest/from-edn request))
      Job/to-edn
      Job/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteJobAsync

(def ^:private DeleteJobAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/DeleteJobAsync]]]
      [:request [:catn [:request :gcp.run.v2/DeleteJobRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.run.v2/DeleteJobRequest]]]
      [:client-name [:catn [:client :gcp.run.jobs.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteJobAsync
  {:facade      gcp.run.jobs/delete-job-async
   :cmd         :gcp.run.jobs.core/DeleteJobAsync
   :group       :jobs
   :semantics   #{:async :destructive}
   :returns     {:schema :gcp.run.v2/Job :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Job)"}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "deleteJobAsync"}
   :arities     DeleteJobAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/DeleteJobAsync))
                      (cond-> {:op      :gcp.run.jobs.core/DeleteJobAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/DeleteJobAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteJobAsync cli (DeleteJobRequest/from-edn request))
      Job/to-edn
      Job/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:resource [:catn [:resource :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-resource [:catn [:client :gcp.run.jobs.core/client] [:resource :string]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade      gcp.run.jobs/get-iam-policy
   :cmd         :gcp.run.jobs.core/GetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "getIamPolicy"}
   :arities     GetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request resource]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/GetIamPolicy))
                      (cond-> {:op      :gcp.run.jobs.core/GetIamPolicy
                               :request (or request {:resource resource})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli (v1/GetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetJob

(def ^:private GetJob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/GetJob]]]
      [:request [:catn [:request :gcp.run.v2/GetJobRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.run.v2/GetJobRequest]]]
      [:client-name [:catn [:client :gcp.run.jobs.core/client] [:name :string]]]]})

(dwim/defdwim ->GetJob
  {:facade      gcp.run.jobs/get-job
   :cmd         :gcp.run.jobs.core/GetJob
   :group       :jobs
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.run.v2/Job}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "getJob"}
   :arities     GetJob-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/GetJob))
                      (cond-> {:op      :gcp.run.jobs.core/GetJob
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/GetJob [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getJob cli (GetJobRequest/from-edn request))]
    (Job/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListJobs

(def ^:private ListJobs-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/ListJobs]]]
      [:request [:catn [:request :gcp.run.v2/ListJobsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.run.v2/ListJobsRequest]]]
      [:client-parent [:catn [:client :gcp.run.jobs.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListJobs
  {:facade      gcp.run.jobs/list-jobs
   :cmd         :gcp.run.jobs.core/ListJobs
   :group       :jobs
   :semantics   #{:lazy :read-only}
   :returns     {:lazy-seq :gcp.run.v2/Job}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "listJobs"}
   :arities     ListJobs-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/ListJobs))
                      (cond-> {:op      :gcp.run.jobs.core/ListJobs
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/ListJobs [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listJobs cli (ListJobsRequest/from-edn request))]
    (map Job/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! RunJobAsync

(def ^:private RunJobAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/RunJobAsync]]]
      [:request [:catn [:request :gcp.run.v2/RunJobRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.run.v2/RunJobRequest]]]
      [:client-name [:catn [:client :gcp.run.jobs.core/client] [:name :string]]]]})

(dwim/defdwim ->RunJobAsync
  {:facade      gcp.run.jobs/run-job-async
   :cmd         :gcp.run.jobs.core/RunJobAsync
   :group       :jobs
   :semantics   #{:async :update}
   :returns     {:schema :gcp.run.v2/Execution :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Execution)"}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "runJobAsync"}
   :arities     RunJobAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/RunJobAsync))
                      (cond-> {:op      :gcp.run.jobs.core/RunJobAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/RunJobAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.runJobAsync cli (RunJobRequest/from-edn request))
      Execution/to-edn
      Execution/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade      gcp.run.jobs/set-iam-policy
   :cmd         :gcp.run.jobs.core/SetIamPolicy
   :group       :iam-policy
   :semantics   #{:sync :blocking :update :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "setIamPolicy"}
   :arities     SetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/SetIamPolicy))
                      (cond-> {:op      :gcp.run.jobs.core/SetIamPolicy
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli (v1/SetIamPolicyRequest-from-edn request))]
    (v1/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade      gcp.run.jobs/test-iam-permissions
   :cmd         :gcp.run.jobs.core/TestIamPermissions
   :group       :iam-policy
   :semantics   #{:sync :blocking :read-only :admin-iam}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "testIamPermissions"}
   :arities     TestIamPermissions-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/TestIamPermissions))
                      (cond-> {:op      :gcp.run.jobs.core/TestIamPermissions
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli (v1/TestIamPermissionsRequest-from-edn request))]
    (v1/TestIamPermissionsResponse-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateJobAsync

(def ^:private UpdateJobAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.jobs.core/UpdateJobAsync]]]
      [:request [:catn [:request :gcp.run.v2/UpdateJobRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.jobs.core/client] [:request :gcp.run.v2/UpdateJobRequest]]]]})

(dwim/defdwim ->UpdateJobAsync
  {:facade      gcp.run.jobs/update-job-async
   :cmd         :gcp.run.jobs.core/UpdateJobAsync
   :group       :jobs
   :semantics   #{:async :update}
   :returns     {:schema :gcp.run.v2/Job :doc "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.run.v2/Job)"}
   :java/method {:class "com.google.cloud.run.v2.JobsClient" :method "updateJobAsync"}
   :arities     UpdateJobAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.jobs.core/UpdateJobAsync))
                      (cond-> {:op      :gcp.run.jobs.core/UpdateJobAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod execute! :gcp.run.jobs.core/UpdateJobAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.updateJobAsync cli (UpdateJobRequest/from-edn request))
      Job/to-edn
      Job/to-edn)))
