(ns gcp.iam-policy.tests.cloud-tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.iam-policy.access-policies :as access-policies]
   [gcp.iam-policy.policies :as policies]
   [gcp.iam-policy.policy-bindings :as policy-bindings]
   [gcp.iam-policy.principal-access-boundary-policies :as pab])
  (:import
   (com.google.api.gax.rpc NotFoundException)
   (com.google.auth.oauth2 GoogleCredentials ServiceAccountCredentials)))

(defn test-project []
  (or (System/getenv "GOOGLE_CLOUD_PROJECT")
      (System/getenv "GCP_PROJECT")
      (System/getenv "GCLOUD_PROJECT")
      (try
        (let [creds (GoogleCredentials/getApplicationDefault)]
          (or (when (instance? ServiceAccountCredentials creds)
                (.getProjectId ^ServiceAccountCredentials creds))
              (.getQuotaProjectId creds)))
        (catch Throwable _ nil))
      (throw (ex-info "Set GOOGLE_CLOUD_PROJECT (or GCP_PROJECT / GCLOUD_PROJECT)" {}))))

(deftest live-cloud-test
  (let [project (test-project)
        proj-loc (str "projects/" project "/locations/global")
        deny-parent (str "policies/cloudresourcemanager.googleapis.com%2Fprojects%2F" project "/denypolicies")]
    (testing "policies/list-policies (v2 deny policies, shorthand)"
      (is (sequential? (doall (take 5 (policies/list-policies deny-parent))))))

    (testing "access-policies/list-access-policies (v3)"
      (is (sequential? (doall (take 5 (access-policies/list-access-policies {:parent proj-loc}))))))

    (testing "policy-bindings/list-policy-bindings (v3)"
      (is (sequential? (doall (take 5 (policy-bindings/list-policy-bindings {:parent proj-loc}))))))

    (testing "policy-bindings/search-target-policy-bindings (v3)"
      (let [target (str "//cloudresourcemanager.googleapis.com/projects/" project)]
        (is (sequential? (doall (take 5 (policy-bindings/search-target-policy-bindings
                                          {:parent proj-loc
                                           :target target})))))))

    (testing "principal-access-boundary-policies/list-principal-access-boundary-policies (v3)"
      (is (sequential? (doall (take 5 (pab/list-principal-access-boundary-policies {:parent proj-loc}))))))

    (testing "non-destructive get-* requests return NotFoundException on nonexistent IDs"
      (is (thrown? NotFoundException
                   (policies/get-policy {:name (str deny-parent "/nonexistent-gcp-iam-test")})))
      (is (thrown? NotFoundException
                   (access-policies/get-access-policy {:name (str proj-loc "/accessPolicies/nonexistent-gcp-iam-test")})))
      (is (thrown? NotFoundException
                   (policy-bindings/get-policy-binding {:name (str proj-loc "/policyBindings/nonexistent-gcp-iam-test")}))))))

(defn test-user []
  (or (System/getenv "GCP_IAM_TEST_USER")
      "pat.killean@gmail.com"))

(defn test-org-id []
  (System/getenv "GCP_TEST_ORG_ID"))

(deftest ephemeral-deny-policy-lifecycle-test
  (let [project (test-project)
        user (test-user)
        deny-parent (str "policies/cloudresourcemanager.googleapis.com%2Fprojects%2F" project "/denypolicies")
        policy-id (str "gcp-iam-test-deny-" (mod (System/currentTimeMillis) 1000000))
        created @(policies/create-policy-async
                   {:parent deny-parent
                    :policyId policy-id
                    :policy {:displayName "gcp-iam-test deny"
                             :rules [{:denyRule {:deniedPrincipals [(str "principal://goog/subject/" user)]
                                                 :deniedPermissions ["iam.googleapis.com/roles.delete"]
                                                 :denialCondition {:expression "resource.matchTag('123456789012/gcp-iam-test', 'never-matches')"
                                                                   :title "never-matches"}}}]}})
        pname (:name created)]
    (try
      (let [got (policies/get-policy pname)]
        (is (= "gcp-iam-test deny" (:displayName got)))
        (let [updated @(policies/update-policy-async
                         {:policy (assoc got :displayName "gcp-iam-test deny updated")})]
          (is (= "gcp-iam-test deny updated" (:displayName updated)))))
      (finally
        (try @(policies/delete-policy-async {:name pname :etag (:etag created)})
             (catch Throwable _
               (try (let [g (policies/get-policy pname)]
                      @(policies/delete-policy-async {:name pname :etag (:etag g)}))
                    (catch Throwable _ nil))))))))
