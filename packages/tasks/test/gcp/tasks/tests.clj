(ns gcp.tasks.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.tasks :as tasks]
   [gcp.tasks.CloudTasksSettings :as CloudTasksSettings]
   [gcp.tasks.core :as core]
   [gcp.tasks.v2.CreateQueueRequest :as CreateQueueRequest]
   [gcp.tasks.v2.CreateTaskRequest :as CreateTaskRequest]
   [gcp.tasks.v2.Queue :as Queue]
   [gcp.tasks.v2.Task :as Task]
   [gcp.tasks.v2.UpdateQueueRequest :as UpdateQueueRequest])
  (:import
   (com.google.cloud.tasks.v2 CloudTasksSettings)))

(deftest facade-metadata-test
  (testing "discover and build-info return expected maps"
    (is (map? (tasks/discover)))
    (is (map? (tasks/build-info))))
  (testing "CloudTasksSettings/from-edn accepts nil and map"
    (is (instance? CloudTasksSettings
                   (CloudTasksSettings/from-edn nil)))
    (is (instance? CloudTasksSettings
                   (CloudTasksSettings/from-edn {:endpoint "cloudtasks.googleapis.com:443"})))))

(deftest dwim-normalization-test
  (let [parent "projects/my-proj/locations/us-central1"
        queue-name (str parent "/queues/my-queue")
        task-name (str queue-name "/tasks/my-task")]
    (testing "request maps"
      (is (= {:op :gcp.tasks.core/ListQueues :request {:parent parent}}
             (core/->ListQueues [{:parent parent}])))
      (is (= {:op :gcp.tasks.core/GetQueue :request {:name queue-name}}
             (core/->GetQueue [{:name queue-name}])))
      (is (= {:op :gcp.tasks.core/CreateQueue :request {:parent parent :queue {:name queue-name}}}
             (core/->CreateQueue [{:parent parent :queue {:name queue-name}}])))
      (is (= {:op :gcp.tasks.core/UpdateQueue :request {:queue {:name queue-name} :updateMask ["rate_limits"]}}
             (core/->UpdateQueue [{:queue {:name queue-name} :updateMask ["rate_limits"]}])))
      (is (= {:op :gcp.tasks.core/DeleteQueue :request {:name queue-name}}
             (core/->DeleteQueue [{:name queue-name}])))
      (is (= {:op :gcp.tasks.core/PauseQueue :request {:name queue-name}}
             (core/->PauseQueue [{:name queue-name}])))
      (is (= {:op :gcp.tasks.core/ResumeQueue :request {:name queue-name}}
             (core/->ResumeQueue [{:name queue-name}])))
      (is (= {:op :gcp.tasks.core/PurgeQueue :request {:name queue-name}}
             (core/->PurgeQueue [{:name queue-name}])))
      (is (= {:op :gcp.tasks.core/CreateTask
              :request {:parent queue-name :task {:httpRequest {:url "https://example.com/hook"}}}}
             (core/->CreateTask [{:parent queue-name :task {:httpRequest {:url "https://example.com/hook"}}}])))
      (is (= {:op :gcp.tasks.core/GetTask :request {:name task-name}}
             (core/->GetTask [{:name task-name}])))
      (is (= {:op :gcp.tasks.core/ListTasks :request {:parent queue-name}}
             (core/->ListTasks [{:parent queue-name}])))
      (is (= {:op :gcp.tasks.core/DeleteTask :request {:name task-name}}
             (core/->DeleteTask [{:name task-name}])))
      (is (= {:op :gcp.tasks.core/RunTask :request {:name task-name}}
             (core/->RunTask [{:name task-name}])))
      (is (= {:op :gcp.tasks.core/GetLocation :request {:name parent}}
             (core/->GetLocation [{:name parent}])))
      (is (= {:op :gcp.tasks.core/GetIamPolicy :request {:resource queue-name}}
             (core/->GetIamPolicy [{:resource queue-name}])))
      (is (= {:op :gcp.tasks.core/GetCmekConfig :request {:name (str parent "/cmekConfig")}}
             (core/->GetCmekConfig [{:name (str parent "/cmekConfig")}]))))
    (testing "shorthand string arities"
      (is (= {:op :gcp.tasks.core/ListQueues :request {:parent parent}}
             (core/->ListQueues [parent])))
      (is (= {:op :gcp.tasks.core/GetQueue :request {:name queue-name}}
             (core/->GetQueue [queue-name])))
      (is (= {:op :gcp.tasks.core/DeleteQueue :request {:name queue-name}}
             (core/->DeleteQueue [queue-name])))
      (is (= {:op :gcp.tasks.core/PauseQueue :request {:name queue-name}}
             (core/->PauseQueue [queue-name])))
      (is (= {:op :gcp.tasks.core/ResumeQueue :request {:name queue-name}}
             (core/->ResumeQueue [queue-name])))
      (is (= {:op :gcp.tasks.core/PurgeQueue :request {:name queue-name}}
             (core/->PurgeQueue [queue-name])))
      (is (= {:op :gcp.tasks.core/GetTask :request {:name task-name}}
             (core/->GetTask [task-name])))
      (is (= {:op :gcp.tasks.core/ListTasks :request {:parent queue-name}}
             (core/->ListTasks [queue-name])))
      (is (= {:op :gcp.tasks.core/DeleteTask :request {:name task-name}}
             (core/->DeleteTask [task-name])))
      (is (= {:op :gcp.tasks.core/RunTask :request {:name task-name}}
             (core/->RunTask [task-name])))
      (is (= {:op :gcp.tasks.core/GetLocation :request {:name parent}}
             (core/->GetLocation [parent])))
      (is (= {:op :gcp.tasks.core/GetIamPolicy :request {:resource queue-name}}
             (core/->GetIamPolicy [queue-name])))
      (is (= {:op :gcp.tasks.core/GetCmekConfig :request {:name (str parent "/cmekConfig")}}
             (core/->GetCmekConfig [(str parent "/cmekConfig")]))))))

