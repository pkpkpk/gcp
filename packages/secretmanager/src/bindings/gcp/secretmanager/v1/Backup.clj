;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.Backup
  {:doc
     "A Backup of a Secret.\nBackups are regional resources.\n\nProtobuf type `google.cloud.secretmanager.v1.Backup`"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.Backup"
   :gcp.dev/certification
     {:base-seed 1798842895061
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895061 :standard 1798842895062 :stress 1798842895063}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.074623779Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 Backup Backup$Builder
            Backup$State]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "Enum representing the state of the\n[Backup][google.cloud.secretmanager.v1.Backup].\n\nProtobuf enum `google.cloud.secretmanager.v1.Backup.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/Backup.State} "STATE_UNSPECIFIED" "CREATING"
   "ACTIVE" "UPDATING" "FAILED"])

(defn ^Backup from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/Backup arg :from-edn)
  (let [builder (Backup/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :sourceSecret))
      (.setSourceSecret builder (get arg :sourceSecret)))
    (when (some? (get arg :sourceSecretCreateTime))
      (.setSourceSecretCreateTime builder
                                  (protobuf/Timestamp-from-edn
                                    (get arg :sourceSecretCreateTime))))
    (when (some? (get arg :state))
      (.setState builder (Backup$State/valueOf (get arg :state))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :versionCount))
      (.setVersionCount builder (int (get arg :versionCount))))
    (.build builder)))

(defn to-edn
  [^Backup arg]
  (when arg
    (let [res (cond-> {:sourceSecret (.getSourceSecret arg)}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasSourceSecretCreateTime arg) (assoc :sourceSecretCreateTime
                                                   (protobuf/Timestamp-to-edn
                                                     (.getSourceSecretCreateTime
                                                       arg)))
                (.getState arg) (assoc :state (.name (.getState arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (.getVersionCount arg) (assoc :versionCount
                                         (.getVersionCount arg)))]
      (global/strict! :gcp.secretmanager.v1/Backup res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A Backup of a Secret.\nBackups are regional resources.\n\nProtobuf type `google.cloud.secretmanager.v1.Backup`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/Backup}
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time at which the backup resource was created.\n\n`.google.protobuf.Timestamp create_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:etag
    {:optional true,
     :doc
       "Optional. Used for optimistic concurrency control as a way to help prevent\nsimultaneous updates of a backup from overwriting each other.\n\n`string etag = 11 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:labels
    {:optional true,
     :doc
       "Optional. Labels with user-defined metadata.\n\n`map<string, string> labels = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:name
    {:optional true,
     :doc
       "Identifier. Resource name of the backup.\nFormat: `projects/{project}/locations/{location}/backups/{backup}`\n\n`string name = 1 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:sourceSecret
    {:doc
       "Required. Immutable. Resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] that this backup is for. The\nsource [Secret][google.cloud.secretmanager.v1.Secret] can be in a different\nregion than the [Backup][google.cloud.secretmanager.v1.Backup]. This field\nis immutable after creation. Formats:\n- `projects/{project}/locations/{location}/secrets/{secret}` (for regional\nsecrets)\n- `projects/{project}/secrets/{secret}` (for global secrets)\n\n`string source_secret = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = IMMUTABLE, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:sourceSecretCreateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Creation time of the source\n[Secret][google.cloud.secretmanager.v1.Secret] at the moment the backup was\ninitiated.\n\n`.google.protobuf.Timestamp source_secret_create_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:state
    {:optional true,
     :read-only true,
     :doc
       "Output only. Current state of the Backup.\n\n`.google.cloud.secretmanager.v1.Backup.State state = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "STATE_UNSPECIFIED" "CREATING" "ACTIVE" "UPDATING"
     "FAILED"]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time at which the backup resource was last updated.\n\n`.google.protobuf.Timestamp update_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:versionCount
    {:optional true,
     :read-only true,
     :doc
       "Output only. Number of non-destroyed secret versions contained in this\nbackup.\n\n`int32 version_count = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]])

(global/include-registry! "gcp.secretmanager.v1.Backup"
                          {:gcp.secretmanager.v1/Backup schema,
                           :gcp.secretmanager.v1/Backup.State State-schema})