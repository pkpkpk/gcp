(ns gcp.iam-admin.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.foreign.com.google.auth.oauth2 :as oauth2]
   [gcp.foreign.com.google.iam.v1 :as iam-v1]
   [gcp.global :as g]
   [gcp.iam-admin :as admin]
   [gcp.iam-admin.IAMSettings :as IAMSettings]
   [gcp.iam-admin.core :as core])
  (:import
   (com.google.api.gax.rpc FailedPreconditionException NotFoundException PermissionDeniedException)
   (com.google.auth.oauth2 GoogleCredentials ServiceAccountCredentials)
   (java.security KeyPairGenerator)
   (java.util Base64)))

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

(defn test-principal []
  (or (System/getenv "GCP_BIGQUERY_TEST_PRINCIPAL")
      (throw (ex-info "GCP_BIGQUERY_TEST_PRINCIPAL is required" {}))))

(defn sa-name []
  (str "projects/" (test-project) "/serviceAccounts/" (test-principal)))

(defn- impersonated-client []
  (let [source-creds (GoogleCredentials/getApplicationDefault)
        creds (oauth2/ImpersonatedCredentials-from-edn
                {:sourceCredentials source-creds
                 :targetPrincipal (test-principal)
                 :scopes ["https://www.googleapis.com/auth/cloud-platform"]})]
    (core/client {:credentials creds})))

(defn- generate-x509-cert-pem []
  (let [tmp-dir (java.nio.file.Files/createTempDirectory "gcp-iam-cert-" (make-array java.nio.file.attribute.FileAttribute 0))
        key-file (.toFile (.resolve tmp-dir "key.pem"))
        cert-file (.toFile (.resolve tmp-dir "cert.pem"))]
    (try
      (let [pb (ProcessBuilder.
                 ["openssl" "req" "-x509" "-newkey" "rsa:2048" "-nodes"
                  "-keyout" (.getAbsolutePath key-file)
                  "-out" (.getAbsolutePath cert-file)
                  "-days" "1"
                  "-subj" "/CN=gcp-iam-test"])
            proc (.start pb)
            rc (.waitFor proc)]
        (when-not (zero? rc)
          (throw (ex-info "openssl failed to generate self-signed X.509 cert" {:exit rc})))
        (slurp cert-file))
      (finally
        (when (.exists key-file) (.delete key-file))
        (when (.exists cert-file) (.delete cert-file))
        (java.nio.file.Files/deleteIfExists tmp-dir)))))

