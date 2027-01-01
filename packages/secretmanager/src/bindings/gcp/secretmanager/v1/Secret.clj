;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.Secret
  {:doc
     "<pre>\nA [Secret][google.cloud.secretmanager.v1.Secret] is a logical secret whose\nvalue and versions can be accessed.\n\nA [Secret][google.cloud.secretmanager.v1.Secret] is made up of zero or more\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] that represent\nthe secret data.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Secret}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.Secret"
   :gcp.dev/certification
     {:base-seed 1798637265936
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637265936 :standard 1798637265937 :stress 1798637265938}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.007313068Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let mapv
                   not= seq simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.iam.v1 :as v1]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.secretmanager.v1.CustomerManagedEncryption :as
             CustomerManagedEncryption]
            [gcp.secretmanager.v1.Replication :as Replication]
            [gcp.secretmanager.v1.Rotation :as Rotation]
            [gcp.secretmanager.v1.Topic :as Topic])
  (:import [com.google.cloud.secretmanager.v1 Secret Secret$Builder
            Secret$ExpirationCase Secret$SecretType Secret$State]
           [com.google.iam.v1 ResourcePolicyMember]
           [com.google.protobuf Duration Timestamp]))

(declare from-edn
         to-edn
         State-from-edn
         State-to-edn
         SecretType-from-edn
         SecretType-to-edn
         ExpirationCase-from-edn
         ExpirationCase-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nRepresents the current state of the Secret.\n</pre>\n\nProtobuf enum {@code google.cloud.secretmanager.v1.Secret.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/Secret.State} "STATE_UNSPECIFIED"
   "STATE_ACTIVE" "STATE_RESTORING"])

(def SecretType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThis defines the various values of the type of secret can be.\n</pre>\n\nProtobuf enum {@code google.cloud.secretmanager.v1.Secret.SecretType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/Secret.SecretType} "SECRET_TYPE_UNSPECIFIED"
   "CLOUD_SQL_DB_CREDENTIALS" "ACCESS_KEY" "CERTIFICATE" "OTHER_DB_CREDENTIALS"
   "OTHER"])

(def ExpirationCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/Secret.ExpirationCase} "EXPIRE_TIME" "TTL"
   "EXPIRATION_NOT_SET"])

(defn ^Secret from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/Secret arg :from-edn)
  (let [builder (Secret/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :customerManagedEncryption))
      (.setCustomerManagedEncryption builder
                                     (CustomerManagedEncryption/from-edn
                                       (get arg :customerManagedEncryption))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :policyMember))
      (.setPolicyMember builder
                        (v1/ResourcePolicyMember-from-edn (get arg
                                                               :policyMember))))
    (when (some? (get arg :replication))
      (.setReplication builder (Replication/from-edn (get arg :replication))))
    (when (some? (get arg :rotation))
      (.setRotation builder (Rotation/from-edn (get arg :rotation))))
    (when (some? (get arg :secretType))
      (.setSecretType builder
                      (Secret$SecretType/valueOf (get arg :secretType))))
    (when (some? (get arg :state))
      (.setState builder (Secret$State/valueOf (get arg :state))))
    (when (seq (get arg :tags))
      (.putAllTags builder (global/stringify-keys (get arg :tags))))
    (when (seq (get arg :topics))
      (.addAllTopics builder (mapv Topic/from-edn (get arg :topics))))
    (when (seq (get arg :versionAliases))
      (.putAllVersionAliases builder
                             (global/stringify-keys (get arg :versionAliases))))
    (when (some? (get arg :versionDestroyTtl))
      (.setVersionDestroyTtl builder
                             (protobuf/Duration-from-edn
                               (get arg :versionDestroyTtl))))
    (cond (contains? arg :expireTime)
            (.setExpireTime builder
                            (protobuf/Timestamp-from-edn (get arg :expireTime)))
          (contains? arg :ttl)
            (.setTtl builder (protobuf/Duration-from-edn (get arg :ttl))))
    (.build builder)))

