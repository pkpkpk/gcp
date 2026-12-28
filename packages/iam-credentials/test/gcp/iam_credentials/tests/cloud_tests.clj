(ns gcp.iam-credentials.tests.cloud-tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.iam-credentials :as creds]))

(defn test-principal []
  (or (System/getenv "GCP_BIGQUERY_TEST_PRINCIPAL")
      (throw (ex-info "GCP_BIGQUERY_TEST_PRINCIPAL is required" {}))))

(defn sa-resource []
  (str "projects/-/serviceAccounts/" (test-principal)))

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
