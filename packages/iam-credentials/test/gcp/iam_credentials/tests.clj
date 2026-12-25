(ns gcp.iam-credentials.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.iam-credentials :as creds]
   [gcp.iam-credentials.IamCredentialsSettings :as IamCredentialsSettings]
   [gcp.iam-credentials.core :as core]))

(defn test-principal []
  (or (System/getenv "GCP_BIGQUERY_TEST_PRINCIPAL")
      (throw (ex-info "GCP_BIGQUERY_TEST_PRINCIPAL is required" {}))))

(defn sa-resource []
  (str "projects/-/serviceAccounts/" (test-principal)))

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

(deftest live-cloud-test
  (let [sa (sa-resource)]
    (testing "generate-access-token"
      (let [resp (creds/generate-access-token
                   {:name sa
                    :scope ["https://www.googleapis.com/auth/cloud-platform"]})]
        (is (g/valid? :gcp.iam-credentials.v1/GenerateAccessTokenResponse resp))
        (is (string? (:accessToken resp)))
        (is (map? (:expireTime resp)))))

    (testing "generate-id-token (shorthand)"
      (let [resp (creds/generate-id-token sa "https://example.com")]
        (is (g/valid? :gcp.iam-credentials.v1/GenerateIdTokenResponse resp))
        (is (string? (:token resp)))))

    (testing "sign-blob"
      (let [resp (creds/sign-blob
                   {:name sa
                    :payload (.getBytes "hello" "UTF-8")})]
        (is (g/valid? :gcp.iam-credentials.v1/SignBlobResponse resp))
        (is (string? (:keyId resp)))
        (is (bytes? (:signedBlob resp)))))

    (testing "sign-jwt"
      (let [resp (creds/sign-jwt
                   {:name sa
                    :payload "{\"sub\":\"test\",\"iss\":\"test\"}"})]
        (is (g/valid? :gcp.iam-credentials.v1/SignJwtResponse resp))
        (is (string? (:keyId resp)))
        (is (string? (:signedJwt resp)))))))

(defn run-tests []
  (clojure.test/run-tests 'gcp.iam-credentials.tests))