(deftest bindings-roundtrip-test
  (let [queue {:name "projects/my-proj/locations/us-central1/queues/my-queue"
               :rateLimits {:maxDispatchesPerSecond 5.0
                            :maxConcurrentDispatches 10}
               :retryConfig {:maxAttempts 3
                             :maxDoublings 4}}
        task {:name "projects/my-proj/locations/us-central1/queues/my-queue/tasks/my-task"
              :httpRequest {:url "https://example.com/hook"
                            :httpMethod "POST"
                            :headers {"X-Test" "1"}
                            :body "hello"}}]
    (testing "Queue roundtrip"
      (is (g/valid? :gcp.tasks.v2/Queue queue))
      (let [rt (Queue/to-edn (Queue/from-edn queue))]
        (is (g/valid? :gcp.tasks.v2/Queue rt))
        (is (= (:name queue) (:name rt)))
        (is (= 10 (get-in rt [:rateLimits :maxConcurrentDispatches])))
        (is (= 3 (get-in rt [:retryConfig :maxAttempts])))))
    (testing "Task roundtrip with httpRequest"
      (is (g/valid? :gcp.tasks.v2/Task task))
      (let [rt (Task/to-edn (Task/from-edn task))]
        (is (g/valid? :gcp.tasks.v2/Task rt))
        (is (= (:name task) (:name rt)))
        (is (= "https://example.com/hook" (get-in rt [:httpRequest :url])))
        (is (= "POST" (get-in rt [:httpRequest :httpMethod])))
        (is (= {:X-Test "1"} (get-in rt [:httpRequest :headers])))
        (is (= "hello" (get-in rt [:httpRequest :body])))))
    (testing "CreateQueueRequest / CreateTaskRequest / UpdateQueueRequest roundtrips"
      (let [cq (CreateQueueRequest/to-edn (CreateQueueRequest/from-edn {:parent "projects/my-proj/locations/us-central1" :queue queue}))]
        (is (g/valid? :gcp.tasks.v2/CreateQueueRequest cq))
        (is (= (:name queue) (get-in cq [:queue :name]))))
      (let [ct (CreateTaskRequest/to-edn (CreateTaskRequest/from-edn {:parent (:name queue) :task task}))]
        (is (g/valid? :gcp.tasks.v2/CreateTaskRequest ct))
        (is (= (:name queue) (:parent ct))))
      (let [uq (UpdateQueueRequest/to-edn (UpdateQueueRequest/from-edn {:queue queue :updateMask ["rate_limits"]}))]
        (is (g/valid? :gcp.tasks.v2/UpdateQueueRequest uq))
        (is (= ["rate_limits"] (:updateMask uq)))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.tasks.tests))

(defn run-cloud-tests []
  (require 'gcp.tasks.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.tasks.tests.cloud-tests))

(defn run-tests []
  (require 'gcp.tasks.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.tasks.tests
                          'gcp.tasks.tests.cloud-tests))
