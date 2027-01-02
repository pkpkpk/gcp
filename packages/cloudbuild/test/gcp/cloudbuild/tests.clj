(ns gcp.cloudbuild.tests
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is run-tests testing]]
   [gcp.cloudbuild :as cb]
   [gcp.cloudbuild.CloudBuildSettings :as CloudBuildSettings]
   [gcp.cloudbuild.RepositoryManagerSettings :as RepositoryManagerSettings]
   [gcp.cloudbuild.core :as cb-core]
   [gcp.cloudbuild.repositories :as repos]
   [gcp.cloudbuild.repositories.core :as repos-core]
   [gcp.cloudbuild.v1.Build :as Build]
   [gcp.cloudbuild.v1.BuildTrigger :as BuildTrigger]
   [gcp.cloudbuild.v1.Dependency :as Dependency]
   [gcp.cloudbuild.v1.GitFileSource :as GitFileSource]
   [gcp.cloudbuild.v1.GitRepoSource :as GitRepoSource]
   [gcp.cloudbuild.v2.Connection :as Connection]
   [gcp.global :as g])
  (:import
   (com.google.cloud.devtools.cloudbuild.v1 CloudBuildSettings)
   (com.google.cloud.devtools.cloudbuild.v2 RepositoryManagerSettings)))

(deftest facade-metadata-and-lifecycle-test
  (testing "both facades expose discover, build-info, client, new-client, and close-clients!"
    (doseq [d [cb/discover repos/discover]]
      (is (map? (d))))
    (doseq [b [cb/build-info repos/build-info]]
      (is (map? (b))))
    (doseq [f [cb/client cb/new-client cb/close-clients!
               repos/client repos/new-client repos/close-clients!]]
      (is (fn? f))))
  (testing "offline (discover :readme) returns package README"
    (let [rd (cb/discover :readme)]
      (is (string? rd))
      (is (string/includes? rd "gcp.cloudbuild"))
      (is (string/includes? rd "repositories")))))

