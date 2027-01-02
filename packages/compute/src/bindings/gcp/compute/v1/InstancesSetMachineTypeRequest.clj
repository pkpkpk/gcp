;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetMachineTypeRequest
  {:doc "Protobuf type `google.cloud.compute.v1.InstancesSetMachineTypeRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetMachineTypeRequest"
   :gcp.dev/certification
     {:base-seed 1798842831667
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842831667 :standard 1798842831668 :stress 1798842831669}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:51.669703937Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesSetMachineTypeRequest
            InstancesSetMachineTypeRequest$Builder]))

(declare from-edn to-edn)

(defn ^InstancesSetMachineTypeRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesSetMachineTypeRequest arg :from-edn)
  (let [builder (InstancesSetMachineTypeRequest/newBuilder)]
    (when (some? (get arg :machineType))
      (.setMachineType builder (get arg :machineType)))
    (.build builder)))

(defn to-edn
  [^InstancesSetMachineTypeRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasMachineType arg) (assoc :machineType
                                        (.getMachineType arg)))]
      (global/strict! :gcp.compute.v1/InstancesSetMachineTypeRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.InstancesSetMachineTypeRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetMachineTypeRequest}
   [:machineType
    {:optional true,
     :doc
       "Full or partial URL of the machine type resource. See Machine Types for a full list of\nmachine types. For example:zones/us-central1-f/machineTypes/n1-standard-1\n\n`optional string machine_type = 227711026;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstancesSetMachineTypeRequest"
                          {:gcp.compute.v1/InstancesSetMachineTypeRequest
                             schema})