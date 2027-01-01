;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.BigtableConfig
  {:doc
     "<pre>\nConfiguration for a Bigtable subscription, which will write a Pub/Sub message\nto a Bigtable row. See the ColumnFamilyMapping documentation below for\ndetails on how the row keys and columns will be written.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.BigtableConfig}"
   :file-git-sha "75cb0a83529ce06f472f7e12eef70865422069a8"
   :fqcn "com.google.pubsub.v1.BigtableConfig"
   :gcp.dev/certification
     {:base-seed 1798637203126
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637203126 :standard 1798637203127 :stress 1798637203128}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.165128212Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   seq some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf ByteString ProtocolStringList]
           [com.google.pubsub.v1 BigtableConfig BigtableConfig$Builder
            BigtableConfig$ColumnFamilyMapping
            BigtableConfig$ColumnFamilyMapping$Builder
            BigtableConfig$ColumnFamilyMapping$DelimitedKey
            BigtableConfig$ColumnFamilyMapping$DelimitedKey$Builder
            BigtableConfig$ColumnFamilyMapping$KeyDefinitionCase
            BigtableConfig$ColumnFamilyMapping$RowKeySchema
            BigtableConfig$ColumnFamilyMapping$RowKeySchema$Builder
            BigtableConfig$MessageMappingCase BigtableConfig$State]))

(declare from-edn
         to-edn
         State-from-edn
         State-to-edn
         ColumnFamilyMapping$RowKeySchema-from-edn
         ColumnFamilyMapping$RowKeySchema-to-edn
         ColumnFamilyMapping$DelimitedKey-from-edn
         ColumnFamilyMapping$DelimitedKey-to-edn
         ColumnFamilyMapping$KeyDefinitionCase-from-edn
         ColumnFamilyMapping$KeyDefinitionCase-to-edn
         ColumnFamilyMapping-from-edn
         ColumnFamilyMapping-to-edn
         MessageMappingCase-from-edn
         MessageMappingCase-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPossible states for a Bigtable subscription.\nNote: more states could be added in the future. Please code accordingly.\n</pre>\n\nProtobuf enum {@code google.pubsub.v1.BigtableConfig.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/BigtableConfig.State} "STATE_UNSPECIFIED" "ACTIVE"
   "NOT_FOUND" "APP_PROFILE_MISCONFIGURED" "PERMISSION_DENIED" "SCHEMA_MISMATCH"
   "IN_TRANSIT_LOCATION_RESTRICTION" "VERTEX_AI_LOCATION_RESTRICTION"])

(defn
  ^BigtableConfig$ColumnFamilyMapping$RowKeySchema ColumnFamilyMapping$RowKeySchema-from-edn
  [arg]
  (let [builder (BigtableConfig$ColumnFamilyMapping$RowKeySchema/newBuilder)]
    (.build builder)))

(defn
  ColumnFamilyMapping$RowKeySchema-to-edn
  [^BigtableConfig$ColumnFamilyMapping$RowKeySchema arg]
  (when arg (cond-> {})))

