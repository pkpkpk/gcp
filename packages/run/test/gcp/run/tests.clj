(ns gcp.run.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.run.BuildsSettings :as BuildsSettings]
   [gcp.run.ExecutionsSettings :as ExecutionsSettings]
   [gcp.run.InstancesSettings :as InstancesSettings]
   [gcp.run.JobsSettings :as JobsSettings]
   [gcp.run.RevisionsSettings :as RevisionsSettings]
   [gcp.run.ServicesSettings :as ServicesSettings]
   [gcp.run.SourceUploadSettings :as SourceUploadSettings]
   [gcp.run.TasksSettings :as TasksSettings]
   [gcp.run.WorkerPoolsSettings :as WorkerPoolsSettings]
   [gcp.run.builds :as builds]
   [gcp.run.builds.core :as builds-core]
   [gcp.run.executions :as executions]
   [gcp.run.executions.core :as executions-core]
   [gcp.run.instances :as instances]
   [gcp.run.instances.core :as instances-core]
   [gcp.run.jobs :as jobs]
   [gcp.run.jobs.core :as jobs-core]
   [gcp.run.revisions :as revisions]
   [gcp.run.revisions.core :as revisions-core]
   [gcp.run.services :as services]
   [gcp.run.services.core :as services-core]
   [gcp.run.source-upload :as source-upload]
   [gcp.run.source-upload.core :as source-upload-core]
   [gcp.run.tasks :as tasks]
   [gcp.run.tasks.core :as tasks-core]
   [gcp.run.v2.CreateJobRequest :as CreateJobRequest]
   [gcp.run.v2.CreateServiceRequest :as CreateServiceRequest]
   [gcp.run.v2.Execution :as Execution]
   [gcp.run.v2.Instance :as Instance]
   [gcp.run.v2.Job :as Job]
   [gcp.run.v2.Revision :as Revision]
   [gcp.run.v2.Service :as Service]
   [gcp.run.v2.SubmitBuildRequest :as SubmitBuildRequest]
   [gcp.run.v2.Task :as Task]
   [gcp.run.v2.WorkerPool :as WorkerPool]
   [gcp.run.worker-pools :as worker-pools]
   [gcp.run.worker-pools.core :as worker-pools-core])
  (:import
   (com.google.cloud.run.v2 BuildsSettings ExecutionsSettings InstancesSettings
                            JobsSettings RevisionsSettings ServicesSettings
                            SourceUploadSettings TasksSettings WorkerPoolsSettings)))

(deftest facade-metadata-test
  (testing "all 9 facades expose discover and build-info"
    (doseq [d [services/discover jobs/discover executions/discover
               tasks/discover revisions/discover worker-pools/discover
               instances/discover builds/discover source-upload/discover]]
      (is (map? (d))))
    (doseq [b [services/build-info jobs/build-info executions/build-info
               tasks/build-info revisions/build-info worker-pools/build-info
               instances/build-info builds/build-info source-upload/build-info]]
      (is (map? (b)))))
  (testing "all 9 *Settings/from-edn accept nil"
    (is (instance? ServicesSettings (ServicesSettings/from-edn nil)))
    (is (instance? JobsSettings (JobsSettings/from-edn nil)))
    (is (instance? ExecutionsSettings (ExecutionsSettings/from-edn nil)))
    (is (instance? TasksSettings (TasksSettings/from-edn nil)))
    (is (instance? RevisionsSettings (RevisionsSettings/from-edn nil)))
    (is (instance? WorkerPoolsSettings (WorkerPoolsSettings/from-edn nil)))
    (is (instance? InstancesSettings (InstancesSettings/from-edn nil)))
    (is (instance? BuildsSettings (BuildsSettings/from-edn nil)))
    (is (instance? SourceUploadSettings (SourceUploadSettings/from-edn nil)))))

