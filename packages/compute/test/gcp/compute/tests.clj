(ns gcp.compute.tests
  (:require
   [clojure.test :refer [deftest is run-tests testing]]
   [gcp.compute.aux :as aux]
   [gcp.compute.disks :as disks]
   [gcp.compute.disks.core :as disks-core]
   [gcp.compute.global-operations :as global-ops]
   [gcp.compute.global-operations.core :as global-ops-core]
   [gcp.compute.images :as images]
   [gcp.compute.images.core :as images-core]
   [gcp.compute.instances :as instances]
   [gcp.compute.instances.core :as instances-core]
   [gcp.compute.machine-types :as machine-types]
   [gcp.compute.machine-types.core :as machine-types-core]
   [gcp.compute.projects :as projects]
   [gcp.compute.projects.core :as projects-core]
   [gcp.compute.region-operations :as region-ops]
   [gcp.compute.region-operations.core :as region-ops-core]
   [gcp.compute.regions :as regions]
   [gcp.compute.regions.core :as regions-core]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.Disk :as Disk]
   [gcp.compute.v1.Error :as Error-pb]
   [gcp.compute.v1.Instance :as Instance]
   [gcp.compute.v1.InstancesScopedList :as InstancesScopedList]
   [gcp.compute.v1.Operation :as Operation]
   [gcp.compute.v1.RawDisk :as RawDisk]
   [gcp.compute.zone-operations :as zone-ops]
   [gcp.compute.zone-operations.core :as zone-ops-core]
   [gcp.compute.zones :as zones]
   [gcp.compute.zones.core :as zones-core]
   [gcp.global :as g])
  (:import
   (clojure.lang IBlockingDeref IDeref)
   (com.google.cloud.compute.v1 InstancesSettings)))

(deftest facade-metadata-test
  (testing "all 10 facades expose discover, build-info, client, new-client, and close-clients!"
    (doseq [d [instances/discover zone-ops/discover region-ops/discover
               global-ops/discover disks/discover images/discover
               machine-types/discover zones/discover regions/discover
               projects/discover]]
      (is (map? (d))))
    (doseq [b [instances/build-info zone-ops/build-info region-ops/build-info
               global-ops/build-info disks/build-info images/build-info
               machine-types/build-info zones/build-info regions/build-info
               projects/build-info]]
      (is (map? (b))))
    (doseq [f [instances/client instances/new-client instances/close-clients!
               zone-ops/client zone-ops/new-client zone-ops/close-clients!
               region-ops/client region-ops/new-client region-ops/close-clients!
               global-ops/client global-ops/new-client global-ops/close-clients!
               disks/client disks/new-client disks/close-clients!
               images/client images/new-client images/close-clients!
               machine-types/client machine-types/new-client machine-types/close-clients!
               zones/client zones/new-client zones/close-clients!
               regions/client regions/new-client regions/close-clients!
               projects/client projects/new-client projects/close-clients!]]
      (is (fn? f)))))

