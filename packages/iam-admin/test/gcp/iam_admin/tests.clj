(ns gcp.iam-admin.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.foreign.com.google.iam.v1 :as iam-v1]
   [gcp.global :as g]
   [gcp.iam-admin :as admin]
   [gcp.iam-admin.IAMSettings :as IAMSettings]
   [gcp.iam-admin.core :as core])
  (:import
   (com.google.cloud ServiceOptions)))

(defn test-project []
  (or (System/getenv "GOOGLE_CLOUD_PROJECT")
      (System/getenv "GCP_PROJECT")
      (System/getenv "GCLOUD_PROJECT")
      (ServiceOptions/getDefaultProjectId)))

(defn test-principal []
  (or (System/getenv "GCP_BIGQUERY_TEST_PRINCIPAL")
      (throw (ex-info "GCP_BIGQUERY_TEST_PRINCIPAL is required" {}))))

(defn sa-name []
  (str "projects/" (test-project) "/serviceAccounts/" (test-principal)))

(deftest facade-metadata-test
  (testing "discover and build-info return expected maps"
    (is (map? (admin/discover)))
    (is (map? (admin/build-info))))
  (testing "IAMSettings/from-edn accepts nil and map"
    (is (instance? com.google.cloud.iam.admin.v1.IAMSettings
                   (IAMSettings/from-edn nil)))
    (is (instance? com.google.cloud.iam.admin.v1.IAMSettings
                   (IAMSettings/from-edn {:endpoint "iam.googleapis.com:443"})))))

(deftest dwim-normalization-test
  (let [proj "projects/my-proj"
        sa "projects/my-proj/serviceAccounts/test@my-proj.iam.gserviceaccount.com"]
    (is (= {:op :gcp.iam-admin.core/ListServiceAccounts
            :request {:name proj}}
           (core/->ListServiceAccounts [{:name proj}])))
    (is (= {:op :gcp.iam-admin.core/GetServiceAccount
            :request {:name sa}}
           (core/->GetServiceAccount [{:name sa}])))
    (is (= {:op :gcp.iam-admin.core/ListRoles
            :request {:parent proj}}
           (core/->ListRoles [{:parent proj}])))
    (is (= {:op :gcp.iam-admin.core/GetIamPolicy
            :request {:resource sa}}
           (core/->GetIamPolicy [{:resource sa}])))
    (is (= {:op :gcp.iam-admin.core/LintPolicy
            :request {:fullResourceName (str "//cloudresourcemanager.googleapis.com/" proj)
                      :condition {:expression "true" :title "t"}}}
           (core/->LintPolicy [{:fullResourceName (str "//cloudresourcemanager.googleapis.com/" proj)
                                :condition {:expression "true" :title "t"}}])))))

(deftest live-cloud-test
  (let [project (test-project)
        proj-name (str "projects/" project)
        full-res (str "//cloudresourcemanager.googleapis.com/projects/" project)
        sa (sa-name)]
    (testing "list-service-accounts"
      (let [sas (doall (take 10 (admin/list-service-accounts {:name proj-name})))]
        (is (seq sas))))

    (testing "get-service-account"
      (let [resp (admin/get-service-account {:name sa})]
        (is (g/valid? :gcp.iam-admin.v1/ServiceAccount resp))
        (is (= sa (:name resp)))
        (is (= (test-principal) (:email resp)))))

    (testing "list-service-account-keys"
      (let [resp (admin/list-service-account-keys {:name sa})]
        (is (g/valid? :gcp.iam-admin.v1/ListServiceAccountKeysResponse resp))
        (is (vector? (:keys resp)))))

    (testing "get-iam-policy (com.google.iam.v1 foreign binding)"
      (let [resp (admin/get-iam-policy {:resource sa})]
        (is (g/valid? ::iam-v1/Policy resp))
        (is (int? (:version resp)))))

    (testing "test-iam-permissions (com.google.iam.v1 foreign binding)"
      (let [resp (admin/test-iam-permissions
                   {:resource sa
                    :permissions ["iam.serviceAccounts.get"]})]
        (is (g/valid? ::iam-v1/TestIamPermissionsResponse resp))
        (is (= ["iam.serviceAccounts.get"] (:permissions resp)))))

    (testing "get-role and list-roles"
      (let [role (admin/get-role {:name "roles/viewer"})]
        (is (g/valid? :gcp.iam-admin.v1/Role role))
        (is (= "roles/viewer" (:name role))))
      (is (sequential? (doall (take 5 (admin/list-roles {:parent proj-name}))))))

    (testing "query-grantable-roles, query-testable-permissions, query-auditable-services"
      (is (seq (doall (take 5 (admin/query-grantable-roles {:fullResourceName full-res})))))
      (is (seq (doall (take 5 (admin/query-testable-permissions {:fullResourceName full-res})))))
      (let [aud (admin/query-auditable-services {:fullResourceName full-res})]
        (is (g/valid? :gcp.iam-admin.v1/QueryAuditableServicesResponse aud))
        (is (seq (:services aud)))))

    (testing "lint-policy (com.google.type.Expr foreign binding)"
      (let [resp (admin/lint-policy
                   {:fullResourceName full-res
                    :condition {:expression "request.time < timestamp('2030-01-01T00:00:00Z')"
                                :title "test"}})]
        (is (g/valid? :gcp.iam-admin.v1/LintPolicyResponse resp))))))

(defn run-tests []
  (clojure.test/run-tests 'gcp.iam-admin.tests))
