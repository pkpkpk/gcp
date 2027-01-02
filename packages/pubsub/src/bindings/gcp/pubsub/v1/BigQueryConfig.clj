;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.BigQueryConfig
  {:doc
     "Configuration for a BigQuery subscription.\n\nProtobuf type `google.pubsub.v1.BigQueryConfig`"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.pubsub.v1.BigQueryConfig"
   :gcp.dev/certification
     {:base-seed 1798842878364
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842878364 :standard 1798842878365 :stress 1798842878366}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:38.370150778Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 BigQueryConfig BigQueryConfig$Builder
            BigQueryConfig$State]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "Possible states for a BigQuery subscription.\n\nProtobuf enum `google.pubsub.v1.BigQueryConfig.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/BigQueryConfig.State} "STATE_UNSPECIFIED" "ACTIVE"
   "PERMISSION_DENIED" "NOT_FOUND" "SCHEMA_MISMATCH"
   "IN_TRANSIT_LOCATION_RESTRICTION" "VERTEX_AI_LOCATION_RESTRICTION"])

(defn ^BigQueryConfig from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/BigQueryConfig arg :from-edn)
  (let [builder (BigQueryConfig/newBuilder)]
    (when (some? (get arg :dropUnknownFields))
      (.setDropUnknownFields builder (get arg :dropUnknownFields)))
    (when (some? (get arg :serviceAccountEmail))
      (.setServiceAccountEmail builder (get arg :serviceAccountEmail)))
    (when (some? (get arg :state))
      (.setState builder (BigQueryConfig$State/valueOf (get arg :state))))
    (when (some? (get arg :table)) (.setTable builder (get arg :table)))
    (when (some? (get arg :useTableSchema))
      (.setUseTableSchema builder (get arg :useTableSchema)))
    (when (some? (get arg :useTopicSchema))
      (.setUseTopicSchema builder (get arg :useTopicSchema)))
    (when (some? (get arg :writeMetadata))
      (.setWriteMetadata builder (get arg :writeMetadata)))
    (.build builder)))

(defn to-edn
  [^BigQueryConfig arg]
  (when arg
    (let [res (cond-> {}
                (.getDropUnknownFields arg) (assoc :dropUnknownFields
                                              (.getDropUnknownFields arg))
                (some->> (.getServiceAccountEmail arg)
                         (not= ""))
                  (assoc :serviceAccountEmail (.getServiceAccountEmail arg))
                (.getState arg) (assoc :state (.name (.getState arg)))
                (some->> (.getTable arg)
                         (not= ""))
                  (assoc :table (.getTable arg))
                (.getUseTableSchema arg) (assoc :useTableSchema
                                           (.getUseTableSchema arg))
                (.getUseTopicSchema arg) (assoc :useTopicSchema
                                           (.getUseTopicSchema arg))
                (.getWriteMetadata arg) (assoc :writeMetadata
                                          (.getWriteMetadata arg)))]
      (global/strict! :gcp.pubsub.v1/BigQueryConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for a BigQuery subscription.\n\nProtobuf type `google.pubsub.v1.BigQueryConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/BigQueryConfig}
   [:dropUnknownFields
    {:optional true,
     :doc
       "Optional. If true and `use_topic_schema` is true, drops any fields that are\npart of the topic schema that are not part of the BigQuery table schema\nwhen writing to BigQuery. Otherwise, the schemas must be kept in sync and\nany messages with extra fields are not written and remain in the\nsubscription's backlog. If true and `use_table_schema` is true, drops any\nfields in the message that are not part of the BigQuery table schema when\nwriting to BigQuery. Otherwise, the write to BigQuery will fail.\n\n`bool drop_unknown_fields = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:serviceAccountEmail
    {:optional true,
     :doc
       "Optional. The service account to use to write to BigQuery. The subscription\ncreator or updater that specifies this field must have\n`iam.serviceAccounts.actAs` permission on the service account. If not\nspecified, the Pub/Sub [service\nagent](https://cloud.google.com/iam/docs/service-agents),\nservice-{project_number}&#64;gcp-sa-pubsub.iam.gserviceaccount.com, is used.\n\n`string service_account_email = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:state
    {:optional true,
     :read-only true,
     :doc
       "Output only. An output-only field that indicates whether or not the\nsubscription can receive messages.\n\n`.google.pubsub.v1.BigQueryConfig.State state = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "STATE_UNSPECIFIED" "ACTIVE" "PERMISSION_DENIED"
     "NOT_FOUND" "SCHEMA_MISMATCH" "IN_TRANSIT_LOCATION_RESTRICTION"
     "VERTEX_AI_LOCATION_RESTRICTION"]]
   [:table
    {:optional true,
     :doc
       "Optional. The name of the table to which to write data, of the form\n{projectId}.{datasetId}.{tableId}\n\n`string table = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:useTableSchema
    {:optional true,
     :doc
       "Optional. When true, use the BigQuery table's schema as the columns to\nwrite to in BigQuery. `use_table_schema` and `use_topic_schema` cannot be\nenabled at the same time.\n\n`bool use_table_schema = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:useTopicSchema
    {:optional true,
     :doc
       "Optional. When true, use the topic's schema as the columns to write to in\nBigQuery, if it exists. `use_topic_schema` and `use_table_schema` cannot be\nenabled at the same time.\n\n`bool use_topic_schema = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:writeMetadata
    {:optional true,
     :doc
       "Optional. When true, write the subscription name, message_id, publish_time,\nattributes, and ordering_key to additional columns in the table. The\nsubscription name, message_id, and publish_time fields are put in their own\ncolumns while all other message properties (other than data) are written to\na JSON object in the attributes column.\n\n`bool write_metadata = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(global/include-registry! "gcp.pubsub.v1.BigQueryConfig"
                          {:gcp.pubsub.v1/BigQueryConfig schema,
                           :gcp.pubsub.v1/BigQueryConfig.State State-schema})