(deftest settings-factory-test
  (testing "shared HTTP/JSON settings factory handles nil, map, instance, and rejects unknown keys"
    (let [s-nil  (settings/build-settings InstancesSettings #(InstancesSettings/newBuilder) nil)
          s-map  (settings/build-settings InstancesSettings #(InstancesSettings/newBuilder)
                                          {:endpoint       "https://compute.googleapis.com:443"
                                           :quotaProjectId "test-project"
                                           :headers        {"x-test" "1"}})
          s-same (settings/build-settings InstancesSettings #(InstancesSettings/newBuilder) s-map)]
      (is (instance? InstancesSettings s-nil))
      (is (= "compute.googleapis.com:443" (.getEndpoint s-nil)))
      (is (= "https://compute.googleapis.com:443" (.getEndpoint s-map)))
      (is (= "test-project" (.getQuotaProjectId s-map)))
      (is (= {"x-test" "1"} (.getHeaders (.getHeaderProvider s-map))))
      (is (identical? s-map s-same)))
    (is (thrown? clojure.lang.ExceptionInfo
                 (settings/build-settings InstancesSettings #(InstancesSettings/newBuilder)
                                          {:bogusOption 123})))))

(deftest proto-roundtrip-test
  (testing "Error (java.lang.Error collision) roundtrips cleanly"
    (let [e (Error-pb/from-edn {})]
      (is (= com.google.cloud.compute.v1.Error (class e)))
      (is (not (instance? Throwable e)))
      (is (= {} (Error-pb/to-edn e)))))
  (testing "Instance, Disk, Operation, and InstancesScopedList roundtrip cleanly"
    (let [inst {:name        "bench-vm"
                :machineType "zones/us-central1-a/machineTypes/e2-micro"
                :disks       [(aux/boot-disk-from-family {:disk-size-gb 10})]
                :scheduling  (aux/spot-scheduling {:max-run-duration-seconds 300})
                :networkInterfaces [(aux/default-network-interface)]
                :metadata    (aux/metadata-items {:startup-script "#!/bin/sh\necho ok"})
                :labels      {:gcp-test-run "unit-test"}}
          inst-rt (Instance/to-edn (Instance/from-edn inst))]
      (is (= "bench-vm" (:name inst-rt)))
      (is (= "DELETE" (get-in inst-rt [:scheduling :instanceTerminationAction])))
      (is (= 300 (get-in inst-rt [:scheduling :maxRunDuration :seconds])))
      (is (= {:gcp-test-run "unit-test"} (:labels inst-rt))))
    (let [disk {:name "bench-disk" :sizeGb 10}
          disk-rt (Disk/to-edn (Disk/from-edn disk))]
      (is (= "bench-disk" (:name disk-rt)))
      (is (= 10 (:sizeGb disk-rt))))
    (let [op {:name "operation-1" :status "DONE" :httpErrorStatusCode 404 :httpErrorMessage "Not found"}
          op-rt (Operation/to-edn (Operation/from-edn op))]
      (is (= "operation-1" (:name op-rt)))
      (is (= 404 (:httpErrorStatusCode op-rt))))
    (let [sl {:instances [{:name "vm-1"}]}
          sl-rt (InstancesScopedList/to-edn (InstancesScopedList/from-edn sl))]
      (is (= "vm-1" (get-in sl-rt [:instances 0 :name]))))
    (let [rd {:containerType "TAR" :source ""}
          rd-rt (RawDisk/to-edn (RawDisk/from-edn rd))]
      (is (= rd rd-rt)))))

(deftest dwim-normalization-test
  (let [proj "my-proj"
        zone "us-central1-a"]
    (testing "positional string shorthands and request maps across all 10 clients"
      (is (= {:op :gcp.compute.instances.core/AggregatedList :request {:project proj}}
             (instances-core/->AggregatedList [proj])))
      (is (= {:op :gcp.compute.instances.core/List :request {:project proj :zone zone}}
             (instances-core/->List [proj zone])))
      (is (= {:op :gcp.compute.instances.core/Get :request {:project proj :zone zone :instance "vm-1"}}
             (instances-core/->Get [proj zone "vm-1"])))
      (is (= {:op :gcp.compute.instances.core/GetSerialPortOutput :request {:project proj :zone zone :instance "vm-1"}}
             (instances-core/->GetSerialPortOutput [proj zone "vm-1"])))
      (is (= {:op :gcp.compute.zone-operations.core/Get :request {:project proj :zone zone :operation "op-1"}}
             (zone-ops-core/->Get [proj zone "op-1"])))
      (is (= {:op :gcp.compute.region-operations.core/Get :request {:project proj :region "us-central1" :operation "op-1"}}
             (region-ops-core/->Get [{:project proj :region "us-central1" :operation "op-1"}])))
      (is (= {:op :gcp.compute.global-operations.core/Get :request {:project proj :operation "op-1"}}
             (global-ops-core/->Get [{:project proj :operation "op-1"}])))
      (is (= {:op :gcp.compute.disks.core/Get :request {:project proj :zone zone :disk "disk-1"}}
             (disks-core/->Get [proj zone "disk-1"])))
      (is (= {:op :gcp.compute.images.core/GetFromFamily :request {:project "debian-cloud" :family "debian-12"}}
             (images-core/->GetFromFamily ["debian-cloud" "debian-12"])))
      (is (= {:op :gcp.compute.machine-types.core/Get :request {:project proj :zone zone :machineType "e2-micro"}}
             (machine-types-core/->Get [proj zone "e2-micro"])))
      (is (= {:op :gcp.compute.zones.core/List :request {:project proj}}
             (zones-core/->List [proj])))
      (is (= {:op :gcp.compute.regions.core/List :request {:project proj}}
             (regions-core/->List [proj])))
      (is (= {:op :gcp.compute.projects.core/Get :request {:project proj}}
             (projects-core/->Get [proj]))))))

(defn- mock-future
  [v & {:keys [throw? timeout?]}]
  (reify
    IDeref
    (deref [_]
      (if throw? (throw v) v))
    IBlockingDeref
    (deref [_ _ timeout-val]
      (cond
        timeout? timeout-val
        throw?   (throw v)
        :else    v))))

(deftest aux-operation-helpers-test
  (testing "ensure-operation-ok!"
    (let [ok-op {:name "op-ok" :status "DONE"}]
      (is (= ok-op (aux/ensure-operation-ok! ok-op))))
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"operation failed"
                          (aux/ensure-operation-ok! {:name "op-err" :status "DONE"
                                                     :error {:errors [{:code "QUOTA_EXCEEDED" :message "nope"}]}})))
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"HTTP 403"
                          (aux/ensure-operation-ok! {:name "op-403" :status "DONE"
                                                     :httpErrorStatusCode 403
                                                     :httpErrorMessage "Forbidden"}))))
  (testing "wait-operation!"
    (is (= {:name "op-ok" :status "DONE"}
           (aux/wait-operation! (mock-future {:name "op-ok" :status "DONE"}) 1000)))
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"timed out"
                          (aux/wait-operation! (mock-future nil :timeout? true) 50)))
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"threw while waiting"
                          (aux/wait-operation! (mock-future (RuntimeException. "boom") :throw? true) 1000)))
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"operation failed"
                          (aux/wait-operation! (mock-future {:name "op-err" :error {:errors [{:code "BAD"}]}}) 1000)))))

