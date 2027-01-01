;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.SecretVersion
  {:doc
     "<pre>\nA secret version resource in the Secret Manager API.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.SecretVersion}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.SecretVersion"
   :gcp.dev/certification
     {:base-seed 1798637266817
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266817 :standard 1798637266818 :stress 1798637266819}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.848092387Z"}}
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
      "<pre>\nThe state of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion], indicating if\nit can be accessed.\n</pre>\n\nProtobuf enum {@code google.cloud.secretmanager.v1.SecretVersion.State}",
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
      "<pre>\nA secret version resource in the Secret Manager API.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.SecretVersion}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/SecretVersion}
   [:clientSpecifiedPayloadChecksum
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. True if payload checksum specified in\n[SecretPayload][google.cloud.secretmanager.v1.SecretPayload] object has\nbeen received by\n[SecretManagerService][google.cloud.secretmanager.v1.SecretManagerService]\non\n[SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion].\n</pre>\n\n<code>bool client_specified_payload_checksum = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The clientSpecifiedPayloadChecksum."}
    :boolean]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time at which the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:customerManagedEncryption
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The customer-managed encryption status of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion]. Only\npopulated if customer-managed encryption is used and\n[Secret][google.cloud.secretmanager.v1.Secret] is a regionalized secret.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus customer_managed_encryption = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The customerManagedEncryption."}
    :gcp.secretmanager.v1/CustomerManagedEncryptionStatus]
   [:destroyTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time this\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] was destroyed.\nOnly present if [state][google.cloud.secretmanager.v1.SecretVersion.state]\nis\n[DESTROYED][google.cloud.secretmanager.v1.SecretVersion.State.DESTROYED].\n</pre>\n\n<code>.google.protobuf.Timestamp destroy_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The destroyTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:etag
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Etag of the currently stored\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>string etag = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The etag."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;&#47;versions/&#42;`.\n\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] IDs in a\n[Secret][google.cloud.secretmanager.v1.Secret] start at 1 and are\nincremented for each subsequent version of the secret.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The name."}
    [:string {:min 1, :gen/max 1}]]
   [:replicationStatus
    {:optional true,
     :getter-doc
       "<pre>\nThe replication status of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>.google.cloud.secretmanager.v1.ReplicationStatus replication_status = 5;</code>\n\n@return The replicationStatus.",
     :setter-doc
       "<pre>\nThe replication status of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>.google.cloud.secretmanager.v1.ReplicationStatus replication_status = 5;</code>"}
    :gcp.secretmanager.v1/ReplicationStatus]
   [:scheduledDestroyTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOptional. Output only. Scheduled destroy time for secret version.\nThis is a part of the Delayed secret version destroy feature. For a\nSecret with a valid version destroy TTL, when a secert version is\ndestroyed, version is moved to disabled state and it is scheduled for\ndestruction Version is destroyed only after the scheduled_destroy_time.\n</pre>\n\n<code>\n.google.protobuf.Timestamp scheduled_destroy_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The scheduledDestroyTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:state
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The current state of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.SecretVersion.State state = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The state."}
    [:enum {:closed true} "STATE_UNSPECIFIED" "ENABLED" "DISABLED"
     "DESTROYED"]]])

(global/include-registry! "gcp.secretmanager.v1.SecretVersion"
                          {:gcp.secretmanager.v1/SecretVersion schema,
                           :gcp.secretmanager.v1/SecretVersion.State
                             State-schema})