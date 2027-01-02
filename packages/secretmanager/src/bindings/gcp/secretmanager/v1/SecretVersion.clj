;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.SecretVersion
  {:doc
     "A secret version resource in the Secret Manager API.\n\nProtobuf type `google.cloud.secretmanager.v1.SecretVersion`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.SecretVersion"
   :gcp.dev/certification
     {:base-seed 1798842895645
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895645 :standard 1798842895646 :stress 1798842895647}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.677863342Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.secretmanager.v1.CustomerManagedEncryptionStatus :as
             CustomerManagedEncryptionStatus]
            [gcp.secretmanager.v1.ReplicationStatus :as ReplicationStatus])
  (:import [com.google.cloud.secretmanager.v1 SecretVersion
            SecretVersion$Builder SecretVersion$State]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "The state of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion], indicating if\nit can be accessed.\n\nProtobuf enum `google.cloud.secretmanager.v1.SecretVersion.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/SecretVersion.State} "STATE_UNSPECIFIED"
   "ENABLED" "DISABLED" "DESTROYED"])

(defn ^SecretVersion from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/SecretVersion arg :from-edn)
  (let [builder (SecretVersion/newBuilder)]
    (when (some? (get arg :clientSpecifiedPayloadChecksum))
      (.setClientSpecifiedPayloadChecksum
        builder
        (get arg :clientSpecifiedPayloadChecksum)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :customerManagedEncryption))
      (.setCustomerManagedEncryption builder
                                     (CustomerManagedEncryptionStatus/from-edn
                                       (get arg :customerManagedEncryption))))
    (when (some? (get arg :destroyTime))
      (.setDestroyTime builder
                       (protobuf/Timestamp-from-edn (get arg :destroyTime))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :replicationStatus))
      (.setReplicationStatus builder
                             (ReplicationStatus/from-edn
                               (get arg :replicationStatus))))
    (when (some? (get arg :scheduledDestroyTime))
      (.setScheduledDestroyTime builder
                                (protobuf/Timestamp-from-edn
                                  (get arg :scheduledDestroyTime))))
    (when (some? (get arg :state))
      (.setState builder (SecretVersion$State/valueOf (get arg :state))))
    (.build builder)))

(defn to-edn
  [^SecretVersion arg]
  (when arg
    (let [res (cond-> {}
                (.getClientSpecifiedPayloadChecksum arg)
                  (assoc :clientSpecifiedPayloadChecksum
                    (.getClientSpecifiedPayloadChecksum arg))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasCustomerManagedEncryption arg)
                  (assoc :customerManagedEncryption
                    (CustomerManagedEncryptionStatus/to-edn
                      (.getCustomerManagedEncryption arg)))
                (.hasDestroyTime arg) (assoc :destroyTime
                                        (protobuf/Timestamp-to-edn
                                          (.getDestroyTime arg)))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasReplicationStatus arg) (assoc :replicationStatus
                                              (ReplicationStatus/to-edn
                                                (.getReplicationStatus arg)))
                (.hasScheduledDestroyTime arg)
                  (assoc :scheduledDestroyTime
                    (protobuf/Timestamp-to-edn (.getScheduledDestroyTime arg)))
                (.getState arg) (assoc :state (.name (.getState arg))))]
      (global/strict! :gcp.secretmanager.v1/SecretVersion res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A secret version resource in the Secret Manager API.\n\nProtobuf type `google.cloud.secretmanager.v1.SecretVersion`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/SecretVersion}
   [:clientSpecifiedPayloadChecksum
    {:optional true,
     :read-only true,
     :doc
       "Output only. True if payload checksum specified in\n[SecretPayload][google.cloud.secretmanager.v1.SecretPayload] object has\nbeen received by\n[SecretManagerService][google.cloud.secretmanager.v1.SecretManagerService]\non\n[SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion].\n\n`bool client_specified_payload_checksum = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time at which the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] was created.\n\n`.google.protobuf.Timestamp create_time = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:customerManagedEncryption
    {:optional true,
     :read-only true,
     :doc
       "Output only. The customer-managed encryption status of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion]. Only\npopulated if customer-managed encryption is used and\n[Secret][google.cloud.secretmanager.v1.Secret] is a regionalized secret.\n\n`.google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus customer_managed_encryption = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.secretmanager.v1/CustomerManagedEncryptionStatus]
   [:destroyTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time this\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] was destroyed.\nOnly present if [state][google.cloud.secretmanager.v1.SecretVersion.state]\nis\n[DESTROYED][google.cloud.secretmanager.v1.SecretVersion.State.DESTROYED].\n\n`.google.protobuf.Timestamp destroy_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:etag
    {:optional true,
     :read-only true,
     :doc
       "Output only. Etag of the currently stored\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n\n`string etag = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :doc
       "Output only. The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/*/secrets/*/versions/*`.\n\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] IDs in a\n[Secret][google.cloud.secretmanager.v1.Secret] start at 1 and are\nincremented for each subsequent version of the secret.\n\n`string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:replicationStatus
    {:optional true,
     :doc
       "The replication status of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n\n`.google.cloud.secretmanager.v1.ReplicationStatus replication_status = 5;`"}
    :gcp.secretmanager.v1/ReplicationStatus]
   [:scheduledDestroyTime
    {:optional true,
     :read-only true,
     :doc
       "Optional. Output only. Scheduled destroy time for secret version.\nThis is a part of the Delayed secret version destroy feature. For a\nSecret with a valid version destroy TTL, when a secert version is\ndestroyed, version is moved to disabled state and it is scheduled for\ndestruction Version is destroyed only after the scheduled_destroy_time.\n\n`.google.protobuf.Timestamp scheduled_destroy_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:state
    {:optional true,
     :read-only true,
     :doc
       "Output only. The current state of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n\n`.google.cloud.secretmanager.v1.SecretVersion.State state = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "STATE_UNSPECIFIED" "ENABLED" "DISABLED"
     "DESTROYED"]]])

(global/include-registry! "gcp.secretmanager.v1.SecretVersion"
                          {:gcp.secretmanager.v1/SecretVersion schema,
                           :gcp.secretmanager.v1/SecretVersion.State
                             State-schema})