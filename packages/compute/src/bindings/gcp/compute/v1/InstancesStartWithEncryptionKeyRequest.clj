;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesStartWithEncryptionKeyRequest
  {:doc
     "Protobuf type `google.cloud.compute.v1.InstancesStartWithEncryptionKeyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesStartWithEncryptionKeyRequest"
   :gcp.dev/certification
     {:base-seed 1798842829120
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829120 :standard 1798842829121 :stress 1798842829122}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.125621469Z"}}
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
      "Protobuf type `google.cloud.compute.v1.InstancesStartWithEncryptionKeyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesStartWithEncryptionKeyRequest}
   [:disks
    {:optional true,
     :doc
       "Array of disks associated with this instance that are protected with acustomer-supplied\nencryption key.\n\nIn order to start the instance, the disk url and its corresponding key must\nbe provided.\n\nIf the disk is not protected with a customer-supplied encryption key it\nshould not be specified.\n\n`repeated .google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk disks = 95594102;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/CustomerEncryptionKeyProtectedDisk]]])

(global/include-registry!
  "gcp.compute.v1.InstancesStartWithEncryptionKeyRequest"
  {:gcp.compute.v1/InstancesStartWithEncryptionKeyRequest schema})