(def ColumnFamilyMapping$RowKeySchema-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRow key definition that reads the input message fields based on the field\nnames of the table's structured row key\n({$universe.dns_names.final_documentation_domain}/bigtable/docs/manage-row-key-schemas).\nNote that if the field is nullable in the structured row key, then it\nneed not be present in the message; null will be used instead.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.BigtableConfig.ColumnFamilyMapping.RowKeySchema}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping.RowKeySchema}])

(defn
  ^BigtableConfig$ColumnFamilyMapping$DelimitedKey ColumnFamilyMapping$DelimitedKey-from-edn
  [arg]
  (let [builder (BigtableConfig$ColumnFamilyMapping$DelimitedKey/newBuilder)]
    (when (some? (get arg :delimiter))
      (.setDelimiter builder
                     (protobuf/ByteString-from-edn (get arg :delimiter))))
    (when (seq (get arg :keyFields))
      (.addAllKeyFields builder (seq (get arg :keyFields))))
    (.build builder)))

(defn
  ColumnFamilyMapping$DelimitedKey-to-edn
  [^BigtableConfig$ColumnFamilyMapping$DelimitedKey arg]
  (when arg
    (cond-> {:keyFields (protobuf/ProtocolStringList-to-edn (.getKeyFieldsList
                                                              arg))}
      (.getDelimiter arg) (assoc :delimiter
                            (protobuf/ByteString-to-edn (.getDelimiter arg))))))

(def ColumnFamilyMapping$DelimitedKey-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRow key definition based on fields from the message.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.BigtableConfig.ColumnFamilyMapping.DelimitedKey}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping.DelimitedKey}
   [:delimiter
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Byte sequence used to delimit concatenated fields. Must be\nspecified if multiple key fields are used. The delimiter must contain\nat least 1 character and at most 50 characters.\n</pre>\n\n<code>bytes delimiter = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The delimiter.",
     :setter-doc
       "<pre>\nOptional. Byte sequence used to delimit concatenated fields. Must be\nspecified if multiple key fields are used. The delimiter must contain\nat least 1 character and at most 50 characters.\n</pre>\n\n<code>bytes delimiter = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The delimiter to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:keyFields
    {:getter-doc
       "<pre>\nRequired. The key fields to construct from the row key. The fields must\nbe present in the message as a top-level field, i.e. JSON path\nexpressions will not traverse into nested objects.\n</pre>\n\n<code>repeated string key_fields = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return A list containing the keyFields.",
     :setter-doc
       "<pre>\nRequired. The key fields to construct from the row key. The fields must\nbe present in the message as a top-level field, i.e. JSON path\nexpressions will not traverse into nested objects.\n</pre>\n\n<code>repeated string key_fields = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param values The keyFields to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(def ColumnFamilyMapping$KeyDefinitionCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping.KeyDefinitionCase}
   "ROW_KEY_SCHEMA" "DELIMITED_KEY" "KEYDEFINITION_NOT_SET"])

(defn ^BigtableConfig$ColumnFamilyMapping ColumnFamilyMapping-from-edn
  [arg]
  (let [builder (BigtableConfig$ColumnFamilyMapping/newBuilder)]
    (cond (contains? arg :delimitedKey)
            (.setDelimitedKey builder
                              (ColumnFamilyMapping$DelimitedKey-from-edn
                                (get arg :delimitedKey)))
          (contains? arg :rowKeySchema)
            (.setRowKeySchema builder
                              (ColumnFamilyMapping$RowKeySchema-from-edn
                                (get arg :rowKeySchema))))
    (.build builder)))

(defn ColumnFamilyMapping-to-edn
  [^BigtableConfig$ColumnFamilyMapping arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getKeyDefinitionCase arg))
                "DELIMITED_KEY" (assoc res
                                  :delimitedKey
                                    (ColumnFamilyMapping$DelimitedKey-to-edn
                                      (.getDelimitedKey arg)))
                "ROW_KEY_SCHEMA" (assoc res
                                   :rowKeySchema
                                     (ColumnFamilyMapping$RowKeySchema-to-edn
                                       (.getRowKeySchema arg)))
                res)]
      res)))

(def ColumnFamilyMapping-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for writing a Pub/Sub message to a Bigtable row with a\nuser-defined key and writing to column families.\n\nIf this field is set:\n\n- The subscription messages must be formatted as JSON.\n- The row key mapping is configured in the `key_definition` section.\n- The top-level fields will be written either:\n- By default, they will be written to the `data` column family with the\nfield name as the column qualifier.\n- But if the field name matches an existing column family (except for\nthe default `data` column), then that field will be written to that\ncolumn family, either as a scalar or its next level nested fields if\nit's a JSON object.\n- The cell timestamp will be the message publish timestamp.\n\nIf the field is not set, the default behavior is to write:\n\n- row key: subscription name, message ID hash, and message ID delimited by\n`#`.\n- columns: message bytes written to a single column family `data` with an\nempty-string column qualifier.\n- cell timestamp: the message publish timestamp.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.BigtableConfig.ColumnFamilyMapping}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping}
   [:map {:closed true}
    [:delimitedKey
     {:optional true,
      :getter-doc
        "<pre>\nOptional. If set, the row key is constructed from the given key fields\nand delimiter. All key fields must be present in the message;\notherwise, the message remains in the subscription backlog.\n</pre>\n\n<code>\n.google.pubsub.v1.BigtableConfig.ColumnFamilyMapping.DelimitedKey delimited_key = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The delimitedKey.",
      :setter-doc
        "<pre>\nOptional. If set, the row key is constructed from the given key fields\nand delimiter. All key fields must be present in the message;\notherwise, the message remains in the subscription backlog.\n</pre>\n\n<code>\n.google.pubsub.v1.BigtableConfig.ColumnFamilyMapping.DelimitedKey delimited_key = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:ref :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping.DelimitedKey]]
    [:rowKeySchema
     {:optional true,
      :getter-doc
        "<pre>\nOptional. If set, the row key is constructed from the field names of\nthe table's structured row key\n({$universe.dns_names.final_documentation_domain}/bigtable/docs/manage-row-key-schemas).\nNote that if the field is nullable in the structured row key, then it\nneed not be present in the message; null will be used instead.\n</pre>\n\n<code>\n.google.pubsub.v1.BigtableConfig.ColumnFamilyMapping.RowKeySchema row_key_schema = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The rowKeySchema.",
      :setter-doc
        "<pre>\nOptional. If set, the row key is constructed from the field names of\nthe table's structured row key\n({$universe.dns_names.final_documentation_domain}/bigtable/docs/manage-row-key-schemas).\nNote that if the field is nullable in the structured row key, then it\nneed not be present in the message; null will be used instead.\n</pre>\n\n<code>\n.google.pubsub.v1.BigtableConfig.ColumnFamilyMapping.RowKeySchema row_key_schema = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:ref :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping.RowKeySchema]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:rowKeySchema :delimitedKey}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:rowKeySchema :delimitedKey}))
                 1)))]])

