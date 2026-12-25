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
   [gcp.iam-policy.principal-access-boundary-policies.core :as pab-core])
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
        created (.get (policies/create-policy-async
                        {:parent deny-parent
                         :policyId policy-id
                         :policy {:displayName "gcp-iam-test deny"
                                  :rules [{:denyRule {:deniedPrincipals [(str "principal://goog/subject/" user)]
                                                      :deniedPermissions ["iam.googleapis.com/roles.delete"]
                                                      :denialCondition {:expression "resource.matchTag('123456789012/gcp-iam-test', 'never-matches')"
                                                                        :title "never-matches"}}}]}}))
        pname (.getName created)]
    (try
      (let [got (policies/get-policy pname)]
        (is (= "gcp-iam-test deny" (:displayName got)))
        (let [updated (.get (policies/update-policy-async
                              {:policy (assoc got :displayName "gcp-iam-test deny updated")}))]
          (is (= "gcp-iam-test deny updated" (.getDisplayName updated)))))
      (finally
        (try (.get (policies/delete-policy-async {:name pname :etag (.getEtag created)}))
             (catch Throwable _
               (try (let [g (policies/get-policy pname)]
                      (.get (policies/delete-policy-async {:name pname :etag (:etag g)})))
                    (catch Throwable _ nil))))))))

(defn run-tests []
  (clojure.test/run-tests 'gcp.iam-policy.tests))