(deftest aux-config-builders-test
  (is (= {:boot             true
          :autoDelete       true
          :type             "PERSISTENT"
          :initializeParams {:sourceImage "projects/debian-cloud/global/images/family/debian-12"}}
         (aux/boot-disk-from-family)))
  (is (= {:provisioningModel         "SPOT"
          :instanceTerminationAction "DELETE"
          :maxRunDuration            {:seconds 300}}
         (aux/spot-scheduling {:max-run-duration-seconds 300})))
  (is (= {:network       "global/networks/default"
          :accessConfigs [{:name "External NAT" :type "ONE_TO_ONE_NAT"}]}
         (aux/default-network-interface)))
  (is (= {:network "global/networks/bench"}
         (aux/default-network-interface {:network "global/networks/bench" :external-ip? false})))
  (is (= {:items [{:key "startup-script" :value "echo hi"}]}
         (aux/metadata-items {:startup-script "echo hi"}))))

(deftest aux-with-ephemeral-instance-test
  (let [calls (atom [])]
    (with-redefs [instances/insert-async (fn [req]
                                           (swap! calls conj [:insert req])
                                           (mock-future {:name "ins-op" :status "DONE"}))
                  instances/delete-async (fn [req]
                                           (swap! calls conj [:delete req])
                                           (mock-future {:name "del-op" :status "DONE"}))]
      (is (thrown-with-msg? RuntimeException #"body-boom"
                            (aux/with-ephemeral-instance
                              {:project                  "p"
                               :zone                     "us-central1-a"
                               :max-run-duration-seconds 300
                               :instance-resource        {:name       "vm-1"
                                                          :scheduling {:maxRunDuration {:seconds 9999}
                                                                       :instanceTerminationAction "STOP"}}}
                              (fn [info]
                                (swap! calls conj [:body (:instance info)])
                                (throw (RuntimeException. "body-boom"))))))
      (let [[[k1 req1] [k2 nm2] [k3 req3]] @calls]
        (is (= :insert k1))
        (is (= 300 (get-in req1 [:instanceResource :scheduling :maxRunDuration :seconds])))
        (is (= "DELETE" (get-in req1 [:instanceResource :scheduling :instanceTerminationAction])))
        (is (= :body k2))
        (is (= "vm-1" nm2))
        (is (= :delete k3))
        (is (= {:project "p" :zone "us-central1-a" :instance "vm-1"} req3))))))

(defn run-unit-tests []
  (binding [g/*strict-mode* :throw]
    (clojure.test/run-tests 'gcp.compute.tests)))

(defn run-cloud-tests []
  (require 'gcp.compute.tests.cloud-tests)
  ((resolve 'gcp.compute.tests.cloud-tests/run-cloud-tests)))

(defn run-tests []
  (let [unit (run-unit-tests)
        cloud (when (= "1" (System/getenv "GCP_COMPUTE_CLOUD_TEST"))
                (run-cloud-tests))]
    (cond-> {:unit unit}
      cloud (assoc :cloud cloud))))