(deftest dwim-normalization-test
  (let [parent "projects/my-proj/locations/us-central1"
        svc (str parent "/services/my-svc")
        rev (str svc "/revisions/my-svc-00001")
        job (str parent "/jobs/my-job")
        exec (str job "/executions/my-exec")
        task (str exec "/tasks/my-task")
        wp (str parent "/workerPools/my-wp")
        inst (str parent "/instances/my-inst")
        build-req {:parent parent
                   :storageSource {:bucket "b" :object "src.tar.gz"}
                   :imageUri "us-central1-docker.pkg.dev/my-proj/r/img:latest"}]
    (testing "request maps"
      (is (= {:op :gcp.run.services.core/ListServices :request {:parent parent}}
             (services-core/->ListServices [{:parent parent}])))
      (is (= {:op :gcp.run.services.core/GetService :request {:name svc}}
             (services-core/->GetService [{:name svc}])))
      (is (= {:op :gcp.run.jobs.core/ListJobs :request {:parent parent}}
             (jobs-core/->ListJobs [{:parent parent}])))
      (is (= {:op :gcp.run.jobs.core/GetJob :request {:name job}}
             (jobs-core/->GetJob [{:name job}])))
      (is (= {:op :gcp.run.executions.core/ListExecutions :request {:parent job}}
             (executions-core/->ListExecutions [{:parent job}])))
      (is (= {:op :gcp.run.executions.core/GetExecution :request {:name exec}}
             (executions-core/->GetExecution [{:name exec}])))
      (is (= {:op :gcp.run.tasks.core/ListTasks :request {:parent exec}}
             (tasks-core/->ListTasks [{:parent exec}])))
      (is (= {:op :gcp.run.tasks.core/GetTask :request {:name task}}
             (tasks-core/->GetTask [{:name task}])))
      (is (= {:op :gcp.run.revisions.core/ListRevisions :request {:parent svc}}
             (revisions-core/->ListRevisions [{:parent svc}])))
      (is (= {:op :gcp.run.revisions.core/GetRevision :request {:name rev}}
             (revisions-core/->GetRevision [{:name rev}])))
      (is (= {:op :gcp.run.worker-pools.core/ListWorkerPools :request {:parent parent}}
             (worker-pools-core/->ListWorkerPools [{:parent parent}])))
      (is (= {:op :gcp.run.worker-pools.core/GetWorkerPool :request {:name wp}}
             (worker-pools-core/->GetWorkerPool [{:name wp}])))
      (is (= {:op :gcp.run.instances.core/ListInstances :request {:parent parent}}
             (instances-core/->ListInstances [{:parent parent}])))
      (is (= {:op :gcp.run.instances.core/GetInstance :request {:name inst}}
             (instances-core/->GetInstance [{:name inst}])))
      (is (= {:op :gcp.run.builds.core/SubmitBuild :request build-req}
             (builds-core/->SubmitBuild [build-req])))
      (is (= {:op :gcp.run.source-upload.core/UploadSource :request {:parent parent}}
             (source-upload-core/->UploadSource [{:parent parent}]))))
    (testing "shorthand string arities"
      (is (= {:op :gcp.run.services.core/ListServices :request {:parent parent}}
             (services-core/->ListServices [parent])))
      (is (= {:op :gcp.run.services.core/GetService :request {:name svc}}
             (services-core/->GetService [svc])))
      (is (= {:op :gcp.run.services.core/DeleteServiceAsync :request {:name svc}}
             (services-core/->DeleteServiceAsync [svc])))
      (is (= {:op :gcp.run.services.core/GetIamPolicy :request {:resource svc}}
             (services-core/->GetIamPolicy [svc])))
      (is (= {:op :gcp.run.jobs.core/ListJobs :request {:parent parent}}
             (jobs-core/->ListJobs [parent])))
      (is (= {:op :gcp.run.jobs.core/GetJob :request {:name job}}
             (jobs-core/->GetJob [job])))
      (is (= {:op :gcp.run.jobs.core/RunJobAsync :request {:name job}}
             (jobs-core/->RunJobAsync [job])))
      (is (= {:op :gcp.run.executions.core/GetExecution :request {:name exec}}
             (executions-core/->GetExecution [exec])))
      (is (= {:op :gcp.run.executions.core/CancelExecutionAsync :request {:name exec}}
             (executions-core/->CancelExecutionAsync [exec])))
      (is (= {:op :gcp.run.tasks.core/ListTasks :request {:parent exec}}
             (tasks-core/->ListTasks [exec])))
      (is (= {:op :gcp.run.tasks.core/GetTask :request {:name task}}
             (tasks-core/->GetTask [task])))
      (is (= {:op :gcp.run.revisions.core/ListRevisions :request {:parent svc}}
             (revisions-core/->ListRevisions [svc])))
      (is (= {:op :gcp.run.revisions.core/GetRevision :request {:name rev}}
             (revisions-core/->GetRevision [rev])))
      (is (= {:op :gcp.run.worker-pools.core/ListWorkerPools :request {:parent parent}}
             (worker-pools-core/->ListWorkerPools [parent])))
      (is (= {:op :gcp.run.worker-pools.core/GetWorkerPool :request {:name wp}}
             (worker-pools-core/->GetWorkerPool [wp])))
      (is (= {:op :gcp.run.instances.core/ListInstances :request {:parent parent}}
             (instances-core/->ListInstances [parent])))
      (is (= {:op :gcp.run.instances.core/StartInstanceAsync :request {:name inst}}
             (instances-core/->StartInstanceAsync [inst])))
      (is (= {:op :gcp.run.instances.core/StopInstanceAsync :request {:name inst}}
             (instances-core/->StopInstanceAsync [inst])))
      (is (= {:op :gcp.run.source-upload.core/UploadSource :request {:parent parent}}
             (source-upload-core/->UploadSource [parent]))))))

