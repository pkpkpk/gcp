;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.ReplicationStatus
  {:doc
     "<pre>\nThe replication status of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ReplicationStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.ReplicationStatus"
   :gcp.dev/certification
     {:base-seed 1798637266757
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266757 :standard 1798637266758 :stress 1798637266759}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.783677008Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let mapv
                   not= seq some->> some? when])
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.CustomerManagedEncryptionStatus :as
             CustomerManagedEncryptionStatus])
  (:import [com.google.cloud.secretmanager.v1 ReplicationStatus
            ReplicationStatus$AutomaticStatus
            ReplicationStatus$AutomaticStatus$Builder ReplicationStatus$Builder
            ReplicationStatus$ReplicationStatusCase
            ReplicationStatus$UserManagedStatus
            ReplicationStatus$UserManagedStatus$Builder
            ReplicationStatus$UserManagedStatus$ReplicaStatus
            ReplicationStatus$UserManagedStatus$ReplicaStatus$Builder]))

(declare from-edn
         to-edn
         AutomaticStatus-from-edn
         AutomaticStatus-to-edn
         UserManagedStatus$ReplicaStatus-from-edn
         UserManagedStatus$ReplicaStatus-to-edn
         UserManagedStatus-from-edn
         UserManagedStatus-to-edn
         ReplicationStatusCase-from-edn
         ReplicationStatusCase-to-edn)

(defn ^ReplicationStatus$AutomaticStatus AutomaticStatus-from-edn
  [arg]
  (let [builder (ReplicationStatus$AutomaticStatus/newBuilder)]
    (when (some? (get arg :customerManagedEncryption))
      (.setCustomerManagedEncryption builder
                                     (CustomerManagedEncryptionStatus/from-edn
                                       (get arg :customerManagedEncryption))))
    (.build builder)))

(defn AutomaticStatus-to-edn
  [^ReplicationStatus$AutomaticStatus arg]
  (when arg
    (cond-> {}
      (.hasCustomerManagedEncryption arg)
        (assoc :customerManagedEncryption
          (CustomerManagedEncryptionStatus/to-edn (.getCustomerManagedEncryption
                                                    arg))))))

(def AutomaticStatus-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe replication status of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] using\nautomatic replication.\n\nOnly populated if the parent [Secret][google.cloud.secretmanager.v1.Secret]\nhas an automatic replication policy.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ReplicationStatus.AutomaticStatus}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ReplicationStatus.AutomaticStatus}
   [:customerManagedEncryption
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The customer-managed encryption status of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion]. Only\npopulated if customer-managed encryption is used.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus customer_managed_encryption = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The customerManagedEncryption."}
    :gcp.secretmanager.v1/CustomerManagedEncryptionStatus]])

(defn
  ^ReplicationStatus$UserManagedStatus$ReplicaStatus UserManagedStatus$ReplicaStatus-from-edn
  [arg]
  (let [builder (ReplicationStatus$UserManagedStatus$ReplicaStatus/newBuilder)]
    (when (some? (get arg :customerManagedEncryption))
      (.setCustomerManagedEncryption builder
                                     (CustomerManagedEncryptionStatus/from-edn
                                       (get arg :customerManagedEncryption))))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (.build builder)))

(defn
  UserManagedStatus$ReplicaStatus-to-edn
  [^ReplicationStatus$UserManagedStatus$ReplicaStatus arg]
  (when arg
    (cond-> {}
      (.hasCustomerManagedEncryption arg)
        (assoc :customerManagedEncryption
          (CustomerManagedEncryptionStatus/to-edn (.getCustomerManagedEncryption
                                                    arg)))
      (some->> (.getLocation arg)
               (not= ""))
        (assoc :location (.getLocation arg)))))

(def UserManagedStatus$ReplicaStatus-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDescribes the status of a user-managed replica for the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\nProtobuf type {@code\ngoogle.cloud.secretmanager.v1.ReplicationStatus.UserManagedStatus.ReplicaStatus}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.secretmanager.v1/ReplicationStatus.UserManagedStatus.ReplicaStatus}
   [:customerManagedEncryption
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The customer-managed encryption status of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion]. Only\npopulated if customer-managed encryption is used.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus customer_managed_encryption = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The customerManagedEncryption."}
    :gcp.secretmanager.v1/CustomerManagedEncryptionStatus]
   [:location
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The canonical ID of the replica location.\nFor example: `\"us-east1\"`.\n</pre>\n\n<code>string location = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The location."}
    [:string {:min 1, :gen/max 1}]]])

(defn ^ReplicationStatus$UserManagedStatus UserManagedStatus-from-edn
  [arg]
  (let [builder (ReplicationStatus$UserManagedStatus/newBuilder)]
    (when (seq (get arg :replicas))
      (.addAllReplicas builder
                       (mapv UserManagedStatus$ReplicaStatus-from-edn
                         (get arg :replicas))))
    (.build builder)))

