(ns gcp.secretmanager.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.secretmanager :as sm]
   [gcp.secretmanager.SecretManagerServiceSettings :as SecretManagerServiceSettings]
   [gcp.secretmanager.core :as core]
   [gcp.secretmanager.v1.AddSecretVersionRequest :as AddSecretVersionRequest]
   [gcp.secretmanager.v1.CreateSecretRequest :as CreateSecretRequest]
   [gcp.secretmanager.v1.Secret :as Secret]
   [gcp.secretmanager.v1.SecretPayload :as SecretPayload]
   [gcp.secretmanager.v1.UpdateSecretRequest :as UpdateSecretRequest])
  (:import
   (com.google.cloud.secretmanager.v1 SecretManagerServiceSettings)))

(deftest facade-metadata-test
  (testing "discover and build-info return expected maps"
    (is (map? (sm/discover)))
    (is (map? (sm/build-info))))
  (testing "SecretManagerServiceSettings/from-edn accepts nil and map"
    (is (instance? SecretManagerServiceSettings
                   (SecretManagerServiceSettings/from-edn nil)))
    (is (instance? SecretManagerServiceSettings
                   (SecretManagerServiceSettings/from-edn {:endpoint "secretmanager.googleapis.com:443"})))))

(deftest dwim-normalization-test
  (let [parent "projects/my-proj"
        secret-name (str parent "/secrets/my-secret")
        version-name (str secret-name "/versions/latest")]
    (testing "request maps"
      (is (= {:op :gcp.secretmanager.core/ListSecrets :request {:parent parent}}
             (core/->ListSecrets [{:parent parent}])))
      (is (= {:op :gcp.secretmanager.core/GetSecret :request {:name secret-name}}
             (core/->GetSecret [{:name secret-name}])))
      (is (= {:op :gcp.secretmanager.core/CreateSecret
              :request {:parent parent :secretId "my-secret" :secret {:replication {:automatic {}}}}}
             (core/->CreateSecret [{:parent parent :secretId "my-secret" :secret {:replication {:automatic {}}}}])))
      (is (= {:op :gcp.secretmanager.core/UpdateSecret
              :request {:secret {:name secret-name :labels {"env" "dev"}} :updateMask ["labels"]}}
             (core/->UpdateSecret [{:secret {:name secret-name :labels {"env" "dev"}} :updateMask ["labels"]}])))
      (is (= {:op :gcp.secretmanager.core/DeleteSecret :request {:name secret-name}}
             (core/->DeleteSecret [{:name secret-name}])))
      (is (= {:op :gcp.secretmanager.core/AddSecretVersion
              :request {:parent secret-name :payload {:data "s3cr3t"}}}
             (core/->AddSecretVersion [{:parent secret-name :payload {:data "s3cr3t"}}])))
      (is (= {:op :gcp.secretmanager.core/AccessSecretVersion :request {:name version-name}}
             (core/->AccessSecretVersion [{:name version-name}])))
      (is (= {:op :gcp.secretmanager.core/GetSecretVersion :request {:name version-name}}
             (core/->GetSecretVersion [{:name version-name}])))
      (is (= {:op :gcp.secretmanager.core/ListSecretVersions :request {:parent secret-name}}
             (core/->ListSecretVersions [{:parent secret-name}])))
      (is (= {:op :gcp.secretmanager.core/DisableSecretVersion :request {:name version-name}}
             (core/->DisableSecretVersion [{:name version-name}])))
      (is (= {:op :gcp.secretmanager.core/EnableSecretVersion :request {:name version-name}}
             (core/->EnableSecretVersion [{:name version-name}])))
      (is (= {:op :gcp.secretmanager.core/DestroySecretVersion :request {:name version-name}}
             (core/->DestroySecretVersion [{:name version-name}])))
      (is (= {:op :gcp.secretmanager.core/GetIamPolicy :request {:resource secret-name}}
             (core/->GetIamPolicy [{:resource secret-name}]))))
    (testing "shorthand string arities"
      (is (= {:op :gcp.secretmanager.core/ListSecrets :request {:parent parent}}
             (core/->ListSecrets [parent])))
      (is (= {:op :gcp.secretmanager.core/GetSecret :request {:name secret-name}}
             (core/->GetSecret [secret-name])))
      (is (= {:op :gcp.secretmanager.core/DeleteSecret :request {:name secret-name}}
             (core/->DeleteSecret [secret-name])))
      (is (= {:op :gcp.secretmanager.core/AccessSecretVersion :request {:name version-name}}
             (core/->AccessSecretVersion [version-name])))
      (is (= {:op :gcp.secretmanager.core/GetSecretVersion :request {:name version-name}}
             (core/->GetSecretVersion [version-name])))
      (is (= {:op :gcp.secretmanager.core/ListSecretVersions :request {:parent secret-name}}
             (core/->ListSecretVersions [secret-name])))
      (is (= {:op :gcp.secretmanager.core/DisableSecretVersion :request {:name version-name}}
             (core/->DisableSecretVersion [version-name])))
      (is (= {:op :gcp.secretmanager.core/EnableSecretVersion :request {:name version-name}}
             (core/->EnableSecretVersion [version-name])))
      (is (= {:op :gcp.secretmanager.core/DestroySecretVersion :request {:name version-name}}
             (core/->DestroySecretVersion [version-name])))
      (is (= {:op :gcp.secretmanager.core/RotateSecret :request {:parent secret-name}}
             (core/->RotateSecret [secret-name])))
      (is (= {:op :gcp.secretmanager.core/GetIamPolicy :request {:resource secret-name}}
             (core/->GetIamPolicy [secret-name]))))))

