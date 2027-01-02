;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.CloudStorageConfig
  {:doc
     "Configuration for a Cloud Storage subscription.\n\nProtobuf type `google.pubsub.v1.CloudStorageConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.CloudStorageConfig"
   :gcp.dev/certification
     {:base-seed 1798842878604
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842878604 :standard 1798842878605 :stress 1798842878606}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:38.637559721Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let long
                   not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Duration]
           [com.google.pubsub.v1 CloudStorageConfig
            CloudStorageConfig$AvroConfig CloudStorageConfig$AvroConfig$Builder
            CloudStorageConfig$Builder CloudStorageConfig$OutputFormatCase
            CloudStorageConfig$State CloudStorageConfig$TextConfig
            CloudStorageConfig$TextConfig$Builder]))

(declare from-edn
         to-edn
         State-from-edn
         State-to-edn
         TextConfig-from-edn
         TextConfig-to-edn
         AvroConfig-from-edn
         AvroConfig-to-edn
         OutputFormatCase-from-edn
         OutputFormatCase-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "Possible states for a Cloud Storage subscription.\n\nProtobuf enum `google.pubsub.v1.CloudStorageConfig.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/CloudStorageConfig.State} "STATE_UNSPECIFIED"
   "ACTIVE" "PERMISSION_DENIED" "NOT_FOUND" "IN_TRANSIT_LOCATION_RESTRICTION"
   "SCHEMA_MISMATCH" "VERTEX_AI_LOCATION_RESTRICTION"])

(defn ^CloudStorageConfig$TextConfig TextConfig-from-edn
  [arg]
  (let [builder (CloudStorageConfig$TextConfig/newBuilder)] (.build builder)))

(defn TextConfig-to-edn
  [^CloudStorageConfig$TextConfig arg]
  (when arg (cond-> {})))

