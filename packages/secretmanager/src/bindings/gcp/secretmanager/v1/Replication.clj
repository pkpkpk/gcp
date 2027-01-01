;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.Replication
  {:doc
     "<pre>\nA policy that defines the replication and encryption configuration of data.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Replication}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.Replication"
   :gcp.dev/certification
     {:base-seed 1798637265775
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637265775 :standard 1798637265776 :stress 1798637265777}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:45.802449674Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let mapv
                   not= seq some->> some? when])
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.CustomerManagedEncryption :as
             CustomerManagedEncryption])
  (:import [com.google.cloud.secretmanager.v1 Replication Replication$Automatic
            Replication$Automatic$Builder Replication$Builder
            Replication$ReplicationCase Replication$UserManaged
            Replication$UserManaged$Builder Replication$UserManaged$Replica
            Replication$UserManaged$Replica$Builder]))

(declare from-edn
         to-edn
         Automatic-from-edn
         Automatic-to-edn
         UserManaged$Replica-from-edn
         UserManaged$Replica-to-edn
         UserManaged-from-edn
         UserManaged-to-edn
         ReplicationCase-from-edn
         ReplicationCase-to-edn)

(defn ^Replication$Automatic Automatic-from-edn
  [arg]
  (let [builder (Replication$Automatic/newBuilder)]
    (when (some? (get arg :customerManagedEncryption))
      (.setCustomerManagedEncryption builder
                                     (CustomerManagedEncryption/from-edn
                                       (get arg :customerManagedEncryption))))
    (.build builder)))

(defn Automatic-to-edn
  [^Replication$Automatic arg]
  (when arg
    (cond-> {}
      (.hasCustomerManagedEncryption arg) (assoc :customerManagedEncryption
                                            (CustomerManagedEncryption/to-edn
                                              (.getCustomerManagedEncryption
                                                arg))))))

(def Automatic-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA replication policy that replicates the\n[Secret][google.cloud.secretmanager.v1.Secret] payload without any\nrestrictions.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Replication.Automatic}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.secretmanager.v1/Replication.Automatic}
   [:customerManagedEncryption
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The customer-managed encryption configuration of the\n[Secret][google.cloud.secretmanager.v1.Secret]. If no configuration is\nprovided, Google-managed default encryption is used.\n\nUpdates to the [Secret][google.cloud.secretmanager.v1.Secret] encryption\nconfiguration only apply to\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] added\nafterwards. They do not apply retroactively to existing\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryption customer_managed_encryption = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The customerManagedEncryption.",
     :setter-doc
       "<pre>\nOptional. The customer-managed encryption configuration of the\n[Secret][google.cloud.secretmanager.v1.Secret]. If no configuration is\nprovided, Google-managed default encryption is used.\n\nUpdates to the [Secret][google.cloud.secretmanager.v1.Secret] encryption\nconfiguration only apply to\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] added\nafterwards. They do not apply retroactively to existing\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryption customer_managed_encryption = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.secretmanager.v1/CustomerManagedEncryption]])

(defn ^Replication$UserManaged$Replica UserManaged$Replica-from-edn
  [arg]
  (let [builder (Replication$UserManaged$Replica/newBuilder)]
    (when (some? (get arg :customerManagedEncryption))
      (.setCustomerManagedEncryption builder
                                     (CustomerManagedEncryption/from-edn
                                       (get arg :customerManagedEncryption))))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (.build builder)))

(defn UserManaged$Replica-to-edn
  [^Replication$UserManaged$Replica arg]
  (when arg
    (cond-> {}
      (.hasCustomerManagedEncryption arg) (assoc :customerManagedEncryption
                                            (CustomerManagedEncryption/to-edn
                                              (.getCustomerManagedEncryption
                                                arg)))
      (some->> (.getLocation arg)
               (not= ""))
        (assoc :location (.getLocation arg)))))

