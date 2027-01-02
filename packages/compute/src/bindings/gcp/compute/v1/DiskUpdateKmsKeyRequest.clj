;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DiskUpdateKmsKeyRequest
  {:doc "Protobuf type `google.cloud.compute.v1.DiskUpdateKmsKeyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DiskUpdateKmsKeyRequest"
   :gcp.dev/certification
     {:base-seed 1798842830716
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830716 :standard 1798842830717 :stress 1798842830718}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.719009009Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DiskUpdateKmsKeyRequest
            DiskUpdateKmsKeyRequest$Builder]))

(declare from-edn to-edn)

(defn ^DiskUpdateKmsKeyRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DiskUpdateKmsKeyRequest arg :from-edn)
  (let [builder (DiskUpdateKmsKeyRequest/newBuilder)]
    (when (some? (get arg :kmsKeyName))
      (.setKmsKeyName builder (get arg :kmsKeyName)))
    (.build builder)))

(defn to-edn
  [^DiskUpdateKmsKeyRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasKmsKeyName arg) (assoc :kmsKeyName (.getKmsKeyName arg)))]
      (global/strict! :gcp.compute.v1/DiskUpdateKmsKeyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.DiskUpdateKmsKeyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DiskUpdateKmsKeyRequest}
   [:kmsKeyName
    {:optional true,
     :doc
       "Optional. The new KMS key to replace the current one on the disk. If empty, the disk\nwill be re-encrypted using the primary version of the disk's current KMS\nkey.\n\nThe KMS key can be provided in the following formats:\n\n- projects/project_id/locations/location/keyRings/key_ring/cryptoKeys/key\n\nWhere project is the project ID or\nproject number.\n\n`optional string kms_key_name = 484373913;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.DiskUpdateKmsKeyRequest"
                          {:gcp.compute.v1/DiskUpdateKmsKeyRequest schema})