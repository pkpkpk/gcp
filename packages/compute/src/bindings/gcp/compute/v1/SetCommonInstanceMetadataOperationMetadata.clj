;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SetCommonInstanceMetadataOperationMetadata
  {:doc
     "Protobuf type `google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798842828225
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828225 :standard 1798842828226 :stress 1798842828227}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.239236147Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require
    [gcp.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo
     :as SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo]
    [gcp.global :as global])
  (:import [com.google.cloud.compute.v1
            SetCommonInstanceMetadataOperationMetadata
            SetCommonInstanceMetadataOperationMetadata$Builder]))

(declare from-edn to-edn)

(defn ^SetCommonInstanceMetadataOperationMetadata from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadata
                  arg
                  :from-edn)
  (let [builder (SetCommonInstanceMetadataOperationMetadata/newBuilder)]
    (when (some? (get arg :clientOperationId))
      (.setClientOperationId builder (get arg :clientOperationId)))
    (when (seq (get arg :perLocationOperations))
      (.putAllPerLocationOperations
        builder
        (global/stringify-keys
          (get arg :perLocationOperations)
          SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo/from-edn)))
    (.build builder)))

(defn to-edn
  [^SetCommonInstanceMetadataOperationMetadata arg]
  (when arg
    (let
      [res
         (cond-> {}
           (.hasClientOperationId arg) (assoc :clientOperationId
                                         (.getClientOperationId arg))
           (seq (.getPerLocationOperationsMap arg))
             (assoc :perLocationOperations
               (global/keywordize-keys
                 (.getPerLocationOperationsMap arg)
                 SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo/to-edn)))]
      (global/strict! :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadata}
   [:clientOperationId
    {:optional true,
     :doc
       "[Output Only] The client operation id.\n\n`optional string client_operation_id = 297240295;`"}
    [:string {:gen/max 1}]]
   [:perLocationOperations
    {:optional true,
     :doc
       "[Output Only] Status information per location (location name is key).\nExample key: zones/us-central1-a\n\n`map<string, .google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo> per_location_operations = 408987796;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo]]])

(global/include-registry!
  "gcp.compute.v1.SetCommonInstanceMetadataOperationMetadata"
  {:gcp.compute.v1/SetCommonInstanceMetadataOperationMetadata schema})