(defn to-edn
  [^Secret arg]
  (when arg
    (let [res
            (let [res
                    (cond-> {}
                      (seq (.getAnnotationsMap arg))
                        (assoc :annotations
                          (global/keywordize-keys (.getAnnotationsMap arg)))
                      (.hasCreateTime arg) (assoc :createTime
                                             (protobuf/Timestamp-to-edn
                                               (.getCreateTime arg)))
                      (.hasCustomerManagedEncryption arg)
                        (assoc :customerManagedEncryption
                          (CustomerManagedEncryption/to-edn
                            (.getCustomerManagedEncryption arg)))
                      (some->> (.getEtag arg)
                               (not= ""))
                        (assoc :etag (.getEtag arg))
                      (seq (.getLabelsMap arg)) (assoc :labels
                                                  (global/keywordize-keys
                                                    (.getLabelsMap arg)))
                      (some->> (.getName arg)
                               (not= ""))
                        (assoc :name (.getName arg))
                      (.hasPolicyMember arg) (assoc :policyMember
                                               (v1/ResourcePolicyMember-to-edn
                                                 (.getPolicyMember arg)))
                      (.hasReplication arg) (assoc :replication
                                              (Replication/to-edn
                                                (.getReplication arg)))
                      (.hasRotation arg) (assoc :rotation
                                           (Rotation/to-edn (.getRotation arg)))
                      (.getSecretType arg) (assoc :secretType
                                             (.name (.getSecretType arg)))
                      (.getState arg) (assoc :state (.name (.getState arg)))
                      (seq (.getTagsMap arg))
                        (assoc :tags (global/keywordize-keys (.getTagsMap arg)))
                      (seq (.getTopicsList arg))
                        (assoc :topics (mapv Topic/to-edn (.getTopicsList arg)))
                      (seq (.getVersionAliasesMap arg))
                        (assoc :versionAliases
                          (global/keywordize-keys (.getVersionAliasesMap arg)))
                      (.hasVersionDestroyTtl arg) (assoc :versionDestroyTtl
                                                    (protobuf/Duration-to-edn
                                                      (.getVersionDestroyTtl
                                                        arg))))
                  res (case (.name (.getExpirationCase arg))
                        "EXPIRE_TIME" (assoc res
                                        :expireTime (protobuf/Timestamp-to-edn
                                                      (.getExpireTime arg)))
                        "TTL" (assoc res
                                :ttl (protobuf/Duration-to-edn (.getTtl arg)))
                        res)]
              res)]
      (global/strict! :gcp.secretmanager.v1/Secret res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nA [Secret][google.cloud.secretmanager.v1.Secret] is a logical secret whose\nvalue and versions can be accessed.\n\nA [Secret][google.cloud.secretmanager.v1.Secret] is made up of zero or more\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] that represent\nthe secret data.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Secret}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.secretmanager.v1/Secret}
   [:map {:closed true}
    [:annotations
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Custom metadata about the secret.\n\nAnnotations are distinct from various forms of labels.\nAnnotations exist to allow client tools to store their own state\ninformation without requiring a database.\n\nAnnotation keys must be between 1 and 63 characters long, have a UTF-8\nencoding of maximum 128 bytes, begin and end with an alphanumeric character\n([a-z0-9A-Z]), and may have dashes (-), underscores (_), dots (.), and\nalphanumerics in between these symbols.\n\nThe total size of annotation keys and values must be less than 16KiB.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 13 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
      :setter-doc
        "<pre>\nOptional. Custom metadata about the secret.\n\nAnnotations are distinct from various forms of labels.\nAnnotations exist to allow client tools to store their own state\ninformation without requiring a database.\n\nAnnotation keys must be between 1 and 63 characters long, have a UTF-8\nencoding of maximum 128 bytes, begin and end with an alphanumeric character\n([a-z0-9A-Z]), and may have dashes (-), underscores (_), dots (.), and\nalphanumerics in between these symbols.\n\nThe total size of annotation keys and values must be less than 16KiB.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 13 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:createTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The time at which the\n[Secret][google.cloud.secretmanager.v1.Secret] was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:customerManagedEncryption
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The customer-managed encryption configuration of the regionalized\nsecrets. If no configuration is provided, Google-managed default encryption\nis used.\n\nUpdates to the [Secret][google.cloud.secretmanager.v1.Secret] encryption\nconfiguration only apply to\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] added\nafterwards. They do not apply retroactively to existing\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryption customer_managed_encryption = 15 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The customerManagedEncryption.",
      :setter-doc
        "<pre>\nOptional. The customer-managed encryption configuration of the regionalized\nsecrets. If no configuration is provided, Google-managed default encryption\nis used.\n\nUpdates to the [Secret][google.cloud.secretmanager.v1.Secret] encryption\nconfiguration only apply to\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] added\nafterwards. They do not apply retroactively to existing\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CustomerManagedEncryption customer_managed_encryption = 15 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.secretmanager.v1/CustomerManagedEncryption]
    [:etag
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Etag of the currently stored\n[Secret][google.cloud.secretmanager.v1.Secret].\n</pre>\n\n<code>string etag = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
      :setter-doc
        "<pre>\nOptional. Etag of the currently stored\n[Secret][google.cloud.secretmanager.v1.Secret].\n</pre>\n\n<code>string etag = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:expireTime
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Timestamp in UTC when the\n[Secret][google.cloud.secretmanager.v1.Secret] is scheduled to expire.\nThis is always provided on output, regardless of what was sent on input.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The expireTime.",
      :setter-doc
        "<pre>\nOptional. Timestamp in UTC when the\n[Secret][google.cloud.secretmanager.v1.Secret] is scheduled to expire.\nThis is always provided on output, regardless of what was sent on input.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:labels
     {:optional true,
      :getter-doc
        "<pre>\nThe labels assigned to this Secret.\n\nLabel keys must be between 1 and 63 characters long, have a UTF-8 encoding\nof maximum 128 bytes, and must conform to the following PCRE regular\nexpression: `[&#92;p{Ll}&#92;p{Lo}][&#92;p{Ll}&#92;p{Lo}&#92;p{N}_-]{0,62}`\n\nLabel values must be between 0 and 63 characters long, have a UTF-8\nencoding of maximum 128 bytes, and must conform to the following PCRE\nregular expression: `[&#92;p{Ll}&#92;p{Lo}&#92;p{N}_-]{0,63}`\n\nNo more than 64 labels can be assigned to a given resource.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4;</code>",
      :setter-doc
        "<pre>\nThe labels assigned to this Secret.\n\nLabel keys must be between 1 and 63 characters long, have a UTF-8 encoding\nof maximum 128 bytes, and must conform to the following PCRE regular\nexpression: `[&#92;p{Ll}&#92;p{Lo}][&#92;p{Ll}&#92;p{Lo}&#92;p{N}_-]{0,62}`\n\nLabel values must be between 0 and 63 characters long, have a UTF-8\nencoding of maximum 128 bytes, and must conform to the following PCRE\nregular expression: `[&#92;p{Ll}&#92;p{Lo}&#92;p{N}_-]{0,63}`\n\nNo more than 64 labels can be assigned to a given resource.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4;</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:name
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] in the format\n`projects/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The name."}
     [:string {:min 1, :gen/max 1}]]
    [:policyMember
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Defines the policy member for the secret.\nThis will be used to check if the caller has the permission to perform\ncertain operations on the typed secret.\n</pre>\n\n<code>\n.google.iam.v1.ResourcePolicyMember policy_member = 18 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The policyMember."}
     :gcp.foreign.com.google.iam.v1/ResourcePolicyMember]
    [:replication
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Immutable. The replication policy of the secret data attached to\nthe [Secret][google.cloud.secretmanager.v1.Secret].\n\nThe replication policy cannot be changed after the Secret has been created.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Replication replication = 2 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The replication.",
      :setter-doc
        "<pre>\nOptional. Immutable. The replication policy of the secret data attached to\nthe [Secret][google.cloud.secretmanager.v1.Secret].\n\nThe replication policy cannot be changed after the Secret has been created.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Replication replication = 2 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.secretmanager.v1/Replication]
    [:rotation
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Rotation policy attached to the\n[Secret][google.cloud.secretmanager.v1.Secret]. May be excluded if there is\nno rotation policy.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Rotation rotation = 9 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The rotation.",
      :setter-doc
        "<pre>\nOptional. Rotation policy attached to the\n[Secret][google.cloud.secretmanager.v1.Secret]. May be excluded if there is\nno rotation policy.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Rotation rotation = 9 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.secretmanager.v1/Rotation]
    [:secretType
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Immutable. This defines the type of the secret.\nEnforces certain structural requirements on the\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion].\nFor secret of type UNSPECIFIED, the SecretVersions can be of any type.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Secret.SecretType secret_type = 17 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The secretType.",
      :setter-doc
        "<pre>\nOptional. Immutable. This defines the type of the secret.\nEnforces certain structural requirements on the\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion].\nFor secret of type UNSPECIFIED, the SecretVersions can be of any type.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Secret.SecretType secret_type = 17 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The secretType to set.\n@return This builder for chaining."}
     [:enum {:closed true} "SECRET_TYPE_UNSPECIFIED" "CLOUD_SQL_DB_CREDENTIALS"
      "ACCESS_KEY" "CERTIFICATE" "OTHER_DB_CREDENTIALS" "OTHER"]]
    [:state
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The current state of the Secret.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Secret.State state = 19 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The state."}
     [:enum {:closed true} "STATE_UNSPECIFIED" "STATE_ACTIVE"
      "STATE_RESTORING"]]
    [:tags
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Input only. Immutable. Mapping of Tag keys/values directly bound\nto this resource. For example:\n\"123/environment\": \"production\",\n\"123/costCenter\": \"marketing\"\n\nTags are used to organize and group resources.\n\nTags can be used to control policy evaluation for the resource.\n</pre>\n\n<code>\nmap&lt;string, string&gt; tags = 16 [(.google.api.field_behavior) = INPUT_ONLY, (.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OPTIONAL];\n</code>",
      :setter-doc
        "<pre>\nOptional. Input only. Immutable. Mapping of Tag keys/values directly bound\nto this resource. For example:\n\"123/environment\": \"production\",\n\"123/costCenter\": \"marketing\"\n\nTags are used to organize and group resources.\n\nTags can be used to control policy evaluation for the resource.\n</pre>\n\n<code>\nmap&lt;string, string&gt; tags = 16 [(.google.api.field_behavior) = INPUT_ONLY, (.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:topics
     {:optional true,
      :getter-doc
        "<pre>\nOptional. A list of up to 10 Pub/Sub topics to which messages are published\nwhen control plane operations are called on the secret or its versions.\n</pre>\n\n<code>\nrepeated .google.cloud.secretmanager.v1.Topic topics = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
      :setter-doc
        "<pre>\nOptional. A list of up to 10 Pub/Sub topics to which messages are published\nwhen control plane operations are called on the secret or its versions.\n</pre>\n\n<code>\nrepeated .google.cloud.secretmanager.v1.Topic topics = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:sequential {:min 1, :gen/max 2} :gcp.secretmanager.v1/Topic]]
    [:ttl
     {:optional true,
      :getter-doc
        "<pre>\nInput only. The TTL for the\n[Secret][google.cloud.secretmanager.v1.Secret].\n</pre>\n\n<code>.google.protobuf.Duration ttl = 7 [(.google.api.field_behavior) = INPUT_ONLY];</code>\n\n@return The ttl.",
      :setter-doc
        "<pre>\nInput only. The TTL for the\n[Secret][google.cloud.secretmanager.v1.Secret].\n</pre>\n\n<code>.google.protobuf.Duration ttl = 7 [(.google.api.field_behavior) = INPUT_ONLY];</code>"}
     :gcp.foreign.com.google.protobuf/Duration]
    [:versionAliases
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Mapping from version alias to version name.\n\nA version alias is a string with a maximum length of 63 characters and can\ncontain uppercase and lowercase letters, numerals, and the hyphen (`-`)\nand underscore ('_') characters. An alias string must start with a\nletter and cannot be the string 'latest' or 'NEW'.\nNo more than 50 aliases can be assigned to a given secret.\n\nVersion-Alias pairs will be viewable via GetSecret and modifiable via\nUpdateSecret. Access by alias is only be supported on\nGetSecretVersion and AccessSecretVersion.\n</pre>\n\n<code>map&lt;string, int64&gt; version_aliases = 11 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
      :setter-doc
        "<pre>\nOptional. Mapping from version alias to version name.\n\nA version alias is a string with a maximum length of 63 characters and can\ncontain uppercase and lowercase letters, numerals, and the hyphen (`-`)\nand underscore ('_') characters. An alias string must start with a\nletter and cannot be the string 'latest' or 'NEW'.\nNo more than 50 aliases can be assigned to a given secret.\n\nVersion-Alias pairs will be viewable via GetSecret and modifiable via\nUpdateSecret. Access by alias is only be supported on\nGetSecretVersion and AccessSecretVersion.\n</pre>\n\n<code>\nmap&lt;string, int64&gt; version_aliases = 11 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]] :i64]]
    [:versionDestroyTtl
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Secret Version TTL after destruction request\n\nThis is a part of the Delayed secret version destroy feature.\nFor secret with TTL&gt;0, version destruction doesn't happen immediately\non calling destroy instead the version goes to a disabled state and\ndestruction happens after the TTL expires.\n</pre>\n\n<code>\n.google.protobuf.Duration version_destroy_ttl = 14 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The versionDestroyTtl.",
      :setter-doc
        "<pre>\nOptional. Secret Version TTL after destruction request\n\nThis is a part of the Delayed secret version destroy feature.\nFor secret with TTL&gt;0, version destruction doesn't happen immediately\non calling destroy instead the version goes to a disabled state and\ndestruction happens after the TTL expires.\n</pre>\n\n<code>\n.google.protobuf.Duration version_destroy_ttl = 14 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.foreign.com.google.protobuf/Duration]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:ttl :expireTime}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:ttl :expireTime})) 1)))]])

(global/include-registry!
  "gcp.secretmanager.v1.Secret"
  {:gcp.secretmanager.v1/Secret schema,
   :gcp.secretmanager.v1/Secret.ExpirationCase ExpirationCase-schema,
   :gcp.secretmanager.v1/Secret.SecretType SecretType-schema,
   :gcp.secretmanager.v1/Secret.State State-schema})