(ns gcp.scheduler.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.cloud.location :as location]
   [gcp.global :as g]
   [gcp.scheduler.CloudSchedulerSettings :as CloudSchedulerSettings]
   [gcp.scheduler.v1.CreateJobRequest :as CreateJobRequest]
   [gcp.scheduler.v1.DeleteJobRequest :as DeleteJobRequest]
   [gcp.scheduler.v1.GetJobRequest :as GetJobRequest]
   [gcp.scheduler.v1.Job :as Job]
   [gcp.scheduler.v1.ListJobsRequest :as ListJobsRequest]
   [gcp.scheduler.v1.PauseJobRequest :as PauseJobRequest]
   [gcp.scheduler.v1.ResumeJobRequest :as ResumeJobRequest]
   [gcp.scheduler.v1.RunJobRequest :as RunJobRequest]
   [gcp.scheduler.v1.UpdateJobRequest :as UpdateJobRequest])
  (:import
   (com.google.cloud.scheduler.v1 CloudSchedulerClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a CloudSchedulerClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? CloudSchedulerClient arg)
         arg
         (or (get @*clients arg)
             (let [c (CloudSchedulerClient/create (CloudSchedulerSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.scheduler.core/client
   [:or
    {:gcp/key       :gcp.scheduler.core/client
     :doc           "A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client."
     :error/message "a CloudSchedulerClient, CloudSchedulerSettings, or nil for default"}
    (g/instance-schema com.google.cloud.scheduler.v1.CloudSchedulerClient)
    :gcp.scheduler/CloudSchedulerSettings]

   :gcp.scheduler.core/CreateJob
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.createJob"}
    [:op {:optional true} [:= :gcp.scheduler.core/CreateJob]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.scheduler.v1/CreateJobRequest]]

   :gcp.scheduler.core/DeleteJob
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.deleteJob"}
    [:op {:optional true} [:= :gcp.scheduler.core/DeleteJob]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.scheduler.v1/DeleteJobRequest]]

   :gcp.scheduler.core/GetJob
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.getJob"}
    [:op {:optional true} [:= :gcp.scheduler.core/GetJob]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.scheduler.v1/GetJobRequest]]

   :gcp.scheduler.core/GetLocation
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.getLocation"}
    [:op {:optional true} [:= :gcp.scheduler.core/GetLocation]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]

   :gcp.scheduler.core/ListJobs
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.listJobs"}
    [:op {:optional true} [:= :gcp.scheduler.core/ListJobs]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.scheduler.v1/ListJobsRequest]]

   :gcp.scheduler.core/ListLocations
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.listLocations"}
    [:op {:optional true} [:= :gcp.scheduler.core/ListLocations]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]

   :gcp.scheduler.core/PauseJob
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.pauseJob"}
    [:op {:optional true} [:= :gcp.scheduler.core/PauseJob]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.scheduler.v1/PauseJobRequest]]

   :gcp.scheduler.core/ResumeJob
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.resumeJob"}
    [:op {:optional true} [:= :gcp.scheduler.core/ResumeJob]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.scheduler.v1/ResumeJobRequest]]

   :gcp.scheduler.core/RunJob
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.runJob"}
    [:op {:optional true} [:= :gcp.scheduler.core/RunJob]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.scheduler.v1/RunJobRequest]]

   :gcp.scheduler.core/UpdateJob
   [:map {:closed true :doc "cmd definition for CloudSchedulerClient.updateJob"}
    [:op {:optional true} [:= :gcp.scheduler.core/UpdateJob]]
    [:client {:optional true} [:ref :gcp.scheduler.core/client]]
    [:request :gcp.scheduler.v1/UpdateJobRequest]]})

(g/include-registry! "gcp.scheduler.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! CreateJob

(def ^:private CreateJob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/CreateJob]]]
      [:request [:catn [:request :gcp.scheduler.v1/CreateJobRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.scheduler.v1/CreateJobRequest]]]]})

(dwim/defdwim ->CreateJob
  {:facade      gcp.scheduler/create-job
   :cmd         :gcp.scheduler.core/CreateJob
   :group       :jobs
   :semantics   #{:sync :blocking :create}
   :returns     {:schema :gcp.scheduler.v1/Job}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "createJob"}
   :arities     CreateJob-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/CreateJob))
                      (cond-> {:op      :gcp.scheduler.core/CreateJob
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/CreateJob [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createJob cli (CreateJobRequest/from-edn request))]
    (Job/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteJob

(def ^:private DeleteJob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/DeleteJob]]]
      [:request [:catn [:request :gcp.scheduler.v1/DeleteJobRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.scheduler.v1/DeleteJobRequest]]]
      [:client-name [:catn [:client :gcp.scheduler.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteJob
  {:facade      gcp.scheduler/delete-job
   :cmd         :gcp.scheduler.core/DeleteJob
   :group       :jobs
   :semantics   #{:sync :blocking :destructive}
   :returns     {:schema :nil}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "deleteJob"}
   :arities     DeleteJob-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/DeleteJob))
                      (cond-> {:op      :gcp.scheduler.core/DeleteJob
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/DeleteJob [{c :client :keys [request]}]
  (let [cli (client c)]
    (.deleteJob cli (DeleteJobRequest/from-edn request))
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! GetJob

(def ^:private GetJob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/GetJob]]]
      [:request [:catn [:request :gcp.scheduler.v1/GetJobRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.scheduler.v1/GetJobRequest]]]
      [:client-name [:catn [:client :gcp.scheduler.core/client] [:name :string]]]]})