(deftest bindings-roundtrip-test
  (let [secret {:name "projects/my-proj/secrets/my-secret"
                :labels {"env" "dev"}
                :replication {:automatic {}}}
        payload {:data (.getBytes "top-secret" "UTF-8")}]
    (testing "Secret roundtrip with automatic replication and labels"
      (is (g/valid? :gcp.secretmanager.v1/Secret secret))
      (let [rt (Secret/to-edn (Secret/from-edn secret))]
        (is (g/valid? :gcp.secretmanager.v1/Secret rt))
        (is (= (:name secret) (:name rt)))
        (is (= {:env "dev"} (:labels rt)))
        (is (= {:automatic {}} (:replication rt)))))
    (testing "CreateSecretRequest roundtrip"
      (let [req {:parent "projects/my-proj" :secretId "my-secret" :secret secret}
            rt (CreateSecretRequest/to-edn (CreateSecretRequest/from-edn req))]
        (is (g/valid? :gcp.secretmanager.v1/CreateSecretRequest rt))
        (is (= (:parent req) (:parent rt)))
        (is (= (:secretId req) (:secretId rt)))))
    (testing "SecretPayload roundtrip"
      (is (g/valid? :gcp.secretmanager.v1/SecretPayload payload))
      (let [rt (SecretPayload/to-edn (SecretPayload/from-edn payload))]
        (is (g/valid? :gcp.secretmanager.v1/SecretPayload rt))
        (is (= "top-secret" (if (bytes? (:data rt))
                              (String. ^bytes (:data rt) "UTF-8")
                              (:data rt))))))
    (testing "AddSecretVersionRequest roundtrip"
      (let [req {:parent "projects/my-proj/secrets/my-secret" :payload payload}
            rt (AddSecretVersionRequest/to-edn (AddSecretVersionRequest/from-edn req))]
        (is (g/valid? :gcp.secretmanager.v1/AddSecretVersionRequest rt))
        (is (= (:parent req) (:parent rt)))))
    (testing "UpdateSecretRequest roundtrip"
      (let [req {:secret secret :updateMask ["labels"]}
            rt (UpdateSecretRequest/to-edn (UpdateSecretRequest/from-edn req))]
        (is (g/valid? :gcp.secretmanager.v1/UpdateSecretRequest rt))
        (is (= ["labels"] (:updateMask rt)))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.secretmanager.tests))

(defn run-cloud-tests []
  (require 'gcp.secretmanager.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.secretmanager.tests.cloud-tests))

(defn run-tests []
  (require 'gcp.secretmanager.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.secretmanager.tests
                          'gcp.secretmanager.tests.cloud-tests))
