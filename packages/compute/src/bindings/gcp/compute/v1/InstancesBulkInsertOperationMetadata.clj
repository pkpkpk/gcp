;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesBulkInsertOperationMetadata
  {:doc
     "Protobuf type `google.cloud.compute.v1.InstancesBulkInsertOperationMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesBulkInsertOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798842828180
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828180 :standard 1798842828181 :stress 1798842828182}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.188244162Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.compute.v1.BulkInsertOperationStatus :as
             BulkInsertOperationStatus]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesBulkInsertOperationMetadata
            InstancesBulkInsertOperationMetadata$Builder]))

(declare from-edn to-edn)

(defn ^InstancesBulkInsertOperationMetadata from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesBulkInsertOperationMetadata
                  arg
                  :from-edn)
  (let [builder (InstancesBulkInsertOperationMetadata/newBuilder)]
    (when (seq (get arg :perLocationStatus))
      (.putAllPerLocationStatus builder
                                (global/stringify-keys
                                  (get arg :perLocationStatus)
                                  BulkInsertOperationStatus/from-edn)))
    (.build builder)))

(defn to-edn
  [^InstancesBulkInsertOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getPerLocationStatusMap arg))
                  (assoc :perLocationStatus
                    (global/keywordize-keys (.getPerLocationStatusMap arg)
                                            BulkInsertOperationStatus/to-edn)))]
      (global/strict! :gcp.compute.v1/InstancesBulkInsertOperationMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.InstancesBulkInsertOperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesBulkInsertOperationMetadata}
   [:perLocationStatus
    {:optional true,
     :doc
       "Status information per location (location name is key).\nExample key: zones/us-central1-a\n\n`map<string, .google.cloud.compute.v1.BulkInsertOperationStatus> per_location_status = 167851162;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/BulkInsertOperationStatus]]])

(global/include-registry! "gcp.compute.v1.InstancesBulkInsertOperationMetadata"
                          {:gcp.compute.v1/InstancesBulkInsertOperationMetadata
                             schema})