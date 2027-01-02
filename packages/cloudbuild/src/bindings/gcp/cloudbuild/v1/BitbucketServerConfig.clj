;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BitbucketServerConfig
  {:doc
     "BitbucketServerConfig represents the configuration for a Bitbucket Server.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerConfig`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BitbucketServerConfig"
   :gcp.dev/certification
     {:base-seed 1798854189686
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189686 :standard 1798854189687 :stress 1798854189688}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.698536057Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.cloudbuild.v1.BitbucketServerRepositoryId :as
             BitbucketServerRepositoryId]
            [gcp.cloudbuild.v1.BitbucketServerSecrets :as
             BitbucketServerSecrets]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BitbucketServerConfig
            BitbucketServerConfig$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^BitbucketServerConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BitbucketServerConfig arg :from-edn)
  (let [builder (BitbucketServerConfig/newBuilder)]
    (when (some? (get arg :apiKey)) (.setApiKey builder (get arg :apiKey)))
    (when (seq (get arg :connectedRepositories))
      (.addAllConnectedRepositories builder
                                    (mapv BitbucketServerRepositoryId/from-edn
                                      (get arg :connectedRepositories))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :hostUri)) (.setHostUri builder (get arg :hostUri)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :peeredNetwork))
      (.setPeeredNetwork builder (get arg :peeredNetwork)))
    (when (some? (get arg :peeredNetworkIpRange))
      (.setPeeredNetworkIpRange builder (get arg :peeredNetworkIpRange)))
    (when (some? (get arg :secrets))
      (.setSecrets builder
                   (BitbucketServerSecrets/from-edn (get arg :secrets))))
    (when (some? (get arg :sslCa)) (.setSslCa builder (get arg :sslCa)))
    (when (some? (get arg :username))
      (.setUsername builder (get arg :username)))
    (when (some? (get arg :webhookKey))
      (.setWebhookKey builder (get arg :webhookKey)))
    (.build builder)))

(defn to-edn
  [^BitbucketServerConfig arg]
  (when arg
    (let [res (cond-> {:apiKey (.getApiKey arg),
                       :hostUri (.getHostUri arg),
                       :secrets (BitbucketServerSecrets/to-edn (.getSecrets
                                                                 arg))}
                (seq (.getConnectedRepositoriesList arg))
                  (assoc :connectedRepositories
                    (mapv BitbucketServerRepositoryId/to-edn
                      (.getConnectedRepositoriesList arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getPeeredNetwork arg)
                         (not= ""))
                  (assoc :peeredNetwork (.getPeeredNetwork arg))
                (some->> (.getPeeredNetworkIpRange arg)
                         (not= ""))
                  (assoc :peeredNetworkIpRange (.getPeeredNetworkIpRange arg))
                (some->> (.getSslCa arg)
                         (not= ""))
                  (assoc :sslCa (.getSslCa arg))
                (some->> (.getUsername arg)
                         (not= ""))
                  (assoc :username (.getUsername arg))
                (some->> (.getWebhookKey arg)
                         (not= ""))
                  (assoc :webhookKey (.getWebhookKey arg)))]
      (global/strict! :gcp.cloudbuild.v1/BitbucketServerConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "BitbucketServerConfig represents the configuration for a Bitbucket Server.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BitbucketServerConfig}
   [:apiKey
    {:doc
       "Required. Immutable. API Key that will be attached to webhook.\nOnce this field has been set, it cannot be changed.\nIf you need to change it, please create another BitbucketServerConfig.\n\n`string api_key = 7 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = IMMUTABLE];`"}
    [:string {:min 1, :gen/max 1}]]
   [:connectedRepositories
    {:optional true,
     :read-only true,
     :doc
       "Output only. Connected Bitbucket Server repositories for this config.\n\n`repeated .google.devtools.cloudbuild.v1.BitbucketServerRepositoryId connected_repositories = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.cloudbuild.v1/BitbucketServerRepositoryId]]
   [:createTime
    {:optional true,
     :doc
       "Time when the config was created.\n\n`.google.protobuf.Timestamp create_time = 4;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:hostUri
    {:doc
       "Required. Immutable. The URI of the Bitbucket Server host.\nOnce this field has been set, it cannot be changed.\nIf you need to change it, please create another BitbucketServerConfig.\n\n`string host_uri = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = IMMUTABLE];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Identifier. The resource name for the config.\n\n`string name = 1 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:peeredNetwork
    {:optional true,
     :doc
       "Optional. The network to be used when reaching out to the Bitbucket Server\ninstance. The VPC network must be enabled for private service connection.\nThis should be set if the Bitbucket Server instance is hosted on-premises\nand not reachable by public internet.\nIf this field is left empty, no network peering will occur and calls to\nthe Bitbucket Server instance will be made over the public internet.\nMust be in the format\n`projects/{project}/global/networks/{network}`, where {project}\nis a project number or id and {network} is the name of a\nVPC network in the project.\n\n`string peered_network = 9 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:peeredNetworkIpRange
    {:optional true,
     :doc
       "Immutable. IP range within the peered network. This is specified in CIDR\nnotation with a slash and the subnet prefix size. You can optionally\nspecify an IP address before the subnet prefix value. e.g. `192.168.0.0/29`\nwould specify an IP range starting at 192.168.0.0 with a 29 bit prefix\nsize. `/16` would specify a prefix size of 16 bits, with an automatically\ndetermined IP within the peered VPC. If unspecified, a value of `/24` will\nbe used. The field only has an effect if peered_network is set.\n\n`string peered_network_ip_range = 13 [(.google.api.field_behavior) = IMMUTABLE];`"}
    [:string {:min 1, :gen/max 1}]]
   [:secrets
    {:doc
       "Required. Secret Manager secrets needed by the config.\n\n`.google.devtools.cloudbuild.v1.BitbucketServerSecrets secrets = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/BitbucketServerSecrets]
   [:sslCa
    {:optional true,
     :doc
       "Optional. SSL certificate to use for requests to Bitbucket Server.\nThe format should be PEM format but the extension can be one of .pem, .cer,\nor .crt.\n\n`string ssl_ca = 12 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:username
    {:optional true,
     :doc
       "Username of the account Cloud Build will use on Bitbucket Server.\n\n`string username = 5;`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookKey
    {:optional true,
     :read-only true,
     :doc
       "Output only. UUID included in webhook requests. The UUID is used to look up\nthe corresponding config.\n\n`string webhook_key = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.BitbucketServerConfig"
                          {:gcp.cloudbuild.v1/BitbucketServerConfig schema})