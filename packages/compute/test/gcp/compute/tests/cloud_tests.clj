(ns gcp.compute.tests.cloud-tests
  "Cost-guarded live Compute Engine smoke test.
   Explicitly gated behind GCP_COMPUTE_CLOUD_TEST=1."
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is testing]]
   [gcp.compute.aux :as aux]
   [gcp.compute.images :as images]
   [gcp.compute.instances :as instances]
   [gcp.compute.machine-types :as machine-types]
   [gcp.compute.zones :as zones])
  (:import
   (java.util UUID)))

(def ^:dynamic *run-cloud-test?* nil)

(defn- env-project []
  (or (System/getenv "GOOGLE_CLOUD_PROJECT")
      (System/getenv "GCP_PROJECT")
      (System/getenv "GCP_TEST_PROJECT")
      (System/getenv "GCLOUD_PROJECT")
      "pkpkpk-505301"))

(defn- env-zone []
  (or (System/getenv "GCP_TEST_ZONE")
      "us-central1-a"))

(deftest ephemeral-vm-smoke-test
  (if-not (or *run-cloud-test?* (= "1" (System/getenv "GCP_COMPUTE_CLOUD_TEST")))
    (testing "skipped (set GCP_COMPUTE_CLOUD_TEST=1 to enable)"
      (is true))
    (let [project (env-project)
          zone    (env-zone)
          run-id  (subs (str (UUID/randomUUID)) 0 8)
          vm-name (str "gcp-clj-smoke-" run-id)
          marker  "GCP_CLJ_SMOKE_OK"
          mt      (machine-types/get project zone "e2-micro")
          img     (images/get-from-family "debian-cloud" "debian-12")
          agg     (instances/aggregated-list project)]
      (is (seq (zones/list project)))
      (is (= "e2-micro" (:name mt)))
      (is (some? (:selfLink img)))
      (is (map? agg))
      (is (every? string? (keys agg)))
      (aux/with-ephemeral-instance
        {:project                  project
         :zone                     zone
         :max-run-duration-seconds 300
         :boot-marker              marker
         :boot-timeout-ms          180000
         :instance-resource
         {:name              vm-name
          :machineType       (str "zones/" zone "/machineTypes/e2-micro")
          :disks             [(aux/boot-disk-from-family {:image-project "debian-cloud"
                                                          :family        "debian-12"
                                                          :disk-size-gb  10
                                                          :auto-delete?  true})]
          :scheduling        (aux/spot-scheduling {:max-run-duration-seconds 300
                                                   :termination-action       "DELETE"
                                                   :on-host-maintenance      "TERMINATE"
                                                   :automatic-restart?       false})
          :networkInterfaces [(aux/default-network-interface)]
          :metadata          (aux/metadata-items
                               {:startup-script (str "#!/bin/sh\necho " marker "\n")})
          :labels            {:gcp-test-run run-id}}}
        (fn [{:keys [boot-log]}]
          (is (string/includes? boot-log marker)))))))

(defn run-cloud-tests []
  (clojure.test/run-tests 'gcp.compute.tests.cloud-tests))
