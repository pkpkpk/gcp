;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.CreateBitbucketServerConfigRequest
  {:doc
     "RPC request object accepted by the CreateBitbucketServerConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateBitbucketServerConfigRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.CreateBitbucketServerConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798854192930
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192930 :standard 1798854192931 :stress 1798854192932}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.945032091Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.BitbucketServerConfig :as BitbucketServerConfig]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 CreateBitbucketServerConfigRequest
            CreateBitbucketServerConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateBitbucketServerConfigRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest
                  arg
                  :from-edn)
  (let [builder (CreateBitbucketServerConfigRequest/newBuilder)]
    (when (some? (get arg :bitbucketServerConfig))
      (.setBitbucketServerConfig builder
                                 (BitbucketServerConfig/from-edn
                                   (get arg :bitbucketServerConfig))))
    (when (some? (get arg :bitbucketServerConfigId))
      (.setBitbucketServerConfigId builder (get arg :bitbucketServerConfigId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^CreateBitbucketServerConfigRequest arg]
  (when arg
    (let [res (cond-> {:bitbucketServerConfig (BitbucketServerConfig/to-edn
                                                (.getBitbucketServerConfig
                                                  arg)),
                       :parent (.getParent arg)}
                (some->> (.getBitbucketServerConfigId arg)
                         (not= ""))
                  (assoc :bitbucketServerConfigId
                    (.getBitbucketServerConfigId arg)))]
      (global/strict! :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by the CreateBitbucketServerConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateBitbucketServerConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest}
   [:bitbucketServerConfig
    {:doc
       "Required. The Bitbucket Server configuration. Name should not be set.\n\n`.google.devtools.cloudbuild.v1.BitbucketServerConfig bitbucket_server_config = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/BitbucketServerConfig]
   [:bitbucketServerConfigId
    {:optional true,
     :doc
       "Optional. The ID to use for the BitbucketServerConfig, which will become\nthe final component of the BitbucketServerConfig's resource name.\n\nbitbucket_server_config_id must meet the following requirements:\n+ They must contain only alphanumeric characters and dashes.\n+ They can be 1-64 characters long.\n+ They must begin and end with an alphanumeric character.\n\n`string bitbucket_server_config_id = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. Name of the parent resource.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.CreateBitbucketServerConfigRequest"
                          {:gcp.cloudbuild.v1/CreateBitbucketServerConfigRequest
                             schema})