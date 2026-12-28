(ns gcp.iam-credentials.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.iam-credentials :as creds]
   [gcp.iam-credentials.IamCredentialsSettings :as IamCredentialsSettings]
   [gcp.iam-credentials.core :as core]))

(deftest facade-metadata-test
  (testing "discover and build-info return expected maps"
    (is (map? (creds/discover)))
    (is (map? (creds/build-info))))
  (testing "IamCredentialsSettings/from-edn accepts nil and map"
    (is (instance? com.google.cloud.iam.credentials.v1.IamCredentialsSettings
                   (IamCredentialsSettings/from-edn nil)))
    (is (instance? com.google.cloud.iam.credentials.v1.IamCredentialsSettings
                   (IamCredentialsSettings/from-edn {:endpoint "iamcredentials.googleapis.com:443"})))))

(deftest dwim-normalization-test
  (let [name-str "projects/-/serviceAccounts/test@example.iam.gserviceaccount.com"]
    (is (= {:op :gcp.iam-credentials.core/GenerateAccessToken
            :request {:name name-str :scope ["https://www.googleapis.com/auth/cloud-platform"]}}
           (core/->GenerateAccessToken [{:name name-str :scope ["https://www.googleapis.com/auth/cloud-platform"]}])))
    (is (= {:op :gcp.iam-credentials.core/GenerateIdToken
            :request {:name name-str :audience "https://example.com"}}
           (core/->GenerateIdToken [{:name name-str :audience "https://example.com"}])))
    (is (= {:op :gcp.iam-credentials.core/SignBlob
            :request {:name name-str :payload "hello"}}
           (core/->SignBlob [{:name name-str :payload "hello"}])))
    (is (= {:op :gcp.iam-credentials.core/SignJwt
            :request {:name name-str :payload "{\"sub\":\"test\"}"}}
           (core/->SignJwt [{:name name-str :payload "{\"sub\":\"test\"}"}])))
    (testing "shorthand arities"
      (is (= {:op :gcp.iam-credentials.core/GenerateAccessToken
              :request {:name name-str :scope ["https://www.googleapis.com/auth/cloud-platform"]}}
             (core/->GenerateAccessToken [name-str ["https://www.googleapis.com/auth/cloud-platform"]])))
      (is (= {:op :gcp.iam-credentials.core/GenerateIdToken
              :request {:name name-str :audience "https://example.com"}}
             (core/->GenerateIdToken [name-str "https://example.com"])))
      (is (= {:op :gcp.iam-credentials.core/SignJwt
              :request {:name name-str :payload "{\"sub\":\"test\"}"}}
             (core/->SignJwt [name-str "{\"sub\":\"test\"}"]))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.iam-credentials.tests))

(defn run-cloud-tests []
  (require 'gcp.iam-credentials.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.iam-credentials.tests.cloud-tests))

(defn run-tests []
  (require 'gcp.iam-credentials.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.iam-credentials.tests
                          'gcp.iam-credentials.tests.cloud-tests))
