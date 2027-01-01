;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesBulkInsertOperationMetadata
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesBulkInsertOperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesBulkInsertOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798810101693
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101693 :standard 1798810101694 :stress 1798810101695}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.701766368Z"}}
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
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesBulkInsertOperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesBulkInsertOperationMetadata}
   [:perLocationStatus
    {:optional true,
     :getter-doc
       "<pre>\nStatus information per location (location name is key).\nExample key: zones/us-central1-a\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.BulkInsertOperationStatus&gt; per_location_status = 167851162;\n</code>",
     :setter-doc
       "<pre>\nStatus information per location (location name is key).\nExample key: zones/us-central1-a\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.BulkInsertOperationStatus&gt; per_location_status = 167851162;\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/BulkInsertOperationStatus]]])

(global/include-registry! "gcp.compute.v1.InstancesBulkInsertOperationMetadata"
                          {:gcp.compute.v1/InstancesBulkInsertOperationMetadata
                             schema})