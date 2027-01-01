;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SetCommonInstanceMetadataOperationMetadata
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798810101735
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101735 :standard 1798810101736 :stress 1798810101737}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.752055098Z"}}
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
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadata}
   [:clientOperationId
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The client operation id.\n</pre>\n\n<code>optional string client_operation_id = 297240295;</code>\n\n@return The clientOperationId.",
     :setter-doc
       "<pre>\n[Output Only] The client operation id.\n</pre>\n\n<code>optional string client_operation_id = 297240295;</code>\n\n@param value The clientOperationId to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:perLocationOperations
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Status information per location (location name is key).\nExample key: zones/us-central1-a\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo&gt; per_location_operations = 408987796;\n</code>",
     :setter-doc
       "<pre>\n[Output Only] Status information per location (location name is key).\nExample key: zones/us-central1-a\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo&gt; per_location_operations = 408987796;\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo]]])

(global/include-registry!
  "gcp.compute.v1.SetCommonInstanceMetadataOperationMetadata"
  {:gcp.compute.v1/SetCommonInstanceMetadataOperationMetadata schema})