(def UserManaged$Replica-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a Replica for this\n[Secret][google.cloud.secretmanager.v1.Secret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Replication.UserManaged.Replica}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.secretmanager.v1/Replication.UserManaged.Replica}
   [:customerManagedEncryption
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The customer-managed encryption configuration of the\n[User-Managed Replica][Replication.UserManaged.Replica]. If no\nconfiguration is provided, Google-managed default encryption is used.\n\nUpdates to the [Secret][google.cloud.secretmanager.v1.Secret]\nencryption configuration only apply to\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] added\nafterwards. They do not apply retroactively to existing\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryption customer_managed_encryption = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The customerManagedEncryption.",
     :setter-doc
       "<pre>\nOptional. The customer-managed encryption configuration of the\n[User-Managed Replica][Replication.UserManaged.Replica]. If no\nconfiguration is provided, Google-managed default encryption is used.\n\nUpdates to the [Secret][google.cloud.secretmanager.v1.Secret]\nencryption configuration only apply to\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] added\nafterwards. They do not apply retroactively to existing\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryption customer_managed_encryption = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.secretmanager.v1/CustomerManagedEncryption]
   [:location
    {:optional true,
     :getter-doc
       "<pre>\nThe canonical IDs of the location to replicate data.\nFor example: `\"us-east1\"`.\n</pre>\n\n<code>string location = 1;</code>\n\n@return The location.",
     :setter-doc
       "<pre>\nThe canonical IDs of the location to replicate data.\nFor example: `\"us-east1\"`.\n</pre>\n\n<code>string location = 1;</code>\n\n@param value The location to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(defn ^Replication$UserManaged UserManaged-from-edn
  [arg]
  (let [builder (Replication$UserManaged/newBuilder)]
    (when (seq (get arg :replicas))
      (.addAllReplicas builder
                       (mapv UserManaged$Replica-from-edn (get arg :replicas))))
    (.build builder)))

(defn UserManaged-to-edn
  [^Replication$UserManaged arg]
  (when arg
    (cond-> {:replicas (mapv UserManaged$Replica-to-edn
                         (.getReplicasList arg))})))

(def UserManaged-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA replication policy that replicates the\n[Secret][google.cloud.secretmanager.v1.Secret] payload into the locations\nspecified in\n[Replication.UserManaged.replicas][google.cloud.secretmanager.v1.Replication.UserManaged.replicas]\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Replication.UserManaged}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.secretmanager.v1/Replication.UserManaged}
   [:replicas
    {:getter-doc
       "<pre>\nRequired. The list of Replicas for this\n[Secret][google.cloud.secretmanager.v1.Secret].\n\nCannot be empty.\n</pre>\n\n<code>\nrepeated .google.cloud.secretmanager.v1.Replication.UserManaged.Replica replicas = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>",
     :setter-doc
       "<pre>\nRequired. The list of Replicas for this\n[Secret][google.cloud.secretmanager.v1.Secret].\n\nCannot be empty.\n</pre>\n\n<code>\nrepeated .google.cloud.secretmanager.v1.Replication.UserManaged.Replica replicas = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.secretmanager.v1/Replication.UserManaged.Replica]]]])

(def ReplicationCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/Replication.ReplicationCase} "AUTOMATIC"
   "USER_MANAGED" "REPLICATION_NOT_SET"])

(defn ^Replication from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/Replication arg :from-edn)
  (let [builder (Replication/newBuilder)]
    (cond (contains? arg :automatic)
            (.setAutomatic builder (Automatic-from-edn (get arg :automatic)))
          (contains? arg :userManaged)
            (.setUserManaged builder
                             (UserManaged-from-edn (get arg :userManaged))))
    (.build builder)))

(defn to-edn
  [^Replication arg]
  (when arg
    (let [res (let [res (cond-> {})
                    res (case (.name (.getReplicationCase arg))
                          "AUTOMATIC" (assoc res
                                        :automatic (Automatic-to-edn
                                                     (.getAutomatic arg)))
                          "USER_MANAGED" (assoc res
                                           :userManaged (UserManaged-to-edn
                                                          (.getUserManaged
                                                            arg)))
                          res)]
                res)]
      (global/strict! :gcp.secretmanager.v1/Replication res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nA policy that defines the replication and encryption configuration of data.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Replication}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.secretmanager.v1/Replication}
   [:map {:closed true}
    [:automatic
     {:optional true,
      :getter-doc
        "<pre>\nThe [Secret][google.cloud.secretmanager.v1.Secret] will automatically be\nreplicated without any restrictions.\n</pre>\n\n<code>.google.cloud.secretmanager.v1.Replication.Automatic automatic = 1;</code>\n\n@return The automatic.",
      :setter-doc
        "<pre>\nThe [Secret][google.cloud.secretmanager.v1.Secret] will automatically be\nreplicated without any restrictions.\n</pre>\n\n<code>.google.cloud.secretmanager.v1.Replication.Automatic automatic = 1;</code>"}
     [:ref :gcp.secretmanager.v1/Replication.Automatic]]
    [:userManaged
     {:optional true,
      :getter-doc
        "<pre>\nThe [Secret][google.cloud.secretmanager.v1.Secret] will only be\nreplicated into the locations specified.\n</pre>\n\n<code>.google.cloud.secretmanager.v1.Replication.UserManaged user_managed = 2;</code>\n\n@return The userManaged.",
      :setter-doc
        "<pre>\nThe [Secret][google.cloud.secretmanager.v1.Secret] will only be\nreplicated into the locations specified.\n</pre>\n\n<code>.google.cloud.secretmanager.v1.Replication.UserManaged user_managed = 2;</code>"}
     [:ref :gcp.secretmanager.v1/Replication.UserManaged]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:userManaged :automatic}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:userManaged :automatic}))
                 1)))]])

(global/include-registry!
  "gcp.secretmanager.v1.Replication"
  {:gcp.secretmanager.v1/Replication schema,
   :gcp.secretmanager.v1/Replication.Automatic Automatic-schema,
   :gcp.secretmanager.v1/Replication.ReplicationCase ReplicationCase-schema,
   :gcp.secretmanager.v1/Replication.UserManaged UserManaged-schema,
   :gcp.secretmanager.v1/Replication.UserManaged.Replica
     UserManaged$Replica-schema})