(defn- policy-without-member [policy member]
  (let [bindings (->> (:bindings policy)
                      (remove #(some #{member} (:members %)))
                      vec)]
    (if (seq bindings)
      (assoc policy :bindings bindings)
      (dissoc policy :bindings))))

(defn- policy-with-member [policy role member]
  (update policy :bindings
          (fn [bindings]
            (conj (vec bindings) {:role role :members [member]}))))

(defn- retry-until
  "Polls f up to max-attempts times until (pred result) is truthy."
  [pred f & {:keys [max-attempts delay-ms] :or {max-attempts 10 delay-ms 2000}}]
  (loop [attempt 1]
    (let [res (try (f) (catch NotFoundException _ nil) (catch PermissionDeniedException _ nil))]
      (if (or (pred res) (>= attempt max-attempts))
        res
        (do (Thread/sleep delay-ms) (recur (inc attempt)))))))

(defn- retry-on-not-found
  "Retries f up to max-attempts times on NotFoundException to absorb IAM eventual consistency."
  [f & {:keys [max-attempts delay-ms] :or {max-attempts 6 delay-ms 1500}}]
  (loop [attempt 1]
    (let [res (try
                {:ok (f)}
                (catch NotFoundException e
                  {:not-found e}))]
      (if (contains? res :ok)
        (:ok res)
        (if (< attempt max-attempts)
          (do (Thread/sleep delay-ms) (recur (inc attempt)))
          (throw (:not-found res)))))))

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

(deftest live-cloud-test
  (let [project (test-project)
        proj-name (str "projects/" project)
        full-res (str "//cloudresourcemanager.googleapis.com/projects/" project)
        sa (sa-name)]
    (testing "list-service-accounts (shorthand)"
      (let [sas (doall (take 10 (admin/list-service-accounts proj-name)))]
        (is (seq sas))
        (is (every? #(g/valid? :gcp.iam-admin.v1/ServiceAccount %) sas))))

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

    (testing "get-role (shorthand) and list-roles"
      (let [role (admin/get-role "roles/viewer")]
        (is (g/valid? :gcp.iam-admin.v1/Role role))
        (is (= "roles/viewer" (:name role))))
      (is (sequential? (doall (take 5 (admin/list-roles proj-name))))))

    (testing "query-grantable-roles, query-testable-permissions, query-auditable-services"
      (let [roles (doall (take 5 (admin/query-grantable-roles {:fullResourceName full-res})))
            perms (doall (take 5 (admin/query-testable-permissions {:fullResourceName full-res})))]
        (is (seq roles))
        (is (every? #(g/valid? :gcp.iam-admin.v1/Role %) roles))
        (is (seq perms))
        (is (every? #(g/valid? :gcp.iam-admin.v1/Permission %) perms)))
      (let [aud (admin/query-auditable-services {:fullResourceName full-res})]
        (is (g/valid? :gcp.iam-admin.v1/QueryAuditableServicesResponse aud))
        (is (seq (:services aud)))))

    (testing "lint-policy (com.google.type.Expr foreign binding)"
      (let [resp (admin/lint-policy
                   {:fullResourceName full-res
                    :condition {:expression "request.time < timestamp('2030-01-01T00:00:00Z')"
                                :title "test"}})]
        (is (g/valid? :gcp.iam-admin.v1/LintPolicyResponse resp))))))

(deftest ephemeral-service-account-lifecycle-test
  (let [project (test-project)
        proj-name (str "projects/" project)
        sa-id (str "gcp-iam-test-" (mod (System/currentTimeMillis) 1000000))
        created (admin/create-service-account
                  {:name proj-name
                   :accountId sa-id
                   :serviceAccount {:displayName "gcp.iam-admin ephemeral test"}})
        sa-res (:name created)]
    (try
      (is (g/valid? :gcp.iam-admin.v1/ServiceAccount created))
      (let [fetched (retry-on-not-found #(admin/get-service-account {:name sa-res}))]
        (is (g/valid? :gcp.iam-admin.v1/ServiceAccount fetched))
        (is (= sa-res (:name fetched)))
        (let [updated (retry-on-not-found
                        #(admin/update-service-account
                           (assoc fetched :displayName "gcp.iam-admin ephemeral updated")))]
          (is (g/valid? :gcp.iam-admin.v1/ServiceAccount updated))
          (is (= "gcp.iam-admin ephemeral updated" (:displayName updated)))))
      (let [patched (retry-on-not-found
                      #(admin/patch-service-account
                         {:serviceAccount {:name sa-res
                                           :displayName "gcp.iam-admin ephemeral patched"}
                          :updateMask ["display_name"]}))]
        (is (= "gcp.iam-admin ephemeral patched" (:displayName patched))))
      (is (nil? (retry-on-not-found #(admin/disable-service-account {:name sa-res}))))
      (is (nil? (retry-on-not-found #(admin/enable-service-account {:name sa-res}))))
      (let [member (str "serviceAccount:" (test-principal))
            imp-client (impersonated-client)
            base-policy (retry-on-not-found #(admin/get-iam-policy {:resource sa-res}))
            _ (is (g/valid? ::iam-v1/Policy base-policy))
            granted (retry-on-not-found
                      #(admin/set-iam-policy
                         {:resource sa-res
                          :policy (policy-with-member base-policy "roles/iam.serviceAccountUser" member)}))
            _ (is (g/valid? ::iam-v1/Policy granted))
            _ (is (= ["iam.serviceAccounts.actAs"]
                     (:permissions
                       (retry-until
                         #(= ["iam.serviceAccounts.actAs"] (:permissions %))
                         #(admin/test-iam-permissions imp-client {:resource sa-res
                                                                  :permissions ["iam.serviceAccounts.actAs"]})))))
            revoked (retry-on-not-found
                      #(admin/set-iam-policy
                         {:resource sa-res
                          :policy (policy-without-member granted member)}))]
        (is (g/valid? ::iam-v1/Policy revoked))
        (is (empty? (:permissions
                      (retry-until
                        #(empty? (:permissions %))
                        #(admin/test-iam-permissions imp-client {:resource sa-res
                                                                 :permissions ["iam.serviceAccounts.actAs"]}))))))
      (try
        (let [created-key (retry-on-not-found
                            #(admin/create-service-account-key {:name sa-res}))
              key-name (:name created-key)]
          (try
            (is (g/valid? :gcp.iam-admin.v1/ServiceAccountKey created-key))
            (is (= key-name (:name (retry-on-not-found
                                     #(admin/get-service-account-key {:name key-name})))))
            (is (nil? (retry-on-not-found
                        #(admin/disable-service-account-key {:name key-name}))))
            (is (nil? (retry-on-not-found
                        #(admin/enable-service-account-key {:name key-name}))))
            (finally
              (admin/delete-service-account-key {:name key-name}))))
        (catch FailedPreconditionException e
          (println "SKIP key lifecycle (org policy / precondition):" (.getMessage e)))
        (catch PermissionDeniedException e
          (println "SKIP key lifecycle (permission denied):" (.getMessage e))))
      (let [pem (.getBytes (generate-x509-cert-pem) "UTF-8")
            uploaded (retry-on-not-found
                       #(admin/upload-service-account-key {:name sa-res :publicKeyData pem}))
            ukey-name (:name uploaded)]
        (try
          (is (g/valid? :gcp.iam-admin.v1/ServiceAccountKey uploaded))
          (is (= ukey-name (:name (retry-on-not-found
                                    #(admin/get-service-account-key {:name ukey-name})))))
          (finally
            (admin/delete-service-account-key {:name ukey-name}))))
      (let [unique-id (:uniqueId created)
            deleted-name (str "projects/" project "/serviceAccounts/" unique-id)]
        (admin/delete-service-account {:name sa-res})
        (let [restored (retry-on-not-found
                         #(admin/undelete-service-account {:name deleted-name}))]
          (is (g/valid? :gcp.iam-admin.v1/UndeleteServiceAccountResponse restored))
          (is (= sa-res (get-in restored [:restoredAccount :name])))))
      (finally
        (try (admin/delete-service-account {:name sa-res})
             (catch NotFoundException _ nil))))))

(deftest ephemeral-role-lifecycle-test
  (let [project (test-project)
        proj-name (str "projects/" project)
        role-id (str "gcpIamTest" (mod (System/currentTimeMillis) 1000000))
        created (admin/create-role
                  {:parent proj-name
                   :roleId role-id
                   :role {:title "gcp.iam-admin ephemeral test"
                          :includedPermissions ["resourcemanager.projects.get"]}})
        role-name (:name created)]
    (try
      (is (g/valid? :gcp.iam-admin.v1/Role created))
      (let [fetched (retry-on-not-found #(admin/get-role {:name role-name}))]
        (is (g/valid? :gcp.iam-admin.v1/Role fetched))
        (is (= role-name (:name fetched))))
      (let [updated (retry-on-not-found
                      #(admin/update-role
                         {:name role-name
                          :role {:title "gcp.iam-admin ephemeral updated"
                                 :includedPermissions ["resourcemanager.projects.get"]}
                          :updateMask ["title"]}))]
        (is (g/valid? :gcp.iam-admin.v1/Role updated))
        (is (= "gcp.iam-admin ephemeral updated" (:title updated))))
      (let [deleted (admin/delete-role {:name role-name})]
        (is (g/valid? :gcp.iam-admin.v1/Role deleted)))
      (let [undeleted (admin/undelete-role {:name role-name})]
        (is (g/valid? :gcp.iam-admin.v1/Role undeleted)))
      (finally
        (try (admin/delete-role {:name role-name})
             (catch Throwable _ nil))))))

(defn run-tests []
  (clojure.test/run-tests 'gcp.iam-admin.tests))
