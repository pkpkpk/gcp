(ns gcp.secretmanager.tests.cloud-tests
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.secretmanager :as sm])
  (:import
   (com.google.api.gax.rpc NotFoundException)
   (com.google.auth.oauth2 GoogleCredentials ServiceAccountCredentials)
   (java.nio.charset StandardCharsets)))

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

(defn- payload->str [data]
  (cond
    (string? data) data
    (bytes? data) (String. ^bytes data StandardCharsets/UTF_8)
    :else (str data)))

(deftest read-only-test
  (let [project (test-project)
        parent (str "projects/" project)]
    (testing "list-secrets string shorthand"
      (is (sequential? (doall (take 5 (sm/list-secrets parent))))))
    (testing "get-secret throws NotFoundException on nonexistent secret"
      (is (thrown? NotFoundException
                   (sm/get-secret (str parent "/secrets/nonexistent-gcp-sm-test")))))))

(deftest ephemeral-secret-crud-test
  (let [project (test-project)
        parent (str "projects/" project)
        secret-id (str "gcp-sm-test-" (mod (System/currentTimeMillis) 1000000))
        secret-name (str parent "/secrets/" secret-id)
        secret-data "hello-gcp-secretmanager"
        created (sm/create-secret
                  {:parent parent
                   :secretId secret-id
                   :secret {:replication {:automatic {}}
                            :labels {"suite" "gcp-sm-test"}}})]
    (try
      (is (g/valid? :gcp.secretmanager.v1/Secret created))
      (is (string/ends-with? (:name created) (str "/secrets/" secret-id)))
      (let [fetched (sm/get-secret secret-name)]
        (is (g/valid? :gcp.secretmanager.v1/Secret fetched))
        (is (string/ends-with? (:name fetched) (str "/secrets/" secret-id))))
      (let [ver (sm/add-secret-version
                  {:parent secret-name
                   :payload {:data (.getBytes secret-data StandardCharsets/UTF_8)}})
            ver-name (:name ver)]
        (is (g/valid? :gcp.secretmanager.v1/SecretVersion ver))
        (let [accessed (sm/access-secret-version ver-name)]
          (is (g/valid? :gcp.secretmanager.v1/AccessSecretVersionResponse accessed))
          (is (= secret-data (payload->str (get-in accessed [:payload :data])))))
        (let [disabled (sm/disable-secret-version ver-name)]
          (is (= "DISABLED" (:state disabled))))
        (let [enabled (sm/enable-secret-version ver-name)]
          (is (= "ENABLED" (:state enabled)))))
      (finally
        (try
          (sm/delete-secret secret-name)
          (catch NotFoundException _ nil))))))
