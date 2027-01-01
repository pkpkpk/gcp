;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesStartWithEncryptionKeyRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesStartWithEncryptionKeyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesStartWithEncryptionKeyRequest"
   :gcp.dev/certification
     {:base-seed 1798810102572
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102572 :standard 1798810102573 :stress 1798810102574}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.577713523Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.compute.v1.CustomerEncryptionKeyProtectedDisk :as
             CustomerEncryptionKeyProtectedDisk]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesStartWithEncryptionKeyRequest
            InstancesStartWithEncryptionKeyRequest$Builder]))

(declare from-edn to-edn)

(defn ^InstancesStartWithEncryptionKeyRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesStartWithEncryptionKeyRequest
                  arg
                  :from-edn)
  (let [builder (InstancesStartWithEncryptionKeyRequest/newBuilder)]
    (when (seq (get arg :disks))
      (.addAllDisks builder
                    (mapv CustomerEncryptionKeyProtectedDisk/from-edn
                      (get arg :disks))))
    (.build builder)))

(defn to-edn
  [^InstancesStartWithEncryptionKeyRequest arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getDisksList arg))
                  (assoc :disks
                    (mapv CustomerEncryptionKeyProtectedDisk/to-edn
                      (.getDisksList arg))))]
      (global/strict! :gcp.compute.v1/InstancesStartWithEncryptionKeyRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesStartWithEncryptionKeyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesStartWithEncryptionKeyRequest}
   [:disks
    {:optional true,
     :getter-doc
       "<pre>\nArray of disks associated with this instance that are protected with acustomer-supplied\nencryption key.\n\nIn order to start the instance, the disk url and its corresponding key must\nbe provided.\n\nIf the disk is not protected with a customer-supplied encryption key it\nshould not be specified.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk disks = 95594102;\n</code>",
     :setter-doc
       "<pre>\nArray of disks associated with this instance that are protected with acustomer-supplied\nencryption key.\n\nIn order to start the instance, the disk url and its corresponding key must\nbe provided.\n\nIf the disk is not protected with a customer-supplied encryption key it\nshould not be specified.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk disks = 95594102;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/CustomerEncryptionKeyProtectedDisk]]])

(global/include-registry!
  "gcp.compute.v1.InstancesStartWithEncryptionKeyRequest"
  {:gcp.compute.v1/InstancesStartWithEncryptionKeyRequest schema})