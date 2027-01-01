;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Operation
  {:doc
     "<pre>\nRepresents an Operation resource.\n\nGoogle Compute Engine has three Operation resources:\n\n* [Global](/compute/docs/reference/rest/v1/globalOperations)\n* [Regional](/compute/docs/reference/rest/v1/regionOperations)\n* [Zonal](/compute/docs/reference/rest/v1/zoneOperations)\n\nYou can use an operation resource to manage asynchronous API requests.\nFor more information, readHandling\nAPI responses.\n\nOperations can be global, regional or zonal.\n\n- For global operations, use the `globalOperations`\nresource.\n- For regional operations, use the\n`regionOperations` resource.\n- For zonal operations, use\nthe `zoneOperations` resource.\n\n\n\nFor more information, read\nGlobal, Regional, and Zonal Resources.\n\nNote that completed Operation resources have a limited\nretention period.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Operation}"
   :file-git-sha "99530c7cbc0754ddced3354182492c6be6d49785"
   :fqcn "com.google.cloud.compute.v1.Operation"
   :gcp.dev/certification
     {:base-seed 1798810101803
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101803 :standard 1798810101804 :stress 1798810101805}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.845771928Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let long mapv seq some?
                   when])
  (:require
    [gcp.compute.v1.Error :as Error]
    [gcp.compute.v1.GetHealthOperationMetadata :as GetHealthOperationMetadata]
    [gcp.compute.v1.GetVersionOperationMetadata :as GetVersionOperationMetadata]
    [gcp.compute.v1.InstancesBulkInsertOperationMetadata :as
     InstancesBulkInsertOperationMetadata]
    [gcp.compute.v1.SetCommonInstanceMetadataOperationMetadata :as
     SetCommonInstanceMetadataOperationMetadata]
    [gcp.compute.v1.Warnings :as Warnings]
    [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Operation Operation$Builder
            Operation$Status]))

(declare from-edn to-edn Status-from-edn Status-to-edn)

(def Status-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n[Output Only] The status of the operation, which can be one of the\nfollowing:\n`PENDING`, `RUNNING`, or `DONE`.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Operation.Status}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Operation.Status} "UNDEFINED_STATUS" "DONE"
   "PENDING" "RUNNING"])