(def TextConfig-schema
  [:map
   {:closed true,
    :doc
      "Configuration for writing message data in text format.\nMessage payloads will be written to files as raw text, separated by a\nnewline.\n\nProtobuf type `google.pubsub.v1.CloudStorageConfig.TextConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.pubsub.v1/CloudStorageConfig.TextConfig}])

(defn ^CloudStorageConfig$AvroConfig AvroConfig-from-edn
  [arg]
  (let [builder (CloudStorageConfig$AvroConfig/newBuilder)]
    (when (some? (get arg :useTopicSchema))
      (.setUseTopicSchema builder (get arg :useTopicSchema)))
    (when (some? (get arg :writeMetadata))
      (.setWriteMetadata builder (get arg :writeMetadata)))
    (.build builder)))

(defn AvroConfig-to-edn
  [^CloudStorageConfig$AvroConfig arg]
  (when arg
    (cond-> {}
      (.getUseTopicSchema arg) (assoc :useTopicSchema (.getUseTopicSchema arg))
      (.getWriteMetadata arg) (assoc :writeMetadata (.getWriteMetadata arg)))))

(def AvroConfig-schema
  [:map
   {:closed true,
    :doc
      "Configuration for writing message data in Avro format.\nMessage payloads and metadata will be written to files as an Avro binary.\n\nProtobuf type `google.pubsub.v1.CloudStorageConfig.AvroConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.pubsub.v1/CloudStorageConfig.AvroConfig}
   [:useTopicSchema
    {:optional true,
     :doc
       "Optional. When true, the output Cloud Storage file will be serialized\nusing the topic schema, if it exists.\n\n`bool use_topic_schema = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:writeMetadata
    {:optional true,
     :doc
       "Optional. When true, write the subscription name, message_id,\npublish_time, attributes, and ordering_key as additional fields in the\noutput. The subscription name, message_id, and publish_time fields are\nput in their own fields while all other message properties other than\ndata (for example, an ordering_key, if present) are added as entries in\nthe attributes map.\n\n`bool write_metadata = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(def OutputFormatCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/CloudStorageConfig.OutputFormatCase} "TEXT_CONFIG"
   "AVRO_CONFIG" "OUTPUTFORMAT_NOT_SET"])

(defn ^CloudStorageConfig from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/CloudStorageConfig arg :from-edn)
  (let [builder (CloudStorageConfig/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :filenameDatetimeFormat))
      (.setFilenameDatetimeFormat builder (get arg :filenameDatetimeFormat)))
    (when (some? (get arg :filenamePrefix))
      (.setFilenamePrefix builder (get arg :filenamePrefix)))
    (when (some? (get arg :filenameSuffix))
      (.setFilenameSuffix builder (get arg :filenameSuffix)))
    (when (some? (get arg :maxBytes))
      (.setMaxBytes builder (long (get arg :maxBytes))))
    (when (some? (get arg :maxDuration))
      (.setMaxDuration builder
                       (protobuf/Duration-from-edn (get arg :maxDuration))))
    (when (some? (get arg :maxMessages))
      (.setMaxMessages builder (long (get arg :maxMessages))))
    (when (some? (get arg :serviceAccountEmail))
      (.setServiceAccountEmail builder (get arg :serviceAccountEmail)))
    (when (some? (get arg :state))
      (.setState builder (CloudStorageConfig$State/valueOf (get arg :state))))
    (cond (contains? arg :avroConfig)
            (.setAvroConfig builder (AvroConfig-from-edn (get arg :avroConfig)))
          (contains? arg :textConfig) (.setTextConfig builder
                                                      (TextConfig-from-edn
                                                        (get arg :textConfig))))
    (.build builder)))

(defn to-edn
  [^CloudStorageConfig arg]
  (when arg
    (let [res (let [res
                      (cond-> {:bucket (.getBucket arg)}
                        (some->> (.getFilenameDatetimeFormat arg)
                                 (not= ""))
                          (assoc :filenameDatetimeFormat
                            (.getFilenameDatetimeFormat arg))
                        (some->> (.getFilenamePrefix arg)
                                 (not= ""))
                          (assoc :filenamePrefix (.getFilenamePrefix arg))
                        (some->> (.getFilenameSuffix arg)
                                 (not= ""))
                          (assoc :filenameSuffix (.getFilenameSuffix arg))
                        (.getMaxBytes arg) (assoc :maxBytes (.getMaxBytes arg))
                        (.hasMaxDuration arg) (assoc :maxDuration
                                                (protobuf/Duration-to-edn
                                                  (.getMaxDuration arg)))
                        (.getMaxMessages arg) (assoc :maxMessages
                                                (.getMaxMessages arg))
                        (some->> (.getServiceAccountEmail arg)
                                 (not= ""))
                          (assoc :serviceAccountEmail
                            (.getServiceAccountEmail arg))
                        (.getState arg) (assoc :state (.name (.getState arg))))
                    res (case (.name (.getOutputFormatCase arg))
                          "AVRO_CONFIG" (assoc res
                                          :avroConfig (AvroConfig-to-edn
                                                        (.getAvroConfig arg)))
                          "TEXT_CONFIG" (assoc res
                                          :textConfig (TextConfig-to-edn
                                                        (.getTextConfig arg)))
                          res)]
                res)]
      (global/strict! :gcp.pubsub.v1/CloudStorageConfig res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Configuration for a Cloud Storage subscription.\n\nProtobuf type `google.pubsub.v1.CloudStorageConfig`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.pubsub.v1/CloudStorageConfig}
   [:map {:closed true}
    [:avroConfig
     {:optional true,
      :doc
        "Optional. If set, message data will be written to Cloud Storage in Avro\nformat.\n\n`.google.pubsub.v1.CloudStorageConfig.AvroConfig avro_config = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:ref :gcp.pubsub.v1/CloudStorageConfig.AvroConfig]]
    [:bucket
     {:doc
        "Required. User-provided name for the Cloud Storage bucket.\nThe bucket must be created by the user. The bucket name must be without\nany prefix like \"gs://\". See the [bucket naming\nrequirements] (https://cloud.google.com/storage/docs/buckets#naming).\n\n`string bucket = 1 [(.google.api.field_behavior) = REQUIRED];`"}
     [:string {:min 1, :gen/max 1}]]
    [:filenameDatetimeFormat
     {:optional true,
      :doc
        "Optional. User-provided format string specifying how to represent datetimes\nin Cloud Storage filenames. See the [datetime format\nguidance](https://cloud.google.com/pubsub/docs/create-cloudstorage-subscription#file_names).\n\n`string filename_datetime_format = 10 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:string {:min 1, :gen/max 1}]]
    [:filenamePrefix
     {:optional true,
      :doc
        "Optional. User-provided prefix for Cloud Storage filename. See the [object\nnaming requirements](https://cloud.google.com/storage/docs/objects#naming).\n\n`string filename_prefix = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:string {:min 1, :gen/max 1}]]
    [:filenameSuffix
     {:optional true,
      :doc
        "Optional. User-provided suffix for Cloud Storage filename. See the [object\nnaming requirements](https://cloud.google.com/storage/docs/objects#naming).\nMust not end in \"/\".\n\n`string filename_suffix = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:string {:min 1, :gen/max 1}]]
    [:maxBytes
     {:optional true,
      :doc
        "Optional. The maximum bytes that can be written to a Cloud Storage file\nbefore a new file is created. Min 1 KB, max 10 GiB. The max_bytes limit may\nbe exceeded in cases where messages are larger than the limit.\n\n`int64 max_bytes = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
     :i64]
    [:maxDuration
     {:optional true,
      :doc
        "Optional. The maximum duration that can elapse before a new Cloud Storage\nfile is created. Min 1 minute, max 10 minutes, default 5 minutes. May not\nexceed the subscription's acknowledgment deadline.\n\n`.google.protobuf.Duration max_duration = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
     :gcp.foreign.com.google.protobuf/Duration]
    [:maxMessages
     {:optional true,
      :doc
        "Optional. The maximum number of messages that can be written to a Cloud\nStorage file before a new file is created. Min 1000 messages.\n\n`int64 max_messages = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
     :i64]
    [:serviceAccountEmail
     {:optional true,
      :doc
        "Optional. The service account to use to write to Cloud Storage. The\nsubscription creator or updater that specifies this field must have\n`iam.serviceAccounts.actAs` permission on the service account. If not\nspecified, the Pub/Sub\n[service agent](https://cloud.google.com/iam/docs/service-agents),\nservice-{project_number}&#64;gcp-sa-pubsub.iam.gserviceaccount.com, is used.\n\n`string service_account_email = 11 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:string {:min 1, :gen/max 1}]]
    [:state
     {:optional true,
      :read-only true,
      :doc
        "Output only. An output-only field that indicates whether or not the\nsubscription can receive messages.\n\n`.google.pubsub.v1.CloudStorageConfig.State state = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:enum {:closed true} "STATE_UNSPECIFIED" "ACTIVE" "PERMISSION_DENIED"
      "NOT_FOUND" "IN_TRANSIT_LOCATION_RESTRICTION" "SCHEMA_MISMATCH"
      "VERTEX_AI_LOCATION_RESTRICTION"]]
    [:textConfig
     {:optional true,
      :doc
        "Optional. If set, message data will be written to Cloud Storage in text\nformat.\n\n`.google.pubsub.v1.CloudStorageConfig.TextConfig text_config = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:ref :gcp.pubsub.v1/CloudStorageConfig.TextConfig]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:avroConfig :textConfig}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:avroConfig :textConfig}))
                 1)))]])

(global/include-registry!
  "gcp.pubsub.v1.CloudStorageConfig"
  {:gcp.pubsub.v1/CloudStorageConfig schema,
   :gcp.pubsub.v1/CloudStorageConfig.AvroConfig AvroConfig-schema,
   :gcp.pubsub.v1/CloudStorageConfig.OutputFormatCase OutputFormatCase-schema,
   :gcp.pubsub.v1/CloudStorageConfig.State State-schema,
   :gcp.pubsub.v1/CloudStorageConfig.TextConfig TextConfig-schema})