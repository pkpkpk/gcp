(ns gcp.cloudbuild.tests.cloud-tests
  "Cost-guarded live Cloud Build smoke test.
   - Read-only lists + disabled webhook trigger CRUD ($0): gated behind GCP_CLOUDBUILD_CLOUD_TEST=1.
   - Actual billable build execution: separately gated behind GCP_CLOUDBUILD_RUN_BUILD=1."
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is testing]]
   [gcp.cloudbuild :as cb]
   [gcp.cloudbuild.repositories :as repos]
   [gcp.global :as g])
  (:import
   (java.util UUID)))

(def ^:dynamic *run-cloud-test?* nil)
(def ^:dynamic *run-build-test?* nil)

(defn- env-project []
  (or (System/getenv "GOOGLE_CLOUD_PROJECT")
      (System/getenv "GCP_PROJECT")
      (System/getenv "GCP_TEST_PROJECT")
      (System/getenv "GCLOUD_PROJECT")
      "pkpkpk-505301"))

(defn- env-location []
  (or (System/getenv "GCP_TEST_LOCATION")
      "us-central1"))

(deftest cloudbuild-zero-cost-smoke-test
  (if-not (or *run-cloud-test?* (= "1" (System/getenv "GCP_CLOUDBUILD_CLOUD_TEST")))
    (testing "skipped (set GCP_CLOUDBUILD_CLOUD_TEST=1 to enable)"
      (is true))
    (let [project  (env-project)
          location (env-location)
          parent   (str "projects/" project "/locations/" location)
          run-id   (subs (str (UUID/randomUUID)) 0 8)
          t-name   (str "gcp-clj-smoke-" run-id)]
      (testing "read-only list RPCs across v1 and v2"
        (is (seq? (doall (take 5 (cb/list-builds parent)))))
        (is (seq? (doall (take 5 (cb/list-build-triggers parent)))))
        (is (seq? (doall (take 5 (cb/list-worker-pools parent)))))
        (is (seq? (doall (take 5 (repos/list-connections parent))))))
      (testing "disabled trigger CRUD with guaranteed finally delete ($0, zero builds run)"
        (let [raw-sa  (or (System/getenv "GCP_CLOUDBUILD_TRIGGER_SA")
                          (:serviceAccountEmail (cb/get-default-service-account (str parent "/defaultServiceAccount"))))
              ;; Cloud Build accepts projects/{projectId}/serviceAccounts/... even when defaultServiceAccount returns project number.
              sa      (when raw-sa
                        (string/replace-first raw-sa #"^projects/[^/]+/" (str "projects/" project "/")))
              created (cb/create-build-trigger
                        {:parent    parent
                         :projectId project
                         :trigger   (cond-> {:name        t-name
                                             :description "ephemeral disabled smoke test trigger"
                                             :disabled    true
                                             :build       {:steps [{:name "alpine"
                                                                    :args ["echo" "noop"]}]}}
                                      sa (assoc :serviceAccount sa))})
              tid     (:id created)]
          (try
            (is (some? tid))
            (is (true? (:disabled created)))
            (let [fetched (cb/get-build-trigger {:projectId project
                                                 :triggerId tid
                                                 :name      (str parent "/triggers/" tid)})]
              (is (= t-name (:name fetched))))
            (let [updated (cb/update-build-trigger
                            {:projectId project
                             :triggerId tid
                             :trigger   (assoc created :description "updated smoke test trigger")})]
              (is (= "updated smoke test trigger" (:description updated))))
            (finally
              (when tid
                (cb/delete-build-trigger {:projectId project
                                          :triggerId tid
                                          :name      (str parent "/triggers/" tid)})))))))))

(deftest cloudbuild-live-build-smoke-test
  (if-not (or *run-build-test?* (= "1" (System/getenv "GCP_CLOUDBUILD_RUN_BUILD")))
    (testing "skipped (set GCP_CLOUDBUILD_RUN_BUILD=1 to enable)"
      (is true))
    (let [project  (env-project)
          location (env-location)
          parent   (str "projects/" project "/locations/" location)
          fut      (cb/create-build-async
                     {:parent    parent
                      :projectId project
                      :build     {:steps   [{:name "alpine"
                                             :args ["echo" "ok"]}]
                                  :timeout {:seconds 60}
                                  :options {:logging "CLOUD_LOGGING_ONLY"}}})]
      (is (string? (g/operation-name fut)))
      (let [res (deref fut 120000 ::timeout)]
        (is (not= ::timeout res))
        (is (= "SUCCESS" (:status res)))))))

(defn run-cloud-tests []
  (clojure.test/run-tests 'gcp.cloudbuild.tests.cloud-tests))
