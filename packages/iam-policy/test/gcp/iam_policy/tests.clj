(ns gcp.iam-policy.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.iam-policy.AccessPoliciesSettings :as AccessPoliciesSettings]
   [gcp.iam-policy.PoliciesSettings :as PoliciesSettings]
   [gcp.iam-policy.PolicyBindingsSettings :as PolicyBindingsSettings]
   [gcp.iam-policy.PrincipalAccessBoundaryPoliciesSettings :as PABSettings]
   [gcp.iam-policy.access-policies :as access-policies]
   [gcp.iam-policy.access-policies.core :as access-policies-core]
   [gcp.iam-policy.policies :as policies]
   [gcp.iam-policy.policies.core :as policies-core]
   [gcp.iam-policy.policy-bindings :as policy-bindings]
   [gcp.iam-policy.policy-bindings.core :as policy-bindings-core]
   [gcp.iam-policy.principal-access-boundary-policies :as pab]
   [gcp.iam-policy.principal-access-boundary-policies.core :as pab-core]))

(deftest facade-metadata-test
  (testing "all 4 facades expose discover and build-info"
    (doseq [d [policies/discover access-policies/discover policy-bindings/discover pab/discover]]
      (is (map? (d))))
    (doseq [b [policies/build-info access-policies/build-info policy-bindings/build-info pab/build-info]]
      (is (map? (b)))))
  (testing "all 4 *Settings/from-edn accept nil"
    (is (instance? com.google.iam.v2.PoliciesSettings
                   (PoliciesSettings/from-edn nil)))
    (is (instance? com.google.iam.v3.AccessPoliciesSettings
                   (AccessPoliciesSettings/from-edn nil)))
    (is (instance? com.google.iam.v3.PolicyBindingsSettings
                   (PolicyBindingsSettings/from-edn nil)))
    (is (instance? com.google.iam.v3.PrincipalAccessBoundaryPoliciesSettings
                   (PABSettings/from-edn nil)))))

(deftest dwim-normalization-test
  (let [proj-loc "projects/my-proj/locations/global"
        deny-parent "policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-proj/denypolicies"]
    (is (= {:op :gcp.iam-policy.policies.core/ListPolicies
            :request {:parent deny-parent}}
           (policies-core/->ListPolicies [{:parent deny-parent}])))
    (is (= {:op :gcp.iam-policy.access-policies.core/ListAccessPolicies
            :request {:parent proj-loc}}
           (access-policies-core/->ListAccessPolicies [{:parent proj-loc}])))
    (is (= {:op :gcp.iam-policy.policy-bindings.core/ListPolicyBindings
            :request {:parent proj-loc}}
           (policy-bindings-core/->ListPolicyBindings [{:parent proj-loc}])))
    (is (= {:op :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies
            :request {:parent proj-loc}}
           (pab-core/->ListPrincipalAccessBoundaryPolicies [{:parent proj-loc}])))
    (testing "shorthand string arities"
      (is (= {:op :gcp.iam-policy.policies.core/ListPolicies :request {:parent deny-parent}}
             (policies-core/->ListPolicies [deny-parent])))
      (is (= {:op :gcp.iam-policy.policies.core/GetPolicy :request {:name (str deny-parent "/p1")}}
             (policies-core/->GetPolicy [(str deny-parent "/p1")])))
      (is (= {:op :gcp.iam-policy.access-policies.core/ListAccessPolicies :request {:parent proj-loc}}
             (access-policies-core/->ListAccessPolicies [proj-loc])))
      (is (= {:op :gcp.iam-policy.policy-bindings.core/ListPolicyBindings :request {:parent proj-loc}}
             (policy-bindings-core/->ListPolicyBindings [proj-loc])))
      (is (= {:op :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings
              :request {:parent proj-loc :target "//cloudresourcemanager.googleapis.com/projects/my-proj"}}
             (policy-bindings-core/->SearchTargetPolicyBindings
               [proj-loc "//cloudresourcemanager.googleapis.com/projects/my-proj"])))
      (is (= {:op :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies
              :request {:parent proj-loc}}
             (pab-core/->ListPrincipalAccessBoundaryPolicies [proj-loc]))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.iam-policy.tests))

(defn run-cloud-tests []
  (require 'gcp.iam-policy.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.iam-policy.tests.cloud-tests))

(defn run-tests []
  (require 'gcp.iam-policy.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.iam-policy.tests
                          'gcp.iam-policy.tests.cloud-tests))
