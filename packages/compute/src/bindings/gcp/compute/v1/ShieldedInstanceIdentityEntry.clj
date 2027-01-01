;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ShieldedInstanceIdentityEntry
  {:doc
     "<pre>\nA Shielded Instance Identity Entry.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ShieldedInstanceIdentityEntry}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ShieldedInstanceIdentityEntry"
   :gcp.dev/certification
     {:base-seed 1798810096678
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096678 :standard 1798810096679 :stress 1798810096680}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.681267314Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ShieldedInstanceIdentityEntry
            ShieldedInstanceIdentityEntry$Builder]))

(declare from-edn to-edn)

(defn ^ShieldedInstanceIdentityEntry from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ShieldedInstanceIdentityEntry arg :from-edn)
  (let [builder (ShieldedInstanceIdentityEntry/newBuilder)]
    (when (some? (get arg :ekCert)) (.setEkCert builder (get arg :ekCert)))
    (when (some? (get arg :ekPub)) (.setEkPub builder (get arg :ekPub)))
    (.build builder)))

(defn to-edn
  [^ShieldedInstanceIdentityEntry arg]
  (when arg
    (let [res (cond-> {}
                (.hasEkCert arg) (assoc :ekCert (.getEkCert arg))
                (.hasEkPub arg) (assoc :ekPub (.getEkPub arg)))]
      (global/strict! :gcp.compute.v1/ShieldedInstanceIdentityEntry res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA Shielded Instance Identity Entry.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ShieldedInstanceIdentityEntry}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ShieldedInstanceIdentityEntry}
   [:ekCert
    {:optional true,
     :getter-doc
       "<pre>\nA PEM-encoded X.509 certificate. This field can be empty.\n</pre>\n\n<code>optional string ek_cert = 450178589;</code>\n\n@return The ekCert.",
     :setter-doc
       "<pre>\nA PEM-encoded X.509 certificate. This field can be empty.\n</pre>\n\n<code>optional string ek_cert = 450178589;</code>\n\n@param value The ekCert to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:ekPub
    {:optional true,
     :getter-doc
       "<pre>\nA PEM-encoded public key.\n</pre>\n\n<code>optional string ek_pub = 308947940;</code>\n\n@return The ekPub.",
     :setter-doc
       "<pre>\nA PEM-encoded public key.\n</pre>\n\n<code>optional string ek_pub = 308947940;</code>\n\n@param value The ekPub to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.ShieldedInstanceIdentityEntry"
                          {:gcp.compute.v1/ShieldedInstanceIdentityEntry
                             schema})