(def MessageMappingCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/BigtableConfig.MessageMappingCase}
   "COLUMN_FAMILY_MAPPING" "MESSAGEMAPPING_NOT_SET"])

(defn ^BigtableConfig from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/BigtableConfig arg :from-edn)
  (let [builder (BigtableConfig/newBuilder)]
    (when (some? (get arg :appProfileId))
      (.setAppProfileId builder (get arg :appProfileId)))
    (when (some? (get arg :serviceAccountEmail))
      (.setServiceAccountEmail builder (get arg :serviceAccountEmail)))
    (when (some? (get arg :state))
      (.setState builder (BigtableConfig$State/valueOf (get arg :state))))
    (when (some? (get arg :table)) (.setTable builder (get arg :table)))
    (when (some? (get arg :writeMetadata))
      (.setWriteMetadata builder (get arg :writeMetadata)))
    (cond (contains? arg :columnFamilyMapping)
            (.setColumnFamilyMapping builder
                                     (ColumnFamilyMapping-from-edn
                                       (get arg :columnFamilyMapping))))
    (.build builder)))

(defn to-edn
  [^BigtableConfig arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getAppProfileId arg)
                                   (not= ""))
                            (assoc :appProfileId (.getAppProfileId arg))
                          (some->> (.getServiceAccountEmail arg)
                                   (not= ""))
                            (assoc :serviceAccountEmail
                              (.getServiceAccountEmail arg))
                          (.getState arg) (assoc :state (.name (.getState arg)))
                          (some->> (.getTable arg)
                                   (not= ""))
                            (assoc :table (.getTable arg))
                          (.getWriteMetadata arg) (assoc :writeMetadata
                                                    (.getWriteMetadata arg)))
                    res (case (.name (.getMessageMappingCase arg))
                          "COLUMN_FAMILY_MAPPING"
                            (assoc res
                              :columnFamilyMapping (ColumnFamilyMapping-to-edn
                                                     (.getColumnFamilyMapping
                                                       arg)))
                          res)]
                res)]
      (global/strict! :gcp.pubsub.v1/BigtableConfig res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for a Bigtable subscription, which will write a Pub/Sub message\nto a Bigtable row. See the ColumnFamilyMapping documentation below for\ndetails on how the row keys and columns will be written.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.BigtableConfig}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.pubsub.v1/BigtableConfig}
   [:map {:closed true}
    [:appProfileId
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The app profile to use for the Bigtable writes. If not specified,\nthe \"default\" application profile will be used. The app profile must use\nsingle-cluster routing.\n</pre>\n\n<code>string app_profile_id = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The appProfileId.",
      :setter-doc
        "<pre>\nOptional. The app profile to use for the Bigtable writes. If not specified,\nthe \"default\" application profile will be used. The app profile must use\nsingle-cluster routing.\n</pre>\n\n<code>string app_profile_id = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The appProfileId to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:columnFamilyMapping
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Configuration that allows writing row keys and/or columns based\non fields in the input message. The input message format must be JSON if\nthis field is set.\n</pre>\n\n<code>\n.google.pubsub.v1.BigtableConfig.ColumnFamilyMapping column_family_mapping = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The columnFamilyMapping.",
      :setter-doc
        "<pre>\nOptional. Configuration that allows writing row keys and/or columns based\non fields in the input message. The input message format must be JSON if\nthis field is set.\n</pre>\n\n<code>\n.google.pubsub.v1.BigtableConfig.ColumnFamilyMapping column_family_mapping = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:ref :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping]]
    [:serviceAccountEmail
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The service account to use to write to Bigtable. The subscription\ncreator or updater that specifies this field must have\n`iam.serviceAccounts.actAs` permission on the service account. If not\nspecified, the Pub/Sub [service\nagent](https://cloud.google.com/iam/docs/service-agents),\nservice-{project_number}&#64;gcp-sa-pubsub.iam.gserviceaccount.com, is used.\n</pre>\n\n<code>string service_account_email = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The serviceAccountEmail.",
      :setter-doc
        "<pre>\nOptional. The service account to use to write to Bigtable. The subscription\ncreator or updater that specifies this field must have\n`iam.serviceAccounts.actAs` permission on the service account. If not\nspecified, the Pub/Sub [service\nagent](https://cloud.google.com/iam/docs/service-agents),\nservice-{project_number}&#64;gcp-sa-pubsub.iam.gserviceaccount.com, is used.\n</pre>\n\n<code>string service_account_email = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The serviceAccountEmail to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:state
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. An output-only field that indicates whether or not the\nsubscription can receive messages.\n</pre>\n\n<code>\n.google.pubsub.v1.BigtableConfig.State state = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The state."}
     [:enum {:closed true} "STATE_UNSPECIFIED" "ACTIVE" "NOT_FOUND"
      "APP_PROFILE_MISCONFIGURED" "PERMISSION_DENIED" "SCHEMA_MISMATCH"
      "IN_TRANSIT_LOCATION_RESTRICTION" "VERTEX_AI_LOCATION_RESTRICTION"]]
    [:table
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The unique name of the table to write messages to.\n\nValues are of the form\n`projects/&lt;project&gt;/instances/&lt;instance&gt;/tables/&lt;table&gt;`.\n</pre>\n\n<code>string table = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The table.",
      :setter-doc
        "<pre>\nOptional. The unique name of the table to write messages to.\n\nValues are of the form\n`projects/&lt;project&gt;/instances/&lt;instance&gt;/tables/&lt;table&gt;`.\n</pre>\n\n<code>string table = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The table to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:writeMetadata
     {:optional true,
      :getter-doc
        "<pre>\nOptional. When true, write the subscription name, message_id, publish_time,\nattributes, and ordering_key to additional columns in the table under the\npubsub_metadata column family. The subscription name, message_id, and\npublish_time fields are put in their own columns while all other message\nproperties (other than data) are written to a JSON object in the attributes\ncolumn.\n</pre>\n\n<code>bool write_metadata = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The writeMetadata.",
      :setter-doc
        "<pre>\nOptional. When true, write the subscription name, message_id, publish_time,\nattributes, and ordering_key to additional columns in the table under the\npubsub_metadata column family. The subscription name, message_id, and\npublish_time fields are put in their own columns while all other message\nproperties (other than data) are written to a JSON object in the attributes\ncolumn.\n</pre>\n\n<code>bool write_metadata = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The writeMetadata to set.\n@return This builder for chaining."}
     :boolean]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:columnFamilyMapping}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:columnFamilyMapping})) 1)))]])

(global/include-registry!
  "gcp.pubsub.v1.BigtableConfig"
  {:gcp.pubsub.v1/BigtableConfig schema,
   :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping ColumnFamilyMapping-schema,
   :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping.DelimitedKey
     ColumnFamilyMapping$DelimitedKey-schema,
   :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping.KeyDefinitionCase
     ColumnFamilyMapping$KeyDefinitionCase-schema,
   :gcp.pubsub.v1/BigtableConfig.ColumnFamilyMapping.RowKeySchema
     ColumnFamilyMapping$RowKeySchema-schema,
   :gcp.pubsub.v1/BigtableConfig.MessageMappingCase MessageMappingCase-schema,
   :gcp.pubsub.v1/BigtableConfig.State State-schema})