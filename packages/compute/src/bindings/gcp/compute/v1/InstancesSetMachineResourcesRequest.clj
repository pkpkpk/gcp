;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetMachineResourcesRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesSetMachineResourcesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetMachineResourcesRequest"
   :gcp.dev/certification
     {:base-seed 1798810102782
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102782 :standard 1798810102783 :stress 1798810102784}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.786668284Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.compute.v1.AcceleratorConfig :as AcceleratorConfig]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesSetMachineResourcesRequest
            InstancesSetMachineResourcesRequest$Builder]))

(declare from-edn to-edn)

(defn ^InstancesSetMachineResourcesRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesSetMachineResourcesRequest
                  arg
                  :from-edn)
  (let [builder (InstancesSetMachineResourcesRequest/newBuilder)]
    (when (seq (get arg :guestAccelerators))
      (.addAllGuestAccelerators builder
                                (mapv AcceleratorConfig/from-edn
                                  (get arg :guestAccelerators))))
    (.build builder)))

(defn to-edn
  [^InstancesSetMachineResourcesRequest arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getGuestAcceleratorsList arg))
                  (assoc :guestAccelerators
                    (mapv AcceleratorConfig/to-edn
                      (.getGuestAcceleratorsList arg))))]
      (global/strict! :gcp.compute.v1/InstancesSetMachineResourcesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesSetMachineResourcesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetMachineResourcesRequest}
   [:guestAccelerators
    {:optional true,
     :getter-doc
       "<pre>\nA list of the type and count of accelerator cards attached to the instance.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AcceleratorConfig guest_accelerators = 463595119;\n</code>",
     :setter-doc
       "<pre>\nA list of the type and count of accelerator cards attached to the instance.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AcceleratorConfig guest_accelerators = 463595119;\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AcceleratorConfig]]])

(global/include-registry! "gcp.compute.v1.InstancesSetMachineResourcesRequest"
                          {:gcp.compute.v1/InstancesSetMachineResourcesRequest
                             schema})