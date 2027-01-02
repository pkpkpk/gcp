;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ShieldedInstanceIdentityEntry
  {:doc
     "A Shielded Instance Identity Entry.\n\nProtobuf type `google.cloud.compute.v1.ShieldedInstanceIdentityEntry`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ShieldedInstanceIdentityEntry"
   :gcp.dev/certification
     {:base-seed 1798842822837
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842822837 :standard 1798842822838 :stress 1798842822839}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:42.841167599Z"}}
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
      "A Shielded Instance Identity Entry.\n\nProtobuf type `google.cloud.compute.v1.ShieldedInstanceIdentityEntry`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ShieldedInstanceIdentityEntry}
   [:ekCert
    {:optional true,
     :doc
       "A PEM-encoded X.509 certificate. This field can be empty.\n\n`optional string ek_cert = 450178589;`"}
    [:string {:gen/max 1}]]
   [:ekPub
    {:optional true,
     :doc "A PEM-encoded public key.\n\n`optional string ek_pub = 308947940;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.ShieldedInstanceIdentityEntry"
                          {:gcp.compute.v1/ShieldedInstanceIdentityEntry
                             schema})