(deftest bindings-roundtrip-test
  (let [parent "projects/p/locations/us-central1"
        svc {:name (str parent "/services/s")
             :description "demo"
             :scaling {:minInstanceCount 0 :maxInstanceCount 2}
             :template {:containers [{:image "gcr.io/cloudrun/hello"}]}}
        job {:name (str parent "/jobs/j")
             :template {:taskCount 1
                        :template {:containers [{:image "gcr.io/cloudrun/hello"}]}}}
        exec {:name (str parent "/jobs/j/executions/e")}
        rev {:name (str parent "/services/s/revisions/r")}
        task {:name (str parent "/jobs/j/executions/e/tasks/t")}
        wp {:name (str parent "/workerPools/wp")
            :template {:containers [{:image "gcr.io/cloudrun/hello"}]}}
        inst {:name (str parent "/instances/i")
              :containers [{:image "gcr.io/cloudrun/hello"}]}
        build-req {:parent parent
                   :storageSource {:bucket "b" :object "src.tar.gz"}
                   :imageUri "us-central1-docker.pkg.dev/p/r/img:latest"}]
    (doseq [[label schema-key from-fn to-fn sample expected-name]
            [["Service" :gcp.run.v2/Service Service/from-edn Service/to-edn svc (:name svc)]
             ["Job" :gcp.run.v2/Job Job/from-edn Job/to-edn job (:name job)]
             ["Execution" :gcp.run.v2/Execution Execution/from-edn Execution/to-edn exec (:name exec)]
             ["Revision" :gcp.run.v2/Revision Revision/from-edn Revision/to-edn rev (:name rev)]
             ["Task" :gcp.run.v2/Task Task/from-edn Task/to-edn task (:name task)]
             ["WorkerPool" :gcp.run.v2/WorkerPool WorkerPool/from-edn WorkerPool/to-edn wp (:name wp)]
             ["Instance" :gcp.run.v2/Instance Instance/from-edn Instance/to-edn inst (:name inst)]]]
      (testing (str label " roundtrip")
        (is (g/valid? schema-key sample))
        (let [rt (to-fn (from-fn sample))]
          (is (g/valid? schema-key rt))
          (is (= expected-name (:name rt)))
          (when (= "Service" label)
            (is (= 2 (get-in rt [:scaling :maxInstanceCount]))))
          (when (= "Job" label)
            (is (= 1 (get-in rt [:template :taskCount])))))))
    (testing "CreateServiceRequest roundtrip"
      (let [req {:parent parent :serviceId "s" :service svc}
            rt (CreateServiceRequest/to-edn (CreateServiceRequest/from-edn req))]
        (is (g/valid? :gcp.run.v2/CreateServiceRequest rt))
        (is (= "s" (:serviceId rt)))
        (is (= (:name svc) (get-in rt [:service :name])))))
    (testing "CreateJobRequest roundtrip"
      (let [req {:parent parent :jobId "j" :job job}
            rt (CreateJobRequest/to-edn (CreateJobRequest/from-edn req))]
        (is (g/valid? :gcp.run.v2/CreateJobRequest rt))
        (is (= "j" (:jobId rt)))
        (is (= (:name job) (get-in rt [:job :name])))))
    (testing "SubmitBuildRequest roundtrip"
      (let [rt (SubmitBuildRequest/to-edn (SubmitBuildRequest/from-edn build-req))]
        (is (g/valid? :gcp.run.v2/SubmitBuildRequest rt))
        (is (= parent (:parent rt)))
        (is (= "b" (get-in rt [:storageSource :bucket])))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.run.tests))

(defn run-cloud-tests []
  (require 'gcp.run.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.run.tests.cloud-tests))

(defn run-tests []
  (require 'gcp.run.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.run.tests
                          'gcp.run.tests.cloud-tests))