(dwim/defdwim ->GetJob
  {:facade      gcp.scheduler/get-job
   :cmd         :gcp.scheduler.core/GetJob
   :group       :jobs
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.scheduler.v1/Job}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "getJob"}
   :arities     GetJob-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/GetJob))
                      (cond-> {:op      :gcp.scheduler.core/GetJob
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/GetJob [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getJob cli (GetJobRequest/from-edn request))]
    (Job/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetLocation

(def ^:private GetLocation-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/GetLocation]]]
      [:request [:catn [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]]
      [:client-name [:catn [:client :gcp.scheduler.core/client] [:name :string]]]]})

(dwim/defdwim ->GetLocation
  {:facade      gcp.scheduler/get-location
   :cmd         :gcp.scheduler.core/GetLocation
   :group       :locations
   :semantics   #{:sync :blocking :read-only}
   :returns     {:schema :gcp.foreign.com.google.cloud.location/Location}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "getLocation"}
   :arities     GetLocation-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/GetLocation))
                      (cond-> {:op      :gcp.scheduler.core/GetLocation
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/GetLocation [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getLocation cli (location/GetLocationRequest-from-edn request))]
    (location/Location-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListJobs

(def ^:private ListJobs-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/ListJobs]]]
      [:request [:catn [:request :gcp.scheduler.v1/ListJobsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.scheduler.v1/ListJobsRequest]]]
      [:client-parent [:catn [:client :gcp.scheduler.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListJobs
  {:facade      gcp.scheduler/list-jobs
   :cmd         :gcp.scheduler.core/ListJobs
   :group       :jobs
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.scheduler.v1/Job}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "listJobs"}
   :arities     ListJobs-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/ListJobs))
                      (cond-> {:op      :gcp.scheduler.core/ListJobs
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/ListJobs [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listJobs cli (ListJobsRequest/from-edn request))]
    (map Job/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListLocations

(def ^:private ListLocations-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/ListLocations]]]
      [:request [:catn [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]]]})

(dwim/defdwim ->ListLocations
  {:facade      gcp.scheduler/list-locations
   :cmd         :gcp.scheduler.core/ListLocations
   :group       :locations
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.foreign.com.google.cloud.location/Location}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "listLocations"}
   :arities     ListLocations-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/ListLocations))
                      (cond-> {:op      :gcp.scheduler.core/ListLocations
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/ListLocations [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listLocations cli (location/ListLocationsRequest-from-edn request))]
    (map location/Location-to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! PauseJob

(def ^:private PauseJob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/PauseJob]]]
      [:request [:catn [:request :gcp.scheduler.v1/PauseJobRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.scheduler.v1/PauseJobRequest]]]
      [:client-name [:catn [:client :gcp.scheduler.core/client] [:name :string]]]]})

(dwim/defdwim ->PauseJob
  {:facade      gcp.scheduler/pause-job
   :cmd         :gcp.scheduler.core/PauseJob
   :group       :jobs
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.scheduler.v1/Job}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "pauseJob"}
   :arities     PauseJob-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/PauseJob))
                      (cond-> {:op      :gcp.scheduler.core/PauseJob
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/PauseJob [{c :client :keys [request]}]
  (let [cli (client c)
        response (.pauseJob cli (PauseJobRequest/from-edn request))]
    (Job/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ResumeJob

(def ^:private ResumeJob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/ResumeJob]]]
      [:request [:catn [:request :gcp.scheduler.v1/ResumeJobRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.scheduler.v1/ResumeJobRequest]]]
      [:client-name [:catn [:client :gcp.scheduler.core/client] [:name :string]]]]})

(dwim/defdwim ->ResumeJob
  {:facade      gcp.scheduler/resume-job
   :cmd         :gcp.scheduler.core/ResumeJob
   :group       :jobs
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.scheduler.v1/Job}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "resumeJob"}
   :arities     ResumeJob-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/ResumeJob))
                      (cond-> {:op      :gcp.scheduler.core/ResumeJob
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/ResumeJob [{c :client :keys [request]}]
  (let [cli (client c)
        response (.resumeJob cli (ResumeJobRequest/from-edn request))]
    (Job/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! RunJob

(def ^:private RunJob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/RunJob]]]
      [:request [:catn [:request :gcp.scheduler.v1/RunJobRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.scheduler.v1/RunJobRequest]]]
      [:client-name [:catn [:client :gcp.scheduler.core/client] [:name :string]]]]})

(dwim/defdwim ->RunJob
  {:facade      gcp.scheduler/run-job
   :cmd         :gcp.scheduler.core/RunJob
   :group       :jobs
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.scheduler.v1/Job}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "runJob"}
   :arities     RunJob-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/RunJob))
                      (cond-> {:op      :gcp.scheduler.core/RunJob
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/RunJob [{c :client :keys [request]}]
  (let [cli (client c)
        response (.runJob cli (RunJobRequest/from-edn request))]
    (Job/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateJob

(def ^:private UpdateJob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.scheduler.core/UpdateJob]]]
      [:request [:catn [:request :gcp.scheduler.v1/UpdateJobRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.scheduler.core/client] [:request :gcp.scheduler.v1/UpdateJobRequest]]]]})

(dwim/defdwim ->UpdateJob
  {:facade      gcp.scheduler/update-job
   :cmd         :gcp.scheduler.core/UpdateJob
   :group       :jobs
   :semantics   #{:sync :blocking :update}
   :returns     {:schema :gcp.scheduler.v1/Job}
   :java/method {:class "com.google.cloud.scheduler.v1.CloudSchedulerClient" :method "updateJob"}
   :arities     UpdateJob-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.scheduler.core/UpdateJob))
                      (cond-> {:op      :gcp.scheduler.core/UpdateJob
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.scheduler.core/UpdateJob [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateJob cli (UpdateJobRequest/from-edn request))]
    (Job/to-edn response)))