(defn ^Operation from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Operation arg :from-edn)
  (let [builder (Operation/newBuilder)]
    (when (some? (get arg :clientOperationId))
      (.setClientOperationId builder (get arg :clientOperationId)))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :endTime)) (.setEndTime builder (get arg :endTime)))
    (when (some? (get arg :error))
      (.setError builder (Error/from-edn (get arg :error))))
    (when (some? (get arg :getHealthOperationMetadata))
      (.setGetHealthOperationMetadata builder
                                      (GetHealthOperationMetadata/from-edn
                                        (get arg :getHealthOperationMetadata))))
    (when (some? (get arg :getVersionOperationMetadata))
      (.setGetVersionOperationMetadata builder
                                       (GetVersionOperationMetadata/from-edn
                                         (get arg
                                              :getVersionOperationMetadata))))
    (when (some? (get arg :httpErrorMessage))
      (.setHttpErrorMessage builder (get arg :httpErrorMessage)))
    (when (some? (get arg :httpErrorStatusCode))
      (.setHttpErrorStatusCode builder (int (get arg :httpErrorStatusCode))))
    (when (some? (get arg :id)) (.setId builder (long (get arg :id))))
    (when (some? (get arg :insertTime))
      (.setInsertTime builder (get arg :insertTime)))
    (when (some? (get arg :instancesBulkInsertOperationMetadata))
      (.setInstancesBulkInsertOperationMetadata
        builder
        (InstancesBulkInsertOperationMetadata/from-edn
          (get arg :instancesBulkInsertOperationMetadata))))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :operationGroupId))
      (.setOperationGroupId builder (get arg :operationGroupId)))
    (when (some? (get arg :operationType))
      (.setOperationType builder (get arg :operationType)))
    (when (some? (get arg :progress))
      (.setProgress builder (int (get arg :progress))))
    (when (some? (get arg :region)) (.setRegion builder (get arg :region)))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :setCommonInstanceMetadataOperationMetadata))
      (.setSetCommonInstanceMetadataOperationMetadata
        builder
        (SetCommonInstanceMetadataOperationMetadata/from-edn
          (get arg :setCommonInstanceMetadataOperationMetadata))))
    (when (some? (get arg :startTime))
      (.setStartTime builder (get arg :startTime)))
    (when (some? (get arg :status))
      (.setStatus builder (Operation$Status/valueOf (get arg :status))))
    (when (some? (get arg :statusMessage))
      (.setStatusMessage builder (get arg :statusMessage)))
    (when (some? (get arg :targetId))
      (.setTargetId builder (long (get arg :targetId))))
    (when (some? (get arg :targetLink))
      (.setTargetLink builder (get arg :targetLink)))
    (when (some? (get arg :user)) (.setUser builder (get arg :user)))
    (when (seq (get arg :warnings))
      (.addAllWarnings builder (mapv Warnings/from-edn (get arg :warnings))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^Operation arg]
  (when arg
    (let [res (cond-> {}
                (.hasClientOperationId arg) (assoc :clientOperationId
                                              (.getClientOperationId arg))
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasEndTime arg) (assoc :endTime (.getEndTime arg))
                (.hasError arg) (assoc :error (Error/to-edn (.getError arg)))
                (.hasGetHealthOperationMetadata arg)
                  (assoc :getHealthOperationMetadata
                    (GetHealthOperationMetadata/to-edn
                      (.getGetHealthOperationMetadata arg)))
                (.hasGetVersionOperationMetadata arg)
                  (assoc :getVersionOperationMetadata
                    (GetVersionOperationMetadata/to-edn
                      (.getGetVersionOperationMetadata arg)))
                (.hasHttpErrorMessage arg) (assoc :httpErrorMessage
                                             (.getHttpErrorMessage arg))
                (.hasHttpErrorStatusCode arg) (assoc :httpErrorStatusCode
                                                (.getHttpErrorStatusCode arg))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasInsertTime arg) (assoc :insertTime (.getInsertTime arg))
                (.hasInstancesBulkInsertOperationMetadata arg)
                  (assoc :instancesBulkInsertOperationMetadata
                    (InstancesBulkInsertOperationMetadata/to-edn
                      (.getInstancesBulkInsertOperationMetadata arg)))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasOperationGroupId arg) (assoc :operationGroupId
                                             (.getOperationGroupId arg))
                (.hasOperationType arg) (assoc :operationType
                                          (.getOperationType arg))
                (.hasProgress arg) (assoc :progress (.getProgress arg))
                (.hasRegion arg) (assoc :region (.getRegion arg))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasSetCommonInstanceMetadataOperationMetadata arg)
                  (assoc :setCommonInstanceMetadataOperationMetadata
                    (SetCommonInstanceMetadataOperationMetadata/to-edn
                      (.getSetCommonInstanceMetadataOperationMetadata arg)))
                (.hasStartTime arg) (assoc :startTime (.getStartTime arg))
                (.hasStatus arg) (assoc :status (.name (.getStatus arg)))
                (.hasStatusMessage arg) (assoc :statusMessage
                                          (.getStatusMessage arg))
                (.hasTargetId arg) (assoc :targetId (.getTargetId arg))
                (.hasTargetLink arg) (assoc :targetLink (.getTargetLink arg))
                (.hasUser arg) (assoc :user (.getUser arg))
                (seq (.getWarningsList arg)) (assoc :warnings
                                               (mapv Warnings/to-edn
                                                 (.getWarningsList arg)))
                (.hasZone arg) (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.compute.v1/Operation res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents an Operation resource.\n\nGoogle Compute Engine has three Operation resources:\n\n* [Global](/compute/docs/reference/rest/v1/globalOperations)\n* [Regional](/compute/docs/reference/rest/v1/regionOperations)\n* [Zonal](/compute/docs/reference/rest/v1/zoneOperations)\n\nYou can use an operation resource to manage asynchronous API requests.\nFor more information, readHandling\nAPI responses.\n\nOperations can be global, regional or zonal.\n\n- For global operations, use the `globalOperations`\nresource.\n- For regional operations, use the\n`regionOperations` resource.\n- For zonal operations, use\nthe `zoneOperations` resource.\n\n\n\nFor more information, read\nGlobal, Regional, and Zonal Resources.\n\nNote that completed Operation resources have a limited\nretention period.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Operation}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Operation}
   [:clientOperationId
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The value of `requestId` if you provided it in the request.\nNot present otherwise.\n</pre>\n\n<code>optional string client_operation_id = 297240295;</code>\n\n@return The clientOperationId.",
     :setter-doc
       "<pre>\n[Output Only] The value of `requestId` if you provided it in the request.\nNot present otherwise.\n</pre>\n\n<code>optional string client_operation_id = 297240295;</code>\n\n@param value The clientOperationId to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:creationTimestamp
    {:optional true,
     :getter-doc
       "<pre>\n[Deprecated] This field is deprecated.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@return The creationTimestamp.",
     :setter-doc
       "<pre>\n[Deprecated] This field is deprecated.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@param value The creationTimestamp to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A textual description of the operation, which is\nset when the operation is created.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\n[Output Only] A textual description of the operation, which is\nset when the operation is created.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:endTime
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The time that this operation was completed. This value is inRFC3339\ntext format.\n</pre>\n\n<code>optional string end_time = 114938801;</code>\n\n@return The endTime.",
     :setter-doc
       "<pre>\n[Output Only] The time that this operation was completed. This value is inRFC3339\ntext format.\n</pre>\n\n<code>optional string end_time = 114938801;</code>\n\n@param value The endTime to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:error
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] If errors are generated during processing of the operation,\nthis field will be populated.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Error error = 96784904;</code>\n\n@return The error.",
     :setter-doc
       "<pre>\n[Output Only] If errors are generated during processing of the operation,\nthis field will be populated.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Error error = 96784904;</code>"}
    :gcp.compute.v1/Error]
   [:getHealthOperationMetadata
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Metadata for GetHealth operations.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.GetHealthOperationMetadata get_health_operation_metadata = 303911457;\n</code>\n\n@return The getHealthOperationMetadata."}
    :gcp.compute.v1/GetHealthOperationMetadata]
   [:getVersionOperationMetadata
    {:optional true,
     :getter-doc
       "<code>\noptional .google.cloud.compute.v1.GetVersionOperationMetadata get_version_operation_metadata = 173230167;\n</code>\n\n@return The getVersionOperationMetadata.",
     :setter-doc
       "<code>\noptional .google.cloud.compute.v1.GetVersionOperationMetadata get_version_operation_metadata = 173230167;\n</code>"}
    :gcp.compute.v1/GetVersionOperationMetadata]
   [:httpErrorMessage
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] If the operation fails, this field contains the HTTP error\nmessage that was returned, such as `NOT FOUND`.\n</pre>\n\n<code>\noptional string http_error_message = 202521945 [(.google.cloud.operation_field) = ERROR_MESSAGE];\n</code>\n\n@return The httpErrorMessage.",
     :setter-doc
       "<pre>\n[Output Only] If the operation fails, this field contains the HTTP error\nmessage that was returned, such as `NOT FOUND`.\n</pre>\n\n<code>\noptional string http_error_message = 202521945 [(.google.cloud.operation_field) = ERROR_MESSAGE];\n</code>\n\n@param value The httpErrorMessage to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:httpErrorStatusCode
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] If the operation fails, this field contains the HTTP error\nstatus code that was returned. For example, a `404` means the\nresource was not found.\n</pre>\n\n<code>\noptional int32 http_error_status_code = 312345196 [(.google.cloud.operation_field) = ERROR_CODE];\n</code>\n\n@return The httpErrorStatusCode.",
     :setter-doc
       "<pre>\n[Output Only] If the operation fails, this field contains the HTTP error\nstatus code that was returned. For example, a `404` means the\nresource was not found.\n</pre>\n\n<code>\noptional int32 http_error_status_code = 312345196 [(.google.cloud.operation_field) = ERROR_CODE];\n</code>\n\n@param value The httpErrorStatusCode to set.\n@return This builder for chaining."}
    :i32]
   [:id
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The unique identifier for the operation. This identifier is\ndefined by the server.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@return The id.",
     :setter-doc
       "<pre>\n[Output Only] The unique identifier for the operation. This identifier is\ndefined by the server.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@param value The id to set.\n@return This builder for chaining."}
    :i64]
   [:insertTime
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The time that this operation was requested.\nThis value is inRFC3339\ntext format.\n</pre>\n\n<code>optional string insert_time = 433722515;</code>\n\n@return The insertTime.",
     :setter-doc
       "<pre>\n[Output Only] The time that this operation was requested.\nThis value is inRFC3339\ntext format.\n</pre>\n\n<code>optional string insert_time = 433722515;</code>\n\n@param value The insertTime to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:instancesBulkInsertOperationMetadata
    {:optional true,
     :getter-doc
       "<code>\noptional .google.cloud.compute.v1.InstancesBulkInsertOperationMetadata instances_bulk_insert_operation_metadata = 89146177;\n</code>\n\n@return The instancesBulkInsertOperationMetadata.",
     :setter-doc
       "<code>\noptional .google.cloud.compute.v1.InstancesBulkInsertOperationMetadata instances_bulk_insert_operation_metadata = 89146177;\n</code>"}
    :gcp.compute.v1/InstancesBulkInsertOperationMetadata]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Always `compute#operation` for\nOperation resources.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Name of the operation.\n</pre>\n\n<code>optional string name = 3373707 [(.google.cloud.operation_field) = NAME];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\n[Output Only] Name of the operation.\n</pre>\n\n<code>optional string name = 3373707 [(.google.cloud.operation_field) = NAME];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:operationGroupId
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] An ID that represents a group of operations, such as when a\ngroup of operations results from a `bulkInsert` API request.\n</pre>\n\n<code>optional string operation_group_id = 40171187;</code>\n\n@return The operationGroupId."}
    [:string {:gen/max 1}]]
   [:operationType
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The type of operation, such as `insert`,\n`update`, or `delete`, and so on.\n</pre>\n\n<code>optional string operation_type = 177650450;</code>\n\n@return The operationType.",
     :setter-doc
       "<pre>\n[Output Only] The type of operation, such as `insert`,\n`update`, or `delete`, and so on.\n</pre>\n\n<code>optional string operation_type = 177650450;</code>\n\n@param value The operationType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:progress
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] An optional progress indicator that ranges from 0 to 100.\nThere is no requirement that this be linear or support any granularity of\noperations. This should not be used to guess when the operation will be\ncomplete. This number should monotonically increase as the operation\nprogresses.\n</pre>\n\n<code>optional int32 progress = 72663597;</code>\n\n@return The progress.",
     :setter-doc
       "<pre>\n[Output Only] An optional progress indicator that ranges from 0 to 100.\nThere is no requirement that this be linear or support any granularity of\noperations. This should not be used to guess when the operation will be\ncomplete. This number should monotonically increase as the operation\nprogresses.\n</pre>\n\n<code>optional int32 progress = 72663597;</code>\n\n@param value The progress to set.\n@return This builder for chaining."}
    :i32]
   [:region
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The URL of the region where the operation resides. Only\napplicable when performing regional operations.\n</pre>\n\n<code>optional string region = 138946292;</code>\n\n@return The region.",
     :setter-doc
       "<pre>\n[Output Only] The URL of the region where the operation resides. Only\napplicable when performing regional operations.\n</pre>\n\n<code>optional string region = 138946292;</code>\n\n@param value The region to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:selfLink
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@return The selfLink.",
     :setter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@param value The selfLink to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:setCommonInstanceMetadataOperationMetadata
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] If the operation is for projects.setCommonInstanceMetadata,\nthis field will contain information on all underlying zonal actions and\ntheir state.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadata set_common_instance_metadata_operation_metadata = 490378980;\n</code>\n\n@return The setCommonInstanceMetadataOperationMetadata."}
    :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadata]
   [:startTime
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The time that this operation was started by the server.\nThis value is inRFC3339\ntext format.\n</pre>\n\n<code>optional string start_time = 37467274;</code>\n\n@return The startTime.",
     :setter-doc
       "<pre>\n[Output Only] The time that this operation was started by the server.\nThis value is inRFC3339\ntext format.\n</pre>\n\n<code>optional string start_time = 37467274;</code>\n\n@param value The startTime to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:status
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The status of the operation, which can be one of the\nfollowing:\n`PENDING`, `RUNNING`, or `DONE`.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.Operation.Status status = 181260274 [(.google.cloud.operation_field) = STATUS];\n</code>\n\n@return The status.",
     :setter-doc
       "<pre>\n[Output Only] The status of the operation, which can be one of the\nfollowing:\n`PENDING`, `RUNNING`, or `DONE`.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.Operation.Status status = 181260274 [(.google.cloud.operation_field) = STATUS];\n</code>\n\n@param value The status to set.\n@return This builder for chaining."}
    [:enum {:closed true} "UNDEFINED_STATUS" "DONE" "PENDING" "RUNNING"]]
   [:statusMessage
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] An optional textual description of the current status of the\noperation.\n</pre>\n\n<code>optional string status_message = 297428154;</code>\n\n@return The statusMessage.",
     :setter-doc
       "<pre>\n[Output Only] An optional textual description of the current status of the\noperation.\n</pre>\n\n<code>optional string status_message = 297428154;</code>\n\n@param value The statusMessage to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:targetId
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The unique target ID, which identifies a specific incarnation\nof the target resource.\n</pre>\n\n<code>optional uint64 target_id = 258165385;</code>\n\n@return The targetId.",
     :setter-doc
       "<pre>\n[Output Only] The unique target ID, which identifies a specific incarnation\nof the target resource.\n</pre>\n\n<code>optional uint64 target_id = 258165385;</code>\n\n@param value The targetId to set.\n@return This builder for chaining."}
    :i64]
   [:targetLink
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The URL of the resource that the operation modifies. For\noperations related to creating a snapshot, this points to the disk\nthat the snapshot was created from.\n</pre>\n\n<code>optional string target_link = 62671336;</code>\n\n@return The targetLink.",
     :setter-doc
       "<pre>\n[Output Only] The URL of the resource that the operation modifies. For\noperations related to creating a snapshot, this points to the disk\nthat the snapshot was created from.\n</pre>\n\n<code>optional string target_link = 62671336;</code>\n\n@param value The targetLink to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:user
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] User who requested the operation, for example:\n`user&#64;example.com` or\n`alice_smith_identifier (global/workforcePools/example-com-us-employees)`.\n</pre>\n\n<code>optional string user = 3599307;</code>\n\n@return The user.",
     :setter-doc
       "<pre>\n[Output Only] User who requested the operation, for example:\n`user&#64;example.com` or\n`alice_smith_identifier (global/workforcePools/example-com-us-employees)`.\n</pre>\n\n<code>optional string user = 3599307;</code>\n\n@param value The user to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:warnings
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] If warning messages are generated during processing of the\noperation, this field will be populated.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Warnings warnings = 498091095;</code>",
     :setter-doc
       "<pre>\n[Output Only] If warning messages are generated during processing of the\noperation, this field will be populated.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Warnings warnings = 498091095;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Warnings]]
   [:zone
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The URL of the zone where the operation resides. Only\napplicable when performing per-zone operations.\n</pre>\n\n<code>optional string zone = 3744684;</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\n[Output Only] The URL of the zone where the operation resides. Only\napplicable when performing per-zone operations.\n</pre>\n\n<code>optional string zone = 3744684;</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Operation"
                          {:gcp.compute.v1/Operation schema,
                           :gcp.compute.v1/Operation.Status Status-schema})