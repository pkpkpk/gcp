;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.CustomerEncryptionKeyProtectedDisk
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk"
   :gcp.dev/certification
     {:base-seed 1798810102540
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102540 :standard 1798810102541 :stress 1798810102542}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.544853215Z"}}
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
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.CustomerEncryptionKeyProtectedDisk}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/CustomerEncryptionKeyProtectedDisk}
   [:diskEncryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nDecrypts data associated with the disk with acustomer-supplied\nencryption key.\n</pre>\n\n<code>optional .google.cloud.compute.v1.CustomerEncryptionKey disk_encryption_key = 271660677;\n</code>\n\n@return The diskEncryptionKey.",
     :setter-doc
       "<pre>\nDecrypts data associated with the disk with acustomer-supplied\nencryption key.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey disk_encryption_key = 271660677;\n</code>"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:source
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies a valid partial or full URL to an existing Persistent Disk\nresource. This field is only applicable for persistent disks.\nFor example:\n\n\"source\": \"/compute/v1/projects/project_id/zones/zone/disks/\ndisk_name\n</pre>\n\n<code>optional string source = 177235995;</code>\n\n@return The source.",
     :setter-doc
       "<pre>\nSpecifies a valid partial or full URL to an existing Persistent Disk\nresource. This field is only applicable for persistent disks.\nFor example:\n\n\"source\": \"/compute/v1/projects/project_id/zones/zone/disks/\ndisk_name\n</pre>\n\n<code>optional string source = 177235995;</code>\n\n@param value The source to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.CustomerEncryptionKeyProtectedDisk"
                          {:gcp.compute.v1/CustomerEncryptionKeyProtectedDisk
                             schema})