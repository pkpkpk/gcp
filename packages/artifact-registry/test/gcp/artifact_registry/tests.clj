(ns gcp.artifact-registry.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.artifact-registry :as ar]
   [gcp.artifact-registry.ArtifactRegistrySettings :as ArtifactRegistrySettings]
   [gcp.artifact-registry.core :as core]
   [gcp.artifact-registry.v1.CreateRepositoryRequest :as CreateRepositoryRequest]
   [gcp.artifact-registry.v1.Package :as Package]
   [gcp.artifact-registry.v1.Repository :as Repository]
   [gcp.artifact-registry.v1.UpdateRepositoryRequest :as UpdateRepositoryRequest]
   [gcp.global :as g])
  (:import
   (com.google.devtools.artifactregistry.v1 ArtifactRegistrySettings)))

(deftest facade-metadata-test
  (testing "discover and build-info return expected maps"
    (is (map? (ar/discover)))
    (is (map? (ar/build-info))))
  (testing "ArtifactRegistrySettings/from-edn accepts nil and map"
    (is (instance? ArtifactRegistrySettings
                   (ArtifactRegistrySettings/from-edn nil)))
    (is (instance? ArtifactRegistrySettings
                   (ArtifactRegistrySettings/from-edn {:endpoint "artifactregistry.googleapis.com:443"})))))

(deftest dwim-normalization-test
  (let [parent "projects/my-proj/locations/us-central1"
        repo-name (str parent "/repositories/my-repo")
        pkg-name (str repo-name "/packages/my-pkg")]
    (testing "request maps"
      (is (= {:op :gcp.artifact-registry.core/ListRepositories :request {:parent parent}}
             (core/->ListRepositories [{:parent parent}])))
      (is (= {:op :gcp.artifact-registry.core/GetRepository :request {:name repo-name}}
             (core/->GetRepository [{:name repo-name}])))
      (is (= {:op :gcp.artifact-registry.core/CreateRepositoryAsync
              :request {:parent parent :repositoryId "my-repo" :repository {:format "GENERIC"}}}
             (core/->CreateRepositoryAsync [{:parent parent :repositoryId "my-repo" :repository {:format "GENERIC"}}])))
      (is (= {:op :gcp.artifact-registry.core/UpdateRepository
              :request {:repository {:name repo-name :description "updated"} :updateMask ["description"]}}
             (core/->UpdateRepository [{:repository {:name repo-name :description "updated"} :updateMask ["description"]}])))
      (is (= {:op :gcp.artifact-registry.core/DeleteRepositoryAsync :request {:name repo-name}}
             (core/->DeleteRepositoryAsync [{:name repo-name}])))
      (is (= {:op :gcp.artifact-registry.core/ListPackages :request {:parent repo-name}}
             (core/->ListPackages [{:parent repo-name}])))
      (is (= {:op :gcp.artifact-registry.core/GetPackage :request {:name pkg-name}}
             (core/->GetPackage [{:name pkg-name}])))
      (is (= {:op :gcp.artifact-registry.core/GetLocation :request {:name parent}}
             (core/->GetLocation [{:name parent}])))
      (is (= {:op :gcp.artifact-registry.core/GetIamPolicy :request {:resource repo-name}}
             (core/->GetIamPolicy [{:resource repo-name}]))))
    (testing "shorthand string arities"
      (is (= {:op :gcp.artifact-registry.core/ListRepositories :request {:parent parent}}
             (core/->ListRepositories [parent])))
      (is (= {:op :gcp.artifact-registry.core/GetRepository :request {:name repo-name}}
             (core/->GetRepository [repo-name])))
      (is (= {:op :gcp.artifact-registry.core/DeleteRepositoryAsync :request {:name repo-name}}
             (core/->DeleteRepositoryAsync [repo-name])))
      (is (= {:op :gcp.artifact-registry.core/ListPackages :request {:parent repo-name}}
             (core/->ListPackages [repo-name])))
      (is (= {:op :gcp.artifact-registry.core/GetPackage :request {:name pkg-name}}
             (core/->GetPackage [pkg-name])))
      (is (= {:op :gcp.artifact-registry.core/GetLocation :request {:name parent}}
             (core/->GetLocation [parent])))
      (is (= {:op :gcp.artifact-registry.core/GetIamPolicy :request {:resource repo-name}}
             (core/->GetIamPolicy [repo-name]))))))

(deftest bindings-roundtrip-test
  (let [repo {:name "projects/my-proj/locations/us-central1/repositories/my-repo"
              :format "GENERIC"
              :mode "STANDARD_REPOSITORY"
              :description "test repo"
              :labels {"env" "dev"}}
        pkg {:name "projects/my-proj/locations/us-central1/repositories/my-repo/packages/my-pkg"
             :displayName "My Package"
             :annotations {"owner" "platform"}}]
    (testing "Repository roundtrip"
      (is (g/valid? :gcp.artifact-registry.v1/Repository repo))
      (let [rt (Repository/to-edn (Repository/from-edn repo))]
        (is (g/valid? :gcp.artifact-registry.v1/Repository rt))
        (is (= (:name repo) (:name rt)))
        (is (= "GENERIC" (:format rt)))
        (is (= "STANDARD_REPOSITORY" (:mode rt)))
        (is (= "test repo" (:description rt)))
        (is (= {:env "dev"} (:labels rt)))))
    (testing "Package roundtrip (java.lang.Package FQCN collision check)"
      (is (g/valid? :gcp.artifact-registry.v1/Package pkg))
      (let [rt (Package/to-edn (Package/from-edn pkg))]
        (is (g/valid? :gcp.artifact-registry.v1/Package rt))
        (is (= (:name pkg) (:name rt)))
        (is (= "My Package" (:displayName rt)))
        (is (= {:owner "platform"} (:annotations rt)))))
    (testing "CreateRepositoryRequest roundtrip"
      (let [req {:parent "projects/my-proj/locations/us-central1"
                 :repositoryId "my-repo"
                 :repository repo}
            rt (CreateRepositoryRequest/to-edn (CreateRepositoryRequest/from-edn req))]
        (is (g/valid? :gcp.artifact-registry.v1/CreateRepositoryRequest rt))
        (is (= "my-repo" (:repositoryId rt)))
        (is (= "GENERIC" (get-in rt [:repository :format])))))
    (testing "UpdateRepositoryRequest roundtrip"
      (let [req {:repository repo :updateMask ["description"]}
            rt (UpdateRepositoryRequest/to-edn (UpdateRepositoryRequest/from-edn req))]
        (is (g/valid? :gcp.artifact-registry.v1/UpdateRepositoryRequest rt))
        (is (= ["description"] (:updateMask rt)))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.artifact-registry.tests))

(defn run-cloud-tests []
  (require 'gcp.artifact-registry.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.artifact-registry.tests.cloud-tests))

(defn run-tests []
  (require 'gcp.artifact-registry.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.artifact-registry.tests
                          'gcp.artifact-registry.tests.cloud-tests))
