;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.CustomerEncryptionKeyProtectedDisk
  {:doc
     "Protobuf type `google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk"
   :gcp.dev/certification
     {:base-seed 1798842829085
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829085 :standard 1798842829086 :stress 1798842829087}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.090706230Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.CustomerEncryptionKey :as CustomerEncryptionKey]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 CustomerEncryptionKeyProtectedDisk
            CustomerEncryptionKeyProtectedDisk$Builder]))

(declare from-edn to-edn)

(defn ^CustomerEncryptionKeyProtectedDisk from-edn
  [arg]
  (global/strict! :gcp.compute.v1/CustomerEncryptionKeyProtectedDisk
                  arg
                  :from-edn)
  (let [builder (CustomerEncryptionKeyProtectedDisk/newBuilder)]
    (when (some? (get arg :diskEncryptionKey))
      (.setDiskEncryptionKey builder
                             (CustomerEncryptionKey/from-edn
                               (get arg :diskEncryptionKey))))
    (when (some? (get arg :source)) (.setSource builder (get arg :source)))
    (.build builder)))

(defn to-edn
  [^CustomerEncryptionKeyProtectedDisk arg]
  (when arg
    (let [res (cond-> {}
                (.hasDiskEncryptionKey arg) (assoc :diskEncryptionKey
                                              (CustomerEncryptionKey/to-edn
                                                (.getDiskEncryptionKey arg)))
                (.hasSource arg) (assoc :source (.getSource arg)))]
      (global/strict! :gcp.compute.v1/CustomerEncryptionKeyProtectedDisk
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/CustomerEncryptionKeyProtectedDisk}
   [:diskEncryptionKey
    {:optional true,
     :doc
       "Decrypts data associated with the disk with acustomer-supplied\nencryption key.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey disk_encryption_key = 271660677;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:source
    {:optional true,
     :doc
       "Specifies a valid partial or full URL to an existing Persistent Disk\nresource. This field is only applicable for persistent disks.\nFor example:\n\n\"source\": \"/compute/v1/projects/project_id/zones/zone/disks/\ndisk_name\n\n`optional string source = 177235995;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.CustomerEncryptionKeyProtectedDisk"
                          {:gcp.compute.v1/CustomerEncryptionKeyProtectedDisk
                             schema})