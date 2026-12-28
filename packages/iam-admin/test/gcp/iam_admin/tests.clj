(ns gcp.iam-admin.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.iam-admin :as admin]
   [gcp.iam-admin.IAMSettings :as IAMSettings]
   [gcp.iam-admin.core :as core]))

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
                                :condition {:expression "true" :title "t"}}])))
    (testing "shorthand string arities"
      (is (= {:op :gcp.iam-admin.core/ListServiceAccounts :request {:name proj}}
             (core/->ListServiceAccounts [proj])))
      (is (= {:op :gcp.iam-admin.core/GetServiceAccount :request {:name sa}}
             (core/->GetServiceAccount [sa])))
      (is (= {:op :gcp.iam-admin.core/GetRole :request {:name "roles/viewer"}}
             (core/->GetRole ["roles/viewer"])))
      (is (= {:op :gcp.iam-admin.core/ListRoles :request {:parent proj}}
             (core/->ListRoles [proj])))
      (is (= {:op :gcp.iam-admin.core/GetIamPolicy :request {:resource sa}}
             (core/->GetIamPolicy [sa])))
      (is (= {:op :gcp.iam-admin.core/TestIamPermissions
              :request {:resource sa :permissions ["iam.serviceAccounts.get"]}}
             (core/->TestIamPermissions [sa ["iam.serviceAccounts.get"]]))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.iam-admin.tests))

(defn run-cloud-tests []
  (require 'gcp.iam-admin.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.iam-admin.tests.cloud-tests))

(defn run-tests []
  (require 'gcp.iam-admin.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.iam-admin.tests
                          'gcp.iam-admin.tests.cloud-tests))