(defn UserManagedStatus-to-edn
  [^ReplicationStatus$UserManagedStatus arg]
  (when arg
    (cond-> {}
      (seq (.getReplicasList arg)) (assoc :replicas
                                     (mapv
                                       UserManagedStatus$ReplicaStatus-to-edn
                                       (.getReplicasList arg))))))

(def UserManagedStatus-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe replication status of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] using\nuser-managed replication.\n\nOnly populated if the parent [Secret][google.cloud.secretmanager.v1.Secret]\nhas a user-managed replication policy.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ReplicationStatus.UserManagedStatus}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ReplicationStatus.UserManagedStatus}
   [:replicas
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The list of replica statuses for the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\nrepeated .google.cloud.secretmanager.v1.ReplicationStatus.UserManagedStatus.ReplicaStatus replicas = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.secretmanager.v1/ReplicationStatus.UserManagedStatus.ReplicaStatus]]]])

(def ReplicationStatusCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/ReplicationStatus.ReplicationStatusCase}
   "AUTOMATIC" "USER_MANAGED" "REPLICATIONSTATUS_NOT_SET"])

(defn ^ReplicationStatus from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/ReplicationStatus arg :from-edn)
  (let [builder (ReplicationStatus/newBuilder)]
    (cond (contains? arg :automatic) (.setAutomatic builder
                                                    (AutomaticStatus-from-edn
                                                      (get arg :automatic)))
          (contains? arg :userManaged) (.setUserManaged
                                         builder
                                         (UserManagedStatus-from-edn
                                           (get arg :userManaged))))
    (.build builder)))

(defn to-edn
  [^ReplicationStatus arg]
  (when arg
    (let [res (let [res (cond-> {})
                    res (case (.name (.getReplicationStatusCase arg))
                          "AUTOMATIC" (assoc res
                                        :automatic (AutomaticStatus-to-edn
                                                     (.getAutomatic arg)))
                          "USER_MANAGED" (assoc res
                                           :userManaged
                                             (UserManagedStatus-to-edn
                                               (.getUserManaged arg)))
                          res)]
                res)]
      (global/strict! :gcp.secretmanager.v1/ReplicationStatus res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe replication status of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ReplicationStatus}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.secretmanager.v1/ReplicationStatus}
   [:map {:closed true}
    [:automatic
     {:optional true,
      :getter-doc
        "<pre>\nDescribes the replication status of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] with\nautomatic replication.\n\nOnly populated if the parent\n[Secret][google.cloud.secretmanager.v1.Secret] has an automatic\nreplication policy.\n</pre>\n\n<code>.google.cloud.secretmanager.v1.ReplicationStatus.AutomaticStatus automatic = 1;</code>\n\n@return The automatic.",
      :setter-doc
        "<pre>\nDescribes the replication status of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] with\nautomatic replication.\n\nOnly populated if the parent\n[Secret][google.cloud.secretmanager.v1.Secret] has an automatic\nreplication policy.\n</pre>\n\n<code>.google.cloud.secretmanager.v1.ReplicationStatus.AutomaticStatus automatic = 1;</code>"}
     [:ref :gcp.secretmanager.v1/ReplicationStatus.AutomaticStatus]]
    [:userManaged
     {:optional true,
      :getter-doc
        "<pre>\nDescribes the replication status of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] with\nuser-managed replication.\n\nOnly populated if the parent\n[Secret][google.cloud.secretmanager.v1.Secret] has a user-managed\nreplication policy.\n</pre>\n\n<code>.google.cloud.secretmanager.v1.ReplicationStatus.UserManagedStatus user_managed = 2;\n</code>\n\n@return The userManaged.",
      :setter-doc
        "<pre>\nDescribes the replication status of a\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] with\nuser-managed replication.\n\nOnly populated if the parent\n[Secret][google.cloud.secretmanager.v1.Secret] has a user-managed\nreplication policy.\n</pre>\n\n<code>.google.cloud.secretmanager.v1.ReplicationStatus.UserManagedStatus user_managed = 2;\n</code>"}
     [:ref :gcp.secretmanager.v1/ReplicationStatus.UserManagedStatus]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:userManaged :automatic}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:userManaged :automatic}))
                 1)))]])

(global/include-registry!
  "gcp.secretmanager.v1.ReplicationStatus"
  {:gcp.secretmanager.v1/ReplicationStatus schema,
   :gcp.secretmanager.v1/ReplicationStatus.AutomaticStatus
     AutomaticStatus-schema,
   :gcp.secretmanager.v1/ReplicationStatus.ReplicationStatusCase
     ReplicationStatusCase-schema,
   :gcp.secretmanager.v1/ReplicationStatus.UserManagedStatus
     UserManagedStatus-schema,
   :gcp.secretmanager.v1/ReplicationStatus.UserManagedStatus.ReplicaStatus
     UserManagedStatus$ReplicaStatus-schema})