(deftest settings-factory-test
  (testing "CloudBuildSettings & RepositoryManagerSettings accept nil, map, instance, and reject unknown keys"
    (binding [g/*strict-mode* :throw]
      (let [s1-nil  (CloudBuildSettings/from-edn nil)
            s1-map  (CloudBuildSettings/from-edn {:endpoint       "cloudbuild.googleapis.com:443"
                                                  :quotaProjectId "test-project"
                                                  :headers        {"x-test" "1"}})
            s1-same (CloudBuildSettings/from-edn s1-map)
            s2-nil  (RepositoryManagerSettings/from-edn nil)
            s2-map  (RepositoryManagerSettings/from-edn {:endpoint       "cloudbuild.googleapis.com:443"
                                                         :quotaProjectId "test-project"})
            s2-same (RepositoryManagerSettings/from-edn s2-map)]
        (is (instance? CloudBuildSettings s1-nil))
        (is (= "test-project" (.getQuotaProjectId s1-map)))
        (is (= {"x-test" "1"} (.getHeaders (.getHeaderProvider s1-map))))
        (is (identical? s1-map s1-same))
        (is (instance? RepositoryManagerSettings s2-nil))
        (is (= "test-project" (.getQuotaProjectId s2-map)))
        (is (identical? s2-map s2-same)))
      (is (thrown? clojure.lang.ExceptionInfo
                   (CloudBuildSettings/from-edn {:bogusKey 123})))
      (is (thrown? clojure.lang.ExceptionInfo
                   (RepositoryManagerSettings/from-edn {:bogusKey 123}))))))

(deftest dual-oneof-roundtrip-test
  (testing "all 3 dual-oneof messages roundtrip cleanly and reject conflicting oneof keys"
    (binding [g/*strict-mode* :throw]
      ;; Dependency: DepCase (empty / gitSource / genericArtifact) + nested RepotypeCase (url / developerConnect)
      (is (= {:empty true}
             (Dependency/to-edn (Dependency/from-edn {:empty true}))))
      (let [git-url {:gitSource {:repository {:url "https://github.com/pkpkpk/gcp"}
                                 :revision   "main"
                                 :destPath   "repo"
                                 :depth      1}}]
        (is (= git-url
               (Dependency/to-edn (Dependency/from-edn git-url)))))
      (let [git-dc {:gitSource {:repository {:developerConnect "projects/p/locations/l/connections/c/gitRepositoryLinks/r"}
                                :revision   "main"
                                :destPath   "repo"
                                :depth      1}}]
        (is (= git-dc
               (Dependency/to-edn (Dependency/from-edn git-dc)))))
      (let [gen-art {:genericArtifact {:resource "projects/p/locations/us/repositories/r/packages/pkg/versions/v1"
                                       :destPath "pkg"}}]
        (is (= gen-art
               (Dependency/to-edn (Dependency/from-edn gen-art)))))
      (is (thrown? clojure.lang.ExceptionInfo
                   (Dependency/from-edn {:empty     true
                                         :gitSource {:repository {:url "https://example.com/r"}
                                                     :revision   "main"
                                                     :destPath   "repo"}})))
      (is (thrown? clojure.lang.ExceptionInfo
                   (Dependency/from-edn {:gitSource {:repository {:url              "https://example.com/r"
                                                                  :developerConnect "projects/p/locations/l/connections/c/gitRepositoryLinks/r"}
                                                     :revision   "main"
                                                     :destPath   "repo"}})))

      ;; GitFileSource: EnterpriseConfigCase + SourceCase
      (let [gfs {:path                   "cloudbuild.yaml"
                 :repository             "projects/p/locations/l/connections/c/repositories/r"
                 :githubEnterpriseConfig "projects/p/locations/l/githubEnterpriseConfigs/g"
                 :repoType               "GITHUB"}]
        (is (= gfs (GitFileSource/to-edn (GitFileSource/from-edn gfs)))))
      (let [gfs-uri {:path                  "cloudbuild.yaml"
                     :uri                   "https://github.com/pkpkpk/gcp"
                     :bitbucketServerConfig "projects/p/locations/l/bitbucketServerConfigs/b"
                     :repoType              "BITBUCKET_SERVER"}]
        (is (= gfs-uri (GitFileSource/to-edn (GitFileSource/from-edn gfs-uri)))))
      (is (thrown? clojure.lang.ExceptionInfo
                   (GitFileSource/from-edn {:githubEnterpriseConfig "a"
                                            :bitbucketServerConfig  "b"})))

      ;; GitRepoSource: EnterpriseConfigCase + SourceCase
      (let [grs {:repository            "projects/p/locations/l/connections/c/repositories/r"
                 :bitbucketServerConfig "projects/p/locations/l/bitbucketServerConfigs/b"
                 :repoType              "BITBUCKET_SERVER"}]
        (is (= grs (GitRepoSource/to-edn (GitRepoSource/from-edn grs)))))
      (let [grs-uri {:uri                    "https://github.com/pkpkpk/gcp"
                     :repoType               "GITHUB"
                     :githubEnterpriseConfig "projects/p/locations/l/githubEnterpriseConfigs/g"}]
        (is (= grs-uri (GitRepoSource/to-edn (GitRepoSource/from-edn grs-uri)))))
      (is (thrown? clojure.lang.ExceptionInfo
                   (GitRepoSource/from-edn {:githubEnterpriseConfig "a"
                                            :bitbucketServerConfig  "b"}))))))

(deftest core-proto-roundtrip-test
  (testing "Build, BuildTrigger, and Connection roundtrip cleanly under *strict-mode* :throw"
    (binding [g/*strict-mode* :throw]
      (let [build {:steps   [{:name "alpine"
                              :args ["echo" "ok"]}]
                   :timeout {:seconds 60}
                   :options {:logging "CLOUD_LOGGING_ONLY"}}
            rt    (Build/to-edn (Build/from-edn build))]
        (is (= "alpine" (get-in rt [:steps 0 :name])))
        (is (= ["echo" "ok"] (get-in rt [:steps 0 :args])))
        (is (= 60 (get-in rt [:timeout :seconds])))
        (is (= "CLOUD_LOGGING_ONLY" (get-in rt [:options :logging]))))
      (let [trigger {:name        "unit-test-trigger"
                     :description "disabled offline test trigger"
                     :disabled    true
                     :build       {:steps [{:name "alpine" :args ["echo" "noop"]}]}}
            rt      (BuildTrigger/to-edn (BuildTrigger/from-edn trigger))]
        (is (= "unit-test-trigger" (:name rt)))
        (is (true? (:disabled rt)))
        (is (= "alpine" (get-in rt [:build :steps 0 :name]))))
      (let [conn {:name         "projects/p/locations/us-central1/connections/gh"
                  :githubConfig {:appInstallationId 12345}
                  :disabled     false}
            rt   (Connection/to-edn (Connection/from-edn conn))]
        (is (= "projects/p/locations/us-central1/connections/gh" (:name rt)))
        (is (= 12345 (get-in rt [:githubConfig :appInstallationId])))))))

(deftest dwim-normalization-test
  (testing "regional and legacy project string shorthands normalize cleanly"
    (is (= {:op :gcp.cloudbuild.core/ListBuilds :request {:projectId "my-proj"}}
           (cb-core/->ListBuilds ["my-proj"])))
    (is (= {:op      :gcp.cloudbuild.core/ListBuilds
            :request {:projectId "my-proj"
                      :parent    "projects/my-proj/locations/us-central1"}}
           (cb-core/->ListBuilds ["projects/my-proj/locations/us-central1"])))
    (is (= {:op :gcp.cloudbuild.core/ListBuildTriggers :request {:projectId "my-proj"}}
           (cb-core/->ListBuildTriggers ["my-proj"])))
    (is (= {:op      :gcp.cloudbuild.core/ListBuildTriggers
            :request {:projectId "my-proj"
                      :parent    "projects/my-proj/locations/us-central1"}}
           (cb-core/->ListBuildTriggers ["projects/my-proj/locations/us-central1"])))
    (is (= {:op :gcp.cloudbuild.core/GetBuild :request {:projectId "my-proj" :id "b-1"}}
           (cb-core/->GetBuild ["my-proj" "b-1"])))
    (is (= {:op      :gcp.cloudbuild.core/GetBuild
            :request {:projectId "my-proj"
                      :id        "b-1"
                      :name      "projects/my-proj/locations/us-central1/builds/b-1"}}
           (cb-core/->GetBuild ["projects/my-proj/locations/us-central1/builds/b-1"])))
    (is (= {:op :gcp.cloudbuild.core/GetBuildTrigger :request {:projectId "my-proj" :triggerId "t-1"}}
           (cb-core/->GetBuildTrigger ["my-proj" "t-1"])))
    (is (= {:op :gcp.cloudbuild.core/DeleteBuildTrigger :request {:projectId "my-proj" :triggerId "t-1"}}
           (cb-core/->DeleteBuildTrigger ["my-proj" "t-1"])))
    (is (= {:op :gcp.cloudbuild.core/GetWorkerPool :request {:name "projects/my-proj/locations/us-central1/workerPools/wp-1"}}
           (cb-core/->GetWorkerPool ["projects/my-proj/locations/us-central1/workerPools/wp-1"])))
    (is (= {:op :gcp.cloudbuild.core/ListWorkerPools :request {:parent "projects/my-proj/locations/us-central1"}}
           (cb-core/->ListWorkerPools ["projects/my-proj/locations/us-central1"])))
    (is (= {:op :gcp.cloudbuild.core/GetDefaultServiceAccount :request {:name "projects/my-proj/locations/us-central1/defaultServiceAccount"}}
           (cb-core/->GetDefaultServiceAccount ["projects/my-proj/locations/us-central1/defaultServiceAccount"])))
    (is (= {:op :gcp.cloudbuild.repositories.core/ListConnections :request {:parent "projects/my-proj/locations/us-central1"}}
           (repos-core/->ListConnections ["projects/my-proj/locations/us-central1"])))
    (is (= {:op :gcp.cloudbuild.repositories.core/GetConnection :request {:name "projects/my-proj/locations/us-central1/connections/c-1"}}
           (repos-core/->GetConnection ["projects/my-proj/locations/us-central1/connections/c-1"])))
    (is (= {:op :gcp.cloudbuild.repositories.core/ListRepositories :request {:parent "projects/my-proj/locations/us-central1/connections/c-1"}}
           (repos-core/->ListRepositories ["projects/my-proj/locations/us-central1/connections/c-1"])))
    (is (= {:op :gcp.cloudbuild.repositories.core/GetRepository :request {:name "projects/my-proj/locations/us-central1/connections/c-1/repositories/r-1"}}
           (repos-core/->GetRepository ["projects/my-proj/locations/us-central1/connections/c-1/repositories/r-1"])))))

(defn run-unit-tests
  "Runs strictly offline unit tests for gcp.cloudbuild."
  []
  (run-tests 'gcp.cloudbuild.tests))

(defn run-cloud-tests
  "Lazily loads and runs opt-in live cloud smoke tests (GCP_CLOUDBUILD_CLOUD_TEST=1)."
  []
  (require 'gcp.cloudbuild.tests.cloud-tests)
  ((ns-resolve 'gcp.cloudbuild.tests.cloud-tests 'run-cloud-tests)))

(defn run-tests-all
  []
  (run-unit-tests))
